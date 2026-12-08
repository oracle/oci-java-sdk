/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.recovery.model;

/**
 * Additional protection policy information returned when {@code groupBy} includes {@code
 * protectionPolicyId}. For example: {@code {"displayName": "Silver", "retentionDays": 35,
 * "isPredefinedPolicy": true}}. <br>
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
        builder = ProtectedDatabaseAnalyticsMetadata.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ProtectedDatabaseAnalyticsMetadata
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "retentionDays", "isPredefinedPolicy"})
    public ProtectedDatabaseAnalyticsMetadata(
            String displayName, Integer retentionDays, Boolean isPredefinedPolicy) {
        super();
        this.displayName = displayName;
        this.retentionDays = retentionDays;
        this.isPredefinedPolicy = isPredefinedPolicy;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The display name of the protection policy. */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * The display name of the protection policy.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /** The number of days the protection policy retains backups. */
        @com.fasterxml.jackson.annotation.JsonProperty("retentionDays")
        private Integer retentionDays;

        /**
         * The number of days the protection policy retains backups.
         *
         * @param retentionDays the value to set
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = retentionDays;
            this.__explicitlySet__.add("retentionDays");
            return this;
        }
        /** Whether the protection policy is Oracle-defined. */
        @com.fasterxml.jackson.annotation.JsonProperty("isPredefinedPolicy")
        private Boolean isPredefinedPolicy;

        /**
         * Whether the protection policy is Oracle-defined.
         *
         * @param isPredefinedPolicy the value to set
         * @return this builder
         */
        public Builder isPredefinedPolicy(Boolean isPredefinedPolicy) {
            this.isPredefinedPolicy = isPredefinedPolicy;
            this.__explicitlySet__.add("isPredefinedPolicy");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ProtectedDatabaseAnalyticsMetadata build() {
            ProtectedDatabaseAnalyticsMetadata model =
                    new ProtectedDatabaseAnalyticsMetadata(
                            this.displayName, this.retentionDays, this.isPredefinedPolicy);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ProtectedDatabaseAnalyticsMetadata model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("retentionDays")) {
                this.retentionDays(model.getRetentionDays());
            }
            if (model.wasPropertyExplicitlySet("isPredefinedPolicy")) {
                this.isPredefinedPolicy(model.getIsPredefinedPolicy());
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

    /** The display name of the protection policy. */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * The display name of the protection policy.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /** The number of days the protection policy retains backups. */
    @com.fasterxml.jackson.annotation.JsonProperty("retentionDays")
    private final Integer retentionDays;

    /**
     * The number of days the protection policy retains backups.
     *
     * @return the value
     */
    public Integer getRetentionDays() {
        return retentionDays;
    }

    /** Whether the protection policy is Oracle-defined. */
    @com.fasterxml.jackson.annotation.JsonProperty("isPredefinedPolicy")
    private final Boolean isPredefinedPolicy;

    /**
     * Whether the protection policy is Oracle-defined.
     *
     * @return the value
     */
    public Boolean getIsPredefinedPolicy() {
        return isPredefinedPolicy;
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
        sb.append("ProtectedDatabaseAnalyticsMetadata(");
        sb.append("super=").append(super.toString());
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", retentionDays=").append(String.valueOf(this.retentionDays));
        sb.append(", isPredefinedPolicy=").append(String.valueOf(this.isPredefinedPolicy));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProtectedDatabaseAnalyticsMetadata)) {
            return false;
        }

        ProtectedDatabaseAnalyticsMetadata other = (ProtectedDatabaseAnalyticsMetadata) o;
        return java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.retentionDays, other.retentionDays)
                && java.util.Objects.equals(this.isPredefinedPolicy, other.isPredefinedPolicy)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result =
                (result * PRIME)
                        + (this.retentionDays == null ? 43 : this.retentionDays.hashCode());
        result =
                (result * PRIME)
                        + (this.isPredefinedPolicy == null
                                ? 43
                                : this.isPredefinedPolicy.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
