/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.http.internal;

import com.oracle.bmc.ServiceDetails;
import com.oracle.bmc.circuitbreaker.CallNotAllowedException;
import com.oracle.bmc.circuitbreaker.CircuitBreakerConfiguration;
import com.oracle.bmc.circuitbreaker.internal.resilience4j.OciCircuitBreakerImpl;
import com.oracle.bmc.http.client.HttpClient;
import com.oracle.bmc.http.client.HttpRequest;
import com.oracle.bmc.http.client.HttpResponse;
import com.oracle.bmc.http.client.Method;
import com.oracle.bmc.http.client.Serializer;
import com.oracle.bmc.model.BmcException;
import com.oracle.bmc.model.SdkRuntimeException;
import com.oracle.bmc.retrier.RetryConfiguration;
import com.oracle.bmc.waiter.MaxAttemptsTerminationStrategy;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;

import org.junit.Before;
import org.junit.Test;
import org.slf4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static org.hamcrest.CoreMatchers.instanceOf;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThat;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class ClientCallTest {
    @Test
    public void testCheckError() throws URISyntaxException {
        HttpClient mockClient = mock(HttpClient.class);
        HttpRequest mockRequest = mock(HttpRequest.class);
        Logger mockLogger = mock(Logger.class);
        HttpResponse mockResponse = mock(HttpResponse.class);

        when(mockClient.createRequest(any())).thenReturn(mockRequest);
        when(mockRequest.offloadExecutor(any())).thenReturn(mockRequest);
        when(mockRequest.copy()).thenReturn(mockRequest);
        URI uri = new URI("https://localhost");
        when(mockRequest.uri()).thenReturn(uri);

        CompletableFuture<HttpResponse> completableFuture =
                CompletableFuture.completedFuture(mockResponse);
        when(mockRequest.execute()).thenReturn(completableFuture);

        when(mockResponse.header("content-type")).thenReturn("application/json");
        Map<String, String> args = new HashMap<>();
        args.put("key1", "value1");
        args.put("key2", "value2");
        ResponseHelper.ErrorCodeAndMessage ecm =
                ResponseHelper.ErrorCodeAndMessage.builder()
                        .code("code")
                        .message("message")
                        .originalMessage("originalMessage")
                        .originalMessageTemplate("originalMessageTemplate")
                        .messageArguments(args)
                        .build();
        when(mockResponse.status()).thenReturn(400);
        when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                .thenReturn(CompletableFuture.completedFuture(ecm));

        Supplier<TestResponse.Builder> responseBuilder = () -> TestResponse.builder();
        try {
            ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                    .logger(mockLogger, "mockLogger")
                    .method(Method.GET)
                    .callSync();
            fail("Expected to throw");
        } catch (BmcException e) {
            // expected
            assertEquals(400, e.getStatusCode());
            assertNotEquals(ecm.getMessage(), e.getMessage());
            assertTrue(e.getMessage().contains(ecm.getMessage()));
            assertEquals(ecm.getMessage(), e.getUnmodifiedMessage());
            assertEquals(ecm.getCode(), e.getServiceCode());
            assertEquals(ecm.getOriginalMessage(), e.getOriginalMessage());
            assertEquals(ecm.getOriginalMessageTemplate(), e.getOriginalMessageTemplate());
            assertEquals(ecm.getMessageArguments(), e.getMessageArguments());
        }
        verify(mockResponse).close();
    }

    @Test
    public void test_callSync_halfOpenTimeoutPreservesPendingResponse() throws Exception {
        newTestResponseHelper().assertHalfOpenTimeoutPreservesPendingResponse(false);
    }

    @Test
    public void test_callAsync_halfOpenTimeoutPreservesPendingResponse() throws Exception {
        newTestResponseHelper().assertHalfOpenTimeoutPreservesPendingResponse(true);
    }

    private static TestResponseHelper newTestResponseHelper() throws Exception {
        TestResponseHelper helper = new TestResponseHelper();
        helper.setup();
        return helper;
    }

    @Test
    public void test_callAsync_halfOpenTimeoutRecoversAfterConnectionFailure() throws Exception {
        TestResponseHelper helper = newTestResponseHelper();
        OciCircuitBreakerImpl circuitBreaker =
                new OciCircuitBreakerImpl(
                        CircuitBreakerConfiguration.builder()
                                .waitDurationInOpenState(Duration.ofSeconds(3))
                                .maxWaitDurationInHalfOpenState(Duration.ofSeconds(2))
                                .permittedNumberOfCallsInHalfOpenState(1)
                                .build(),
                        t -> true);
        BlockingQueue<CircuitBreaker.StateTransition> transitions = new LinkedBlockingQueue<>();
        circuitBreaker
                .getR4jCircuitBreaker()
                .getEventPublisher()
                .onStateTransition(event -> transitions.add(event.getStateTransition()));
        CompletableFuture<HttpResponse> failedHttpResponse = new CompletableFuture<>();
        CompletableFuture<HttpResponse> healthyHttpResponse = new CompletableFuture<>();
        ConnectException connectionFailure = new ConnectException("Backend unavailable");
        CompletionException transportFailure = new CompletionException(connectionFailure);
        when(helper.mockClient.isProcessingException(any())).thenReturn(false);
        when(helper.mockRequest.execute()).thenReturn(failedHttpResponse, healthyHttpResponse);
        when(helper.mockResponse.header("Content-Type"))
                .thenReturn(TestResponseHelper.JSON_MEDIA_TYPE);
        when(helper.mockResponse.status()).thenReturn(200);
        when(helper.mockResponse.textBody())
                .thenReturn(CompletableFuture.completedFuture("\"recovered\""));
        Future<TestResponse> failedCall = null;
        Future<TestResponse> recoveredCall = null;
        try {
            circuitBreaker.getR4jCircuitBreaker().transitionToOpenState();
            assertEquals(
                    CircuitBreaker.StateTransition.CLOSED_TO_OPEN,
                    transitions.poll(5, TimeUnit.SECONDS));
            assertEquals(
                    CircuitBreaker.StateTransition.OPEN_TO_HALF_OPEN,
                    transitions.poll(5, TimeUnit.SECONDS));
            failedCall = helper.callWithCircuitBreaker(circuitBreaker, true, null);
            assertTrue(failedHttpResponse.completeExceptionally(transportFailure));
            try {
                failedCall.get(1, TimeUnit.SECONDS);
                fail("Expected connection failure from HALF_OPEN probe");
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                while (cause.getCause() != null) {
                    cause = cause.getCause();
                }
                assertEquals(connectionFailure, cause);
            }
            verify(helper.mockClient).isProcessingException(transportFailure);
            verify(helper.mockClient).isProcessingException(connectionFailure);
            assertEquals(CircuitBreaker.State.HALF_OPEN, circuitBreaker.getState());
            assertEquals(
                    "Unrecorded transport failure leaves HALF_OPEN completion accounting pending",
                    0,
                    circuitBreaker.getR4jCircuitBreaker().getMetrics().getNumberOfBufferedCalls());
            verify(helper.mockRequest, times(1)).execute();

            // The backend recovers while the consumed HALF_OPEN permission is still pending.
            assertTrue(healthyHttpResponse.complete(helper.mockResponse));
            assertEquals(
                    CircuitBreaker.StateTransition.HALF_OPEN_TO_OPEN,
                    transitions.poll(5, TimeUnit.SECONDS));
            assertEquals(CircuitBreaker.State.OPEN, circuitBreaker.getState());
            helper.assertCallRejected(circuitBreaker, true, null);
            verify(helper.mockRequest, times(1)).execute();
            assertEquals(
                    CircuitBreaker.StateTransition.OPEN_TO_HALF_OPEN,
                    transitions.poll(5, TimeUnit.SECONDS));
            recoveredCall = helper.callWithCircuitBreaker(circuitBreaker, true, null);
            TestResponse response = recoveredCall.get(2, TimeUnit.SECONDS);
            assertEquals(200, response.get__httpStatusCode__());
            assertEquals("recovered", response.getValue());
            assertEquals(
                    CircuitBreaker.StateTransition.HALF_OPEN_TO_CLOSED,
                    transitions.poll(2, TimeUnit.SECONDS));
            assertEquals(CircuitBreaker.State.CLOSED, circuitBreaker.getState());
            verify(helper.mockRequest, times(2)).execute();
        } finally {
            circuitBreaker.getR4jCircuitBreaker().transitionToDisabledState();
            failedHttpResponse.cancel(true);
            healthyHttpResponse.cancel(true);
            if (failedCall != null) {
                failedCall.cancel(true);
            }
            if (recoveredCall != null) {
                recoveredCall.cancel(true);
            }
        }
    }

    public static class TestRequest extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

        public static class Builder
                implements com.oracle.bmc.requests.BmcRequest.Builder<TestRequest, java.lang.Void> {
            private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
            private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

            /**
             * Set the invocation callback for the request to be built.
             *
             * @param invocationCallback the invocation callback to be set for the request
             * @return this builder instance
             */
            public Builder invocationCallback(
                    com.oracle.bmc.http.client.RequestInterceptor invocationCallback) {
                this.invocationCallback = invocationCallback;
                return this;
            }

            /**
             * Set the retry configuration for the request to be built.
             *
             * @param retryConfiguration the retry configuration to be used for the request
             * @return this builder instance
             */
            public Builder retryConfiguration(
                    com.oracle.bmc.retrier.RetryConfiguration retryConfiguration) {
                this.retryConfiguration = retryConfiguration;
                return this;
            }

            /**
             * Copy method to populate the builder with values from the given instance.
             *
             * @return this builder instance
             */
            public Builder copy(TestRequest o) {
                invocationCallback(o.getInvocationCallback());
                retryConfiguration(o.getRetryConfiguration());
                return this;
            }

            /**
             * Build the instance of TestRequest as configured by this builder
             *
             * <p>Note that this method takes calls to {@link
             * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into
             * account, while the method {@link Builder#buildWithoutInvocationCallback} does not.
             *
             * <p>This is the preferred method to build an instance.
             *
             * @return instance of TestRequest
             */
            public TestRequest build() {
                TestRequest request = buildWithoutInvocationCallback();
                request.setInvocationCallback(invocationCallback);
                request.setRetryConfiguration(retryConfiguration);
                return request;
            }

            /**
             * Build the instance of TestRequest as configured by this builder
             *
             * <p>Note that this method does not take calls to {@link
             * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into
             * account, while the method {@link Builder#build} does
             *
             * @return instance of TestRequest
             */
            public TestRequest buildWithoutInvocationCallback() {
                TestRequest request = new TestRequest();
                return request;
                // new TestRequest(opcClientRequestId, compartmentId);
            }
        }

        /**
         * Return an instance of {@link Builder} that allows you to modify request properties.
         *
         * @return instance of {@link Builder} that allows you to modify request properties.
         */
        public Builder toBuilder() {
            return new Builder();
        }

        /**
         * Return a new builder for this request object.
         *
         * @return builder for the request object
         */
        public static Builder builder() {
            return new Builder();
        }

        @Override
        public String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("(");
            sb.append("super=").append(super.toString());
            sb.append(")");
            return sb.toString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof TestRequest)) {
                return false;
            }

            TestRequest other = (TestRequest) o;
            return super.equals(o);
        }

        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = super.hashCode();
            return result;
        }
    }

    public static class TestResponse extends com.oracle.bmc.responses.BmcResponse {
        /** The returned String instance. */
        private String value;

        /**
         * The returned String instance.
         *
         * @return the value
         */
        public String getValue() {
            return value;
        }

        /** The returned java.io.InputStream instance. */
        private InputStream inputStream;

        /**
         * The returned java.io.InputStream instance.
         *
         * @return the value
         */
        public InputStream getInputStream() {
            return inputStream;
        }

        @java.beans.ConstructorProperties({"__httpStatusCode__", "headers", "value", "inputStream"})
        private TestResponse(
                int __httpStatusCode__,
                java.util.Map<String, java.util.List<String>> headers,
                String value,
                InputStream inputStream) {
            super(__httpStatusCode__, headers);
            this.value = value;
            this.inputStream = inputStream;
        }

        public static class Builder
                implements com.oracle.bmc.responses.BmcResponse.Builder<TestResponse> {
            private int __httpStatusCode__;

            @Override
            public Builder __httpStatusCode__(int __httpStatusCode__) {
                this.__httpStatusCode__ = __httpStatusCode__;
                return this;
            }

            private java.util.Map<String, java.util.List<String>> headers;

            @Override
            public Builder headers(java.util.Map<String, java.util.List<String>> headers) {
                this.headers = headers;
                return this;
            }

            /** The returned String instance. */
            private String value;

            /**
             * The returned String instance.
             *
             * @param value the value to set
             * @return this builder
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            /** The returned java.io.InputStream instance. */
            private InputStream inputStream;

            /**
             * The returned java.io.InputStream instance.
             *
             * @param inputStream the value to set
             * @return this builder
             */
            public Builder inputStream(InputStream inputStream) {
                this.inputStream = inputStream;
                return this;
            }

            /**
             * Copy method to populate the builder with values from the given instance.
             *
             * @return this builder instance
             */
            @Override
            public Builder copy(TestResponse o) {
                __httpStatusCode__(o.get__httpStatusCode__());
                headers(o.getHeaders());

                value(o.getValue());
                inputStream(o.getInputStream());

                return this;
            }

            /**
             * Build the response object.
             *
             * @return the response object
             */
            @Override
            public TestResponse build() {
                return new TestResponse(__httpStatusCode__, headers, value, inputStream);
            }
        }

        /**
         * Return a new builder for this response object.
         *
         * @return builder for the response object
         */
        public static Builder builder() {
            return new Builder();
        }

        @Override
        public String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder();
            sb.append("(");
            sb.append("super=").append(super.toString());
            sb.append(",value=").append(String.valueOf(value));
            sb.append(",inputStream=").append(String.valueOf(inputStream));
            sb.append(")");
            return sb.toString();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof TestResponse)) {
                return false;
            }

            TestResponse other = (TestResponse) o;
            return super.equals(o) && java.util.Objects.equals(this.value, other.value);
        }

        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = super.hashCode();
            result = (result * PRIME) + (this.value == null ? 43 : this.value.hashCode());
            return result;
        }
    }

    public static class TestResponseErrorRuntimeExceptionFactory
            implements ResponseErrorRuntimeExceptionFactory<
                    TestErrorModel, TestRuntimeSdkException> {

        @Override
        public Class<TestErrorModel> getResponseErrorModelType() {
            return TestErrorModel.class;
        }

        @Override
        public TestRuntimeSdkException createRuntimeException(
                int statusCode,
                String opcRequestId,
                TestErrorModel errorResponse,
                ServiceDetails serviceDetails) {
            return new TestRuntimeSdkException(
                    statusCode, opcRequestId, serviceDetails, errorResponse);
        }

        @Override
        public TestRuntimeSdkException createRuntimeException(
                int statusCode,
                String serviceCode,
                String message,
                String opcRequestId,
                ServiceDetails serviceDetails) {
            return new TestRuntimeSdkException(
                    statusCode, opcRequestId, serviceDetails, serviceCode, message);
        }

        @Override
        public TestRuntimeSdkException createRuntimeException(
                int statusCode,
                String serviceCode,
                String message,
                String opcRequestId,
                Throwable cause,
                ServiceDetails serviceDetails) {
            return new TestRuntimeSdkException(
                    statusCode, opcRequestId, serviceDetails, serviceCode, message, cause);
        }
    }

    public static class TestRuntimeSdkException extends SdkRuntimeException {
        private int statusCode;
        private String errorCode;
        private String opcRequestId;
        private ServiceDetails serviceDetails;
        private TestErrorModel error;

        public TestRuntimeSdkException(
                int statusCode,
                String opcRequestId,
                ServiceDetails serviceDetails,
                String errorCode,
                String errorMessage) {
            this(statusCode, opcRequestId, serviceDetails, errorCode, errorMessage, null);
        }

        public TestRuntimeSdkException(
                int statusCode,
                String opcRequestId,
                ServiceDetails serviceDetails,
                String errorCode,
                String errorMessage,
                Throwable cause) {
            super(errorMessage, cause);
            this.statusCode = statusCode;
            this.opcRequestId = opcRequestId;
            this.serviceDetails = serviceDetails;
            this.errorCode = errorCode;
        }

        public TestRuntimeSdkException(
                int statusCode,
                String opcRequestId,
                ServiceDetails serviceDetails,
                TestErrorModel error) {
            super(error.errorMessage);
            this.statusCode = statusCode;
            this.opcRequestId = opcRequestId;
            this.serviceDetails = serviceDetails;
            this.errorCode = error.errorCode;
            this.error = error;
        }
    }

    public static class TestErrorModel {
        private String errorCode;
        private String errorMessage;
    }

    public static class TestResponseHelper {
        private static final String OPC_REQUEST_ID = "DummyOPCRequestID";
        private static final String JSON_MEDIA_TYPE = "application/json";
        private static final int BAD_GATEWAY_STATUS = 503;
        private static final String CONTENT_TYPE = "application/json";
        private static final String CONTENT_LENGTH = "100";
        private static final String CONTENT_ENCODING = "gzip";
        private HttpClient mockClient = mock(HttpClient.class);
        private HttpRequest mockRequest = mock(HttpRequest.class);
        private Logger mockLogger = mock(Logger.class);
        private HttpResponse mockResponse = mock(HttpResponse.class);

        private ResponseHelper.ErrorCodeAndMessage ecm;

        private CompletableFuture<HttpResponse> completableFuture;

        private Supplier<ClientCallTest.TestResponse.Builder> responseBuilder;

        @Before
        public void setup() throws ExecutionException, InterruptedException, URISyntaxException {

            when(mockClient.createRequest(any())).thenReturn(mockRequest);
            when(mockRequest.offloadExecutor(any())).thenReturn(mockRequest);
            when(mockRequest.copy()).thenReturn(mockRequest);
            URI uri = new URI("https://localhost");
            when(mockRequest.uri()).thenReturn(uri);

            completableFuture = CompletableFuture.completedFuture(mockResponse);
            when(mockRequest.execute()).thenReturn(completableFuture);

            when(mockResponse.header("opc-request-id")).thenReturn(OPC_REQUEST_ID);

            responseBuilder = () -> ClientCallTest.TestResponse.builder();
        }

        @Test
        public void test_throwIfNotSuccessful_ValidJsonResponse() {

            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));
            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertEquals(OPC_REQUEST_ID, e.getOpcRequestId());
                assertEquals("Unknown", e.getServiceCode());
                assertTrue(e.getMessage().contains(OPC_REQUEST_ID));
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_InvalidHTMLResponse() throws IOException {

            String jsonEncodedString = Serializer.getDefault().writeValueAsString("Dummy response");
            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn("text/html");
            when(mockResponse.textBody())
                    .thenReturn(CompletableFuture.completedFuture(jsonEncodedString));
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertEquals(OPC_REQUEST_ID, e.getOpcRequestId());
                assertEquals("Unknown", e.getServiceCode());
                assertTrue(e.getMessage().contains(OPC_REQUEST_ID));
                assertTrue(e.getMessage().contains("Unexpected Content-Type: text/html"));
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_InValidJsonResponseExtendedForLocalization() {
            Map<String, String> args = new HashMap<>();
            args.put("DummyTemplateArgumentKey", "DummyTemplateArgumentValue");
            ecm =
                    ResponseHelper.ErrorCodeAndMessage.builder()
                            .code("DummyServiceCode")
                            .message("DummyMessage")
                            .originalMessage("DummyOriginalMessage")
                            .originalMessageTemplate("DummyOriginalMessageTemplate")
                            .messageArguments(args)
                            .build();
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertNotEquals(ecm.getMessage(), e.getMessage());
                assertTrue(e.getMessage().contains(ecm.getMessage()));
                assertEquals(ecm.getMessage(), e.getUnmodifiedMessage());
                assertEquals(ecm.getCode(), e.getServiceCode());
                assertEquals(ecm.getOriginalMessage(), e.getOriginalMessage());
                assertEquals(ecm.getOriginalMessageTemplate(), e.getOriginalMessageTemplate());
                assertEquals(ecm.getMessageArguments(), e.getMessageArguments());
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_InValidJsonResponseExtendedForPartialLocalization() {
            Map<String, String> args = new HashMap<>();
            args.put("DummyTemplateArgumentKey", "DummyTemplateArgumentValue");
            ecm =
                    ResponseHelper.ErrorCodeAndMessage.builder()
                            .code("DummyServiceCode")
                            .message("DummyMessage")
                            .originalMessage("DummyOriginalMessage")
                            .messageArguments(args)
                            .build();
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertNotEquals(ecm.getMessage(), e.getMessage());
                assertTrue(e.getMessage().contains(ecm.getMessage()));
                assertEquals(ecm.getMessage(), e.getUnmodifiedMessage());
                assertEquals(ecm.getCode(), e.getServiceCode());
                assertEquals(ecm.getOriginalMessage(), e.getOriginalMessage());
                assertEquals(ecm.getOriginalMessageTemplate(), e.getOriginalMessageTemplate());
                assertEquals(ecm.getMessageArguments(), e.getMessageArguments());
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_CustomRuntimeExceptionFactory() {
            TestErrorModel tem = new TestErrorModel();
            tem.errorCode = "TestErrorModel_errorCode";
            tem.errorMessage = "TestErrorModel_errorMessage";

            when(mockResponse.body(TestErrorModel.class))
                    .thenReturn(CompletableFuture.completedFuture(tem));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        // Inject the custom exception factory
                        .responseErrorExceptionFactory(
                                new TestResponseErrorRuntimeExceptionFactory())
                        .callSync();
                fail("Expected to throw");
            } catch (TestRuntimeSdkException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.statusCode);
                assertEquals(tem.errorMessage, e.getMessage());
                assertEquals(tem.errorCode, e.errorCode);
                assertEquals(OPC_REQUEST_ID, e.opcRequestId);
                assertNotNull(e.serviceDetails);
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_InvalidJsonResponse() {
            ecm =
                    ResponseHelper.ErrorCodeAndMessage.builder()
                            .code("DummyServiceCode")
                            .message("DummyMessage")
                            .originalMessage("DummyOriginalMessage")
                            .build();
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertNotEquals(ecm.getMessage(), e.getMessage());
                assertTrue(e.getMessage().contains(ecm.getMessage()));
                assertEquals(ecm.getMessage(), e.getUnmodifiedMessage());
                assertEquals(ecm.getCode(), e.getServiceCode());
                assertEquals(ecm.getOriginalMessage(), e.getOriginalMessage());
                assertEquals(ecm.getOriginalMessageTemplate(), e.getOriginalMessageTemplate());
                assertEquals(ecm.getMessageArguments(), e.getMessageArguments());
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_UnparseableJsonResponseClosesResponse() {
            CompletableFuture<ResponseHelper.ErrorCodeAndMessage> parseFailure =
                    new CompletableFuture<>();
            parseFailure.completeExceptionally(new RuntimeException("Unable to parse"));
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(parseFailure);
            when(mockResponse.textBody()).thenReturn(CompletableFuture.completedFuture("not-json"));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn(JSON_MEDIA_TYPE);
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertEquals(OPC_REQUEST_ID, e.getOpcRequestId());
                assertEquals("Unknown", e.getServiceCode());
                assertTrue(e.getMessage().contains("Unable to parse error response"));
            }
            verify(mockResponse).close();
        }

        @Test
        public void test_throwIfNotSuccessful_ValidUTF8JsonResponse() {
            ecm =
                    ResponseHelper.ErrorCodeAndMessage.builder()
                            .code("DummyServiceCode")
                            .message("DummyMessage")
                            .originalMessage("DummyOriginalMessage")
                            .build();
            when(mockResponse.body(ResponseHelper.ErrorCodeAndMessage.class))
                    .thenReturn(CompletableFuture.completedFuture(ecm));

            when(mockResponse.status()).thenReturn(BAD_GATEWAY_STATUS);
            when(mockResponse.header("content-type")).thenReturn("application/json;charset=UTF-8");
            try {
                ClientCall.builder(mockClient, new ClientCallTest.TestRequest(), responseBuilder)
                        .logger(mockLogger, "mockLogger")
                        .method(Method.GET)
                        .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // expected
                assertEquals(BAD_GATEWAY_STATUS, e.getStatusCode());
                assertNotEquals(ecm.getMessage(), e.getMessage());
                assertTrue(e.getMessage().contains(ecm.getMessage()));
                assertEquals(ecm.getMessage(), e.getUnmodifiedMessage());
                assertEquals(ecm.getCode(), e.getServiceCode());
                assertEquals(ecm.getOriginalMessage(), e.getOriginalMessage());
                assertEquals(ecm.getOriginalMessageTemplate(), e.getOriginalMessageTemplate());
                assertEquals(ecm.getMessageArguments(), e.getMessageArguments());
            }
            verify(mockResponse).close();
        }

        @Test
        public void testReadEntity_encodedJsonString() throws Exception {
            // with embedded quote
            String jsonEncodedString = Serializer.getDefault().writeValueAsString("foo \" bar");
            assertEquals("\"foo \\\" bar\"", jsonEncodedString);

            when(mockResponse.header("Content-Type")).thenReturn(JSON_MEDIA_TYPE);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.textBody())
                    .thenReturn(CompletableFuture.completedFuture(jsonEncodedString));

            TestResponse resResp =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .accept(JSON_MEDIA_TYPE)
                            .handleBody(String.class, TestResponse.Builder::value)
                            .callSync();

            // embedded quote preserved, outer quotes removed
            assertEquals("foo \" bar", resResp.getValue());
            verify(mockResponse).textBody();
        }

        @Test
        public void testReadEntity_streamWithContentType() {
            Map<String, List<String>> headers = new HashMap<>();
            List<String> contentType = Collections.unmodifiableList(Arrays.asList("text"));

            InputStream mockStream = mock(InputStream.class);

            Class<InputStream> entityType = InputStream.class;

            when(mockResponse.headers()).thenReturn(headers);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.streamBody())
                    .thenReturn(CompletableFuture.completedFuture(mockStream));
            headers.put(CONTENT_TYPE, contentType);

            TestResponse resResp =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .handleBody(entityType, TestResponse.Builder::inputStream)
                            .callSync();

            headers = resResp.getHeaders();
            verify(mockResponse).streamBody();
            verify(mockResponse, atLeastOnce()).headers();
            assertEquals(contentType, headers.get(CONTENT_TYPE));
        }

        @Test
        public void testReadEntity_streamWithoutContentType() {
            Map<String, List<String>> headers = new HashMap<>();

            InputStream mockStream = mock(InputStream.class);

            Class<InputStream> entityType = InputStream.class;

            when(mockResponse.headers()).thenReturn(headers);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.streamBody())
                    .thenReturn(CompletableFuture.completedFuture(mockStream));

            TestResponse resResp =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .handleBody(entityType, TestResponse.Builder::inputStream)
                            .callSync();

            verify(mockResponse).streamBody();
            verify(mockResponse, atLeastOnce()).headers();
        }

        @Test
        public void testReadEntity_streamWithContentLength() {
            Map<String, List<String>> headers = new HashMap<>();
            List<String> contentType = Collections.unmodifiableList(Arrays.asList("text"));
            List<String> contentLength = Collections.unmodifiableList(Arrays.asList("100"));

            InputStream mockStream = mock(InputStream.class);

            Class<InputStream> entityType = InputStream.class;

            when(mockResponse.headers()).thenReturn(headers);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.streamBody())
                    .thenReturn(CompletableFuture.completedFuture(mockStream));
            headers.put(CONTENT_TYPE, contentType);
            headers.put(CONTENT_LENGTH, contentLength);

            TestResponse resResp =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .handleBody(entityType, TestResponse.Builder::inputStream)
                            .callSync();
            headers = resResp.getHeaders();

            assertThat(resResp.getInputStream(), instanceOf(entityType));
            verify(mockResponse).streamBody();
            verify(mockResponse, atLeastOnce()).headers();
            assertEquals(contentType, headers.get(CONTENT_TYPE));
            assertEquals(contentLength, headers.get(CONTENT_LENGTH));
        }

        @Test
        public void testReadEntity_streamWithoutVerifyingContentLength() {

            Map<String, List<String>> headers = new HashMap<>();
            List<String> contentType = Collections.unmodifiableList(Arrays.asList("text"));
            List<String> contentLength = Collections.unmodifiableList(Arrays.asList("100"));
            List<String> contentEncoding = Collections.unmodifiableList(Arrays.asList("gzip"));

            InputStream mockStream = mock(InputStream.class);

            Class<InputStream> entityType = InputStream.class;

            when(mockResponse.headers()).thenReturn(headers);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.streamBody())
                    .thenReturn(CompletableFuture.completedFuture(mockStream));
            headers.put(CONTENT_TYPE, contentType);
            headers.put(CONTENT_LENGTH, contentLength);
            headers.put(CONTENT_ENCODING, contentEncoding);

            TestResponse resResp =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .handleBody(entityType, TestResponse.Builder::inputStream)
                            .callSync();
            headers = resResp.getHeaders();

            assertThat(resResp.getInputStream(), instanceOf(entityType));
            verify(mockResponse).streamBody();
            verify(mockResponse, atLeastOnce()).headers();
            assertEquals(contentType, headers.get(CONTENT_TYPE));
            assertEquals(contentLength, headers.get(CONTENT_LENGTH));
            assertEquals(contentEncoding, headers.get(CONTENT_ENCODING));
        }

        @Test
        public void testInterruptedSyncStreamingCallClosesPendingResponse() throws Exception {
            Map<String, List<String>> headers = new HashMap<>();
            CompletableFuture<InputStream> bodyFuture = new CompletableFuture<>();
            InputStream mockStream = mock(InputStream.class);
            CountDownLatch streamRequested = new CountDownLatch(1);
            CountDownLatch streamClosed = new CountDownLatch(1);
            AtomicReference<Throwable> failure = new AtomicReference<>();

            when(mockResponse.headers()).thenReturn(headers);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.streamBody())
                    .thenAnswer(
                            invocation -> {
                                streamRequested.countDown();
                                return bodyFuture;
                            });
            doAnswer(
                            invocation -> {
                                streamClosed.countDown();
                                return null;
                            })
                    .when(mockStream)
                    .close();

            Thread worker =
                    new Thread(
                            () -> {
                                try {
                                    ClientCall.builder(
                                                    mockClient, new TestRequest(), responseBuilder)
                                            .logger(mockLogger, "mockLogger")
                                            .method(Method.GET)
                                            .handleBody(
                                                    InputStream.class,
                                                    TestResponse.Builder::inputStream)
                                            .callSync();
                                    fail("Expected interrupted call to fail");
                                } catch (Throwable t) {
                                    failure.set(t);
                                }
                            });

            worker.start();
            assertTrue(streamRequested.await(5, TimeUnit.SECONDS));

            worker.interrupt();
            worker.join(5000);

            assertThat(failure.get(), instanceOf(BmcException.class));
            assertThat(failure.get().getCause(), instanceOf(InterruptedException.class));
            verify(mockResponse).close();

            bodyFuture.complete(mockStream);
            assertTrue(streamClosed.await(5, TimeUnit.SECONDS));
        }

        @Test
        public void test_retriesOnTimeout() {
            int NUM_RETRIES = 3;
            RetryConfiguration retryConfiguration =
                    RetryConfiguration.builder()
                            .terminationStrategy(new MaxAttemptsTerminationStrategy(NUM_RETRIES))
                            .build();
            CompletionException completionException =
                    new CompletionException(new RuntimeException("Timeout Exception"));
            CompletableFuture<HttpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(completionException);
            when(mockClient.isProcessingException(any())).thenReturn(true);
            when(mockRequest.execute()).thenReturn(future);
            try {
                TestResponse resResp =
                        ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                                .retryConfiguration(retryConfiguration)
                                .logger(mockLogger, "mockLogger")
                                .method(Method.GET)
                                .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                // Expected
                verify(mockClient, times(NUM_RETRIES)).isProcessingException(completionException);
                assertEquals(e.getCause(), completionException);
                // (status code, service code, timeout)
                assertTrue(e.getMessage().contains("(-1, null, true)"));
                assertTrue(e.getMessage().contains("Timeout Exception"));
                assert (e.isTimeout());
            }
        }

        @Test
        public void test_circuitBreakerException() {
            CompletableFuture<HttpResponse> future = new CompletableFuture<>();
            future.completeExceptionally(new RuntimeException("foo"));
            when(mockClient.isProcessingException(any())).thenReturn(false);
            when(mockRequest.execute()).thenReturn(future);
            try {
                TestResponse resResp =
                        ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                                .circuitBreaker(
                                        new OciCircuitBreakerImpl(
                                                new CircuitBreakerConfiguration(), t -> true))
                                .logger(mockLogger, "mockLogger")
                                .method(Method.GET)
                                .callSync();
                fail("Expected to throw");
            } catch (BmcException e) {
                assertEquals("foo", e.getCause().getMessage());
            }
        }

        private void assertHalfOpenTimeoutPreservesPendingResponse(boolean async) throws Exception {
            OciCircuitBreakerImpl circuitBreaker =
                    new OciCircuitBreakerImpl(
                            CircuitBreakerConfiguration.builder()
                                    // Allow time to check rejection and late completion before the
                                    // next automatic OPEN -> HALF_OPEN transition.
                                    .waitDurationInOpenState(Duration.ofSeconds(10))
                                    .maxWaitDurationInHalfOpenState(Duration.ofSeconds(2))
                                    .permittedNumberOfCallsInHalfOpenState(1)
                                    .build(),
                            t -> true);
            CountDownLatch halfOpen = new CountDownLatch(1);
            CountDownLatch reopened = new CountDownLatch(1);
            CountDownLatch httpExecuted = new CountDownLatch(1);
            circuitBreaker
                    .getR4jCircuitBreaker()
                    .getEventPublisher()
                    .onStateTransition(
                            event -> {
                                if (event.getStateTransition()
                                        == CircuitBreaker.StateTransition.OPEN_TO_HALF_OPEN) {
                                    halfOpen.countDown();
                                } else if (event.getStateTransition()
                                        == CircuitBreaker.StateTransition.HALF_OPEN_TO_OPEN) {
                                    reopened.countDown();
                                }
                            });
            CompletableFuture<HttpResponse> pendingHttpResponse = new CompletableFuture<>();
            when(mockRequest.execute())
                    .thenAnswer(
                            invocation -> {
                                httpExecuted.countDown();
                                return pendingHttpResponse;
                            });
            when(mockResponse.header("Content-Type")).thenReturn(JSON_MEDIA_TYPE);
            when(mockResponse.status()).thenReturn(200);
            when(mockResponse.textBody())
                    .thenReturn(CompletableFuture.completedFuture("\"late success\""));
            ExecutorService executor = Executors.newFixedThreadPool(2);
            Future<TestResponse> pendingCall = null;
            try {
                circuitBreaker.getR4jCircuitBreaker().transitionToOpenState();
                assertTrue(
                        "Expected automatic HALF_OPEN transition",
                        halfOpen.await(15, TimeUnit.SECONDS));
                pendingCall = callWithCircuitBreaker(circuitBreaker, async, executor);
                assertTrue("Probe must execute HTTP", httpExecuted.await(5, TimeUnit.SECONDS));
                verify(mockRequest, times(1)).execute();
                assertTrue(
                        "HALF_OPEN timeout must reopen breaker",
                        reopened.await(5, TimeUnit.SECONDS));
                assertEquals(CircuitBreaker.State.OPEN, circuitBreaker.getState());
                assertFalse("HTTP response must still be pending", pendingHttpResponse.isDone());
                assertFalse("Request must still be pending", pendingCall.isDone());
                assertCallRejected(circuitBreaker, async, executor);
                verify(mockRequest, times(1)).execute();

                assertTrue(pendingHttpResponse.complete(mockResponse));
                TestResponse response = pendingCall.get(5, TimeUnit.SECONDS);
                assertEquals("late success", response.getValue());
                assertEquals(200, response.get__httpStatusCode__());
                assertEquals(CircuitBreaker.State.OPEN, circuitBreaker.getState());
                assertCallRejected(circuitBreaker, async, executor);
                verify(mockRequest, times(1)).execute();
            } finally {
                circuitBreaker.getR4jCircuitBreaker().transitionToDisabledState();
                pendingHttpResponse.cancel(true);
                if (pendingCall != null) {
                    pendingCall.cancel(true);
                }
                executor.shutdownNow();
                assertTrue(
                        "Call executor must terminate",
                        executor.awaitTermination(5, TimeUnit.SECONDS));
            }
        }

        private Future<TestResponse> callWithCircuitBreaker(
                OciCircuitBreakerImpl circuitBreaker, boolean async, ExecutorService executor) {
            ClientCall<TestRequest, TestResponse, TestResponse.Builder> call =
                    ClientCall.builder(mockClient, new TestRequest(), responseBuilder)
                            .circuitBreaker(circuitBreaker)
                            .retryConfiguration(RetryConfiguration.NO_RETRY_CONFIGURATION)
                            .logger(mockLogger, "mockLogger")
                            .method(Method.GET)
                            .accept(JSON_MEDIA_TYPE)
                            .handleBody(String.class, TestResponse.Builder::value);
            return async ? call.callAsync(null) : executor.submit(call::callSync);
        }

        private void assertCallRejected(
                OciCircuitBreakerImpl circuitBreaker, boolean async, ExecutorService executor)
                throws Exception {
            Future<TestResponse> rejectedCall =
                    callWithCircuitBreaker(circuitBreaker, async, executor);
            try {
                rejectedCall.get(2, TimeUnit.SECONDS);
                fail("Expected OPEN circuit breaker to reject the call");
            } catch (ExecutionException e) {
                assertThat(e.getCause(), instanceOf(BmcException.class));
                assertThat(e.getCause().getCause(), instanceOf(CallNotAllowedException.class));
            } finally {
                rejectedCall.cancel(true);
            }
        }
    }
}
