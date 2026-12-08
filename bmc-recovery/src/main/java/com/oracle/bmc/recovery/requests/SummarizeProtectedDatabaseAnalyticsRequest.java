/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.recovery.requests;

import com.oracle.bmc.recovery.model.*;
/**
 * <b>Example: </b>Click <a
 * href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/recovery/SummarizeProtectedDatabaseAnalyticsExample.java.html"
 * target="_blank" rel="noopener noreferrer">here</a> to see how to use
 * SummarizeProtectedDatabaseAnalyticsRequest.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210216")
public class SummarizeProtectedDatabaseAnalyticsRequest
        extends com.oracle.bmc.requests.BmcRequest<java.lang.Void> {

    /** The compartment OCID. */
    private String compartmentId;

    /** The compartment OCID. */
    public String getCompartmentId() {
        return compartmentId;
    }
    /**
     * The dimension used to return the aggregated metrics for the protected database.
     *
     * <p>You can group the metrics by the protected database health status ({@code health}), the
     * real-time data protection status ({@code isRedoLogsEnabled}), the associated protection
     * policy ({@code protectionPolicyId}), and the life cycle state ({@code lifecycleState}).
     *
     * <p>If you skip the {@code groupBy} parameter value, then the API returns a single aggregated
     * value per metric, without grouping. For example, for the {@code COUNT} metric, it returns the
     * count of protected databases in the specified compartment.
     */
    private java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsGroupBy> groupBy;

    /**
     * The dimension used to return the aggregated metrics for the protected database.
     *
     * <p>You can group the metrics by the protected database health status ({@code health}), the
     * real-time data protection status ({@code isRedoLogsEnabled}), the associated protection
     * policy ({@code protectionPolicyId}), and the life cycle state ({@code lifecycleState}).
     *
     * <p>If you skip the {@code groupBy} parameter value, then the API returns a single aggregated
     * value per metric, without grouping. For example, for the {@code COUNT} metric, it returns the
     * count of protected databases in the specified compartment.
     */
    public java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsGroupBy>
            getGroupBy() {
        return groupBy;
    }
    /**
     * The protected database metric. You can specify either one or both of these metric names.
     *
     * <p>Allowed values are: - {@code COUNT} - {@code BACKUP_SPACE_USED_IN_GBS}
     */
    private java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsMetric>
            metricName;

    /**
     * The protected database metric. You can specify either one or both of these metric names.
     *
     * <p>Allowed values are: - {@code COUNT} - {@code BACKUP_SPACE_USED_IN_GBS}
     */
    public java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsMetric>
            getMetricName() {
        return metricName;
    }
    /**
     * Indicates whether to include protected databases in the {@code Deleted} lifecycle state in
     * the analytics aggregation.
     *
     * <p>If set to {@code true}, deleted protected databases are included. If set to {@code false},
     * deleted protected databases are excluded.
     */
    private Boolean shouldIncludeDeleted;

    /**
     * Indicates whether to include protected databases in the {@code Deleted} lifecycle state in
     * the analytics aggregation.
     *
     * <p>If set to {@code true}, deleted protected databases are included. If set to {@code false},
     * deleted protected databases are excluded.
     */
    public Boolean getShouldIncludeDeleted() {
        return shouldIncludeDeleted;
    }
    /**
     * The page token representing the page at which to start retrieving results. This is usually
     * retrieved from a previous list call.
     */
    private String page;

    /**
     * The page token representing the page at which to start retrieving results. This is usually
     * retrieved from a previous list call.
     */
    public String getPage() {
        return page;
    }
    /** Unique identifier for the request. */
    private String opcRequestId;

    /** Unique identifier for the request. */
    public String getOpcRequestId() {
        return opcRequestId;
    }

    public static class Builder
            implements com.oracle.bmc.requests.BmcRequest.Builder<
                    SummarizeProtectedDatabaseAnalyticsRequest, java.lang.Void> {
        private com.oracle.bmc.http.client.RequestInterceptor invocationCallback = null;
        private com.oracle.bmc.retrier.RetryConfiguration retryConfiguration = null;

        /** The compartment OCID. */
        private String compartmentId = null;

        /**
         * The compartment OCID.
         *
         * @param compartmentId the value to set
         * @return this builder instance
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            return this;
        }

        /**
         * The dimension used to return the aggregated metrics for the protected database.
         *
         * <p>You can group the metrics by the protected database health status ({@code health}),
         * the real-time data protection status ({@code isRedoLogsEnabled}), the associated
         * protection policy ({@code protectionPolicyId}), and the life cycle state ({@code
         * lifecycleState}).
         *
         * <p>If you skip the {@code groupBy} parameter value, then the API returns a single
         * aggregated value per metric, without grouping. For example, for the {@code COUNT} metric,
         * it returns the count of protected databases in the specified compartment.
         */
        private java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsGroupBy>
                groupBy = null;

        /**
         * The dimension used to return the aggregated metrics for the protected database.
         *
         * <p>You can group the metrics by the protected database health status ({@code health}),
         * the real-time data protection status ({@code isRedoLogsEnabled}), the associated
         * protection policy ({@code protectionPolicyId}), and the life cycle state ({@code
         * lifecycleState}).
         *
         * <p>If you skip the {@code groupBy} parameter value, then the API returns a single
         * aggregated value per metric, without grouping. For example, for the {@code COUNT} metric,
         * it returns the count of protected databases in the specified compartment.
         *
         * @param groupBy the value to set
         * @return this builder instance
         */
        public Builder groupBy(
                java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsGroupBy>
                        groupBy) {
            this.groupBy = groupBy;
            return this;
        }

        /**
         * Singular setter. The dimension used to return the aggregated metrics for the protected
         * database.
         *
         * <p>You can group the metrics by the protected database health status ({@code health}),
         * the real-time data protection status ({@code isRedoLogsEnabled}), the associated
         * protection policy ({@code protectionPolicyId}), and the life cycle state ({@code
         * lifecycleState}).
         *
         * <p>If you skip the {@code groupBy} parameter value, then the API returns a single
         * aggregated value per metric, without grouping. For example, for the {@code COUNT} metric,
         * it returns the count of protected databases in the specified compartment.
         *
         * @param singularValue the singular value to set
         * @return this builder instance
         */
        public Builder groupBy(ProtectedDatabaseAnalyticsGroupBy singularValue) {
            return this.groupBy(java.util.Arrays.asList(singularValue));
        }

        /**
         * The protected database metric. You can specify either one or both of these metric names.
         *
         * <p>Allowed values are: - {@code COUNT} - {@code BACKUP_SPACE_USED_IN_GBS}
         */
        private java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsMetric>
                metricName = null;

        /**
         * The protected database metric. You can specify either one or both of these metric names.
         *
         * <p>Allowed values are: - {@code COUNT} - {@code BACKUP_SPACE_USED_IN_GBS}
         *
         * @param metricName the value to set
         * @return this builder instance
         */
        public Builder metricName(
                java.util.List<com.oracle.bmc.recovery.model.ProtectedDatabaseAnalyticsMetric>
                        metricName) {
            this.metricName = metricName;
            return this;
        }

        /**
         * Singular setter. The protected database metric. You can specify either one or both of
         * these metric names.
         *
         * <p>Allowed values are: - {@code COUNT} - {@code BACKUP_SPACE_USED_IN_GBS}
         *
         * @param singularValue the singular value to set
         * @return this builder instance
         */
        public Builder metricName(ProtectedDatabaseAnalyticsMetric singularValue) {
            return this.metricName(java.util.Arrays.asList(singularValue));
        }

        /**
         * Indicates whether to include protected databases in the {@code Deleted} lifecycle state
         * in the analytics aggregation.
         *
         * <p>If set to {@code true}, deleted protected databases are included. If set to {@code
         * false}, deleted protected databases are excluded.
         */
        private Boolean shouldIncludeDeleted = null;

        /**
         * Indicates whether to include protected databases in the {@code Deleted} lifecycle state
         * in the analytics aggregation.
         *
         * <p>If set to {@code true}, deleted protected databases are included. If set to {@code
         * false}, deleted protected databases are excluded.
         *
         * @param shouldIncludeDeleted the value to set
         * @return this builder instance
         */
        public Builder shouldIncludeDeleted(Boolean shouldIncludeDeleted) {
            this.shouldIncludeDeleted = shouldIncludeDeleted;
            return this;
        }

        /**
         * The page token representing the page at which to start retrieving results. This is
         * usually retrieved from a previous list call.
         */
        private String page = null;

        /**
         * The page token representing the page at which to start retrieving results. This is
         * usually retrieved from a previous list call.
         *
         * @param page the value to set
         * @return this builder instance
         */
        public Builder page(String page) {
            this.page = page;
            return this;
        }

        /** Unique identifier for the request. */
        private String opcRequestId = null;

        /**
         * Unique identifier for the request.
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
        public Builder copy(SummarizeProtectedDatabaseAnalyticsRequest o) {
            compartmentId(o.getCompartmentId());
            groupBy(o.getGroupBy());
            metricName(o.getMetricName());
            shouldIncludeDeleted(o.getShouldIncludeDeleted());
            page(o.getPage());
            opcRequestId(o.getOpcRequestId());
            invocationCallback(o.getInvocationCallback());
            retryConfiguration(o.getRetryConfiguration());
            return this;
        }

        /**
         * Build the instance of SummarizeProtectedDatabaseAnalyticsRequest as configured by this
         * builder
         *
         * <p>Note that this method takes calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#buildWithoutInvocationCallback} does not.
         *
         * <p>This is the preferred method to build an instance.
         *
         * @return instance of SummarizeProtectedDatabaseAnalyticsRequest
         */
        public SummarizeProtectedDatabaseAnalyticsRequest build() {
            SummarizeProtectedDatabaseAnalyticsRequest request = buildWithoutInvocationCallback();
            request.setInvocationCallback(invocationCallback);
            request.setRetryConfiguration(retryConfiguration);
            return request;
        }

        /**
         * Build the instance of SummarizeProtectedDatabaseAnalyticsRequest as configured by this
         * builder
         *
         * <p>Note that this method does not take calls to {@link
         * Builder#invocationCallback(com.oracle.bmc.http.client.RequestInterceptor)} into account,
         * while the method {@link Builder#build} does
         *
         * @return instance of SummarizeProtectedDatabaseAnalyticsRequest
         */
        public SummarizeProtectedDatabaseAnalyticsRequest buildWithoutInvocationCallback() {
            SummarizeProtectedDatabaseAnalyticsRequest request =
                    new SummarizeProtectedDatabaseAnalyticsRequest();
            request.compartmentId = compartmentId;
            request.groupBy = groupBy;
            request.metricName = metricName;
            request.shouldIncludeDeleted = shouldIncludeDeleted;
            request.page = page;
            request.opcRequestId = opcRequestId;
            return request;
            // new SummarizeProtectedDatabaseAnalyticsRequest(compartmentId, groupBy, metricName,
            // shouldIncludeDeleted, page, opcRequestId);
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
                .groupBy(groupBy)
                .metricName(metricName)
                .shouldIncludeDeleted(shouldIncludeDeleted)
                .page(page)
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
        sb.append(",groupBy=").append(String.valueOf(this.groupBy));
        sb.append(",metricName=").append(String.valueOf(this.metricName));
        sb.append(",shouldIncludeDeleted=").append(String.valueOf(this.shouldIncludeDeleted));
        sb.append(",page=").append(String.valueOf(this.page));
        sb.append(",opcRequestId=").append(String.valueOf(this.opcRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SummarizeProtectedDatabaseAnalyticsRequest)) {
            return false;
        }

        SummarizeProtectedDatabaseAnalyticsRequest other =
                (SummarizeProtectedDatabaseAnalyticsRequest) o;
        return super.equals(o)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.groupBy, other.groupBy)
                && java.util.Objects.equals(this.metricName, other.metricName)
                && java.util.Objects.equals(this.shouldIncludeDeleted, other.shouldIncludeDeleted)
                && java.util.Objects.equals(this.page, other.page)
                && java.util.Objects.equals(this.opcRequestId, other.opcRequestId);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result = (result * PRIME) + (this.groupBy == null ? 43 : this.groupBy.hashCode());
        result = (result * PRIME) + (this.metricName == null ? 43 : this.metricName.hashCode());
        result =
                (result * PRIME)
                        + (this.shouldIncludeDeleted == null
                                ? 43
                                : this.shouldIncludeDeleted.hashCode());
        result = (result * PRIME) + (this.page == null ? 43 : this.page.hashCode());
        result = (result * PRIME) + (this.opcRequestId == null ? 43 : this.opcRequestId.hashCode());
        return result;
    }
}
