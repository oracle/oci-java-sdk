/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/**
 * Details of a trail deviations for a target database audit trail. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20181201")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = TrailDeviationItem.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TrailDeviationItem
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "deviationType",
        "deviationDetails",
        "auditCollectionStartTime",
        "auditCollectionStartTimeSources",
        "status",
        "statusSources",
        "isAutoPurgeEnabled",
        "autoPurgeSources",
        "canUpdateLastArchiveTimeOnTarget",
        "updateLastArchiveTimeSources"
    })
    public TrailDeviationItem(
            TrailDeviationType deviationType,
            String deviationDetails,
            java.util.Date auditCollectionStartTime,
            java.util.List<String> auditCollectionStartTimeSources,
            AuditTrailStatus status,
            java.util.List<String> statusSources,
            Boolean isAutoPurgeEnabled,
            java.util.List<String> autoPurgeSources,
            Boolean canUpdateLastArchiveTimeOnTarget,
            java.util.List<String> updateLastArchiveTimeSources) {
        super();
        this.deviationType = deviationType;
        this.deviationDetails = deviationDetails;
        this.auditCollectionStartTime = auditCollectionStartTime;
        this.auditCollectionStartTimeSources = auditCollectionStartTimeSources;
        this.status = status;
        this.statusSources = statusSources;
        this.isAutoPurgeEnabled = isAutoPurgeEnabled;
        this.autoPurgeSources = autoPurgeSources;
        this.canUpdateLastArchiveTimeOnTarget = canUpdateLastArchiveTimeOnTarget;
        this.updateLastArchiveTimeSources = updateLastArchiveTimeSources;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The type of deviation detected for the target database audit trail. */
        @com.fasterxml.jackson.annotation.JsonProperty("deviationType")
        private TrailDeviationType deviationType;

        /**
         * The type of deviation detected for the target database audit trail.
         *
         * @param deviationType the value to set
         * @return this builder
         */
        public Builder deviationType(TrailDeviationType deviationType) {
            this.deviationType = deviationType;
            this.__explicitlySet__.add("deviationType");
            return this;
        }
        /** Details about the deviation. */
        @com.fasterxml.jackson.annotation.JsonProperty("deviationDetails")
        private String deviationDetails;

        /**
         * Details about the deviation.
         *
         * @param deviationDetails the value to set
         * @return this builder
         */
        public Builder deviationDetails(String deviationDetails) {
            this.deviationDetails = deviationDetails;
            this.__explicitlySet__.add("deviationDetails");
            return this;
        }
        /**
         * The effective audit collection start time on the target database audit trail, in the
         * format defined by RFC3339.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("auditCollectionStartTime")
        private java.util.Date auditCollectionStartTime;

        /**
         * The effective audit collection start time on the target database audit trail, in the
         * format defined by RFC3339.
         *
         * @param auditCollectionStartTime the value to set
         * @return this builder
         */
        public Builder auditCollectionStartTime(java.util.Date auditCollectionStartTime) {
            this.auditCollectionStartTime = auditCollectionStartTime;
            this.__explicitlySet__.add("auditCollectionStartTime");
            return this;
        }
        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * audit collection start time.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("auditCollectionStartTimeSources")
        private java.util.List<String> auditCollectionStartTimeSources;

        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * audit collection start time.
         *
         * @param auditCollectionStartTimeSources the value to set
         * @return this builder
         */
        public Builder auditCollectionStartTimeSources(
                java.util.List<String> auditCollectionStartTimeSources) {
            this.auditCollectionStartTimeSources = auditCollectionStartTimeSources;
            this.__explicitlySet__.add("auditCollectionStartTimeSources");
            return this;
        }
        /** The effective status of the target database audit trail. */
        @com.fasterxml.jackson.annotation.JsonProperty("status")
        private AuditTrailStatus status;

        /**
         * The effective status of the target database audit trail.
         *
         * @param status the value to set
         * @return this builder
         */
        public Builder status(AuditTrailStatus status) {
            this.status = status;
            this.__explicitlySet__.add("status");
            return this;
        }
        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * audit trail status.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("statusSources")
        private java.util.List<String> statusSources;

        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * audit trail status.
         *
         * @param statusSources the value to set
         * @return this builder
         */
        public Builder statusSources(java.util.List<String> statusSources) {
            this.statusSources = statusSources;
            this.__explicitlySet__.add("statusSources");
            return this;
        }
        /** Indicates whether auto purge is enabled on the target database audit trail. */
        @com.fasterxml.jackson.annotation.JsonProperty("isAutoPurgeEnabled")
        private Boolean isAutoPurgeEnabled;

        /**
         * Indicates whether auto purge is enabled on the target database audit trail.
         *
         * @param isAutoPurgeEnabled the value to set
         * @return this builder
         */
        public Builder isAutoPurgeEnabled(Boolean isAutoPurgeEnabled) {
            this.isAutoPurgeEnabled = isAutoPurgeEnabled;
            this.__explicitlySet__.add("isAutoPurgeEnabled");
            return this;
        }
        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * auto purge setting.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("autoPurgeSources")
        private java.util.List<String> autoPurgeSources;

        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * auto purge setting.
         *
         * @param autoPurgeSources the value to set
         * @return this builder
         */
        public Builder autoPurgeSources(java.util.List<String> autoPurgeSources) {
            this.autoPurgeSources = autoPurgeSources;
            this.__explicitlySet__.add("autoPurgeSources");
            return this;
        }
        /** Indicates whether Data Safe updates the last archive time on the target database. */
        @com.fasterxml.jackson.annotation.JsonProperty("canUpdateLastArchiveTimeOnTarget")
        private Boolean canUpdateLastArchiveTimeOnTarget;

        /**
         * Indicates whether Data Safe updates the last archive time on the target database.
         *
         * @param canUpdateLastArchiveTimeOnTarget the value to set
         * @return this builder
         */
        public Builder canUpdateLastArchiveTimeOnTarget(Boolean canUpdateLastArchiveTimeOnTarget) {
            this.canUpdateLastArchiveTimeOnTarget = canUpdateLastArchiveTimeOnTarget;
            this.__explicitlySet__.add("canUpdateLastArchiveTimeOnTarget");
            return this;
        }
        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * last archive time update setting.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("updateLastArchiveTimeSources")
        private java.util.List<String> updateLastArchiveTimeSources;

        /**
         * The OCIDs of the target database group audit trails whose intent matches the effective
         * last archive time update setting.
         *
         * @param updateLastArchiveTimeSources the value to set
         * @return this builder
         */
        public Builder updateLastArchiveTimeSources(
                java.util.List<String> updateLastArchiveTimeSources) {
            this.updateLastArchiveTimeSources = updateLastArchiveTimeSources;
            this.__explicitlySet__.add("updateLastArchiveTimeSources");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TrailDeviationItem build() {
            TrailDeviationItem model =
                    new TrailDeviationItem(
                            this.deviationType,
                            this.deviationDetails,
                            this.auditCollectionStartTime,
                            this.auditCollectionStartTimeSources,
                            this.status,
                            this.statusSources,
                            this.isAutoPurgeEnabled,
                            this.autoPurgeSources,
                            this.canUpdateLastArchiveTimeOnTarget,
                            this.updateLastArchiveTimeSources);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TrailDeviationItem model) {
            if (model.wasPropertyExplicitlySet("deviationType")) {
                this.deviationType(model.getDeviationType());
            }
            if (model.wasPropertyExplicitlySet("deviationDetails")) {
                this.deviationDetails(model.getDeviationDetails());
            }
            if (model.wasPropertyExplicitlySet("auditCollectionStartTime")) {
                this.auditCollectionStartTime(model.getAuditCollectionStartTime());
            }
            if (model.wasPropertyExplicitlySet("auditCollectionStartTimeSources")) {
                this.auditCollectionStartTimeSources(model.getAuditCollectionStartTimeSources());
            }
            if (model.wasPropertyExplicitlySet("status")) {
                this.status(model.getStatus());
            }
            if (model.wasPropertyExplicitlySet("statusSources")) {
                this.statusSources(model.getStatusSources());
            }
            if (model.wasPropertyExplicitlySet("isAutoPurgeEnabled")) {
                this.isAutoPurgeEnabled(model.getIsAutoPurgeEnabled());
            }
            if (model.wasPropertyExplicitlySet("autoPurgeSources")) {
                this.autoPurgeSources(model.getAutoPurgeSources());
            }
            if (model.wasPropertyExplicitlySet("canUpdateLastArchiveTimeOnTarget")) {
                this.canUpdateLastArchiveTimeOnTarget(model.getCanUpdateLastArchiveTimeOnTarget());
            }
            if (model.wasPropertyExplicitlySet("updateLastArchiveTimeSources")) {
                this.updateLastArchiveTimeSources(model.getUpdateLastArchiveTimeSources());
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

    /** The type of deviation detected for the target database audit trail. */
    @com.fasterxml.jackson.annotation.JsonProperty("deviationType")
    private final TrailDeviationType deviationType;

    /**
     * The type of deviation detected for the target database audit trail.
     *
     * @return the value
     */
    public TrailDeviationType getDeviationType() {
        return deviationType;
    }

    /** Details about the deviation. */
    @com.fasterxml.jackson.annotation.JsonProperty("deviationDetails")
    private final String deviationDetails;

    /**
     * Details about the deviation.
     *
     * @return the value
     */
    public String getDeviationDetails() {
        return deviationDetails;
    }

    /**
     * The effective audit collection start time on the target database audit trail, in the format
     * defined by RFC3339.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("auditCollectionStartTime")
    private final java.util.Date auditCollectionStartTime;

    /**
     * The effective audit collection start time on the target database audit trail, in the format
     * defined by RFC3339.
     *
     * @return the value
     */
    public java.util.Date getAuditCollectionStartTime() {
        return auditCollectionStartTime;
    }

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective audit
     * collection start time.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("auditCollectionStartTimeSources")
    private final java.util.List<String> auditCollectionStartTimeSources;

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective audit
     * collection start time.
     *
     * @return the value
     */
    public java.util.List<String> getAuditCollectionStartTimeSources() {
        return auditCollectionStartTimeSources;
    }

    /** The effective status of the target database audit trail. */
    @com.fasterxml.jackson.annotation.JsonProperty("status")
    private final AuditTrailStatus status;

    /**
     * The effective status of the target database audit trail.
     *
     * @return the value
     */
    public AuditTrailStatus getStatus() {
        return status;
    }

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective audit
     * trail status.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("statusSources")
    private final java.util.List<String> statusSources;

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective audit
     * trail status.
     *
     * @return the value
     */
    public java.util.List<String> getStatusSources() {
        return statusSources;
    }

    /** Indicates whether auto purge is enabled on the target database audit trail. */
    @com.fasterxml.jackson.annotation.JsonProperty("isAutoPurgeEnabled")
    private final Boolean isAutoPurgeEnabled;

    /**
     * Indicates whether auto purge is enabled on the target database audit trail.
     *
     * @return the value
     */
    public Boolean getIsAutoPurgeEnabled() {
        return isAutoPurgeEnabled;
    }

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective auto
     * purge setting.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("autoPurgeSources")
    private final java.util.List<String> autoPurgeSources;

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective auto
     * purge setting.
     *
     * @return the value
     */
    public java.util.List<String> getAutoPurgeSources() {
        return autoPurgeSources;
    }

    /** Indicates whether Data Safe updates the last archive time on the target database. */
    @com.fasterxml.jackson.annotation.JsonProperty("canUpdateLastArchiveTimeOnTarget")
    private final Boolean canUpdateLastArchiveTimeOnTarget;

    /**
     * Indicates whether Data Safe updates the last archive time on the target database.
     *
     * @return the value
     */
    public Boolean getCanUpdateLastArchiveTimeOnTarget() {
        return canUpdateLastArchiveTimeOnTarget;
    }

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective last
     * archive time update setting.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("updateLastArchiveTimeSources")
    private final java.util.List<String> updateLastArchiveTimeSources;

    /**
     * The OCIDs of the target database group audit trails whose intent matches the effective last
     * archive time update setting.
     *
     * @return the value
     */
    public java.util.List<String> getUpdateLastArchiveTimeSources() {
        return updateLastArchiveTimeSources;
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
        sb.append("TrailDeviationItem(");
        sb.append("super=").append(super.toString());
        sb.append("deviationType=").append(String.valueOf(this.deviationType));
        sb.append(", deviationDetails=").append(String.valueOf(this.deviationDetails));
        sb.append(", auditCollectionStartTime=")
                .append(String.valueOf(this.auditCollectionStartTime));
        sb.append(", auditCollectionStartTimeSources=")
                .append(String.valueOf(this.auditCollectionStartTimeSources));
        sb.append(", status=").append(String.valueOf(this.status));
        sb.append(", statusSources=").append(String.valueOf(this.statusSources));
        sb.append(", isAutoPurgeEnabled=").append(String.valueOf(this.isAutoPurgeEnabled));
        sb.append(", autoPurgeSources=").append(String.valueOf(this.autoPurgeSources));
        sb.append(", canUpdateLastArchiveTimeOnTarget=")
                .append(String.valueOf(this.canUpdateLastArchiveTimeOnTarget));
        sb.append(", updateLastArchiveTimeSources=")
                .append(String.valueOf(this.updateLastArchiveTimeSources));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrailDeviationItem)) {
            return false;
        }

        TrailDeviationItem other = (TrailDeviationItem) o;
        return java.util.Objects.equals(this.deviationType, other.deviationType)
                && java.util.Objects.equals(this.deviationDetails, other.deviationDetails)
                && java.util.Objects.equals(
                        this.auditCollectionStartTime, other.auditCollectionStartTime)
                && java.util.Objects.equals(
                        this.auditCollectionStartTimeSources, other.auditCollectionStartTimeSources)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.statusSources, other.statusSources)
                && java.util.Objects.equals(this.isAutoPurgeEnabled, other.isAutoPurgeEnabled)
                && java.util.Objects.equals(this.autoPurgeSources, other.autoPurgeSources)
                && java.util.Objects.equals(
                        this.canUpdateLastArchiveTimeOnTarget,
                        other.canUpdateLastArchiveTimeOnTarget)
                && java.util.Objects.equals(
                        this.updateLastArchiveTimeSources, other.updateLastArchiveTimeSources)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.deviationType == null ? 43 : this.deviationType.hashCode());
        result =
                (result * PRIME)
                        + (this.deviationDetails == null ? 43 : this.deviationDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.auditCollectionStartTime == null
                                ? 43
                                : this.auditCollectionStartTime.hashCode());
        result =
                (result * PRIME)
                        + (this.auditCollectionStartTimeSources == null
                                ? 43
                                : this.auditCollectionStartTimeSources.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result =
                (result * PRIME)
                        + (this.statusSources == null ? 43 : this.statusSources.hashCode());
        result =
                (result * PRIME)
                        + (this.isAutoPurgeEnabled == null
                                ? 43
                                : this.isAutoPurgeEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.autoPurgeSources == null ? 43 : this.autoPurgeSources.hashCode());
        result =
                (result * PRIME)
                        + (this.canUpdateLastArchiveTimeOnTarget == null
                                ? 43
                                : this.canUpdateLastArchiveTimeOnTarget.hashCode());
        result =
                (result * PRIME)
                        + (this.updateLastArchiveTimeSources == null
                                ? 43
                                : this.updateLastArchiveTimeSources.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
