/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.responses;

import com.oracle.bmc.capacitymanagement.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class GetOccmDemandSignalItemFulfillmentResponse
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

    /** The returned {@code OccmDemandSignalItemFulfillment} instance. */
    private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
            occmDemandSignalItemFulfillment;

    /**
     * The returned {@code OccmDemandSignalItemFulfillment} instance.
     *
     * @return the value
     */
    public com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
            getOccmDemandSignalItemFulfillment() {
        return occmDemandSignalItemFulfillment;
    }

    @java.beans.ConstructorProperties({
        "__httpStatusCode__",
        "headers",
        "opcRequestId",
        "occmDemandSignalItemFulfillment"
    })
    private GetOccmDemandSignalItemFulfillmentResponse(
            int __httpStatusCode__,
            java.util.Map<String, java.util.List<String>> headers,
            String opcRequestId,
            com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
                    occmDemandSignalItemFulfillment) {
        super(__httpStatusCode__, headers);
        this.opcRequestId = opcRequestId;
        this.occmDemandSignalItemFulfillment = occmDemandSignalItemFulfillment;
    }

    public static class Builder
            implements com.oracle.bmc.responses.BmcResponse.Builder<
                    GetOccmDemandSignalItemFulfillmentResponse> {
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

        /** The returned {@code OccmDemandSignalItemFulfillment} instance. */
        private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
                occmDemandSignalItemFulfillment;

        /**
         * The returned {@code OccmDemandSignalItemFulfillment} instance.
         *
         * @param occmDemandSignalItemFulfillment the value to set
         * @return this builder
         */
        public Builder occmDemandSignalItemFulfillment(
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillment
                        occmDemandSignalItemFulfillment) {
            this.occmDemandSignalItemFulfillment = occmDemandSignalItemFulfillment;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         *
         * @return this builder instance
         */
        @Override
        public Builder copy(GetOccmDemandSignalItemFulfillmentResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            opcRequestId(o.getOpcRequestId());
            occmDemandSignalItemFulfillment(o.getOccmDemandSignalItemFulfillment());

            return this;
        }

        /**
         * Build the response object.
         *
         * @return the response object
         */
        @Override
        public GetOccmDemandSignalItemFulfillmentResponse build() {
            return new GetOccmDemandSignalItemFulfillmentResponse(
                    __httpStatusCode__, headers, opcRequestId, occmDemandSignalItemFulfillment);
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
        sb.append(",occmDemandSignalItemFulfillment=")
                .append(String.valueOf(occmDemandSignalItemFulfillment));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetOccmDemandSignalItemFulfillmentResponse)) {
            return false;
        }

        GetOccmDemandSignalItemFulfillmentResponse other =
                (GetOccmDemandSignalItemFulfillmentResponse) o;
        return super.equals(o)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemFulfillment,
                        other.occmDemandSignalItemFulfillment);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalItemFulfillment == null
                                ? 43
                                : this.occmDemandSignalItemFulfillment.hashCode());
        return result;
    }
}
