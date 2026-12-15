/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryResourcesExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * ListOccmDemandSignalDeliveryResourcesRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class ListOccmDemandSignalDeliveryResourcesRequest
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
    /**
     * Filter by the exact saved demand signal OCID, intersecting compartment and all other filters.
     */
    private String occmDemandSignalId;

    /**
     * Filter by the exact saved demand signal OCID, intersecting compartment and all other filters.
     */
    public String getOccmDemandSignalId() {
        return occmDemandSignalId;
    }
    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    private String occmDemandSignalItemId;

    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    public String getOccmDemandSignalItemId() {
        return occmDemandSignalItemId;
    }
    /** Filter by the exact demand signal delivery OCID attributed to the supplied resource. */
    private String occmDemandSignalDeliveryId;

    /** Filter by the exact demand signal delivery OCID attributed to the supplied resource. */
    public String getOccmDemandSignalDeliveryId() {
        return occmDemandSignalDeliveryId;
    }
    /** Filter by the saved capacity movement request identifier. */
    private String capacityMoveRequestId;

    /** Filter by the saved capacity movement request identifier. */
    public String getCapacityMoveRequestId() {
        return capacityMoveRequestId;
    }
    /** Filter by the exact region where the resource became available to the customer. */
    private String region;

    /** Filter by the exact region where the resource became available to the customer. */
    public String getRegion() {
        return region;
    }
    /** Filter by the exact customer-visible availability domain of the supplied resource. */
    private String availabilityDomain;

    /** Filter by the exact customer-visible availability domain of the supplied resource. */
    public String getAvailabilityDomain() {
        return availabilityDomain;
    }
    /**
     * Inclusive lower bound on the actual time a resource became available to the customer; match
     * timeSupplied at or after this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * A missing saved timeSupplied is an internal data error and returns 500. Continuation tokens
     * bind both bounds.
     */
    private java.util.Date timeSuppliedFrom;

    /**
     * Inclusive lower bound on the actual time a resource became available to the customer; match
     * timeSupplied at or after this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * A missing saved timeSupplied is an internal data error and returns 500. Continuation tokens
     * bind both bounds.
     */
    public java.util.Date getTimeSuppliedFrom() {
        return timeSuppliedFrom;
    }
    /**
     * Inclusive upper bound on the actual time a resource became available to the customer; match
     * timeSupplied at or before this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * A missing saved timeSupplied is an internal data error and returns 500. Continuation tokens
     * bind both bounds.
     */
    private java.util.Date timeSuppliedTo;

    /**
     * Inclusive upper bound on the actual time a resource became available to the customer; match
     * timeSupplied at or before this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * A missing saved timeSupplied is an internal data error and returns 500. Continuation tokens
     * bind both bounds.
     */
    public java.util.Date getTimeSuppliedTo() {
        return timeSuppliedTo;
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
    /** The sort order to use, either 'ASC' or 'DESC'. */
    private com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder;

    /** The sort order to use, either 'ASC' or 'DESC'. */
    public com.oracle.bmc.capacitymanagement.model.SortOrder getSortOrder() {
        return sortOrder;
    }
    /**
     * Sort by the actual time the resource became available to the customer. Equal values use a
     * stable internal record tie-breaker.
     */
    private SortBy sortBy;

    /**
     * Sort by the actual time the resource became available to the customer. Equal values use a
     * stable internal record tie-breaker.
     */
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        TimeSupplied("timeSupplied"),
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
     * Sort by the actual time the resource became available to the customer. Equal values use a
     * stable internal record tie-breaker.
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
                    ListOccmDemandSignalDeliveryResourcesRequest, java.lang.Void> {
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

        /**
         * Filter by the exact saved demand signal OCID, intersecting compartment and all other
         * filters.
         */
        private String occmDemandSignalId = null;

        /**
         * Filter by the exact saved demand signal OCID, intersecting compartment and all other
         * filters.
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

        /** Filter by the exact demand signal delivery OCID attributed to the supplied resource. */
        private String occmDemandSignalDeliveryId = null;

        /**
         * Filter by the exact demand signal delivery OCID attributed to the supplied resource.
         *
         * @param occmDemandSignalDeliveryId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalDeliveryId(String occmDemandSignalDeliveryId) {
            this.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            return this;
        }

        /** Filter by the saved capacity movement request identifier. */
        private String capacityMoveRequestId = null;

        /**
         * Filter by the saved capacity movement request identifier.
         *
         * @param capacityMoveRequestId the value to set
         * @return this builder instance
         */
        public Builder capacityMoveRequestId(String capacityMoveRequestId) {
            this.capacityMoveRequestId = capacityMoveRequestId;
            return this;
        }

        /** Filter by the exact region where the resource became available to the customer. */
        private String region = null;

        /**
         * Filter by the exact region where the resource became available to the customer.
         *
         * @param region the value to set
         * @return this builder instance
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /** Filter by the exact customer-visible availability domain of the supplied resource. */
        private String availabilityDomain = null;

        /**
         * Filter by the exact customer-visible availability domain of the supplied resource.
         *
         * @param availabilityDomain the value to set
         * @return this builder instance
         */
        public Builder availabilityDomain(String availabilityDomain) {
            this.availabilityDomain = availabilityDomain;
            return this;
        }

        /**
         * Inclusive lower bound on the actual time a resource became available to the customer;
         * match timeSupplied at or after this instant. Supply an RFC 3339 timestamp with a
         * timezone. Date-only values are invalid. Either bound may be omitted; equal bounds are
         * valid. An invalid timestamp or a From bound after To returns 400. Compare timestamp
         * instants before pagination. A missing saved timeSupplied is an internal data error and
         * returns 500. Continuation tokens bind both bounds.
         */
        private java.util.Date timeSuppliedFrom = null;

        /**
         * Inclusive lower bound on the actual time a resource became available to the customer;
         * match timeSupplied at or after this instant. Supply an RFC 3339 timestamp with a
         * timezone. Date-only values are invalid. Either bound may be omitted; equal bounds are
         * valid. An invalid timestamp or a From bound after To returns 400. Compare timestamp
         * instants before pagination. A missing saved timeSupplied is an internal data error and
         * returns 500. Continuation tokens bind both bounds.
         *
         * @param timeSuppliedFrom the value to set
         * @return this builder instance
         */
        public Builder timeSuppliedFrom(java.util.Date timeSuppliedFrom) {
            this.timeSuppliedFrom = timeSuppliedFrom;
            return this;
        }

        /**
         * Inclusive upper bound on the actual time a resource became available to the customer;
         * match timeSupplied at or before this instant. Supply an RFC 3339 timestamp with a
         * timezone. Date-only values are invalid. Either bound may be omitted; equal bounds are
         * valid. An invalid timestamp or a From bound after To returns 400. Compare timestamp
         * instants before pagination. A missing saved timeSupplied is an internal data error and
         * returns 500. Continuation tokens bind both bounds.
         */
        private java.util.Date timeSuppliedTo = null;

        /**
         * Inclusive upper bound on the actual time a resource became available to the customer;
         * match timeSupplied at or before this instant. Supply an RFC 3339 timestamp with a
         * timezone. Date-only values are invalid. Either bound may be omitted; equal bounds are
         * valid. An invalid timestamp or a From bound after To returns 400. Compare timestamp
         * instants before pagination. A missing saved timeSupplied is an internal data error and
         * returns 500. Continuation tokens bind both bounds.
         *
         * @param timeSuppliedTo the value to set
         * @return this builder instance
         */
        public Builder timeSuppliedTo(java.util.Date timeSuppliedTo) {
            this.timeSuppliedTo = timeSuppliedTo;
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

        /** The sort order to use, either 'ASC' or 'DESC'. */
        private com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder = null;

        /**
         * The sort order to use, either 'ASC' or 'DESC'.
         *
         * @param sortOrder the value to set
         * @return this builder instance
         */
        public Builder sortOrder(com.oracle.bmc.capacitymanagement.model.SortOrder sortOrder) {
            this.sortOrder = sortOrder;
            return this;
        }

        /**
         * Sort by the actual time the resource became available to the customer. Equal values use a
         * stable internal record tie-breaker.
         */
        private SortBy sortBy = null;

        /**
         * Sort by the actual time the resource became available to the customer. Equal values use a
         * stable internal record tie-breaker.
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
        public Builder copy(ListOccmDemandSignalDeliveryResourcesRequest o) {
            compartmentId(o.getCompartmentId());
            occmDemandSignalId(o.getOccmDemandSignalId());
            occmDemandSignalItemId(o.getOccmDemandSignalItemId());
            occmDemandSignalDeliveryId(o.getOccmDemandSignalDeliveryId());
            capacityMoveRequestId(o.getCapacityMoveRequestId());
            region(o.getRegion());
            availabilityDomain(o.getAvailabilityDomain());
            timeSuppliedFrom(o.getTimeSuppliedFrom());
            timeSuppliedTo(o.getTimeSuppliedTo());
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
         * Build the instance of ListOccmDemandSignalDeliveryResourcesRequest as configured by this
         * builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of ListOccmDemandSignalDeliveryResourcesRequest
         */
        public ListOccmDemandSignalDeliveryResourcesRequest build() {
            ListOccmDemandSignalDeliveryResourcesRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListOccmDemandSignalDeliveryResourcesRequest as configured by this
         * builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListOccmDemandSignalDeliveryResourcesRequest
         */
        public ListOccmDemandSignalDeliveryResourcesRequest buildWithoutInvocationCallback() {
            ListOccmDemandSignalDeliveryResourcesRequest request =
                    new ListOccmDemandSignalDeliveryResourcesRequest();
            request.compartmentId = compartmentId;
            request.occmDemandSignalId = occmDemandSignalId;
            request.occmDemandSignalItemId = occmDemandSignalItemId;
            request.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            request.capacityMoveRequestId = capacityMoveRequestId;
            request.region = region;
            request.availabilityDomain = availabilityDomain;
            request.timeSuppliedFrom = timeSuppliedFrom;
            request.timeSuppliedTo = timeSuppliedTo;
            request.limit = limit;
            request.page = page;
            request.sortOrder = sortOrder;
            request.sortBy = sortBy;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListOccmDemandSignalDeliveryResourcesRequest(compartmentId, occmDemandSignalId,
            // occmDemandSignalItemId, occmDemandSignalDeliveryId, capacityMoveRequestId, region,
            // availabilityDomain, timeSuppliedFrom, timeSuppliedTo, limit, page, sortOrder, sortBy,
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
                .compartmentId(compartmentId)
                .occmDemandSignalId(occmDemandSignalId)
                .occmDemandSignalItemId(occmDemandSignalItemId)
                .occmDemandSignalDeliveryId(occmDemandSignalDeliveryId)
                .capacityMoveRequestId(capacityMoveRequestId)
                .region(region)
                .availabilityDomain(availabilityDomain)
                .timeSuppliedFrom(timeSuppliedFrom)
                .timeSuppliedTo(timeSuppliedTo)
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
        sb.append(",capacityMoveRequestId=").append(String.valueOf(this.capacityMoveRequestId));
        sb.append(",region=").append(String.valueOf(this.region));
        sb.append(",availabilityDomain=").append(String.valueOf(this.availabilityDomain));
        sb.append(",timeSuppliedFrom=").append(String.valueOf(this.timeSuppliedFrom));
        sb.append(",timeSuppliedTo=").append(String.valueOf(this.timeSuppliedTo));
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
        if (!(o instanceof ListOccmDemandSignalDeliveryResourcesRequest)) {
            return false;
        }

        ListOccmDemandSignalDeliveryResourcesRequest other =
                (ListOccmDemandSignalDeliveryResourcesRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.occmDemandSignalId, other.occmDemandSignalId)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemId, other.occmDemandSignalItemId)
                && java.util.Objects.equals(
                        this.occmDemandSignalDeliveryId, other.occmDemandSignalDeliveryId)
                && java.util.Objects.equals(this.capacityMoveRequestId, other.capacityMoveRequestId)
                && java.util.Objects.equals(this.region, other.region)
                && java.util.Objects.equals(this.availabilityDomain, other.availabilityDomain)
                && java.util.Objects.equals(this.timeSuppliedFrom, other.timeSuppliedFrom)
                && java.util.Objects.equals(this.timeSuppliedTo, other.timeSuppliedTo)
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
                        + (this.capacityMoveRequestId == null
                                ? 43
                                : this.capacityMoveRequestId.hashCode());
        result = (result * PRIME) + (this.region == null ? 43 : this.region.hashCode());
        result =
                (result * PRIME)
                        + (this.availabilityDomain == null
                                ? 43
                                : this.availabilityDomain.hashCode());
        result =
                (result * PRIME)
                        + (this.timeSuppliedFrom == null ? 43 : this.timeSuppliedFrom.hashCode());
        result =
                (result * PRIME)
                        + (this.timeSuppliedTo == null ? 43 : this.timeSuppliedTo.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
