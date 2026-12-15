/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.responses;

import com.oracle.bmc.capacitymanagement.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class GetOccmDemandSignalDeliveryFulfillmentResponse
        extends com.oracle.bmc.responses.BmcResponse {
    /** The request ID for tracing. */
    private String opcRequestId;

    /**
     * The request ID for tracing.
     *
     * @return the value
     */
    public String getOpcRequestId() {
        return opcRequestId;
    }

    /** The returned {@code OccmDemandSignalDeliveryFulfillment} instance. */
    private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
            occmDemandSignalDeliveryFulfillment;

    /**
     * The returned {@code OccmDemandSignalDeliveryFulfillment} instance.
     *
     * @return the value
     */
    public com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
            getOccmDemandSignalDeliveryFulfillment() {
        return occmDemandSignalDeliveryFulfillment;
    }

    @java.beans.ConstructorProperties({
        "__httpStatusCode__",
        "headers",
        "opcRequestId",
        "occmDemandSignalDeliveryFulfillment"
    })
    private GetOccmDemandSignalDeliveryFulfillmentResponse(
            int __httpStatusCode__,
            java.util.Map<String, java.util.List<String>> headers,
            String opcRequestId,
            com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
                    occmDemandSignalDeliveryFulfillment) {
        super(__httpStatusCode__, headers);
        this.opcRequestId = opcRequestId;
        this.occmDemandSignalDeliveryFulfillment = occmDemandSignalDeliveryFulfillment;
    }

    public static class Builder
            implements com.oracle.bmc.responses.BmcResponse.Builder<
                    GetOccmDemandSignalDeliveryFulfillmentResponse> {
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

        /** The request ID for tracing. */
        private String opcRequestId;

        /**
         * The request ID for tracing.
         *
         * @param opcRequestId the value to set
         * @return this builder
         */
        public Builder opcRequestId(String opcRequestId) {
            this.opcRequestId = opcRequestId;
            return this;
        }

        /** The returned {@code OccmDemandSignalDeliveryFulfillment} instance. */
        private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
                occmDemandSignalDeliveryFulfillment;

        /**
         * The returned {@code OccmDemandSignalDeliveryFulfillment} instance.
         *
         * @param occmDemandSignalDeliveryFulfillment the value to set
         * @return this builder
         */
        public Builder occmDemandSignalDeliveryFulfillment(
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillment
                        occmDemandSignalDeliveryFulfillment) {
            this.occmDemandSignalDeliveryFulfillment = occmDemandSignalDeliveryFulfillment;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         *
         * @return this builder instance
         */
        @Override
        public Builder copy(GetOccmDemandSignalDeliveryFulfillmentResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            opcRequestId(o.getOpcRequestId());
            occmDemandSignalDeliveryFulfillment(o.getOccmDemandSignalDeliveryFulfillment());

            return this;
        }

        /**
         * Build the response object.
         *
         * @return the response object
         */
        @Override
        public GetOccmDemandSignalDeliveryFulfillmentResponse build() {
            return new GetOccmDemandSignalDeliveryFulfillmentResponse(
                    __httpStatusCode__, headers, opcRequestId, occmDemandSignalDeliveryFulfillment);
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
        sb.append(",opcRequestId=").append(String.valueOf(opcRequestId));
        sb.append(",occmDemandSignalDeliveryFulfillment=")
                .append(String.valueOf(occmDemandSignalDeliveryFulfillment));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetOccmDemandSignalDeliveryFulfillmentResponse)) {
            return false;
        }

        GetOccmDemandSignalDeliveryFulfillmentResponse other =
                (GetOccmDemandSignalDeliveryFulfillmentResponse) o;
        return super.equals(o)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
                && java.util.Objects.equals(
                        this.occmDemandSignalDeliveryFulfillment,
                        other.occmDemandSignalDeliveryFulfillment);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalDeliveryFulfillment == null
                                ? 43
                                : this.occmDemandSignalDeliveryFulfillment.hashCode());
        return result;
    }
}
