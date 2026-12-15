/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.responses;

import com.oracle.bmc.capacitymanagement.model.*;

@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class GetOccmCapacityMoveRequestResponse extends com.oracle.bmc.responses.BmcResponse {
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

    /** The strong entity tag for this representation. */
    private String etag;

    /**
     * The strong entity tag for this representation.
     *
     * @return the value
     */
    public String getEtag() {
        return etag;
    }

    /** The returned {@code OccmCapacityMoveRequest} instance. */
    private com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest occmCapacityMoveRequest;

    /**
     * The returned {@code OccmCapacityMoveRequest} instance.
     *
     * @return the value
     */
    public com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest
            getOccmCapacityMoveRequest() {
        return occmCapacityMoveRequest;
    }

    @java.beans.ConstructorProperties({
        "__httpStatusCode__",
        "headers",
        "opcRequestId",
        "etag",
        "occmCapacityMoveRequest"
    })
    private GetOccmCapacityMoveRequestResponse(
            int __httpStatusCode__,
            java.util.Map<String, java.util.List<String>> headers,
            String opcRequestId,
            String etag,
            com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest
                    occmCapacityMoveRequest) {
        super(__httpStatusCode__, headers);
        this.opcRequestId = opcRequestId;
        this.etag = etag;
        this.occmCapacityMoveRequest = occmCapacityMoveRequest;
    }

    public static class Builder
            implements com.oracle.bmc.responses.BmcResponse.Builder<
                    GetOccmCapacityMoveRequestResponse> {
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

        /** The strong entity tag for this representation. */
        private String etag;

        /**
         * The strong entity tag for this representation.
         *
         * @param etag the value to set
         * @return this builder
         */
        public Builder etag(String etag) {
            this.etag = etag;
            return this;
        }

        /** The returned {@code OccmCapacityMoveRequest} instance. */
        private com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest
                occmCapacityMoveRequest;

        /**
         * The returned {@code OccmCapacityMoveRequest} instance.
         *
         * @param occmCapacityMoveRequest the value to set
         * @return this builder
         */
        public Builder occmCapacityMoveRequest(
                com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequest
                        occmCapacityMoveRequest) {
            this.occmCapacityMoveRequest = occmCapacityMoveRequest;
            return this;
        }

        /**
         * Copy method to populate the builder with values from the given instance.
         *
         * @return this builder instance
         */
        @Override
        public Builder copy(GetOccmCapacityMoveRequestResponse o) {
            __httpStatusCode__(o.get__httpStatusCode__());
            headers(o.getHeaders());
            opcRequestId(o.getOpcRequestId());
            etag(o.getEtag());
            occmCapacityMoveRequest(o.getOccmCapacityMoveRequest());

            return this;
        }

        /**
         * Build the response object.
         *
         * @return the response object
         */
        @Override
        public GetOccmCapacityMoveRequestResponse build() {
            return new GetOccmCapacityMoveRequestResponse(
                    __httpStatusCode__, headers, opcRequestId, etag, occmCapacityMoveRequest);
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
        sb.append(",etag=").append(String.valueOf(etag));
        sb.append(",occmCapacityMoveRequest=").append(String.valueOf(occmCapacityMoveRequest));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetOccmCapacityMoveRequestResponse)) {
            return false;
        }

        GetOccmCapacityMoveRequestResponse other = (GetOccmCapacityMoveRequestResponse) o;
        return super.equals(o)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
                && java.util.Objects.equals(this.etag, other.etag)
                && java.util.Objects.equals(
                        this.occmCapacityMoveRequest, other.occmCapacityMoveRequest);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result = (result * PRIME) + (this.etag == null ? 43 : this.etag.hashCode());
        result =
                (result * PRIME)
                        + (this.occmCapacityMoveRequest == null
                                ? 43
                                : this.occmCapacityMoveRequest.hashCode());
        return result;
    }
}
