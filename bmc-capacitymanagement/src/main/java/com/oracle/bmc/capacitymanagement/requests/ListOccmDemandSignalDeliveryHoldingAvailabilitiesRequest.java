/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryHoldingAvailabilitiesExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
        extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

    /**
     * The ocid of the compartment or tenancy in which resources are to be listed. This will also be
     * used for authorization purposes.
     */
    private String compartmentId;

    /**
     * The ocid of the compartment or tenancy in which resources are to be listed. This will also be
     * used for authorization purposes.
     */
    public String getCompartmentId() {
        return compartmentId;
    }
    /** Filter by the exact saved demand signal OCID. Intersects every other filter. */
    private String occmDemandSignalId;

    /** Filter by the exact saved demand signal OCID. Intersects every other filter. */
    public String getOccmDemandSignalId() {
        return occmDemandSignalId;
    }
    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    private String occmDemandSignalItemId;

    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    public String getOccmDemandSignalItemId() {
        return occmDemandSignalItemId;
    }
    /** Filter by the exact saved delivery OCID. Intersects every other filter. */
    private String occmDemandSignalDeliveryId;

    /** Filter by the exact saved delivery OCID. Intersects every other filter. */
    public String getOccmDemandSignalDeliveryId() {
        return occmDemandSignalDeliveryId;
    }
    /**
     * Inclusive lower bound on the actual physical holding arrival time; match timeAvailable at or
     * after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
     * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From
     * bound after To returns 400. Compare timestamp instants before pagination. A missing saved
     * timeAvailable is an internal data error and returns 500. Continuation tokens bind both
     * bounds.
     */
    private java.util.Date timeAvailableFrom;

    /**
     * Inclusive lower bound on the actual physical holding arrival time; match timeAvailable at or
     * after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
     * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From
     * bound after To returns 400. Compare timestamp instants before pagination. A missing saved
     * timeAvailable is an internal data error and returns 500. Continuation tokens bind both
     * bounds.
     */
    public java.util.Date getTimeAvailableFrom() {
        return timeAvailableFrom;
    }
    /**
     * Inclusive upper bound on the actual physical holding arrival time; match timeAvailable at or
     * before this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
     * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From
     * bound after To returns 400. Compare timestamp instants before pagination. A missing saved
     * timeAvailable is an internal data error and returns 500. Continuation tokens bind both
     * bounds.
     */
    private java.util.Date timeAvailableTo;

    /**
     * Inclusive upper bound on the actual physical holding arrival time; match timeAvailable at or
     * before this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
     * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From
     * bound after To returns 400. Compare timestamp instants before pagination. A missing saved
     * timeAvailable is an internal data error and returns 500. Continuation tokens bind both
     * bounds.
     */
    public java.util.Date getTimeAvailableTo() {
        return timeAvailableTo;
    }
    /**
     * Inclusive lower bound on the customer acceptance cutoff; match timeExpires at or after this
     * instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid. Either
     * bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound after To
     * returns 400. Compare timestamp instants before pagination. An unknown timeExpires does not
     * match an explicit bound. Continuation tokens bind both bounds.
     */
    private java.util.Date timeExpiresFrom;

    /**
     * Inclusive lower bound on the customer acceptance cutoff; match timeExpires at or after this
     * instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid. Either
     * bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound after To
     * returns 400. Compare timestamp instants before pagination. An unknown timeExpires does not
     * match an explicit bound. Continuation tokens bind both bounds.
     */
    public java.util.Date getTimeExpiresFrom() {
        return timeExpiresFrom;
    }
    /**
     * Inclusive upper bound on the customer acceptance cutoff; match timeExpires at or before this
     * instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid. Either
     * bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound after To
     * returns 400. Compare timestamp instants before pagination. An unknown timeExpires does not
     * match an explicit bound. Continuation tokens bind both bounds.
     */
    private java.util.Date timeExpiresTo;

    /**
     * Inclusive upper bound on the customer acceptance cutoff; match timeExpires at or before this
     * instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid. Either
     * bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound after To
     * returns 400. Compare timestamp instants before pagination. An unknown timeExpires does not
     * match an explicit bound. Continuation tokens bind both bounds.
     */
    public java.util.Date getTimeExpiresTo() {
        return timeExpiresTo;
    }
    /** The maximum number of items to return. */
    private Integer limit;

    /** The maximum number of items to return. */
    public Integer getLimit() {
        return limit;
    }
    /**
     * A token representing the position at which to start retrieving results. This must come from
     * {@code opc-next-page} header field of a previous response.
     */
    private String page;

    /**
     * A token representing the position at which to start retrieving results. This must come from
     * {@code opc-next-page} header field of a previous response.
     */
    public String getPage() {
        return page;
    }
    /**
     * Sort direction. Defaults to ascending so the earliest expirations appear first. Unknown
     * values sort last in both directions.
     */
    private com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder;

    /**
     * Sort direction. Defaults to ascending so the earliest expirations appear first. Unknown
     * values sort last in both directions.
     */
    public com.oracle.bmc.capacitymanagement.model.SortOrder getSortOrder() {
        return sortOrder;
    }
    /**
     * Sort by a customer-visible holding timestamp or holdingQuantity. Defaults to earliest expiry
     * first. Unknown values sort last in either direction; equal values use a stable internal entry
     * tie-breaker.
     */
    private SortBy sortBy;

    /**
     * Sort by a customer-visible holding timestamp or holdingQuantity. Defaults to earliest expiry
     * first. Unknown values sort last in either direction; equal values use a stable internal entry
     * tie-breaker.
     */
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        TimeAvailable("timeAvailable"),
        TimeExpires("timeExpires"),
        TimeUpdated("timeUpdated"),
        TimeOciCommitted("timeOciCommitted"),
        HoldingQuantity("holdingQuantity"),
        ;

        private final String value;
        private static java.util.Map<String, SortBy> map;

        static {
            map = new java.util.HashMap<>();
            for (SortBy v : SortBy.values()) {
                map.put(v.getValue(), v);
            }
        }

        SortBy(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static SortBy create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid SortBy: " + key);
        }
    };

    /**
     * Sort by a customer-visible holding timestamp or holdingQuantity. Defaults to earliest expiry
     * first. Unknown values sort last in either direction; equal values use a stable internal entry
     * tie-breaker.
     */
    public SortBy getSortBy() {
        return sortBy;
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
                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest, java.lang.Void> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /**
         * The ocid of the compartment or tenancy in which resources are to be listed. This will
         * also be used for authorization purposes.
         */
        private String compartmentId = null;

        /**
         * The ocid of the compartment or tenancy in which resources are to be listed. This will
         * also be used for authorization purposes.
         *
         * @param compartmentId the value to set
         * @return this builder instance
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            return this;
        }

        /** Filter by the exact saved demand signal OCID. Intersects every other filter. */
        private String occmDemandSignalId = null;

        /**
         * Filter by the exact saved demand signal OCID. Intersects every other filter.
         *
         * @param occmDemandSignalId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalId(String occmDemandSignalId) {
            this.occmDemandSignalId = occmDemandSignalId;
            return this;
        }

        /** A query parameter to filter the list of demand signal items based on it's OCID. */
        private String occmDemandSignalItemId = null;

        /**
         * A query parameter to filter the list of demand signal items based on it's OCID.
         *
         * @param occmDemandSignalItemId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalItemId(String occmDemandSignalItemId) {
            this.occmDemandSignalItemId = occmDemandSignalItemId;
            return this;
        }

        /** Filter by the exact saved delivery OCID. Intersects every other filter. */
        private String occmDemandSignalDeliveryId = null;

        /**
         * Filter by the exact saved delivery OCID. Intersects every other filter.
         *
         * @param occmDemandSignalDeliveryId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalDeliveryId(String occmDemandSignalDeliveryId) {
            this.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            return this;
        }

        /**
         * Inclusive lower bound on the actual physical holding arrival time; match timeAvailable at
         * or after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
         * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a
         * From bound after To returns 400. Compare timestamp instants before pagination. A missing
         * saved timeAvailable is an internal data error and returns 500. Continuation tokens bind
         * both bounds.
         */
        private java.util.Date timeAvailableFrom = null;

        /**
         * Inclusive lower bound on the actual physical holding arrival time; match timeAvailable at
         * or after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are
         * invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or a
         * From bound after To returns 400. Compare timestamp instants before pagination. A missing
         * saved timeAvailable is an internal data error and returns 500. Continuation tokens bind
         * both bounds.
         *
         * @param timeAvailableFrom the value to set
         * @return this builder instance
         */
        public Builder timeAvailableFrom(java.util.Date timeAvailableFrom) {
            this.timeAvailableFrom = timeAvailableFrom;
            return this;
        }

        /**
         * Inclusive upper bound on the actual physical holding arrival time; match timeAvailable at
         * or before this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values
         * are invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or
         * a From bound after To returns 400. Compare timestamp instants before pagination. A
         * missing saved timeAvailable is an internal data error and returns 500. Continuation
         * tokens bind both bounds.
         */
        private java.util.Date timeAvailableTo = null;

        /**
         * Inclusive upper bound on the actual physical holding arrival time; match timeAvailable at
         * or before this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values
         * are invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp or
         * a From bound after To returns 400. Compare timestamp instants before pagination. A
         * missing saved timeAvailable is an internal data error and returns 500. Continuation
         * tokens bind both bounds.
         *
         * @param timeAvailableTo the value to set
         * @return this builder instance
         */
        public Builder timeAvailableTo(java.util.Date timeAvailableTo) {
            this.timeAvailableTo = timeAvailableTo;
            return this;
        }

        /**
         * Inclusive lower bound on the customer acceptance cutoff; match timeExpires at or after
         * this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid.
         * Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound
         * after To returns 400. Compare timestamp instants before pagination. An unknown
         * timeExpires does not match an explicit bound. Continuation tokens bind both bounds.
         */
        private java.util.Date timeExpiresFrom = null;

        /**
         * Inclusive lower bound on the customer acceptance cutoff; match timeExpires at or after
         * this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid.
         * Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound
         * after To returns 400. Compare timestamp instants before pagination. An unknown
         * timeExpires does not match an explicit bound. Continuation tokens bind both bounds.
         *
         * @param timeExpiresFrom the value to set
         * @return this builder instance
         */
        public Builder timeExpiresFrom(java.util.Date timeExpiresFrom) {
            this.timeExpiresFrom = timeExpiresFrom;
            return this;
        }

        /**
         * Inclusive upper bound on the customer acceptance cutoff; match timeExpires at or before
         * this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid.
         * Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound
         * after To returns 400. Compare timestamp instants before pagination. An unknown
         * timeExpires does not match an explicit bound. Continuation tokens bind both bounds.
         */
        private java.util.Date timeExpiresTo = null;

        /**
         * Inclusive upper bound on the customer acceptance cutoff; match timeExpires at or before
         * this instant. Supply an RFC 3339 timestamp with a timezone. Date-only values are invalid.
         * Either bound may be omitted; equal bounds are valid. An invalid timestamp or a From bound
         * after To returns 400. Compare timestamp instants before pagination. An unknown
         * timeExpires does not match an explicit bound. Continuation tokens bind both bounds.
         *
         * @param timeExpiresTo the value to set
         * @return this builder instance
         */
        public Builder timeExpiresTo(java.util.Date timeExpiresTo) {
            this.timeExpiresTo = timeExpiresTo;
            return this;
        }

        /** The maximum number of items to return. */
        private Integer limit = null;

        /**
         * The maximum number of items to return.
         *
         * @param limit the value to set
         * @return this builder instance
         */
        public Builder limit(Integer limit) {
            this.limit = limit;
            return this;
        }

        /**
         * A token representing the position at which to start retrieving results. This must come
         * from {@code opc-next-page} header field of a previous response.
         */
        private String page = null;

        /**
         * A token representing the position at which to start retrieving results. This must come
         * from {@code opc-next-page} header field of a previous response.
         *
         * @param page the value to set
         * @return this builder instance
         */
        public Builder page(String page) {
            this.page = page;
            return this;
        }

        /**
         * Sort direction. Defaults to ascending so the earliest expirations appear first. Unknown
         * values sort last in both directions.
         */
        private com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder = null;

        /**
         * Sort direction. Defaults to ascending so the earliest expirations appear first. Unknown
         * values sort last in both directions.
         *
         * @param sortOrder the value to set
         * @return this builder instance
         */
        public Builder sortOrder(com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * Sort by a customer-visible holding timestamp or holdingQuantity. Defaults to earliest
         * expiry first. Unknown values sort last in either direction; equal values use a stable
         * internal entry tie-breaker.
         */
        private SortBy sortBy = null;

        /**
         * Sort by a customer-visible holding timestamp or holdingQuantity. Defaults to earliest
         * expiry first. Unknown values sort last in either direction; equal values use a stable
         * internal entry tie-breaker.
         *
         * @param sortBy the value to set
         * @return this builder instance
         */
        public Builder sortBy(SortBy sortBy) {
            this.sortBy = sortBy;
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
        public Builder copy(ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest o) {
            compartmentId(o.getCompartmentId());
            occmDemandSignalId(o.getOccmDemandSignalId());
            occmDemandSignalItemId(o.getOccmDemandSignalItemId());
            occmDemandSignalDeliveryId(o.getOccmDemandSignalDeliveryId());
            timeAvailableFrom(o.getTimeAvailableFrom());
            timeAvailableTo(o.getTimeAvailableTo());
            timeExpiresFrom(o.getTimeExpiresFrom());
            timeExpiresTo(o.getTimeExpiresTo());
            limit(o.getLimit());
            page(o.getPage());
            sortOrder(o.getSortOrder());
            sortBy(o.getSortBy());
            opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest as
         * configured by this builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
         */
        public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest build() {
            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request =
                    buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest as
         * configured by this builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
         */
        public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
                buildWithoutInvocationCallback() {
            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request =
                    new ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest();
            request.compartmentId = compartmentId;
            request.occmDemandSignalId = occmDemandSignalId;
            request.occmDemandSignalItemId = occmDemandSignalItemId;
            request.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            request.timeAvailableFrom = timeAvailableFrom;
            request.timeAvailableTo = timeAvailableTo;
            request.timeExpiresFrom = timeExpiresFrom;
            request.timeExpiresTo = timeExpiresTo;
            request.limit = limit;
            request.page = page;
            request.sortOrder = sortOrder;
            request.sortBy = sortBy;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest(compartmentId,
            // occmDemandSignalId, occmDemandSignalItemId, occmDemandSignalDeliveryId,
            // timeAvailableFrom, timeAvailableTo, timeExpiresFrom, timeExpiresTo, limit, page,
            // sortOrder, sortBy, opcRequestId);
        }
    }

    /**
     * Return an instance of {@link Builder} that allows you to modify request properties.
     *
     * @return instance of {@link Builder} that allows you to modify request properties.
     */
    public Builder toBuilder() {
        return new Builder()
                .compartmentId(compartmentId)
                .occmDemandSignalId(occmDemandSignalId)
                .occmDemandSignalItemId(occmDemandSignalItemId)
                .occmDemandSignalDeliveryId(occmDemandSignalDeliveryId)
                .timeAvailableFrom(timeAvailableFrom)
                .timeAvailableTo(timeAvailableTo)
                .timeExpiresFrom(timeExpiresFrom)
                .timeExpiresTo(timeExpiresTo)
                .limit(limit)
                .page(page)
                .sortOrder(sortOrder)
                .sortBy(sortBy)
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
        sb.append(",compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(",occmDemandSignalId=").append(String.valueOf(this.occmDemandSignalId));
        sb.append(",occmDemandSignalItemId=").append(String.valueOf(this.occmDemandSignalItemId));
        sb.append(",occmDemandSignalDeliveryId=")
                .append(String.valueOf(this.occmDemandSignalDeliveryId));
        sb.append(",timeAvailableFrom=").append(String.valueOf(this.timeAvailableFrom));
        sb.append(",timeAvailableTo=").append(String.valueOf(this.timeAvailableTo));
        sb.append(",timeExpiresFrom=").append(String.valueOf(this.timeExpiresFrom));
        sb.append(",timeExpiresTo=").append(String.valueOf(this.timeExpiresTo));
        sb.append(",limit=").append(String.valueOf(this.limit));
        sb.append(",page=").append(String.valueOf(this.page));
        sb.append(",sortOrder=").append(String.valueOf(this.sortOrder));
        sb.append(",sortBy=").append(String.valueOf(this.sortBy));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest)) {
            return false;
        }

        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest other =
                (ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.occmDemandSignalId, other.occmDemandSignalId)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemId, other.occmDemandSignalItemId)
                && java.util.Objects.equals(
                        this.occmDemandSignalDeliveryId, other.occmDemandSignalDeliveryId)
                && java.util.Objects.equals(this.timeAvailableFrom, other.timeAvailableFrom)
                && java.util.Objects.equals(this.timeAvailableTo, other.timeAvailableTo)
                && java.util.Objects.equals(this.timeExpiresFrom, other.timeExpiresFrom)
                && java.util.Objects.equals(this.timeExpiresTo, other.timeExpiresTo)
                && java.util.Objects.equals(this.limit, other.limit)
                && java.util.Objects.equals(this.page, other.page)
                && java.util.Objects.equals(this.sortOrder, other.sortOrder)
                && java.util.Objects.equals(this.sortBy, other.sortBy)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalId == null
                                ? 43
                                : this.occmDemandSignalId.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalItemId == null
                                ? 43
                                : this.occmDemandSignalItemId.hashCode());
        result =
                (result * PRIME)
                        + (this.occmDemandSignalDeliveryId == null
                                ? 43
                                : this.occmDemandSignalDeliveryId.hashCode());
        result =
                (result * PRIME)
                        + (this.timeAvailableFrom == null ? 43 : this.timeAvailableFrom.hashCode());
        result =
                (result * PRIME)
                        + (this.timeAvailableTo == null ? 43 : this.timeAvailableTo.hashCode());
        result =
                (result * PRIME)
                        + (this.timeExpiresFrom == null ? 43 : this.timeExpiresFrom.hashCode());
        result =
                (result * PRIME)
                        + (this.timeExpiresTo == null ? 43 : this.timeExpiresTo.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
