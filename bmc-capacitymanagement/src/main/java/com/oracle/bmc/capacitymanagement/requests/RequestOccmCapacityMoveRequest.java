/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/RequestOccmCapacityMoveExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * RequestOccmCapacityMoveRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class RequestOccmCapacityMoveRequest
        extends com.oracle.bmc.requests.BmcRequest<
                com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails> {

    /** The OCID of the demand signal item. */
    private String occmDemandSignalItemId;

    /** The OCID of the demand signal item. */
    public String getOccmDemandSignalItemId() {
        return occmDemandSignalItemId;
    }
    /** The positive quantity requested from this item. */
    private com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails
            requestOccmCapacityMoveDetails;

    /** The positive quantity requested from this item. */
    public com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails
            getRequestOccmCapacityMoveDetails() {
        return requestOccmCapacityMoveDetails;
    }
    /**
     * A token that uniquely identifies a request so it can be retried in case of a timeout or
     * server error without risk of executing that same action again. Retry tokens expire after 24
     * hours, but can be invalidated before then due to conflicting operations. For example, if a
     * resource has been deleted and purged from the system, then a retry of the original creation
     * request might be rejected.
     */
    private String opcRetryToken;

    /**
     * A token that uniquely identifies a request so it can be retried in case of a timeout or
     * server error without risk of executing that same action again. Retry tokens expire after 24
     * hours, but can be invalidated before then due to conflicting operations. For example, if a
     * resource has been deleted and purged from the system, then a retry of the original creation
     * request might be rejected.
     */
    public String getOpcRetryToken() {
        return opcRetryToken;
    }
    /**
     * Optional strong ETag from GetOccmDemandSignalItem covering the unchanged demand signal item
     * representation. This ETag does not represent fulfillment availability. A stale new submission
     * fails with NoEtagMatch. Revalidate current eligible holding quantity and protected claims
     * atomically at admission, whether or not this header is supplied. Resolve equivalent retry
     * identity before applying a new admission precondition, with current authorization rechecked.
     */
    private String ifMatch;

    /**
     * Optional strong ETag from GetOccmDemandSignalItem covering the unchanged demand signal item
     * representation. This ETag does not represent fulfillment availability. A stale new submission
     * fails with NoEtagMatch. Revalidate current eligible holding quantity and protected claims
     * atomically at admission, whether or not this header is supplied. Resolve equivalent retry
     * identity before applying a new admission precondition, with current authorization rechecked.
     */
    public String getIfMatch() {
        return ifMatch;
    }
    /**
     * The client request ID for tracing. The only valid characters for request IDs are letters,
     * numbers, underscore, and dash.
     */
    private String opcRequestId;

    /**
     * The client request ID for tracing. The only valid characters for request IDs are letters,
     * numbers, underscore, and dash.
     */
    public String getOpcRequestId() {
        return opcRequestId;
    }

    /**
     * Alternative accessor for the body parameter.
     *
     * @return body parameter
     */
    @Override
    @com.oracle.bmc.InternalSdk
    public com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails getBody$() {
        return requestOccmCapacityMoveDetails;
    }

    public static class Builder
            implements com.oracle.bmc.requests.BmcRequest.Builder<
                    RequestOccmCapacityMoveRequest,
                    com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /** The OCID of the demand signal item. */
        private String occmDemandSignalItemId = null;

        /**
         * The OCID of the demand signal item.
         *
         * @param occmDemandSignalItemId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalItemId(String occmDemandSignalItemId) {
            this.occmDemandSignalItemId = occmDemandSignalItemId;
            return this;
        }

        /** The positive quantity requested from this item. */
        private com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails
                requestOccmCapacityMoveDetails = null;

        /**
         * The positive quantity requested from this item.
         *
         * @param requestOccmCapacityMoveDetails the value to set
         * @return this builder instance
         */
        public Builder requestOccmCapacityMoveDetails(
                com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails
                        requestOccmCapacityMoveDetails) {
            this.requestOccmCapacityMoveDetails = requestOccmCapacityMoveDetails;
            return this;
        }

        /**
         * A token that uniquely identifies a request so it can be retried in case of a timeout or
         * server error without risk of executing that same action again. Retry tokens expire after
         * 24 hours, but can be invalidated before then due to conflicting operations. For example,
         * if a resource has been deleted and purged from the system, then a retry of the original
         * creation request might be rejected.
         */
        private String opcRetryToken = null;

        /**
         * A token that uniquely identifies a request so it can be retried in case of a timeout or
         * server error without risk of executing that same action again. Retry tokens expire after
         * 24 hours, but can be invalidated before then due to conflicting operations. For example,
         * if a resource has been deleted and purged from the system, then a retry of the original
         * creation request might be rejected.
         *
         * @param opcRetryToken the value to set
         * @return this builder instance
         */
        public Builder opcRetryToken(String opcRetryToken) {
            this.opcRetryToken = opcRetryToken;
            return this;
        }

        /**
         * Optional strong ETag from GetOccmDemandSignalItem covering the unchanged demand signal
         * item representation. This ETag does not represent fulfillment availability. A stale new
         * submission fails with NoEtagMatch. Revalidate current eligible holding quantity and
         * protected claims atomically at admission, whether or not this header is supplied. Resolve
         * equivalent retry identity before applying a new admission precondition, with current
         * authorization rechecked.
         */
        private String ifMatch = null;

        /**
         * Optional strong ETag from GetOccmDemandSignalItem covering the unchanged demand signal
         * item representation. This ETag does not represent fulfillment availability. A stale new
         * submission fails with NoEtagMatch. Revalidate current eligible holding quantity and
         * protected claims atomically at admission, whether or not this header is supplied. Resolve
         * equivalent retry identity before applying a new admission precondition, with current
         * authorization rechecked.
         *
         * @param ifMatch the value to set
         * @return this builder instance
         */
        public Builder ifMatch(String ifMatch) {
            this.ifMatch = ifMatch;
            return this;
        }

        /**
         * The client request ID for tracing. The only valid characters for request IDs are letters,
         * numbers, underscore, and dash.
         */
        private String opcRequestId = null;

        /**
         * The client request ID for tracing. The only valid characters for request IDs are letters,
         * numbers, underscore, and dash.
         *
         * @param opcRequestId the value to set
         * @return this builder instance
         */
        public Builder opcRequestId(String opcRequestId) {
            this.opcRequestId = opcRequestId;
            return this;
        }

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
        public Builder copy(RequestOccmCapacityMoveRequest o) {
            occmDemandSignalItemId(o.getOccmDemandSignalItemId());
            requestOccmCapacityMoveDetails(o.getRequestOccmCapacityMoveDetails());
            opcRetryToken(o.getOpcRetryToken());
            ifMatch(o.getIfMatch());
            opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of RequestOccmCapacityMoveRequest as configured by this builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of RequestOccmCapacityMoveRequest
         */
        public RequestOccmCapacityMoveRequest build() {
            RequestOccmCapacityMoveRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Alternative setter for the body parameter.
         *
         * @param body the body parameter
         * @return this builder instance
         */
        @com.oracle.bmc.InternalSdk
        public Builder body$(
                com.oracle.bmc.capacitymanagement.model.RequestOccmCapacityMoveDetails body) {
            requestOccmCapacityMoveDetails(body);
            return this;
        }

        /**
         * Build the instance of RequestOccmCapacityMoveRequest as configured by this builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of RequestOccmCapacityMoveRequest
         */
        public RequestOccmCapacityMoveRequest buildWithoutInvocationCallback() {
            RequestOccmCapacityMoveRequest request = new RequestOccmCapacityMoveRequest();
            request.occmDemandSignalItemId = occmDemandSignalItemId;
            request.requestOccmCapacityMoveDetails = requestOccmCapacityMoveDetails;
            request.opcRetryToken = opcRetryToken;
            request.ifMatch = ifMatch;
            request.opcRequestId = opcRequestId;
            return request;
            // new RequestOccmCapacityMoveRequest(occmDemandSignalItemId,
            // requestOccmCapacityMoveDetails, opcRetryToken, ifMatch, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     *
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
                .occmDemandSignalItemId(occmDemandSignalItemId)
                .requestOccmCapacityMoveDetails(requestOccmCapacityMoveDetails)
                .opcRetryToken(opcRetryToken)
                .ifMatch(ifMatch)
                .opcRequestId(opcRequestId);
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
        sb.append(",occmDemandSignalItemId=").append(String.valueOf(this.occmDemandSignalItemId));
        sb.append(",requestOccmCapacityMoveDetails=")
                .append(String.valueOf(this.requestOccmCapacityMoveDetails));
        sb.append(",opcRetryToken=").append(String.valueOf(this.opcRetryToken));
        sb.append(",ifMatch=").append(String.valueOf(this.ifMatch));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RequestOccmCapacityMoveRequest)) {
            return false;
        }

        RequestOccmCapacityMoveRequest other = (RequestOccmCapacityMoveRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemId, other.occmDemandSignalItemId)
                && java.util.Objects.equals(
                        this.requestOccmCapacityMoveDetails, other.requestOccmCapacityMoveDetails)
                && java.util.Objects.equals(this.opcRetryToken, other.opcRetryToken)
                && java.util.Objects.equals(this.ifMatch, other.ifMatch)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.occmDemandSignalItemId == null
                                ? 43
                                : this.occmDemandSignalItemId.hashCode());
        result =
                (result * PRIME)
                        + (this.requestOccmCapacityMoveDetails == null
                                ? 43
                                : this.requestOccmCapacityMoveDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.opcRetryToken == null ? 43 : this.opcRetryToken.hashCode());
        result = (result * PRIME) + (this.ifMatch == null ? 43 : this.ifMatch.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
