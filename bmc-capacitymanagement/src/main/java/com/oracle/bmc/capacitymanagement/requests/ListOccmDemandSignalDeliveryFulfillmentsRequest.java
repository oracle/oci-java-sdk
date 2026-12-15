/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.requests;

import com.oracle.bmc.capacitymanagement.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryFulfillmentsExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * ListOccmDemandSignalDeliveryFulfillmentsRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class ListOccmDemandSignalDeliveryFulfillmentsRequest
        extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

    /**
     * The owning compartment or tenancy OCID. Required unless occmDemandSignalDeliveryId is
     * supplied. For an ID-only lookup, resolve and authorize the saved owning compartment
     * internally using DELIVERY_INSPECT; the caller does not need DELIVERY_READ. Other filters do
     * not replace this scope requirement. When both parameters are supplied, the resource must
     * belong to this compartment.
     */
    private String compartmentId;

    /**
     * The owning compartment or tenancy OCID. Required unless occmDemandSignalDeliveryId is
     * supplied. For an ID-only lookup, resolve and authorize the saved owning compartment
     * internally using DELIVERY_INSPECT; the caller does not need DELIVERY_READ. Other filters do
     * not replace this scope requirement. When both parameters are supplied, the resource must
     * belong to this compartment.
     */
    public String getCompartmentId() {
        return compartmentId;
    }
    /** Filter by the exact saved demand signal version OCID. */
    private String occmDemandSignalId;

    /** Filter by the exact saved demand signal version OCID. */
    public String getOccmDemandSignalId() {
        return occmDemandSignalId;
    }
    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    private String occmDemandSignalItemId;

    /** A query parameter to filter the list of demand signal items based on it's OCID. */
    public String getOccmDemandSignalItemId() {
        return occmDemandSignalItemId;
    }
    /** Filter by the exact saved demand signal delivery OCID. */
    private String occmDemandSignalDeliveryId;

    /** Filter by the exact saved demand signal delivery OCID. */
    public String getOccmDemandSignalDeliveryId() {
        return occmDemandSignalDeliveryId;
    }
    /**
     * Filter by the current fulfillment status. Unknown status matches only when this filter is
     * omitted.
     */
    private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalFulfillmentStatus status;

    /**
     * Filter by the current fulfillment status. Unknown status matches only when this filter is
     * omitted.
     */
    public com.oracle.bmc.capacitymanagement.model.OccmDemandSignalFulfillmentStatus getStatus() {
        return status;
    }
    /**
     * Include commitments on or after this inclusive UTC calendar date (YYYY-MM-DD). Compare
     * against the latest saved delivery timeDelivered. Either bound may be omitted; when both are
     * supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match when at
     * least one nondeleted delivery is within the complete range; returned item quantities still
     * cover all deliveries. Unknown or invalid saved dates do not match an active date filter.
     * Delivery lists compare the selected delivery's date.
     */
    private String ociCommittedDateFrom;

    /**
     * Include commitments on or after this inclusive UTC calendar date (YYYY-MM-DD). Compare
     * against the latest saved delivery timeDelivered. Either bound may be omitted; when both are
     * supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match when at
     * least one nondeleted delivery is within the complete range; returned item quantities still
     * cover all deliveries. Unknown or invalid saved dates do not match an active date filter.
     * Delivery lists compare the selected delivery's date.
     */
    public String getOciCommittedDateFrom() {
        return ociCommittedDateFrom;
    }
    /**
     * Include commitments on or before this inclusive UTC calendar date (YYYY-MM-DD). Compare
     * against the latest saved delivery timeDelivered. Either bound may be omitted; when both are
     * supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match when at
     * least one nondeleted delivery is within the complete range; returned item quantities still
     * cover all deliveries. Unknown or invalid saved dates do not match an active date filter.
     * Delivery lists compare the selected delivery's date.
     */
    private String ociCommittedDateTo;

    /**
     * Include commitments on or before this inclusive UTC calendar date (YYYY-MM-DD). Compare
     * against the latest saved delivery timeDelivered. Either bound may be omitted; when both are
     * supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match when at
     * least one nondeleted delivery is within the complete range; returned item quantities still
     * cover all deliveries. Unknown or invalid saved dates do not match an active date filter.
     * Delivery lists compare the selected delivery's date.
     */
    public String getOciCommittedDateTo() {
        return ociCommittedDateTo;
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
     * Sort by the selected resource OCID or a fulfillment quantity. Quantity sorts use numeric
     * order, place unknown values last for ASC and DESC, and break ties by resource OCID ascending.
     * Quantity sorts calculate the full matching result on each page; prefer ID sorting for lower
     * latency. The default sort order is DESC.
     */
    private SortBy sortBy;

    /**
     * Sort by the selected resource OCID or a fulfillment quantity. Quantity sorts use numeric
     * order, place unknown values last for ASC and DESC, and break ties by resource OCID ascending.
     * Quantity sorts calculate the full matching result on each page; prefer ID sorting for lower
     * latency. The default sort order is DESC.
     */
    public enum SortBy implements com.oracle.bmc.http.internal.BmcEnum {
        DemandSignalDeliveryId("demandSignalDeliveryId"),
        OciCommittedQuantity("ociCommittedQuantity"),
        RequestableQuantity("requestableQuantity"),
        PendingSupplyQuantity("pendingSupplyQuantity"),
        SuppliedQuantity("suppliedQuantity"),
        RemainingQuantity("remainingQuantity"),
        DelayedQuantity("delayedQuantity"),
        OverdueQuantity("overdueQuantity"),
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
     * Sort by the selected resource OCID or a fulfillment quantity. Quantity sorts use numeric
     * order, place unknown values last for ASC and DESC, and break ties by resource OCID ascending.
     * Quantity sorts calculate the full matching result on each page; prefer ID sorting for lower
     * latency. The default sort order is DESC.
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
                    ListOccmDemandSignalDeliveryFulfillmentsRequest, java.lang.Void> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /**
         * The owning compartment or tenancy OCID. Required unless occmDemandSignalDeliveryId is
         * supplied. For an ID-only lookup, resolve and authorize the saved owning compartment
         * internally using DELIVERY_INSPECT; the caller does not need DELIVERY_READ. Other filters
         * do not replace this scope requirement. When both parameters are supplied, the resource
         * must belong to this compartment.
         */
        private String compartmentId = null;

        /**
         * The owning compartment or tenancy OCID. Required unless occmDemandSignalDeliveryId is
         * supplied. For an ID-only lookup, resolve and authorize the saved owning compartment
         * internally using DELIVERY_INSPECT; the caller does not need DELIVERY_READ. Other filters
         * do not replace this scope requirement. When both parameters are supplied, the resource
         * must belong to this compartment.
         *
         * @param compartmentId the value to set
         * @return this builder instance
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            return this;
        }

        /** Filter by the exact saved demand signal version OCID. */
        private String occmDemandSignalId = null;

        /**
         * Filter by the exact saved demand signal version OCID.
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

        /** Filter by the exact saved demand signal delivery OCID. */
        private String occmDemandSignalDeliveryId = null;

        /**
         * Filter by the exact saved demand signal delivery OCID.
         *
         * @param occmDemandSignalDeliveryId the value to set
         * @return this builder instance
         */
        public Builder occmDemandSignalDeliveryId(String occmDemandSignalDeliveryId) {
            this.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            return this;
        }

        /**
         * Filter by the current fulfillment status. Unknown status matches only when this filter is
         * omitted.
         */
        private com.oracle.bmc.capacitymanagement.model.OccmDemandSignalFulfillmentStatus status =
                null;

        /**
         * Filter by the current fulfillment status. Unknown status matches only when this filter is
         * omitted.
         *
         * @param status the value to set
         * @return this builder instance
         */
        public Builder status(
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalFulfillmentStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Include commitments on or after this inclusive UTC calendar date (YYYY-MM-DD). Compare
         * against the latest saved delivery timeDelivered. Either bound may be omitted; when both
         * are supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match
         * when at least one nondeleted delivery is within the complete range; returned item
         * quantities still cover all deliveries. Unknown or invalid saved dates do not match an
         * active date filter. Delivery lists compare the selected delivery's date.
         */
        private String ociCommittedDateFrom = null;

        /**
         * Include commitments on or after this inclusive UTC calendar date (YYYY-MM-DD). Compare
         * against the latest saved delivery timeDelivered. Either bound may be omitted; when both
         * are supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match
         * when at least one nondeleted delivery is within the complete range; returned item
         * quantities still cover all deliveries. Unknown or invalid saved dates do not match an
         * active date filter. Delivery lists compare the selected delivery's date.
         *
         * @param ociCommittedDateFrom the value to set
         * @return this builder instance
         */
        public Builder ociCommittedDateFrom(String ociCommittedDateFrom) {
            this.ociCommittedDateFrom = ociCommittedDateFrom;
            return this;
        }

        /**
         * Include commitments on or before this inclusive UTC calendar date (YYYY-MM-DD). Compare
         * against the latest saved delivery timeDelivered. Either bound may be omitted; when both
         * are supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match
         * when at least one nondeleted delivery is within the complete range; returned item
         * quantities still cover all deliveries. Unknown or invalid saved dates do not match an
         * active date filter. Delivery lists compare the selected delivery's date.
         */
        private String ociCommittedDateTo = null;

        /**
         * Include commitments on or before this inclusive UTC calendar date (YYYY-MM-DD). Compare
         * against the latest saved delivery timeDelivered. Either bound may be omitted; when both
         * are supplied, ociCommittedDateFrom must not be after ociCommittedDateTo. Item lists match
         * when at least one nondeleted delivery is within the complete range; returned item
         * quantities still cover all deliveries. Unknown or invalid saved dates do not match an
         * active date filter. Delivery lists compare the selected delivery's date.
         *
         * @param ociCommittedDateTo the value to set
         * @return this builder instance
         */
        public Builder ociCommittedDateTo(String ociCommittedDateTo) {
            this.ociCommittedDateTo = ociCommittedDateTo;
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
         * Sort by the selected resource OCID or a fulfillment quantity. Quantity sorts use numeric
         * order, place unknown values last for ASC and DESC, and break ties by resource OCID
         * ascending. Quantity sorts calculate the full matching result on each page; prefer ID
         * sorting for lower latency. The default sort order is DESC.
         */
        private SortBy sortBy = null;

        /**
         * Sort by the selected resource OCID or a fulfillment quantity. Quantity sorts use numeric
         * order, place unknown values last for ASC and DESC, and break ties by resource OCID
         * ascending. Quantity sorts calculate the full matching result on each page; prefer ID
         * sorting for lower latency. The default sort order is DESC.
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
        public Builder copy(ListOccmDemandSignalDeliveryFulfillmentsRequest o) {
            compartmentId(o.getCompartmentId());
            occmDemandSignalId(o.getOccmDemandSignalId());
            occmDemandSignalItemId(o.getOccmDemandSignalItemId());
            occmDemandSignalDeliveryId(o.getOccmDemandSignalDeliveryId());
            status(o.getStatus());
            ociCommittedDateFrom(o.getOciCommittedDateFrom());
            ociCommittedDateTo(o.getOciCommittedDateTo());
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
         * Build the instance of ListOccmDemandSignalDeliveryFulfillmentsRequest as configured by
         * this builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of ListOccmDemandSignalDeliveryFulfillmentsRequest
         */
        public ListOccmDemandSignalDeliveryFulfillmentsRequest build() {
            ListOccmDemandSignalDeliveryFulfillmentsRequest request =
                    buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of ListOccmDemandSignalDeliveryFulfillmentsRequest as configured by
         * this builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of ListOccmDemandSignalDeliveryFulfillmentsRequest
         */
        public ListOccmDemandSignalDeliveryFulfillmentsRequest buildWithoutInvocationCallback() {
            ListOccmDemandSignalDeliveryFulfillmentsRequest request =
                    new ListOccmDemandSignalDeliveryFulfillmentsRequest();
            request.compartmentId = compartmentId;
            request.occmDemandSignalId = occmDemandSignalId;
            request.occmDemandSignalItemId = occmDemandSignalItemId;
            request.occmDemandSignalDeliveryId = occmDemandSignalDeliveryId;
            request.status = status;
            request.ociCommittedDateFrom = ociCommittedDateFrom;
            request.ociCommittedDateTo = ociCommittedDateTo;
            request.limit = limit;
            request.page = page;
            request.sortOrder = sortOrder;
            request.sortBy = sortBy;
            request.opcRequestId = opcRequestId;
            return request;
            // new ListOccmDemandSignalDeliveryFulfillmentsRequest(compartmentId,
            // occmDemandSignalId, occmDemandSignalItemId, occmDemandSignalDeliveryId, status,
            // ociCommittedDateFrom, ociCommittedDateTo, limit, page, sortOrder, sortBy,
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
                .status(status)
                .ociCommittedDateFrom(ociCommittedDateFrom)
                .ociCommittedDateTo(ociCommittedDateTo)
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
        sb.append(",status=").append(String.valueOf(this.status));
        sb.append(",ociCommittedDateFrom=").append(String.valueOf(this.ociCommittedDateFrom));
        sb.append(",ociCommittedDateTo=").append(String.valueOf(this.ociCommittedDateTo));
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
        if (!(o instanceof ListOccmDemandSignalDeliveryFulfillmentsRequest)) {
            return false;
        }

        ListOccmDemandSignalDeliveryFulfillmentsRequest other =
                (ListOccmDemandSignalDeliveryFulfillmentsRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.occmDemandSignalId, other.occmDemandSignalId)
                && java.util.Objects.equals(
                        this.occmDemandSignalItemId, other.occmDemandSignalItemId)
                && java.util.Objects.equals(
                        this.occmDemandSignalDeliveryId, other.occmDemandSignalDeliveryId)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.ociCommittedDateFrom, other.ociCommittedDateFrom)
                && java.util.Objects.equals(this.ociCommittedDateTo, other.ociCommittedDateTo)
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
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result =
                (result * PRIME)
                        + (this.ociCommittedDateFrom == null
                                ? 43
                                : this.ociCommittedDateFrom.hashCode());
        result =
                (result * PRIME)
                        + (this.ociCommittedDateTo == null
                                ? 43
                                : this.ociCommittedDateTo.hashCode());
        result = (result * PRIME) + (this.limit == null ? 43 : this.limit.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.sortOrder == null ? 43 : this.sortOrder.hashCode());
        result = (result * PRIME) + (this.sortBy == null ? 43 : this.sortBy.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
