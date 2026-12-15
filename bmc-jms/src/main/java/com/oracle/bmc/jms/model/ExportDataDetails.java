/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/**
 * Details of the request to start data export. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ExportDataDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ExportDataDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "displayName",
        "exportDuration",
        "exportResources",
        "isCrossRegionAcknowledged",
        "targetBucketName",
        "targetBucketNamespace",
        "targetBucketRegion",
        "exportDataFilters"
    })
    public ExportDataDetails(
            String displayName,
            ExportDuration exportDuration,
            ExportResources exportResources,
            Boolean isCrossRegionAcknowledged,
            String targetBucketName,
            String targetBucketNamespace,
            String targetBucketRegion,
            ExportDataFilters exportDataFilters) {
        super();
        this.displayName = displayName;
        this.exportDuration = exportDuration;
        this.exportResources = exportResources;
        this.isCrossRegionAcknowledged = isCrossRegionAcknowledged;
        this.targetBucketName = targetBucketName;
        this.targetBucketNamespace = targetBucketNamespace;
        this.targetBucketRegion = targetBucketRegion;
        this.exportDataFilters = exportDataFilters;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The name of the scheduled data export. */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * The name of the scheduled data export.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /**
         * The duration of data to be exported for fleets. For report type Unhealthy Managed
         * Instances, it indicates the last seen duration.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("exportDuration")
        private ExportDuration exportDuration;

        /**
         * The duration of data to be exported for fleets. For report type Unhealthy Managed
         * Instances, it indicates the last seen duration.
         *
         * @param exportDuration the value to set
         * @return this builder
         */
        public Builder exportDuration(ExportDuration exportDuration) {
            this.exportDuration = exportDuration;
            this.__explicitlySet__.add("exportDuration");
            return this;
        }
        /** Resource to export data associated from the fleets. */
        @com.fasterxml.jackson.annotation.JsonProperty("exportResources")
        private ExportResources exportResources;

        /**
         * Resource to export data associated from the fleets.
         *
         * @param exportResources the value to set
         * @return this builder
         */
        public Builder exportResources(ExportResources exportResources) {
            this.exportResources = exportResources;
            this.__explicitlySet__.add("exportResources");
            return this;
        }
        /** Acknowledgement for cross region target bucket configuration. */
        @com.fasterxml.jackson.annotation.JsonProperty("isCrossRegionAcknowledged")
        private Boolean isCrossRegionAcknowledged;

        /**
         * Acknowledgement for cross region target bucket configuration.
         *
         * @param isCrossRegionAcknowledged the value to set
         * @return this builder
         */
        public Builder isCrossRegionAcknowledged(Boolean isCrossRegionAcknowledged) {
            this.isCrossRegionAcknowledged = isCrossRegionAcknowledged;
            this.__explicitlySet__.add("isCrossRegionAcknowledged");
            return this;
        }
        /** The name of the bucket where data will be exported. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetBucketName")
        private String targetBucketName;

        /**
         * The name of the bucket where data will be exported.
         *
         * @param targetBucketName the value to set
         * @return this builder
         */
        public Builder targetBucketName(String targetBucketName) {
            this.targetBucketName = targetBucketName;
            this.__explicitlySet__.add("targetBucketName");
            return this;
        }
        /** The namespace of the bucket where data will be exported. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetBucketNamespace")
        private String targetBucketNamespace;

        /**
         * The namespace of the bucket where data will be exported.
         *
         * @param targetBucketNamespace the value to set
         * @return this builder
         */
        public Builder targetBucketNamespace(String targetBucketNamespace) {
            this.targetBucketNamespace = targetBucketNamespace;
            this.__explicitlySet__.add("targetBucketNamespace");
            return this;
        }
        /** The id of the region of the target bucket. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetBucketRegion")
        private String targetBucketRegion;

        /**
         * The id of the region of the target bucket.
         *
         * @param targetBucketRegion the value to set
         * @return this builder
         */
        public Builder targetBucketRegion(String targetBucketRegion) {
            this.targetBucketRegion = targetBucketRegion;
            this.__explicitlySet__.add("targetBucketRegion");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("exportDataFilters")
        private ExportDataFilters exportDataFilters;

        public Builder exportDataFilters(ExportDataFilters exportDataFilters) {
            this.exportDataFilters = exportDataFilters;
            this.__explicitlySet__.add("exportDataFilters");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ExportDataDetails build() {
            ExportDataDetails model =
                    new ExportDataDetails(
                            this.displayName,
                            this.exportDuration,
                            this.exportResources,
                            this.isCrossRegionAcknowledged,
                            this.targetBucketName,
                            this.targetBucketNamespace,
                            this.targetBucketRegion,
                            this.exportDataFilters);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ExportDataDetails model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("exportDuration")) {
                this.exportDuration(model.getExportDuration());
            }
            if (model.wasPropertyExplicitlySet("exportResources")) {
                this.exportResources(model.getExportResources());
            }
            if (model.wasPropertyExplicitlySet("isCrossRegionAcknowledged")) {
                this.isCrossRegionAcknowledged(model.getIsCrossRegionAcknowledged());
            }
            if (model.wasPropertyExplicitlySet("targetBucketName")) {
                this.targetBucketName(model.getTargetBucketName());
            }
            if (model.wasPropertyExplicitlySet("targetBucketNamespace")) {
                this.targetBucketNamespace(model.getTargetBucketNamespace());
            }
            if (model.wasPropertyExplicitlySet("targetBucketRegion")) {
                this.targetBucketRegion(model.getTargetBucketRegion());
            }
            if (model.wasPropertyExplicitlySet("exportDataFilters")) {
                this.exportDataFilters(model.getExportDataFilters());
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

    /** The name of the scheduled data export. */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * The name of the scheduled data export.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The duration of data to be exported for fleets. For report type Unhealthy Managed Instances,
     * it indicates the last seen duration.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("exportDuration")
    private final ExportDuration exportDuration;

    /**
     * The duration of data to be exported for fleets. For report type Unhealthy Managed Instances,
     * it indicates the last seen duration.
     *
     * @return the value
     */
    public ExportDuration getExportDuration() {
        return exportDuration;
    }

    /** Resource to export data associated from the fleets. */
    @com.fasterxml.jackson.annotation.JsonProperty("exportResources")
    private final ExportResources exportResources;

    /**
     * Resource to export data associated from the fleets.
     *
     * @return the value
     */
    public ExportResources getExportResources() {
        return exportResources;
    }

    /** Acknowledgement for cross region target bucket configuration. */
    @com.fasterxml.jackson.annotation.JsonProperty("isCrossRegionAcknowledged")
    private final Boolean isCrossRegionAcknowledged;

    /**
     * Acknowledgement for cross region target bucket configuration.
     *
     * @return the value
     */
    public Boolean getIsCrossRegionAcknowledged() {
        return isCrossRegionAcknowledged;
    }

    /** The name of the bucket where data will be exported. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetBucketName")
    private final String targetBucketName;

    /**
     * The name of the bucket where data will be exported.
     *
     * @return the value
     */
    public String getTargetBucketName() {
        return targetBucketName;
    }

    /** The namespace of the bucket where data will be exported. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetBucketNamespace")
    private final String targetBucketNamespace;

    /**
     * The namespace of the bucket where data will be exported.
     *
     * @return the value
     */
    public String getTargetBucketNamespace() {
        return targetBucketNamespace;
    }

    /** The id of the region of the target bucket. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetBucketRegion")
    private final String targetBucketRegion;

    /**
     * The id of the region of the target bucket.
     *
     * @return the value
     */
    public String getTargetBucketRegion() {
        return targetBucketRegion;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("exportDataFilters")
    private final ExportDataFilters exportDataFilters;

    public ExportDataFilters getExportDataFilters() {
        return exportDataFilters;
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
        sb.append("ExportDataDetails(");
        sb.append("super=").append(super.toString());
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", exportDuration=").append(String.valueOf(this.exportDuration));
        sb.append(", exportResources=").append(String.valueOf(this.exportResources));
        sb.append(", isCrossRegionAcknowledged=")
                .append(String.valueOf(this.isCrossRegionAcknowledged));
        sb.append(", targetBucketName=").append(String.valueOf(this.targetBucketName));
        sb.append(", targetBucketNamespace=").append(String.valueOf(this.targetBucketNamespace));
        sb.append(", targetBucketRegion=").append(String.valueOf(this.targetBucketRegion));
        sb.append(", exportDataFilters=").append(String.valueOf(this.exportDataFilters));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ExportDataDetails)) {
            return false;
        }

        ExportDataDetails other = (ExportDataDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.exportDuration, other.exportDuration)
                && java.util.Objects.equals(this.exportResources, other.exportResources)
                && java.util.Objects.equals(
                        this.isCrossRegionAcknowledged, other.isCrossRegionAcknowledged)
                && java.util.Objects.equals(this.targetBucketName, other.targetBucketName)
                && java.util.Objects.equals(this.targetBucketNamespace, other.targetBucketNamespace)
                && java.util.Objects.equals(this.targetBucketRegion, other.targetBucketRegion)
                && java.util.Objects.equals(this.exportDataFilters, other.exportDataFilters)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result =
                (result * PRIME)
                        + (this.exportDuration == null ? 43 : this.exportDuration.hashCode());
        result =
                (result * PRIME)
                        + (this.exportResources == null ? 43 : this.exportResources.hashCode());
        result =
                (result * PRIME)
                        + (this.isCrossRegionAcknowledged == null
                                ? 43
                                : this.isCrossRegionAcknowledged.hashCode());
        result =
                (result * PRIME)
                        + (this.targetBucketName == null ? 43 : this.targetBucketName.hashCode());
        result =
                (result * PRIME)
                        + (this.targetBucketNamespace == null
                                ? 43
                                : this.targetBucketNamespace.hashCode());
        result =
                (result * PRIME)
                        + (this.targetBucketRegion == null
                                ? 43
                                : this.targetBucketRegion.hashCode());
        result =
                (result * PRIME)
                        + (this.exportDataFilters == null ? 43 : this.exportDataFilters.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
