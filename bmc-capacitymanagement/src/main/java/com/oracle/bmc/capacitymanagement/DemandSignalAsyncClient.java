/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement;

import com.oracle.bmc.util.internal.Validate;
import com.oracle.bmc.capacitymanagement.requests.*;
import com.oracle.bmc.capacitymanagement.responses.*;

import java.util.Objects;

/**
 * Async client implementation for DemandSignal service. <br>
 * There are two ways to use async client: 1. Use AsyncHandler: using AsyncHandler, if the response
 * to the call is an {@link java.io.InputStream}, like getObject Api in object storage service,
 * developers need to process the stream in AsyncHandler, and not anywhere else, because the stream
 * will be closed right after the AsyncHandler is invoked. <br>
 * 2. Use Java Future: using Java Future, developers need to close the stream after they are done
 * with the Java Future.<br>
 * Accessing the result should be done in a mutually exclusive manner, either through the Future or
 * the AsyncHandler, but not both. If the Future is used, the caller should pass in null as the
 * AsyncHandler. If the AsyncHandler is used, it is still safe to use the Future to determine
 * whether or not the request was completed via Future.isDone/isCancelled.<br>
 * Please refer to
 * https://github.com/oracle/oci-java-sdk/blob/master/bmc-examples/src/main/java/ResteasyClientWithObjectStorageExample.java
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class DemandSignalAsyncClient extends com.oracle.bmc.http.internal.BaseAsyncClient
        implements DemandSignalAsync {
    /** Service instance for DemandSignal. */
    public static final com.oracle.bmc.Service SERVICE =
            com.oracle.bmc.Services.serviceBuilder()
                    .serviceName(DemandSignalClient.class.getName())
                    .serviceEndpointPrefix("")
                    .serviceEndpointTemplate(
                            "https://control-center-cp.{region}.oci.{secondLevelDomain}")
                    .endpointServiceName("control-center-cp")
                    .build();

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(DemandSignalAsyncClient.class);

    DemandSignalAsyncClient(
            com.oracle.bmc.common.ClientBuilderBase<?, ?> builder,
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider
                    authenticationDetailsProvider) {
        super(builder, authenticationDetailsProvider);
    }

    /**
     * Create a builder for this client.
     *
     * @return builder
     */
    public static Builder builder() {
        return new Builder(SERVICE);
    }

    /**
     * Builder class for this client. The "authenticationDetailsProvider" is required and must be
     * passed to the {@link #build(AbstractAuthenticationDetailsProvider)} method.
     */
    public static class Builder
            extends com.oracle.bmc.common.RegionalClientBuilder<Builder, DemandSignalAsyncClient> {
        private Builder(com.oracle.bmc.Service service) {
            super(service);
            final String packageName = "capacitymanagement";
            com.oracle.bmc.internal.DeveloperToolConfiguration
                    .throwDisabledServiceExceptionIfAppropriate(packageName);
            requestSignerFactory =
                    new com.oracle.bmc.http.signing.internal.DefaultRequestSignerFactory(
                            com.oracle.bmc.http.signing.SigningStrategy.STANDARD);
        }

        /**
         * Build the client.
         *
         * @param authenticationDetailsProvider authentication details provider
         * @return the client
         */
        public DemandSignalAsyncClient build(
                @jakarta.annotation.Nonnull
                        com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider
                                authenticationDetailsProvider) {
            return new DemandSignalAsyncClient(this, authenticationDetailsProvider);
        }
    }

    @Override
    public void setRegion(com.oracle.bmc.Region region) {
        super.setRegion(region);
    }

    @Override
    public void setRegion(String regionId) {
        super.setRegion(regionId);
    }

    @Override
    public java.util.concurrent.Future<BulkCreateOccmDemandSignalItemResponse>
            bulkCreateOccmDemandSignalItem(
                    BulkCreateOccmDemandSignalItemRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    BulkCreateOccmDemandSignalItemRequest,
                                    BulkCreateOccmDemandSignalItemResponse>
                            handler) {
        Objects.requireNonNull(
                request.getBulkCreateOccmDemandSignalItemDetails(),
                "bulkCreateOccmDemandSignalItemDetails is required");

        return clientCall(request, BulkCreateOccmDemandSignalItemResponse::builder)
                .logger(LOG, "bulkCreateOccmDemandSignalItem")
                .serviceDetails(
                        "DemandSignal",
                        "BulkCreateOccmDemandSignalItem",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/BulkCreateOccmDemandSignalItem")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(BulkCreateOccmDemandSignalItemRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendPathParam("actions")
                .appendPathParam("bulkCreateDemandSignalItems")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleResponseHeaderString(
                        "opc-request-id",
                        BulkCreateOccmDemandSignalItemResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<CreateOccmDemandSignalResponse> createOccmDemandSignal(
            CreateOccmDemandSignalRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            CreateOccmDemandSignalRequest, CreateOccmDemandSignalResponse>
                    handler) {
        Objects.requireNonNull(
                request.getCreateOccmDemandSignalDetails(),
                "createOccmDemandSignalDetails is required");

        return clientCall(request, CreateOccmDemandSignalResponse::builder)
                .logger(LOG, "createOccmDemandSignal")
                .serviceDetails(
                        "DemandSignal",
                        "CreateOccmDemandSignal",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignal/CreateOccmDemandSignal")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(CreateOccmDemandSignalRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignals")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignal.class,
                        CreateOccmDemandSignalResponse.Builder::occmDemandSignal)
                .handleResponseHeaderString("etag", CreateOccmDemandSignalResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", CreateOccmDemandSignalResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", CreateOccmDemandSignalResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<CreateOccmDemandSignalItemResponse>
            createOccmDemandSignalItem(
                    CreateOccmDemandSignalItemRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    CreateOccmDemandSignalItemRequest,
                                    CreateOccmDemandSignalItemResponse>
                            handler) {
        Objects.requireNonNull(
                request.getCreateOccmDemandSignalItemDetails(),
                "createOccmDemandSignalItemDetails is required");

        return clientCall(request, CreateOccmDemandSignalItemResponse::builder)
                .logger(LOG, "createOccmDemandSignalItem")
                .serviceDetails(
                        "DemandSignal",
                        "CreateOccmDemandSignalItem",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/CreateOccmDemandSignalItem")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(CreateOccmDemandSignalItemRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItem.class,
                        CreateOccmDemandSignalItemResponse.Builder::occmDemandSignalItem)
                .handleResponseHeaderString(
                        "etag", CreateOccmDemandSignalItemResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", CreateOccmDemandSignalItemResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", CreateOccmDemandSignalItemResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<CreateOccmDemandSignalNotificationConfResponse>
            createOccmDemandSignalNotificationConf(
                    CreateOccmDemandSignalNotificationConfRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    CreateOccmDemandSignalNotificationConfRequest,
                                    CreateOccmDemandSignalNotificationConfResponse>
                            handler) {
        Objects.requireNonNull(
                request.getCreateOccmDemandSignalNotificationConfDetails(),
                "createOccmDemandSignalNotificationConfDetails is required");

        return clientCall(request, CreateOccmDemandSignalNotificationConfResponse::builder)
                .logger(LOG, "createOccmDemandSignalNotificationConf")
                .serviceDetails(
                        "DemandSignal",
                        "CreateOccmDemandSignalNotificationConf",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalNotificationConf/CreateOccmDemandSignalNotificationConf")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(CreateOccmDemandSignalNotificationConfRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConf
                                .class,
                        CreateOccmDemandSignalNotificationConfResponse.Builder
                                ::occmDemandSignalNotificationConf)
                .handleResponseHeaderString(
                        "etag", CreateOccmDemandSignalNotificationConfResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id",
                        CreateOccmDemandSignalNotificationConfResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after",
                        CreateOccmDemandSignalNotificationConfResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<DeleteOccmDemandSignalResponse> deleteOccmDemandSignal(
            DeleteOccmDemandSignalRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            DeleteOccmDemandSignalRequest, DeleteOccmDemandSignalResponse>
                    handler) {

        Validate.notBlank(request.getOccmDemandSignalId(), "occmDemandSignalId must not be blank");

        return clientCall(request, DeleteOccmDemandSignalResponse::builder)
                .logger(LOG, "deleteOccmDemandSignal")
                .serviceDetails(
                        "DemandSignal",
                        "DeleteOccmDemandSignal",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignal/DeleteOccmDemandSignal")
                .method(com.oracle.bmc.http.client.Method.DELETE)
                .requestBuilder(DeleteOccmDemandSignalRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignals")
                .appendPathParam(request.getOccmDemandSignalId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleResponseHeaderString(
                        "opc-request-id", DeleteOccmDemandSignalResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", DeleteOccmDemandSignalResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<DeleteOccmDemandSignalItemResponse>
            deleteOccmDemandSignalItem(
                    DeleteOccmDemandSignalItemRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    DeleteOccmDemandSignalItemRequest,
                                    DeleteOccmDemandSignalItemResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmDemandSignalItemId(), "occmDemandSignalItemId must not be blank");

        return clientCall(request, DeleteOccmDemandSignalItemResponse::builder)
                .logger(LOG, "deleteOccmDemandSignalItem")
                .serviceDetails(
                        "DemandSignal",
                        "DeleteOccmDemandSignalItem",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/DeleteOccmDemandSignalItem")
                .method(com.oracle.bmc.http.client.Method.DELETE)
                .requestBuilder(DeleteOccmDemandSignalItemRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendPathParam(request.getOccmDemandSignalItemId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleResponseHeaderString(
                        "opc-request-id", DeleteOccmDemandSignalItemResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", DeleteOccmDemandSignalItemResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<DeleteOccmDemandSignalNotificationConfResponse>
            deleteOccmDemandSignalNotificationConf(
                    DeleteOccmDemandSignalNotificationConfRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    DeleteOccmDemandSignalNotificationConfRequest,
                                    DeleteOccmDemandSignalNotificationConfResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmDemandSignalNotificationConfId(),
                "occmDemandSignalNotificationConfId must not be blank");

        return clientCall(request, DeleteOccmDemandSignalNotificationConfResponse::builder)
                .logger(LOG, "deleteOccmDemandSignalNotificationConf")
                .serviceDetails(
                        "DemandSignal",
                        "DeleteOccmDemandSignalNotificationConf",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalNotificationConf/DeleteOccmDemandSignalNotificationConf")
                .method(com.oracle.bmc.http.client.Method.DELETE)
                .requestBuilder(DeleteOccmDemandSignalNotificationConfRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .appendPathParam(request.getOccmDemandSignalNotificationConfId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleResponseHeaderString(
                        "opc-request-id",
                        DeleteOccmDemandSignalNotificationConfResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after",
                        DeleteOccmDemandSignalNotificationConfResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmCapacityMoveRequestResponse>
            getOccmCapacityMoveRequest(
                    GetOccmCapacityMoveRequestRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    GetOccmCapacityMoveRequestRequest,
                                    GetOccmCapacityMoveRequestResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmCapacityMoveRequestId(),
                "occmCapacityMoveRequestId must not be blank");

        return clientCall(request, GetOccmCapacityMoveRequestResponse::builder)
                .logger(LOG, "getOccmCapacityMoveRequest")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmCapacityMoveRequest",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmCapacityMoveRequest/GetOccmCapacityMoveRequest")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmCapacityMoveRequestRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmCapacityMoveRequests")
                .appendPathParam(request.getOccmCapacityMoveRequestId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest.class,
                        GetOccmCapacityMoveRequestResponse.Builder::occmCapacityMoveRequest)
                .handleResponseHeaderString(
                        "opc-request-id", GetOccmCapacityMoveRequestResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "etag", GetOccmCapacityMoveRequestResponse.Builder::etag)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmCustomerGroupConfigResponse>
            getOccmCustomerGroupConfig(
                    GetOccmCustomerGroupConfigRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    GetOccmCustomerGroupConfigRequest,
                                    GetOccmCustomerGroupConfigResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, GetOccmCustomerGroupConfigResponse::builder)
                .logger(LOG, "getOccmCustomerGroupConfig")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmCustomerGroupConfig",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmCustomerGroupConfigCollection/GetOccmCustomerGroupConfig")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmCustomerGroupConfigRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmCustomerGroupConfig")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmCustomerGroupConfigCollection
                                .class,
                        GetOccmCustomerGroupConfigResponse.Builder
                                ::occmCustomerGroupConfigCollection)
                .handleResponseHeaderString(
                        "opc-request-id", GetOccmCustomerGroupConfigResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmDemandSignalResponse> getOccmDemandSignal(
            GetOccmDemandSignalRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            GetOccmDemandSignalRequest, GetOccmDemandSignalResponse>
                    handler) {

        Validate.notBlank(request.getOccmDemandSignalId(), "occmDemandSignalId must not be blank");

        return clientCall(request, GetOccmDemandSignalResponse::builder)
                .logger(LOG, "getOccmDemandSignal")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmDemandSignal",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignal/GetOccmDemandSignal")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmDemandSignalRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignals")
                .appendPathParam(request.getOccmDemandSignalId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignal.class,
                        GetOccmDemandSignalResponse.Builder::occmDemandSignal)
                .handleResponseHeaderString("etag", GetOccmDemandSignalResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", GetOccmDemandSignalResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmDemandSignalDeliveryFulfillmentResponse>
            getOccmDemandSignalDeliveryFulfillment(
                    GetOccmDemandSignalDeliveryFulfillmentRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    GetOccmDemandSignalDeliveryFulfillmentRequest,
                                    GetOccmDemandSignalDeliveryFulfillmentResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmDemandSignalDeliveryId(),
                "occmDemandSignalDeliveryId must not be blank");

        return clientCall(request, GetOccmDemandSignalDeliveryFulfillmentResponse::builder)
                .logger(LOG, "getOccmDemandSignalDeliveryFulfillment")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmDemandSignalDeliveryFulfillment",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalDeliveryFulfillment/GetOccmDemandSignalDeliveryFulfillment")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmDemandSignalDeliveryFulfillmentRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalDeliveryFulfillments")
                .appendPathParam(request.getOccmDemandSignalDeliveryId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
                                .class,
                        GetOccmDemandSignalDeliveryFulfillmentResponse.Builder
                                ::occmDemandSignalDeliveryFulfillment)
                .handleResponseHeaderString(
                        "opc-request-id",
                        GetOccmDemandSignalDeliveryFulfillmentResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmDemandSignalItemResponse> getOccmDemandSignalItem(
            GetOccmDemandSignalItemRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            GetOccmDemandSignalItemRequest, GetOccmDemandSignalItemResponse>
                    handler) {

        Validate.notBlank(
                request.getOccmDemandSignalItemId(), "occmDemandSignalItemId must not be blank");

        return clientCall(request, GetOccmDemandSignalItemResponse::builder)
                .logger(LOG, "getOccmDemandSignalItem")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmDemandSignalItem",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/GetOccmDemandSignalItem")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmDemandSignalItemRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendPathParam(request.getOccmDemandSignalItemId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItem.class,
                        GetOccmDemandSignalItemResponse.Builder::occmDemandSignalItem)
                .handleResponseHeaderString("etag", GetOccmDemandSignalItemResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", GetOccmDemandSignalItemResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmDemandSignalItemFulfillmentResponse>
            getOccmDemandSignalItemFulfillment(
                    GetOccmDemandSignalItemFulfillmentRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    GetOccmDemandSignalItemFulfillmentRequest,
                                    GetOccmDemandSignalItemFulfillmentResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmDemandSignalItemId(), "occmDemandSignalItemId must not be blank");

        return clientCall(request, GetOccmDemandSignalItemFulfillmentResponse::builder)
                .logger(LOG, "getOccmDemandSignalItemFulfillment")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmDemandSignalItemFulfillment",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItemFulfillment/GetOccmDemandSignalItemFulfillment")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmDemandSignalItemFulfillmentRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItemFulfillments")
                .appendPathParam(request.getOccmDemandSignalItemId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
                                .class,
                        GetOccmDemandSignalItemFulfillmentResponse.Builder
                                ::occmDemandSignalItemFulfillment)
                .handleResponseHeaderString(
                        "opc-request-id",
                        GetOccmDemandSignalItemFulfillmentResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<GetOccmDemandSignalNotificationConfResponse>
            getOccmDemandSignalNotificationConf(
                    GetOccmDemandSignalNotificationConfRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    GetOccmDemandSignalNotificationConfRequest,
                                    GetOccmDemandSignalNotificationConfResponse>
                            handler) {

        Validate.notBlank(
                request.getOccmDemandSignalNotificationConfId(),
                "occmDemandSignalNotificationConfId must not be blank");

        return clientCall(request, GetOccmDemandSignalNotificationConfResponse::builder)
                .logger(LOG, "getOccmDemandSignalNotificationConf")
                .serviceDetails(
                        "DemandSignal",
                        "GetOccmDemandSignalNotificationConf",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalNotificationConf/GetOccmDemandSignalNotificationConf")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(GetOccmDemandSignalNotificationConfRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .appendPathParam(request.getOccmDemandSignalNotificationConfId())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConf
                                .class,
                        GetOccmDemandSignalNotificationConfResponse.Builder
                                ::occmDemandSignalNotificationConf)
                .handleResponseHeaderString(
                        "etag", GetOccmDemandSignalNotificationConfResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id",
                        GetOccmDemandSignalNotificationConfResponse.Builder::opcRequestId)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmCapacityMoveRequestsResponse>
            listOccmCapacityMoveRequests(
                    ListOccmCapacityMoveRequestsRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmCapacityMoveRequestsRequest,
                                    ListOccmCapacityMoveRequestsResponse>
                            handler) {

        return clientCall(request, ListOccmCapacityMoveRequestsResponse::builder)
                .logger(LOG, "listOccmCapacityMoveRequests")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmCapacityMoveRequests",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmCapacityMoveRequestCollection/ListOccmCapacityMoveRequests")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmCapacityMoveRequestsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmCapacityMoveRequests")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("capacityMoveRequestId", request.getCapacityMoveRequestId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendEnumQueryParam("lifecycleState", request.getLifecycleState())
                .appendQueryParam("timeCreatedFrom", request.getTimeCreatedFrom())
                .appendQueryParam("timeCreatedTo", request.getTimeCreatedTo())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequestCollection
                                .class,
                        ListOccmCapacityMoveRequestsResponse.Builder
                                ::occmCapacityMoveRequestCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmCapacityMoveRequestsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page", ListOccmCapacityMoveRequestsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalCatalogResourcesResponse>
            listOccmDemandSignalCatalogResources(
                    ListOccmDemandSignalCatalogResourcesRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalCatalogResourcesRequest,
                                    ListOccmDemandSignalCatalogResourcesResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalCatalogResourcesResponse::builder)
                .logger(LOG, "listOccmDemandSignalCatalogResources")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalCatalogResources",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalCatalogResource/ListOccmDemandSignalCatalogResources")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalCatalogResourcesRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalCatalogResources")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("name", request.getName())
                .appendEnumQueryParam("demandSignalNamespace", request.getDemandSignalNamespace())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalCatalogResourceCollection.class,
                        ListOccmDemandSignalCatalogResourcesResponse.Builder
                                ::occmDemandSignalCatalogResourceCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalCatalogResourcesResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalCatalogResourcesResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalDeliveriesResponse>
            listOccmDemandSignalDeliveries(
                    ListOccmDemandSignalDeliveriesRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalDeliveriesRequest,
                                    ListOccmDemandSignalDeliveriesResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalDeliveriesResponse::builder)
                .logger(LOG, "listOccmDemandSignalDeliveries")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalDeliveries",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalDeliveryCollection/ListOccmDemandSignalDeliveries")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalDeliveriesRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalDeliveries")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("id", request.getId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryCollection
                                .class,
                        ListOccmDemandSignalDeliveriesResponse.Builder
                                ::occmDemandSignalDeliveryCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalDeliveriesResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalDeliveriesResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalDeliveryFulfillmentsResponse>
            listOccmDemandSignalDeliveryFulfillments(
                    ListOccmDemandSignalDeliveryFulfillmentsRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalDeliveryFulfillmentsRequest,
                                    ListOccmDemandSignalDeliveryFulfillmentsResponse>
                            handler) {

        return clientCall(request, ListOccmDemandSignalDeliveryFulfillmentsResponse::builder)
                .logger(LOG, "listOccmDemandSignalDeliveryFulfillments")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalDeliveryFulfillments",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalDeliveryFulfillmentCollection/ListOccmDemandSignalDeliveryFulfillments")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalDeliveryFulfillmentsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalDeliveryFulfillments")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendQueryParam(
                        "occmDemandSignalDeliveryId", request.getOccmDemandSignalDeliveryId())
                .appendEnumQueryParam("status", request.getStatus())
                .appendQueryParam("ociCommittedDateFrom", request.getOciCommittedDateFrom())
                .appendQueryParam("ociCommittedDateTo", request.getOciCommittedDateTo())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalDeliveryFulfillmentCollection.class,
                        ListOccmDemandSignalDeliveryFulfillmentsResponse.Builder
                                ::occmDemandSignalDeliveryFulfillmentCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalDeliveryFulfillmentsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalDeliveryFulfillmentsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>
            listOccmDemandSignalDeliveryHoldingAvailabilities(
                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest,
                                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(
                        request, ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse::builder)
                .logger(LOG, "listOccmDemandSignalDeliveryHoldingAvailabilities")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalDeliveryHoldingAvailabilities",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalDeliveryHoldingAvailabilityCollection/ListOccmDemandSignalDeliveryHoldingAvailabilities")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalDeliveryHoldingAvailabilities")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendQueryParam(
                        "occmDemandSignalDeliveryId", request.getOccmDemandSignalDeliveryId())
                .appendQueryParam("timeAvailableFrom", request.getTimeAvailableFrom())
                .appendQueryParam("timeAvailableTo", request.getTimeAvailableTo())
                .appendQueryParam("timeExpiresFrom", request.getTimeExpiresFrom())
                .appendQueryParam("timeExpiresTo", request.getTimeExpiresTo())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalDeliveryHoldingAvailabilityCollection.class,
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse.Builder
                                ::occmDemandSignalDeliveryHoldingAvailabilityCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse.Builder
                                ::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse.Builder
                                ::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalDeliveryResourcesResponse>
            listOccmDemandSignalDeliveryResources(
                    ListOccmDemandSignalDeliveryResourcesRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalDeliveryResourcesRequest,
                                    ListOccmDemandSignalDeliveryResourcesResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalDeliveryResourcesResponse::builder)
                .logger(LOG, "listOccmDemandSignalDeliveryResources")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalDeliveryResources",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalDeliveryResourceCollection/ListOccmDemandSignalDeliveryResources")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalDeliveryResourcesRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalDeliveryResources")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendQueryParam(
                        "occmDemandSignalDeliveryId", request.getOccmDemandSignalDeliveryId())
                .appendQueryParam("capacityMoveRequestId", request.getCapacityMoveRequestId())
                .appendQueryParam("region", request.getRegion())
                .appendQueryParam("availabilityDomain", request.getAvailabilityDomain())
                .appendQueryParam("timeSuppliedFrom", request.getTimeSuppliedFrom())
                .appendQueryParam("timeSuppliedTo", request.getTimeSuppliedTo())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalDeliveryResourceCollection.class,
                        ListOccmDemandSignalDeliveryResourcesResponse.Builder
                                ::occmDemandSignalDeliveryResourceCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalDeliveryResourcesResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalDeliveryResourcesResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalItemFulfillmentsResponse>
            listOccmDemandSignalItemFulfillments(
                    ListOccmDemandSignalItemFulfillmentsRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalItemFulfillmentsRequest,
                                    ListOccmDemandSignalItemFulfillmentsResponse>
                            handler) {

        return clientCall(request, ListOccmDemandSignalItemFulfillmentsResponse::builder)
                .logger(LOG, "listOccmDemandSignalItemFulfillments")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalItemFulfillments",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItemFulfillmentCollection/ListOccmDemandSignalItemFulfillments")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalItemFulfillmentsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItemFulfillments")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("occmDemandSignalItemId", request.getOccmDemandSignalItemId())
                .appendEnumQueryParam("status", request.getStatus())
                .appendQueryParam("ociCommittedDateFrom", request.getOciCommittedDateFrom())
                .appendQueryParam("ociCommittedDateTo", request.getOciCommittedDateTo())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalItemFulfillmentCollection.class,
                        ListOccmDemandSignalItemFulfillmentsResponse.Builder
                                ::occmDemandSignalItemFulfillmentCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalItemFulfillmentsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalItemFulfillmentsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalItemsResponse> listOccmDemandSignalItems(
            ListOccmDemandSignalItemsRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            ListOccmDemandSignalItemsRequest, ListOccmDemandSignalItemsResponse>
                    handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalItemsResponse::builder)
                .logger(LOG, "listOccmDemandSignalItems")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalItems",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/ListOccmDemandSignalItems")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalItemsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("occmDemandSignalId", request.getOccmDemandSignalId())
                .appendQueryParam("resourceName", request.getResourceName())
                .appendEnumQueryParam("demandSignalNamespace", request.getDemandSignalNamespace())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemCollection
                                .class,
                        ListOccmDemandSignalItemsResponse.Builder::occmDemandSignalItemCollection)
                .handleResponseHeaderString(
                        "opc-request-id", ListOccmDemandSignalItemsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page", ListOccmDemandSignalItemsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalNotificationConfsResponse>
            listOccmDemandSignalNotificationConfs(
                    ListOccmDemandSignalNotificationConfsRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    ListOccmDemandSignalNotificationConfsRequest,
                                    ListOccmDemandSignalNotificationConfsResponse>
                            handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalNotificationConfsResponse::builder)
                .logger(LOG, "listOccmDemandSignalNotificationConfs")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignalNotificationConfs",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalNotificationConf/ListOccmDemandSignalNotificationConfs")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalNotificationConfsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("topicId", request.getTopicId())
                .appendEnumQueryParam("notificationType", request.getNotificationType())
                .appendEnumQueryParam("lifecycleState", request.getLifecycleState())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalNotificationConfCollection.class,
                        ListOccmDemandSignalNotificationConfsResponse.Builder
                                ::occmDemandSignalNotificationConfCollection)
                .handleResponseHeaderString(
                        "opc-request-id",
                        ListOccmDemandSignalNotificationConfsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page",
                        ListOccmDemandSignalNotificationConfsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<ListOccmDemandSignalsResponse> listOccmDemandSignals(
            ListOccmDemandSignalsRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            ListOccmDemandSignalsRequest, ListOccmDemandSignalsResponse>
                    handler) {
        Objects.requireNonNull(request.getCompartmentId(), "compartmentId is required");

        return clientCall(request, ListOccmDemandSignalsResponse::builder)
                .logger(LOG, "listOccmDemandSignals")
                .serviceDetails(
                        "DemandSignal",
                        "ListOccmDemandSignals",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignal/ListOccmDemandSignals")
                .method(com.oracle.bmc.http.client.Method.GET)
                .requestBuilder(ListOccmDemandSignalsRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignals")
                .appendQueryParam("compartmentId", request.getCompartmentId())
                .appendQueryParam("id", request.getId())
                .appendQueryParam("lifecycleDetails", request.getLifecycleDetails())
                .appendQueryParam("displayName", request.getDisplayName())
                .appendQueryParam("limit", request.getLimit())
                .appendQueryParam("page", request.getPage())
                .appendEnumQueryParam("sortOrder", request.getSortOrder())
                .appendEnumQueryParam("sortBy", request.getSortBy())
                .accept("application/json")
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalCollection.class,
                        ListOccmDemandSignalsResponse.Builder::occmDemandSignalCollection)
                .handleResponseHeaderString(
                        "opc-request-id", ListOccmDemandSignalsResponse.Builder::opcRequestId)
                .handleResponseHeaderString(
                        "opc-next-page", ListOccmDemandSignalsResponse.Builder::opcNextPage)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<RequestOccmCapacityMoveResponse> requestOccmCapacityMove(
            RequestOccmCapacityMoveRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            RequestOccmCapacityMoveRequest, RequestOccmCapacityMoveResponse>
                    handler) {

        Validate.notBlank(
                request.getOccmDemandSignalItemId(), "occmDemandSignalItemId must not be blank");
        Objects.requireNonNull(
                request.getRequestOccmCapacityMoveDetails(),
                "requestOccmCapacityMoveDetails is required");

        return clientCall(request, RequestOccmCapacityMoveResponse::builder)
                .logger(LOG, "requestOccmCapacityMove")
                .serviceDetails(
                        "DemandSignal",
                        "RequestOccmCapacityMove",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmCapacityMoveRequest/RequestOccmCapacityMove")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(RequestOccmCapacityMoveRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendPathParam(request.getOccmDemandSignalItemId())
                .appendPathParam("actions")
                .appendPathParam("requestCapacityMove")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest.class,
                        RequestOccmCapacityMoveResponse.Builder::occmCapacityMoveRequest)
                .handleResponseHeaderString(
                        "opc-request-id", RequestOccmCapacityMoveResponse.Builder::opcRequestId)
                .handleResponseHeaderString("etag", RequestOccmCapacityMoveResponse.Builder::etag)
                .handleResponseHeaderString(
                        "location", RequestOccmCapacityMoveResponse.Builder::location)
                .handleResponseHeaderString(
                        "content-location",
                        RequestOccmCapacityMoveResponse.Builder::contentLocation)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<SendTestNotificationResponse> sendTestNotification(
            SendTestNotificationRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            SendTestNotificationRequest, SendTestNotificationResponse>
                    handler) {
        Objects.requireNonNull(
                request.getSendTestNotificationDetails(),
                "sendTestNotificationDetails is required");

        return clientCall(request, SendTestNotificationResponse::builder)
                .logger(LOG, "sendTestNotification")
                .serviceDetails(
                        "DemandSignal",
                        "SendTestNotification",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/TestNotification/SendTestNotification")
                .method(com.oracle.bmc.http.client.Method.POST)
                .requestBuilder(SendTestNotificationRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .appendPathParam("actions")
                .appendPathParam("sendTestNotification")
                .accept("application/json")
                .appendHeader("opc-retry-token", request.getOpcRetryToken())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.TestNotification.class,
                        SendTestNotificationResponse.Builder::testNotification)
                .handleResponseHeaderString("etag", SendTestNotificationResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", SendTestNotificationResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", SendTestNotificationResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<UpdateOccmDemandSignalResponse> updateOccmDemandSignal(
            UpdateOccmDemandSignalRequest request,
            final com.oracle.bmc.responses.AsyncHandler<
                            UpdateOccmDemandSignalRequest, UpdateOccmDemandSignalResponse>
                    handler) {
        Objects.requireNonNull(
                request.getUpdateOccmDemandSignalDetails(),
                "updateOccmDemandSignalDetails is required");

        Validate.notBlank(request.getOccmDemandSignalId(), "occmDemandSignalId must not be blank");

        return clientCall(request, UpdateOccmDemandSignalResponse::builder)
                .logger(LOG, "updateOccmDemandSignal")
                .serviceDetails(
                        "DemandSignal",
                        "UpdateOccmDemandSignal",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignal/UpdateOccmDemandSignal")
                .method(com.oracle.bmc.http.client.Method.PUT)
                .requestBuilder(UpdateOccmDemandSignalRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignals")
                .appendPathParam(request.getOccmDemandSignalId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignal.class,
                        UpdateOccmDemandSignalResponse.Builder::occmDemandSignal)
                .handleResponseHeaderString("etag", UpdateOccmDemandSignalResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", UpdateOccmDemandSignalResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", UpdateOccmDemandSignalResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<UpdateOccmDemandSignalItemResponse>
            updateOccmDemandSignalItem(
                    UpdateOccmDemandSignalItemRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    UpdateOccmDemandSignalItemRequest,
                                    UpdateOccmDemandSignalItemResponse>
                            handler) {
        Objects.requireNonNull(
                request.getUpdateOccmDemandSignalItemDetails(),
                "updateOccmDemandSignalItemDetails is required");

        Validate.notBlank(
                request.getOccmDemandSignalItemId(), "occmDemandSignalItemId must not be blank");

        return clientCall(request, UpdateOccmDemandSignalItemResponse::builder)
                .logger(LOG, "updateOccmDemandSignalItem")
                .serviceDetails(
                        "DemandSignal",
                        "UpdateOccmDemandSignalItem",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalItem/UpdateOccmDemandSignalItem")
                .method(com.oracle.bmc.http.client.Method.PUT)
                .requestBuilder(UpdateOccmDemandSignalItemRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalItems")
                .appendPathParam(request.getOccmDemandSignalItemId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItem.class,
                        UpdateOccmDemandSignalItemResponse.Builder::occmDemandSignalItem)
                .handleResponseHeaderString(
                        "etag", UpdateOccmDemandSignalItemResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id", UpdateOccmDemandSignalItemResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after", UpdateOccmDemandSignalItemResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    @Override
    public java.util.concurrent.Future<UpdateOccmDemandSignalNotificationConfResponse>
            updateOccmDemandSignalNotificationConf(
                    UpdateOccmDemandSignalNotificationConfRequest request,
                    final com.oracle.bmc.responses.AsyncHandler<
                                    UpdateOccmDemandSignalNotificationConfRequest,
                                    UpdateOccmDemandSignalNotificationConfResponse>
                            handler) {
        Objects.requireNonNull(
                request.getUpdateOccmDemandSignalNotificationConfDetails(),
                "updateOccmDemandSignalNotificationConfDetails is required");

        Validate.notBlank(
                request.getOccmDemandSignalNotificationConfId(),
                "occmDemandSignalNotificationConfId must not be blank");

        return clientCall(request, UpdateOccmDemandSignalNotificationConfResponse::builder)
                .logger(LOG, "updateOccmDemandSignalNotificationConf")
                .serviceDetails(
                        "DemandSignal",
                        "UpdateOccmDemandSignalNotificationConf",
                        "https://docs.oracle.com/iaas/api/#/en/occm/20231107/OccmDemandSignalNotificationConf/UpdateOccmDemandSignalNotificationConf")
                .method(com.oracle.bmc.http.client.Method.PUT)
                .requestBuilder(UpdateOccmDemandSignalNotificationConfRequest::builder)
                .basePath("/20231107")
                .appendPathParam("occmDemandSignalNotificationConfs")
                .appendPathParam(request.getOccmDemandSignalNotificationConfId())
                .accept("application/json")
                .appendHeader("if-match", request.getIfMatch())
                .appendHeader("opc-request-id", request.getOpcRequestId())
                .hasBody()
                .handleBody(
                        com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConf
                                .class,
                        UpdateOccmDemandSignalNotificationConfResponse.Builder
                                ::occmDemandSignalNotificationConf)
                .handleResponseHeaderString(
                        "etag", UpdateOccmDemandSignalNotificationConfResponse.Builder::etag)
                .handleResponseHeaderString(
                        "opc-request-id",
                        UpdateOccmDemandSignalNotificationConfResponse.Builder::opcRequestId)
                .handleResponseHeaderInteger(
                        "retry-after",
                        UpdateOccmDemandSignalNotificationConfResponse.Builder::retryAfter)
                .callAsync(handler);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider) {
        this(builder(), authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration) {
        this(builder().configuration(configuration), authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.BasicAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator) {
        this(
                builder().configuration(configuration).clientConfigurator(clientConfigurator),
                authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory) {
        this(
                builder()
                        .configuration(configuration)
                        .clientConfigurator(clientConfigurator)
                        .requestSignerFactory(defaultRequestSignerFactory),
                authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
            java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators) {
        this(
                builder()
                        .configuration(configuration)
                        .clientConfigurator(clientConfigurator)
                        .requestSignerFactory(defaultRequestSignerFactory)
                        .additionalClientConfigurators(additionalClientConfigurators),
                authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @param endpoint {@link Builder#endpoint}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
            java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators,
            String endpoint) {
        this(
                builder()
                        .configuration(configuration)
                        .clientConfigurator(clientConfigurator)
                        .requestSignerFactory(defaultRequestSignerFactory)
                        .additionalClientConfigurators(additionalClientConfigurators)
                        .endpoint(endpoint),
                authenticationDetailsProvider);
    }

    /**
     * Create a new client instance.
     *
     * @param authenticationDetailsProvider The authentication details (see {@link Builder#build})
     * @param configuration {@link Builder#configuration}
     * @param clientConfigurator {@link Builder#clientConfigurator}
     * @param defaultRequestSignerFactory {@link Builder#requestSignerFactory}
     * @param additionalClientConfigurators {@link Builder#additionalClientConfigurators}
     * @param endpoint {@link Builder#endpoint}
     * @param signingStrategyRequestSignerFactories {@link
     *     Builder#signingStrategyRequestSignerFactories}
     * @deprecated Use the {@link #builder() builder} instead.
     */
    @Deprecated
    public DemandSignalAsyncClient(
            com.oracle.bmc.auth.AbstractAuthenticationDetailsProvider authenticationDetailsProvider,
            com.oracle.bmc.ClientConfiguration configuration,
            com.oracle.bmc.http.ClientConfigurator clientConfigurator,
            com.oracle.bmc.http.signing.RequestSignerFactory defaultRequestSignerFactory,
            java.util.Map<
                            com.oracle.bmc.http.signing.SigningStrategy,
                            com.oracle.bmc.http.signing.RequestSignerFactory>
                    signingStrategyRequestSignerFactories,
            java.util.List<com.oracle.bmc.http.ClientConfigurator> additionalClientConfigurators,
            String endpoint) {
        this(
                builder()
                        .configuration(configuration)
                        .clientConfigurator(clientConfigurator)
                        .requestSignerFactory(defaultRequestSignerFactory)
                        .additionalClientConfigurators(additionalClientConfigurators)
                        .endpoint(endpoint)
                        .signingStrategyRequestSignerFactories(
                                signingStrategyRequestSignerFactories),
                authenticationDetailsProvider);
    }
}
