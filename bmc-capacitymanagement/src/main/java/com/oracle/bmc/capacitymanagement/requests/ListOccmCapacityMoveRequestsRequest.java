/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmCapacityMoveRequestsExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * ListOccmCapacityMoveRequestsRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class ListOccmCapacityMoveRequestsRequest
        extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

    /**
     * The OCID of the compartment or tenancy in which movement requests are to be listed. Required
     * unless capacityMoveRequestId is supplied. For an ID-only lookup, authorization uses the
     * request's saved owning compartment. When both filters are supplied, the request must belong
     * to the specified compartment.
     */
    private String compartmentId;

    /**
     * The OCID of the compartment or tenancy in which movement requests are to be listed. Required
     * unless capacityMoveRequestId is supplied. For an ID-only lookup, authorization uses the
     * request's saved owning compartment. When both filters are supplied, the request must belong
     * to the specified compartment.
     */
    public String getCompartmentId() {
        return compartmentId;
    }
    /** Filter by the saved capacity movement request identifier. */
    private String capacityMoveRequestId;

    /** Filter by the saved capacity movement request identifier. */
    public String getCapacityMoveRequestId() {
        return capacityMoveRequestId;
    }
    /** Filter by the exact demand signal OCID. */
    private String occmDemandSignalId;

    /** Filter by the exact demand signal OCID. */
    public String getOccmDemandSignalId() {
        return occmDemandSignalId;
    }
    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    private String occmDemandSignalItemId;

    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    public String getOccmDemandSignalItemId() {
        return occmDemandSignalItemId;
    }
    /**
     * Filter by the current capacity movement instruction lifecycle state. Values match
     * OccmCapacityMoveRequestSummary.lifecycleState.
     */
    private LifecycleState lifecycleState;

    /**
     * Filter by the current capacity movement instruction lifecycle state. Values match
     * OccmCapacityMoveRequestSummary.lifecycleState.
     */
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Accepted("ACCEPTED"),
        InProgress("IN_PROGRESS"),
        Succeeded("SUCCEEDED"),
        PartiallySucceeded("PARTIALLY_SUCCEEDED"),
        Failed("FAILED"),
        ;

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                map.put(v.getValue(), v);
            }
        }

        LifecycleState(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static LifecycleState create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            throw new IllegalArgumentException("Invalid LifecycleState: " + key);
        }
    };

    /**
     * Filter by the current capacity movement instruction lifecycle state. Values match
     * OccmCapacityMoveRequestSummary.lifecycleState.
     */
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }
    /**
     * Inclusive lower bound on the original durable movement-request creation time; match
     * timeCreated at or after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only
     * values are invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp
     * or a From bound after To returns 400. Compare timestamp instants before pagination. An
     * unknown timeCreated does not match an explicit bound. Continuation tokens bind both bounds.
     */
    private java.util.Date timeCreatedFrom;

    /**
     * Inclusive lower bound on the original durable movement-request creation time; match
     * timeCreated at or after this instant. Supply an RFC 3339 timestamp with a timezone. Date-only
     * values are invalid. Either bound may be omitted; equal bounds are valid. An invalid timestamp
     * or a From bound after To returns 400. Compare timestamp instants before pagination. An
     * unknown timeCreated does not match an explicit bound. Continuation tokens bind both bounds.
     */
    public java.util.Date getTimeCreatedFrom() {
        return timeCreatedFrom;
    }
    /**
     * Inclusive upper bound on the original durable movement-request creation time; match
     * timeCreated at or before this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * An unknown timeCreated does not match an explicit bound. Continuation tokens bind both
     * bounds.
     */
    private java.util.Date timeCreatedTo;

    /**
     * Inclusive upper bound on the original durable movement-request creation time; match
     * timeCreated at or before this instant. Supply an RFC 3339 timestamp with a timezone.
     * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An invalid
     * timestamp or a From bound after To returns 400. Compare timestamp instants before pagination.
     * An unknown timeCreated does not match an explicit bound. Continuation tokens bind both
     * bounds.
     */
    public java.util.Date getTimeCreatedTo() {
        return timeCreatedTo;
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
    /** Sort by the original record creation time. Equal values use a stable record tie-breaker. */
    private SortBy sortBy;

    /** Sort by the original record creation time. Equal values use a stable record tie-breaker. */
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        TimeCreated("timeCreated"),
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

    /** Sort by the original record creation time. Equal values use a stable record tie-breaker. */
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
                    ListOccmCapacityMoveRequestsRequest, java.lang.Void> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /**
         * The OCID of the compartment or tenancy in which movement requests are to be listed.
         * Required unless capacityMoveRequestId is supplied. For an ID-only lookup, authorization
         * uses the request's saved owning compartment. When both filters are supplied, the request
         * must belong to the specified compartment.
         */
        private String compartmentId = null;

        /**
         * The OCID of the compartment or tenancy in which movement requests are to be listed.
         * Required unless capacityMoveRequestId is supplied. For an ID-only lookup, authorization
         * uses the request's saved owning compartment. When both filters are supplied, the request
         * must belong to the specified compartment.
         *
         * @param compartmentId the value to set
         * @return this builder instance
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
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

        /** Filter by the exact demand signal OCID. */
        private String occmDemandSignalId = null;

        /**
         * Filter by the exact demand signal OCID.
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

        /**
         * Filter by the current capacity movement instruction lifecycle state. Values match
         * OccmCapacityMoveRequestSummary.lifecycleState.
         */
        private LifecycleState lifecycleState = null;

        /**
         * Filter by the current capacity movement instruction lifecycle state. Values match
         * OccmCapacityMoveRequestSummary.lifecycleState.
         *
         * @param lifecycleState the value to set
         * @return this builder instance
         */
        public Builder lifecycleState(LifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            return this;
        }

        /**
         * Inclusive lower bound on the original durable movement-request creation time; match
         * timeCreated at or after this instant. Supply an RFC 3339 timestamp with a timezone.
         * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An
         * invalid timestamp or a From bound after To returns 400. Compare timestamp instants before
         * pagination. An unknown timeCreated does not match an explicit bound. Continuation tokens
         * bind both bounds.
         */
        private java.util.Date timeCreatedFrom = null;

        /**
         * Inclusive lower bound on the original durable movement-request creation time; match
         * timeCreated at or after this instant. Supply an RFC 3339 timestamp with a timezone.
         * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An
         * invalid timestamp or a From bound after To returns 400. Compare timestamp instants before
         * pagination. An unknown timeCreated does not match an explicit bound. Continuation tokens
         * bind both bounds.
         *
         * @param timeCreatedFrom the value to set
         * @return this builder instance
         */
        public Builder timeCreatedFrom(java.util.Date timeCreatedFrom) {
            this.timeCreatedFrom = timeCreatedFrom;
            return this;
        }

        /**
         * Inclusive upper bound on the original durable movement-request creation time; match
         * timeCreated at or before this instant. Supply an RFC 3339 timestamp with a timezone.
         * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An
         * invalid timestamp or a From bound after To returns 400. Compare timestamp instants before
         * pagination. An unknown timeCreated does not match an explicit bound. Continuation tokens
         * bind both bounds.
         */
        private java.util.Date timeCreatedTo = null;

        /**
         * Inclusive upper bound on the original durable movement-request creation time; match
         * timeCreated at or before this instant. Supply an RFC 3339 timestamp with a timezone.
         * Date-only values are invalid. Either bound may be omitted; equal bounds are valid. An
         * invalid timestamp or a From bound after To returns 400. Compare timestamp instants before
         * pagination. An unknown timeCreated does not match an explicit bound. Continuation tokens
         * bind both bounds.
         *
         * @param timeCreatedTo the value to set
         * @return this builder instance
         */
        public Builder timeCreatedTo(java.util.Date timeCreatedTo) {
            this.timeCreatedTo = timeCreatedTo;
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
         * Sort by the original record creation time. Equal values use a stable record tie-breaker.
         */
        private SortBy sortBy = null;

        /**
         * Sort by the original record creation time. Equal values use a stable record tie-breaker.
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
        public Builder copy(ListOccmCapacityMoveRequestsRequest o) {
            compartmentId(o.getCompartmentId());
            capacityMoveRequestId(o.getCapacityMoveRequestId());
            occmDemandSignalId(o.getOccmDemandSignalId());
            occmDemandSignalItemId(o.getOccmDemandSignalItemId());
            lifecycleState(o.getLifecycleState());
            timeCreatedFrom(o.getTimeCreatedFrom());
            timeCreatedTo(o.getTimeCreatedTo());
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
         * Build the instance of ListOccmCapacityMoveRequestsRequest as configured by this builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of ListOccmCapacityMoveRequestsRequest
         */
        public ListOccmCapacityMoveRequestsRequest build() {
            ListOccmCapacityMoveRequestsRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListOccmCapacityMoveRequestsRequest as configured by this builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListOccmCapacityMoveRequestsRequest
         */
        public ListOccmCapacityMoveRequestsRequest buildWithoutInvocationCallback() {
            ListOccmCapacityMoveRequestsRequest request = new ListOccmCapacityMoveRequestsRequest();
            request.compartmentId = compartmentId;
            request.capacityMoveRequestId = capacityMoveRequestId;
            request.occmDemandSignalId = occmDemandSignalId;
            request.occmDemandSignalItemId = occmDemandSignalItemId;
            request.lifecycleState = lifecycleState;
            request.timeCreatedFrom = timeCreatedFrom;
            request.timeCreatedTo = timeCreatedTo;
            request.limit = limit;
            request.page = page;
            request.sortOrder = sortOrder;
            request.sortBy = sortBy;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListOccmCapacityMoveRequestsRequest(compartmentId, capacityMoveRequestId,
            // occmDemandSignalId, occmDemandSignalItemId, lifecycleState, timeCreatedFrom,
            // timeCreatedTo, limit, page, sortOrder, sortBy, opcRequestId);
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
                .capacityMoveRequestId(capacityMoveRequestId)
                .occmDemandSignalId(occmDemandSignalId)
                .occmDemandSignalItemId(occmDemandSignalItemId)
                .lifecycleState(lifecycleState)
                .timeCreatedFrom(timeCreatedFrom)
                .timeCreatedTo(timeCreatedTo)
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
        sb.append(",capacityMoveRequestId=").append(String.valueOf(this.capacityMoveRequestId));
        sb.append(",occmDemandSignalId=").append(String.valueOf(this.occmDemandSignalId));
        sb.append(",occmDemandSignalItemId=").append(String.valueOf(this.occmDemandSignalItemId));
        sb.append(",lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(",timeCreatedFrom=").append(String.valueOf(this.timeCreatedFrom));
        sb.append(",timeCreatedTo=").append(String.valueOf(this.timeCreatedTo));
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
        if (!(o instanceof ListOccmCapacityMoveRequestsRequest)) {
            return false;
        }

        ListOccmCapacityMoveRequestsRequest other = (ListOccmCapacityMoveRequestsRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.capacityMoveRequestId, other.capacityMoveRequestId)
                && java.util.Objects.equals(this.occmDemandSignalId, other.occmDemandSignalId)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemId, other.occmDemandSignalItemId)
                && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
                && java.util.Objects.equals(this.timeCreatedFrom, other.timeCreatedFrom)
                && java.util.Objects.equals(this.timeCreatedTo, other.timeCreatedTo)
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
                        + (this.capacityMoveRequestId == null
                                ? 43
                                : this.capacityMoveRequestId.hashCode());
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
                        + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result =
                (result * PRIME)
                        + (this.timeCreatedFrom == null ? 43 : this.timeCreatedFrom.hashCode());
        result =
                (result * PRIME)
                        + (this.timeCreatedTo == null ? 43 : this.timeCreatedTo.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
