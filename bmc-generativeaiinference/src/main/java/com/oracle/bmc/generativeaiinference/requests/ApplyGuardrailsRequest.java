/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.requests;

import com.oracle.bmc.generativeaiinference.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/ApplyGuardrailsExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use ApplyGuardrailsRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231130")
public class ApplyGuardrailsRequest
        extends com.oracle.bmc.requests.BmcRequest<
                com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails> {

    /** Details for applying guardrails to the input content. */
    private com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails
            applyGuardrailsDetails;

    /** Details for applying guardrails to the input content. */
    public com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails
            getApplyGuardrailsDetails() {
        return applyGuardrailsDetails;
    }
    /**
     * A token that uniquely identifies a request so it can be retried in case of a timeout or
     * server error without risk of executing that same action again. Retry tokens expire after 24
     * hours, but can be invalidated before that, in case of conflicting operations. For example, if
     * a resource is deleted and purged from the system, then a retry of the original creation
     * request is rejected.
     */
    private String opcRetryToken;

    /**
     * A token that uniquely identifies a request so it can be retried in case of a timeout or
     * server error without risk of executing that same action again. Retry tokens expire after 24
     * hours, but can be invalidated before that, in case of conflicting operations. For example, if
     * a resource is deleted and purged from the system, then a retry of the original creation
     * request is rejected.
     */
    public String getOpcRetryToken() {
        return opcRetryToken;
    }
    /** The client request ID for tracing. */
    private String opcRequestId;

    /** The client request ID for tracing. */
    public String getOpcRequestId() {
        return opcRequestId;
    }
    /**
     * A comma-separated, unordered set of OCI public region identifiers that restricts model
     * execution to the listed regions. Generative AI selects an eligible execution region only from
     * this set, and all retries remain within the set. List order and duplicate identifiers do not
     * specify priority, weight, or failover order. If no listed region is eligible, the request
     * returns HTTP 503 without falling back to an unlisted region or implicitly adding the entry
     * region. The entry region receives, validates, and coordinates the request even when it is not
     * listed, but model inference executes only in an eligible listed region. If the header is
     * omitted, existing ordinary or routing-profile behavior applies. Values are trimmed, compared
     * case-insensitively, normalized to lowercase, and de-duplicated. Each identifier must contain
     * no more than 64 ASCII characters and must belong to the same realm as the entry region.
     * Invalid values or repeated physical occurrences of the header return HTTP 400. The complete
     * raw header value must contain only ASCII characters and must not exceed 4096 characters.
     * Commas, duplicate identifiers, and whitespace count toward this limit. The limit is checked
     * before splitting, trimming, normalization, or de-duplication. Values exceeding the limit
     * return HTTP 400. The header does not require additional signature coverage. Existing
     * authentication and authorization requirements continue to apply.
     */
    private String opcGenaiPreferredRoutingRegions;

    /**
     * A comma-separated, unordered set of OCI public region identifiers that restricts model
     * execution to the listed regions. Generative AI selects an eligible execution region only from
     * this set, and all retries remain within the set. List order and duplicate identifiers do not
     * specify priority, weight, or failover order. If no listed region is eligible, the request
     * returns HTTP 503 without falling back to an unlisted region or implicitly adding the entry
     * region. The entry region receives, validates, and coordinates the request even when it is not
     * listed, but model inference executes only in an eligible listed region. If the header is
     * omitted, existing ordinary or routing-profile behavior applies. Values are trimmed, compared
     * case-insensitively, normalized to lowercase, and de-duplicated. Each identifier must contain
     * no more than 64 ASCII characters and must belong to the same realm as the entry region.
     * Invalid values or repeated physical occurrences of the header return HTTP 400. The complete
     * raw header value must contain only ASCII characters and must not exceed 4096 characters.
     * Commas, duplicate identifiers, and whitespace count toward this limit. The limit is checked
     * before splitting, trimming, normalization, or de-duplication. Values exceeding the limit
     * return HTTP 400. The header does not require additional signature coverage. Existing
     * authentication and authorization requirements continue to apply.
     */
    public String getOpcGenaiPreferredRoutingRegions() {
        return opcGenaiPreferredRoutingRegions;
    }

    /**
     * Alternative accessor for the body parameter.
     *
     * @return body parameter
     */
    @Override
    @com.oracle.bmc.InternalSdk
    public com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails getBody$() {
        return applyGuardrailsDetails;
    }

    public static class Builder
            implements com.oracle.bmc.requests.BmcRequest.Builder<
                    ApplyGuardrailsRequest,
                    com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /** Details for applying guardrails to the input content. */
        private com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails
                applyGuardrailsDetails = null;

        /**
         * Details for applying guardrails to the input content.
         *
         * @param applyGuardrailsDetails the value to set
         * @return this builder instance
         */
        public Builder applyGuardrailsDetails(
                com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails
                        applyGuardrailsDetails) {
            this.applyGuardrailsDetails = applyGuardrailsDetails;
            return this;
        }

        /**
         * A token that uniquely identifies a request so it can be retried in case of a timeout or
         * server error without risk of executing that same action again. Retry tokens expire after
         * 24 hours, but can be invalidated before that, in case of conflicting operations. For
         * example, if a resource is deleted and purged from the system, then a retry of the
         * original creation request is rejected.
         */
        private String opcRetryToken = null;

        /**
         * A token that uniquely identifies a request so it can be retried in case of a timeout or
         * server error without risk of executing that same action again. Retry tokens expire after
         * 24 hours, but can be invalidated before that, in case of conflicting operations. For
         * example, if a resource is deleted and purged from the system, then a retry of the
         * original creation request is rejected.
         *
         * @param opcRetryToken the value to set
         * @return this builder instance
         */
        public Builder opcRetryToken(String opcRetryToken) {
            this.opcRetryToken = opcRetryToken;
            return this;
        }

        /** The client request ID for tracing. */
        private String opcRequestId = null;

        /**
         * The client request ID for tracing.
         *
         * @param opcRequestId the value to set
         * @return this builder instance
         */
        public Builder opcRequestId(String opcRequestId) {
            this.opcRequestId = opcRequestId;
            return this;
        }

        /**
         * A comma-separated, unordered set of OCI public region identifiers that restricts model
         * execution to the listed regions. Generative AI selects an eligible execution region only
         * from this set, and all retries remain within the set. List order and duplicate
         * identifiers do not specify priority, weight, or failover order. If no listed region is
         * eligible, the request returns HTTP 503 without falling back to an unlisted region or
         * implicitly adding the entry region. The entry region receives, validates, and coordinates
         * the request even when it is not listed, but model inference executes only in an eligible
         * listed region. If the header is omitted, existing ordinary or routing-profile behavior
         * applies. Values are trimmed, compared case-insensitively, normalized to lowercase, and
         * de-duplicated. Each identifier must contain no more than 64 ASCII characters and must
         * belong to the same realm as the entry region. Invalid values or repeated physical
         * occurrences of the header return HTTP 400. The complete raw header value must contain
         * only ASCII characters and must not exceed 4096 characters. Commas, duplicate identifiers,
         * and whitespace count toward this limit. The limit is checked before splitting, trimming,
         * normalization, or de-duplication. Values exceeding the limit return HTTP 400. The header
         * does not require additional signature coverage. Existing authentication and authorization
         * requirements continue to apply.
         */
        private String opcGenaiPreferredRoutingRegions = null;

        /**
         * A comma-separated, unordered set of OCI public region identifiers that restricts model
         * execution to the listed regions. Generative AI selects an eligible execution region only
         * from this set, and all retries remain within the set. List order and duplicate
         * identifiers do not specify priority, weight, or failover order. If no listed region is
         * eligible, the request returns HTTP 503 without falling back to an unlisted region or
         * implicitly adding the entry region. The entry region receives, validates, and coordinates
         * the request even when it is not listed, but model inference executes only in an eligible
         * listed region. If the header is omitted, existing ordinary or routing-profile behavior
         * applies. Values are trimmed, compared case-insensitively, normalized to lowercase, and
         * de-duplicated. Each identifier must contain no more than 64 ASCII characters and must
         * belong to the same realm as the entry region. Invalid values or repeated physical
         * occurrences of the header return HTTP 400. The complete raw header value must contain
         * only ASCII characters and must not exceed 4096 characters. Commas, duplicate identifiers,
         * and whitespace count toward this limit. The limit is checked before splitting, trimming,
         * normalization, or de-duplication. Values exceeding the limit return HTTP 400. The header
         * does not require additional signature coverage. Existing authentication and authorization
         * requirements continue to apply.
         *
         * @param opcGenaiPreferredRoutingRegions the value to set
         * @return this builder instance
         */
        public Builder opcGenaiPreferredRoutingRegions(String opcGenaiPreferredRoutingRegions) {
            this.opcGenaiPreferredRoutingRegions = opcGenaiPreferredRoutingRegions;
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
        public Builder copy(ApplyGuardrailsRequest o) {
            applyGuardrailsDetails(o.getApplyGuardrailsDetails());
            opcRetryToken(o.getOpcRetryToken());
            opcRequestId(o.getOpcRequestId());
            opcGenaiPreferredRoutingRegions(o.getOpcGenaiPreferredRoutingRegions());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of ApplyGuardrailsRequest as configured by this builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of ApplyGuardrailsRequest
         */
        public ApplyGuardrailsRequest build() {
            ApplyGuardrailsRequest request = buildWithoutInvocationCallback();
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
                com.oracle.bmc.generativeaiinference.model.ApplyGuardrailsDetails body) {
            applyGuardrailsDetails(body);
            return this;
        }

        /**
         * Build the instance of ApplyGuardrailsRequest as configured by this builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ApplyGuardrailsRequest
         */
        public ApplyGuardrailsRequest buildWithoutInvocationCallback() {
            ApplyGuardrailsRequest request = new ApplyGuardrailsRequest();
            request.applyGuardrailsDetails = applyGuardrailsDetails;
            request.opcRetryToken = opcRetryToken;
            request.opcRequestId = opcRequestId;
            request.opcGenaiPreferredRoutingRegions = opcGenaiPreferredRoutingRegions;
            return request;
            // new ApplyGuardrailsRequest(applyGuardrailsDetails, opcRetryToken, opcRequestId,
            // opcGenaiPreferredRoutingRegions);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     *
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
                .applyGuardrailsDetails(applyGuardrailsDetails)
                .opcRetryToken(opcRetryToken)
                .opcRequestId(opcRequestId)
                .opcGenaiPreferredRoutingRegions(opcGenaiPreferredRoutingRegions);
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
        sb.append(",applyGuardrailsDetails=").append(String.valueOf(this.applyGuardrailsDetails));
        sb.append(",opcRetryToken=").append(String.valueOf(this.opcRetryToken));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(",opcGenaiPreferredRoutingRegions=")
                .append(String.valueOf(this.opcGenaiPreferredRoutingRegions));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ApplyGuardrailsRequest)) {
            return false;
        }

        ApplyGuardrailsRequest other = (ApplyGuardrailsRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(
                        this.applyGuardrailsDetails, other.applyGuardrailsDetails)
                && java.util.Objects.equals(this.opcRetryToken, other.opcRetryToken)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId)
                && java.util.Objects.equals(
                        this.opcGenaiPreferredRoutingRegions,
                        other.opcGenaiPreferredRoutingRegions);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.applyGuardrailsDetails == null
                                ? 43
                                : this.applyGuardrailsDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.opcRetryToken == null ? 43 : this.opcRetryToken.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        result =
                (result * PRIME)
                        + (this.opcGenaiPreferredRoutingRegions == null
                                ? 43
                                : this.opcGenaiPreferredRoutingRegions.hashCode());
        return result;
    }
}
