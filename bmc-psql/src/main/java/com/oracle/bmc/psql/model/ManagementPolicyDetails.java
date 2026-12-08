/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * PostgreSQL database system management policy update details. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20220915")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ManagementPolicyDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ManagementPolicyDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "maintenanceWindowStart",
        "backupPolicy",
        "autoscalingPolicy",
        "pitrPolicy"
    })
    public ManagementPolicyDetails(
            String maintenanceWindowStart,
            BackupPolicy backupPolicy,
            AutoscalingPolicy autoscalingPolicy,
            PitrPolicy pitrPolicy) {
        super();
        this.maintenanceWindowStart = maintenanceWindowStart;
        this.backupPolicy = backupPolicy;
        this.autoscalingPolicy = autoscalingPolicy;
        this.pitrPolicy = pitrPolicy;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The start of the maintenance window in UTC.
         *
         * <p>This string is of the format: "{day-of-week} {time-of-day}". "{day-of-week}" is a
         * case-insensitive string like "mon", "tue", &c. "{time-of-day}" is the "Time" portion of
         * an RFC3339-formatted timestamp. Any second or sub-second time data will be truncated to
         * zero.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("maintenanceWindowStart")
        private String maintenanceWindowStart;

        /**
         * The start of the maintenance window in UTC.
         *
         * <p>This string is of the format: "{day-of-week} {time-of-day}". "{day-of-week}" is a
         * case-insensitive string like "mon", "tue", &c. "{time-of-day}" is the "Time" portion of
         * an RFC3339-formatted timestamp. Any second or sub-second time data will be truncated to
         * zero.
         *
         * @param maintenanceWindowStart the value to set
         * @return this builder
         */
        public Builder maintenanceWindowStart(String maintenanceWindowStart) {
            this.maintenanceWindowStart = maintenanceWindowStart;
            this.__explicitlySet__.add("maintenanceWindowStart");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("backupPolicy")
        private BackupPolicy backupPolicy;

        public Builder backupPolicy(BackupPolicy backupPolicy) {
            this.backupPolicy = backupPolicy;
            this.__explicitlySet__.add("backupPolicy");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("autoscalingPolicy")
        private AutoscalingPolicy autoscalingPolicy;

        public Builder autoscalingPolicy(AutoscalingPolicy autoscalingPolicy) {
            this.autoscalingPolicy = autoscalingPolicy;
            this.__explicitlySet__.add("autoscalingPolicy");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("pitrPolicy")
        private PitrPolicy pitrPolicy;

        public Builder pitrPolicy(PitrPolicy pitrPolicy) {
            this.pitrPolicy = pitrPolicy;
            this.__explicitlySet__.add("pitrPolicy");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ManagementPolicyDetails build() {
            ManagementPolicyDetails model =
                    new ManagementPolicyDetails(
                            this.maintenanceWindowStart,
                            this.backupPolicy,
                            this.autoscalingPolicy,
                            this.pitrPolicy);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ManagementPolicyDetails model) {
            if (model.wasPropertyExplicitlySet("maintenanceWindowStart")) {
                this.maintenanceWindowStart(model.getMaintenanceWindowStart());
            }
            if (model.wasPropertyExplicitlySet("backupPolicy")) {
                this.backupPolicy(model.getBackupPolicy());
            }
            if (model.wasPropertyExplicitlySet("autoscalingPolicy")) {
                this.autoscalingPolicy(model.getAutoscalingPolicy());
            }
            if (model.wasPropertyExplicitlySet("pitrPolicy")) {
                this.pitrPolicy(model.getPitrPolicy());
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
     * The start of the maintenance window in UTC.
     *
     * <p>This string is of the format: "{day-of-week} {time-of-day}". "{day-of-week}" is a
     * case-insensitive string like "mon", "tue", &c. "{time-of-day}" is the "Time" portion of an
     * RFC3339-formatted timestamp. Any second or sub-second time data will be truncated to zero.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("maintenanceWindowStart")
    private final String maintenanceWindowStart;

    /**
     * The start of the maintenance window in UTC.
     *
     * <p>This string is of the format: "{day-of-week} {time-of-day}". "{day-of-week}" is a
     * case-insensitive string like "mon", "tue", &c. "{time-of-day}" is the "Time" portion of an
     * RFC3339-formatted timestamp. Any second or sub-second time data will be truncated to zero.
     *
     * @return the value
     */
    public String getMaintenanceWindowStart() {
        return maintenanceWindowStart;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("backupPolicy")
    private final BackupPolicy backupPolicy;

    public BackupPolicy getBackupPolicy() {
        return backupPolicy;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("autoscalingPolicy")
    private final AutoscalingPolicy autoscalingPolicy;

    public AutoscalingPolicy getAutoscalingPolicy() {
        return autoscalingPolicy;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("pitrPolicy")
    private final PitrPolicy pitrPolicy;

    public PitrPolicy getPitrPolicy() {
        return pitrPolicy;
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
        sb.append("ManagementPolicyDetails(");
        sb.append("super=").append(super.toString());
        sb.append("maintenanceWindowStart=").append(String.valueOf(this.maintenanceWindowStart));
        sb.append(", backupPolicy=").append(String.valueOf(this.backupPolicy));
        sb.append(", autoscalingPolicy=").append(String.valueOf(this.autoscalingPolicy));
        sb.append(", pitrPolicy=").append(String.valueOf(this.pitrPolicy));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ManagementPolicyDetails)) {
            return false;
        }

        ManagementPolicyDetails other = (ManagementPolicyDetails) o;
        return java.util.Objects.equals(this.maintenanceWindowStart, other.maintenanceWindowStart)
                && java.util.Objects.equals(this.backupPolicy, other.backupPolicy)
                && java.util.Objects.equals(this.autoscalingPolicy, other.autoscalingPolicy)
                && java.util.Objects.equals(this.pitrPolicy, other.pitrPolicy)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.maintenanceWindowStart == null
                                ? 43
                                : this.maintenanceWindowStart.hashCode());
        result = (result * PRIME) + (this.backupPolicy == null ? 43 : this.backupPolicy.hashCode());
        result =
                (result * PRIME)
                        + (this.autoscalingPolicy == null ? 43 : this.autoscalingPolicy.hashCode());
        result = (result * PRIME) + (this.pitrPolicy == null ? 43 : this.pitrPolicy.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
