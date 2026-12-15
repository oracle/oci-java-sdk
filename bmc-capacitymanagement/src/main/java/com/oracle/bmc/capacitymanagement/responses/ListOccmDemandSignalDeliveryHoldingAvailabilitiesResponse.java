/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.responses;

import com.oracle.bmc.capacitymanagement.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse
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

    /** The opaque continuation token, present only when another page exists. */
    private String opcNextPage;

    /**
     * The opaque continuation token, present only when another page exists.
     *
     * @return the value
     */
    public String getOpcNextPage() {
        return opcNextPage;
    }

    /** The returned {@code OccmDemandSignalDeliveryHoldingAvailabilityCollection} instance. */
    private com.oracle.bmc.capacitymanagement.model
                    .OccmDemandSignalDeliveryHoldingAvailabilityCollection
            occmDemandSignalDeliveryHoldingAvailabilityCollection;

    /**
     * The returned {@code OccmDemandSignalDeliveryHoldingAvailabilityCollection} instance.
     *
     * @return the value
     */
    public com.oracle.bmc.capacitymanagement.model
                    .OccmDemandSignalDeliveryHoldingAvailabilityCollection
            getOccmDemandSignalDeliveryHoldingAvailabilityCollection() {
        return occmDemandSignalDeliveryHoldingAvailabilityCollection;
    }

    @java.beans.ConstructorProperties({
        "__httpStatusCode__",
        "headers",
        "opcRequestId",
        "opcNextPage",
        "occmDemandSignalDeliveryHoldingAvailabilityCollection"
    })
    private ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse(
            int __httpStatusCode__,
            java.util.Map<String, java.util.List<String>> headers,
            String opcRequestId,
            String opcNextPage,
            com.oracle.bmc.capacitymanagement.model
                            .OccmDemandSignalDeliveryHoldingAvailabilityCollection
                    occmDemandSignalDeliveryHoldingAvailabilityCollection) {
        super(__httpStatusCode__, headers);
        this.opcRequestId = opcRequestId;
        this.opcNextPage = opcNextPage;
        this.occmDemandSignalDeliveryHoldingAvailabilityCollection =
                occmDemandSignalDeliveryHoldingAvailabilityCollection;
    }

    public static class Builder
            implements com.oracle.bmc.responses.BmcResponse.Builder<
                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse> {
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

        /** The opaque continuation token, present only when another page exists. */
        private String opcNextPage;

        /**
         * The opaque continuation token, present only when another page exists.
         *
         * @param opcNextPage the value to set
         * @return this builder
         */
        public Builder opcNextPage(String opcNextPage) {
            this.opcNextPage = opcNextPage;
            return this;
        }

        /** The returned {@code OccmDemandSignalDeliveryHoldingAvailabilityCollection} instance. */
        private com.oracle.bmc.capacitymanagement.model
                        .OccmDemandSignalDeliveryHoldingAvailabilityCollection
                occmDemandSignalDeliveryHoldingAvailabilityCollection;

        /**
         * The returned {@code OccmDemandSignalDeliveryHoldingAvailabilityCollection} instance.
         *
         * @param occmDemandSignalDeliveryHoldingAvailabilityCollection the value to set
         * @return this builder
         */
        public Builder occmDemandSignalDeliveryHoldingAvailabilityCollection(
                com.oracle.bmc.capacitymanagement.model
                                .OccmDemandSignalDeliveryHoldingAvailabilityCollection
                        occmDemandSignalDeliveryHoldingAvailabilityCollection) {
            this.occmDemandSignalDeliveryHoldingAvailabilityCollection =
                    occmDemandSignalDeliveryHoldingAvailabilityCollection;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         *
         * @return this builder instance
         */
        @Override
        public Builder copy(ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            opcRequestId(o.getOpcRequestId());
            opcNextPage(o.getOpcNextPage());
            occmDemandSignalDeliveryHoldingAvailabilityCollection(
                    o.getOccmDemandSignalDeliveryHoldingAvailabilityCollection());

            return this;
        }

        /**
         * Build the response object.
         *
         * @return the response object
         */
        @Override
        public ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse build() {
            return new ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse(
                    __httpStatusCode__,
                    headers,
                    opcRequestId,
                    opcNextPage,
                    occmDemandSignalDeliveryHoldingAvailabilityCollection);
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
        sb.append(",opcNextPage=").append(String.valueOf(opcNextPage));
        sb.append(",occmDemandSignalDeliveryHoldingAvailabilityCollection=")
                .append(String.valueOf(occmDemandSignalDeliveryHoldingAvailabilityCollection));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse)) {
            return false;
        }

        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse other =
                (ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse) o;
        return super.equals(o)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
                && java.util.Objects.equals(this.opcNextPage, other.opcNextPage)
                && java.util.Objects.equals(
                        this.occmDemandSignalDeliveryHoldingAvailabilityCollection,
                        other.occmDemandSignalDeliveryHoldingAvailabilityCollection);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result = (result * PRIME) + (this.opcNextPage == null ? 43 : this.opcNextPage.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalDeliveryHoldingAvailabilityCollection == null
                                ? 43
                                : this.occmDemandSignalDeliveryHoldingAvailabilityCollection
                                        .hashCode());
        return result;
    }
}
