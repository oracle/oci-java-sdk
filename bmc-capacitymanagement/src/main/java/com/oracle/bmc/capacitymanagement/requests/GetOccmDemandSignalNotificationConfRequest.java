/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalNotificationConfExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * GetOccmDemandSignalNotificationConfRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class GetOccmDemandSignalNotificationConfRequest
        extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

    /** The OCID of the demand signal notification configuration. */
    private String occmDemandSignalNotificationConfId;

    /** The OCID of the demand signal notification configuration. */
    public String getOccmDemandSignalNotificationConfId() {
        return occmDemandSignalNotificationConfId;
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

    public static class Builder
            implements com.oracle.bmc.requests.BmcRequest.Builder<
                    GetOccmDemandSignalNotificationConfRequest, java.lang.Void> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /** The OCID of the demand signal notification configuration. */
        private String occmDemandSignalNotificationConfId = null;

        /**
         * The OCID of the demand signal notification configuration.
         *
         * @param occmDemandSignalNotificationConfId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalNotificationConfId(
                String occmDemandSignalNotificationConfId) {
            this.occmDemandSignalNotificationConfId = occmDemandSignalNotificationConfId;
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
        public Builder copy(GetOccmDemandSignalNotificationConfRequest o) {
            occmDemandSignalNotificationConfId(o.getOccmDemandSignalNotificationConfId());
            opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of GetOccmDemandSignalNotificationConfRequest as configured by this
         * builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of GetOccmDemandSignalNotificationConfRequest
         */
        public GetOccmDemandSignalNotificationConfRequest build() {
            GetOccmDemandSignalNotificationConfRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of GetOccmDemandSignalNotificationConfRequest as configured by this
         * builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of GetOccmDemandSignalNotificationConfRequest
         */
        public GetOccmDemandSignalNotificationConfRequest buildWithoutInvocationCallback() {
            GetOccmDemandSignalNotificationConfRequest request =
                    new GetOccmDemandSignalNotificationConfRequest();
            request.occmDemandSignalNotificationConfId = occmDemandSignalNotificationConfId;
            request.opcRequestId = opcRequestId;
            return request;
            // new GetOccmDemandSignalNotificationConfRequest(occmDemandSignalNotificationConfId,
            // opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     *
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
                .occmDemandSignalNotificationConfId(occmDemandSignalNotificationConfId)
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
        sb.append(",occmDemandSignalNotificationConfId=")
                .append(String.valueOf(this.occmDemandSignalNotificationConfId));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetOccmDemandSignalNotificationConfRequest)) {
            return false;
        }

        GetOccmDemandSignalNotificationConfRequest other =
                (GetOccmDemandSignalNotificationConfRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(
                        this.occmDemandSignalNotificationConfId,
                        other.occmDemandSignalNotificationConfId)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.occmDemandSignalNotificationConfId == null
                                ? 43
                                : this.occmDemandSignalNotificationConfId.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
