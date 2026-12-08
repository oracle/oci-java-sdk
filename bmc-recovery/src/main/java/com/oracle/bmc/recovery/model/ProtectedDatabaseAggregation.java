/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.recovery.model;

/**
 * The aggregated metrics for a protected database based on the specified {@code groupBy}
 * dimensions. For example: {@code { "dimensions": { "health": "PROTECTED", "isRedoLogsEnabled":
 * "true" }, "metricName": "count", "value": 14 } } In this example, the requested {@code groupBy}
 * dimension is [{@code health}, {@code isRedoLogsEnabled}]. The API returns aggregated metrics for
 * multiple protected databases each with a unique combination of {@code health} and {@code
 * isRedoLogsEnabled} values. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210216")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ProtectedDatabaseAggregation.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ProtectedDatabaseAggregation
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"dimensions", "metricName", "value", "metadata"})
    public ProtectedDatabaseAggregation(
            java.util.Map<String, String> dimensions,
            ProtectedDatabaseAnalyticsMetric metricName,
            Double value,
            ProtectedDatabaseAnalyticsMetadata metadata) {
        super();
        this.dimensions = dimensions;
        this.metricName = metricName;
        this.value = value;
        this.metadata = metadata;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * A key value pair that maps the requested {@code groupBy} dimensions and values. For
         * example: {@code { "health" : "PROTECTED", "isRedoLogsEnabled": "true" } }
         *
         * <p>A dimension defines the protected database group properties for which the API returns
         * aggregated metrics. Note: Protected database metrics can be grouped by the protected
         * database health status ({@code health}), the real-time data protection status ({@code
         * isRedoLogsEnabled}), the associated protection policy ({@code protectionPolicyId}), and
         * the life cycle state ({@code lifecycleState}).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("dimensions")
        private java.util.Map<String, String> dimensions;

        /**
         * A key value pair that maps the requested {@code groupBy} dimensions and values. For
         * example: {@code { "health" : "PROTECTED", "isRedoLogsEnabled": "true" } }
         *
         * <p>A dimension defines the protected database group properties for which the API returns
         * aggregated metrics. Note: Protected database metrics can be grouped by the protected
         * database health status ({@code health}), the real-time data protection status ({@code
         * isRedoLogsEnabled}), the associated protection policy ({@code protectionPolicyId}), and
         * the life cycle state ({@code lifecycleState}).
         *
         * @param dimensions the value to set
         * @return this builder
         */
        public Builder dimensions(java.util.Map<String, String> dimensions) {
            this.dimensions = dimensions;
            this.__explicitlySet__.add("dimensions");
            return this;
        }
        /**
         * The name of the protected database metric. The {@code metricName} parameter defaults to
         * {@code COUNT} which indicates the total number of protected databases that qualify for
         * the respective dimension. {@code BACKUP_SPACE_USED_IN_GBS} indicates the total storage
         * space (in GB) used by protected databases that qualify for the respective dimension.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("metricName")
        private ProtectedDatabaseAnalyticsMetric metricName;

        /**
         * The name of the protected database metric. The {@code metricName} parameter defaults to
         * {@code COUNT} which indicates the total number of protected databases that qualify for
         * the respective dimension. {@code BACKUP_SPACE_USED_IN_GBS} indicates the total storage
         * space (in GB) used by protected databases that qualify for the respective dimension.
         *
         * @param metricName the value to set
         * @return this builder
         */
        public Builder metricName(ProtectedDatabaseAnalyticsMetric metricName) {
            this.metricName = metricName;
            this.__explicitlySet__.add("metricName");
            return this;
        }
        /** The aggregated value of the requested metricName. */
        @com.fasterxml.jackson.annotation.JsonProperty("value")
        private Double value;

        /**
         * The aggregated value of the requested metricName.
         *
         * @param value the value to set
         * @return this builder
         */
        public Builder value(Double value) {
            this.value = value;
            this.__explicitlySet__.add("value");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("metadata")
        private ProtectedDatabaseAnalyticsMetadata metadata;

        public Builder metadata(ProtectedDatabaseAnalyticsMetadata metadata) {
            this.metadata = metadata;
            this.__explicitlySet__.add("metadata");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ProtectedDatabaseAggregation build() {
            ProtectedDatabaseAggregation model =
                    new ProtectedDatabaseAggregation(
                            this.dimensions, this.metricName, this.value, this.metadata);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ProtectedDatabaseAggregation model) {
            if (model.wasPropertyExplicitlySet("dimensions")) {
                this.dimensions(model.getDimensions());
            }
            if (model.wasPropertyExplicitlySet("metricName")) {
                this.metricName(model.getMetricName());
            }
            if (model.wasPropertyExplicitlySet("value")) {
                this.value(model.getValue());
            }
            if (model.wasPropertyExplicitlySet("metadata")) {
                this.metadata(model.getMetadata());
            }
            return this;
        }
    }

    /** Create a new builder. */
    public static Builder builder() {
        return new Builder();
    }

    public Builder toBuilder() {
        return new Builder().copy(this);
    }

    /**
     * A key value pair that maps the requested {@code groupBy} dimensions and values. For example:
     * {@code { "health" : "PROTECTED", "isRedoLogsEnabled": "true" } }
     *
     * <p>A dimension defines the protected database group properties for which the API returns
     * aggregated metrics. Note: Protected database metrics can be grouped by the protected database
     * health status ({@code health}), the real-time data protection status ({@code
     * isRedoLogsEnabled}), the associated protection policy ({@code protectionPolicyId}), and the
     * life cycle state ({@code lifecycleState}).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("dimensions")
    private final java.util.Map<String, String> dimensions;

    /**
     * A key value pair that maps the requested {@code groupBy} dimensions and values. For example:
     * {@code { "health" : "PROTECTED", "isRedoLogsEnabled": "true" } }
     *
     * <p>A dimension defines the protected database group properties for which the API returns
     * aggregated metrics. Note: Protected database metrics can be grouped by the protected database
     * health status ({@code health}), the real-time data protection status ({@code
     * isRedoLogsEnabled}), the associated protection policy ({@code protectionPolicyId}), and the
     * life cycle state ({@code lifecycleState}).
     *
     * @return the value
     */
    public java.util.Map<String, String> getDimensions() {
        return dimensions;
    }

    /**
     * The name of the protected database metric. The {@code metricName} parameter defaults to
     * {@code COUNT} which indicates the total number of protected databases that qualify for the
     * respective dimension. {@code BACKUP_SPACE_USED_IN_GBS} indicates the total storage space (in
     * GB) used by protected databases that qualify for the respective dimension.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("metricName")
    private final ProtectedDatabaseAnalyticsMetric metricName;

    /**
     * The name of the protected database metric. The {@code metricName} parameter defaults to
     * {@code COUNT} which indicates the total number of protected databases that qualify for the
     * respective dimension. {@code BACKUP_SPACE_USED_IN_GBS} indicates the total storage space (in
     * GB) used by protected databases that qualify for the respective dimension.
     *
     * @return the value
     */
    public ProtectedDatabaseAnalyticsMetric getMetricName() {
        return metricName;
    }

    /** The aggregated value of the requested metricName. */
    @com.fasterxml.jackson.annotation.JsonProperty("value")
    private final Double value;

    /**
     * The aggregated value of the requested metricName.
     *
     * @return the value
     */
    public Double getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("metadata")
    private final ProtectedDatabaseAnalyticsMetadata metadata;

    public ProtectedDatabaseAnalyticsMetadata getMetadata() {
        return metadata;
    }

    @Override
    public String toString() {
        return this.toString(true);
    }

    /**
     * Return a string representation of the object.
     *
     * @param includeByteArrayContents true to include the full contents of byte arrays
     * @return string representation
     */
    public String toString(boolean includeByteArrayContents) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append("ProtectedDatabaseAggregation(");
        sb.append("super=").append(super.toString());
        sb.append("dimensions=").append(String.valueOf(this.dimensions));
        sb.append(", metricName=").append(String.valueOf(this.metricName));
        sb.append(", value=").append(String.valueOf(this.value));
        sb.append(", metadata=").append(String.valueOf(this.metadata));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProtectedDatabaseAggregation)) {
            return false;
        }

        ProtectedDatabaseAggregation other = (ProtectedDatabaseAggregation) o;
        return java.util.Objects.equals(this.dimensions, other.dimensions)
                && java.util.Objects.equals(this.metricName, other.metricName)
                && java.util.Objects.equals(this.value, other.value)
                && java.util.Objects.equals(this.metadata, other.metadata)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.dimensions == null ? 43 : this.dimensions.hashCode());
        result = (result * PRIME) + (this.metricName == null ? 43 : this.metricName.hashCode());
        result = (result * PRIME) + (this.value == null ? 43 : this.value.hashCode());
        result = (result * PRIME) + (this.metadata == null ? 43 : this.metadata.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
