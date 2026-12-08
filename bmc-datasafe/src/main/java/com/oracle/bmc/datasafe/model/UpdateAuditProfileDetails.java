/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/**
 * The details used to update the audit profile. <br>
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
        builder = UpdateAuditProfileDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UpdateAuditProfileDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "description",
        "displayName",
        "isPaidUsageEnabled",
        "isOverrideGlobalPaidUsage",
        "isAuditTrailCollectionContinuedAfterMemberRemoval",
        "freeformTags",
        "definedTags"
    })
    public UpdateAuditProfileDetails(
            String description,
            String displayName,
            Boolean isPaidUsageEnabled,
            Boolean isOverrideGlobalPaidUsage,
            Boolean isAuditTrailCollectionContinuedAfterMemberRemoval,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags) {
        super();
        this.description = description;
        this.displayName = displayName;
        this.isPaidUsageEnabled = isPaidUsageEnabled;
        this.isOverrideGlobalPaidUsage = isOverrideGlobalPaidUsage;
        this.isAuditTrailCollectionContinuedAfterMemberRemoval =
                isAuditTrailCollectionContinuedAfterMemberRemoval;
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The description of the audit profile. */
        @com.fasterxml.jackson.annotation.JsonProperty("description")
        private String description;

        /**
         * The description of the audit profile.
         *
         * @param description the value to set
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            this.__explicitlySet__.add("description");
            return this;
        }
        /**
         * The display name of the audit profile. The name does not have to be unique, and it's
         * updatable.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * The display name of the audit profile. The name does not have to be unique, and it's
         * updatable.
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
         * Indicates if you want to continue collecting audit records beyond the free limit of one
         * million audit records per month per target database, potentially incurring additional
         * charges. The default value is inherited from the global settings. You can change at the
         * global level or at the target level.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isPaidUsageEnabled")
        private Boolean isPaidUsageEnabled;

        /**
         * Indicates if you want to continue collecting audit records beyond the free limit of one
         * million audit records per month per target database, potentially incurring additional
         * charges. The default value is inherited from the global settings. You can change at the
         * global level or at the target level.
         *
         * @param isPaidUsageEnabled the value to set
         * @return this builder
         */
        public Builder isPaidUsageEnabled(Boolean isPaidUsageEnabled) {
            this.isPaidUsageEnabled = isPaidUsageEnabled;
            this.__explicitlySet__.add("isPaidUsageEnabled");
            return this;
        }
        /**
         * Indicates whether audit paid usage settings specified at the target database level
         * override both the global settings and the target group level paid usage settings.
         * Enabling paid usage continues the collection of audit records beyond the free limit of
         * one million audit records per month per target database, potentially incurring additional
         * charges. For more information, see [Data Safe Price
         * List](https://www.oracle.com/cloud/price-list/#data-safe).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalPaidUsage")
        private Boolean isOverrideGlobalPaidUsage;

        /**
         * Indicates whether audit paid usage settings specified at the target database level
         * override both the global settings and the target group level paid usage settings.
         * Enabling paid usage continues the collection of audit records beyond the free limit of
         * one million audit records per month per target database, potentially incurring additional
         * charges. For more information, see [Data Safe Price
         * List](https://www.oracle.com/cloud/price-list/#data-safe).
         *
         * @param isOverrideGlobalPaidUsage the value to set
         * @return this builder
         */
        public Builder isOverrideGlobalPaidUsage(Boolean isOverrideGlobalPaidUsage) {
            this.isOverrideGlobalPaidUsage = isOverrideGlobalPaidUsage;
            this.__explicitlySet__.add("isOverrideGlobalPaidUsage");
            return this;
        }
        /**
         * Indicates whether audit collection should continue on a target database audit trail after
         * the target database is removed from this target database group. This property applies
         * only to target database group audit profiles.
         */
        @com.fasterxml.jackson.annotation.JsonProperty(
                "isAuditTrailCollectionContinuedAfterMemberRemoval")
        private Boolean isAuditTrailCollectionContinuedAfterMemberRemoval;

        /**
         * Indicates whether audit collection should continue on a target database audit trail after
         * the target database is removed from this target database group. This property applies
         * only to target database group audit profiles.
         *
         * @param isAuditTrailCollectionContinuedAfterMemberRemoval the value to set
         * @return this builder
         */
        public Builder isAuditTrailCollectionContinuedAfterMemberRemoval(
                Boolean isAuditTrailCollectionContinuedAfterMemberRemoval) {
            this.isAuditTrailCollectionContinuedAfterMemberRemoval =
                    isAuditTrailCollectionContinuedAfterMemberRemoval;
            this.__explicitlySet__.add("isAuditTrailCollectionContinuedAfterMemberRemoval");
            return this;
        }
        /**
         * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
         * name, type, or namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm)
         *
         * <p>Example: {@code {"Department": "Finance"}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
        private java.util.Map<String, String> freeformTags;

        /**
         * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
         * name, type, or namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm)
         *
         * <p>Example: {@code {"Department": "Finance"}}
         *
         * @param freeformTags the value to set
         * @return this builder
         */
        public Builder freeformTags(java.util.Map<String, String> freeformTags) {
            this.freeformTags = freeformTags;
            this.__explicitlySet__.add("freeformTags");
            return this;
        }
        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace. For
         * more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm) Example:
         * {@code {"Operations": {"CostCenter": "42"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
        private java.util.Map<String, java.util.Map<String, Object>> definedTags;

        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace. For
         * more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm) Example:
         * {@code {"Operations": {"CostCenter": "42"}}}
         *
         * @param definedTags the value to set
         * @return this builder
         */
        public Builder definedTags(
                java.util.Map<String, java.util.Map<String, Object>> definedTags) {
            this.definedTags = definedTags;
            this.__explicitlySet__.add("definedTags");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UpdateAuditProfileDetails build() {
            UpdateAuditProfileDetails model =
                    new UpdateAuditProfileDetails(
                            this.description,
                            this.displayName,
                            this.isPaidUsageEnabled,
                            this.isOverrideGlobalPaidUsage,
                            this.isAuditTrailCollectionContinuedAfterMemberRemoval,
                            this.freeformTags,
                            this.definedTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateAuditProfileDetails model) {
            if (model.wasPropertyExplicitlySet("description")) {
                this.description(model.getDescription());
            }
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("isPaidUsageEnabled")) {
                this.isPaidUsageEnabled(model.getIsPaidUsageEnabled());
            }
            if (model.wasPropertyExplicitlySet("isOverrideGlobalPaidUsage")) {
                this.isOverrideGlobalPaidUsage(model.getIsOverrideGlobalPaidUsage());
            }
            if (model.wasPropertyExplicitlySet(
                    "isAuditTrailCollectionContinuedAfterMemberRemoval")) {
                this.isAuditTrailCollectionContinuedAfterMemberRemoval(
                        model.getIsAuditTrailCollectionContinuedAfterMemberRemoval());
            }
            if (model.wasPropertyExplicitlySet("freeformTags")) {
                this.freeformTags(model.getFreeformTags());
            }
            if (model.wasPropertyExplicitlySet("definedTags")) {
                this.definedTags(model.getDefinedTags());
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

    /** The description of the audit profile. */
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

    /**
     * The description of the audit profile.
     *
     * @return the value
     */
    public String getDescription() {
        return description;
    }

    /**
     * The display name of the audit profile. The name does not have to be unique, and it's
     * updatable.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * The display name of the audit profile. The name does not have to be unique, and it's
     * updatable.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Indicates if you want to continue collecting audit records beyond the free limit of one
     * million audit records per month per target database, potentially incurring additional
     * charges. The default value is inherited from the global settings. You can change at the
     * global level or at the target level.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isPaidUsageEnabled")
    private final Boolean isPaidUsageEnabled;

    /**
     * Indicates if you want to continue collecting audit records beyond the free limit of one
     * million audit records per month per target database, potentially incurring additional
     * charges. The default value is inherited from the global settings. You can change at the
     * global level or at the target level.
     *
     * @return the value
     */
    public Boolean getIsPaidUsageEnabled() {
        return isPaidUsageEnabled;
    }

    /**
     * Indicates whether audit paid usage settings specified at the target database level override
     * both the global settings and the target group level paid usage settings. Enabling paid usage
     * continues the collection of audit records beyond the free limit of one million audit records
     * per month per target database, potentially incurring additional charges. For more
     * information, see [Data Safe Price List](https://www.oracle.com/cloud/price-list/#data-safe).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalPaidUsage")
    private final Boolean isOverrideGlobalPaidUsage;

    /**
     * Indicates whether audit paid usage settings specified at the target database level override
     * both the global settings and the target group level paid usage settings. Enabling paid usage
     * continues the collection of audit records beyond the free limit of one million audit records
     * per month per target database, potentially incurring additional charges. For more
     * information, see [Data Safe Price List](https://www.oracle.com/cloud/price-list/#data-safe).
     *
     * @return the value
     */
    public Boolean getIsOverrideGlobalPaidUsage() {
        return isOverrideGlobalPaidUsage;
    }

    /**
     * Indicates whether audit collection should continue on a target database audit trail after the
     * target database is removed from this target database group. This property applies only to
     * target database group audit profiles.
     */
    @com.fasterxml.jackson.annotation.JsonProperty(
            "isAuditTrailCollectionContinuedAfterMemberRemoval")
    private final Boolean isAuditTrailCollectionContinuedAfterMemberRemoval;

    /**
     * Indicates whether audit collection should continue on a target database audit trail after the
     * target database is removed from this target database group. This property applies only to
     * target database group audit profiles.
     *
     * @return the value
     */
    public Boolean getIsAuditTrailCollectionContinuedAfterMemberRemoval() {
        return isAuditTrailCollectionContinuedAfterMemberRemoval;
    }

    /**
     * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
     * name, type, or namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm)
     *
     * <p>Example: {@code {"Department": "Finance"}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
    private final java.util.Map<String, String> freeformTags;

    /**
     * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
     * name, type, or namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm)
     *
     * <p>Example: {@code {"Department": "Finance"}}
     *
     * @return the value
     */
    public java.util.Map<String, String> getFreeformTags() {
        return freeformTags;
    }

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. For more
     * information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm) Example: {@code
     * {"Operations": {"CostCenter": "42"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
    private final java.util.Map<String, java.util.Map<String, Object>> definedTags;

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. For more
     * information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm) Example: {@code
     * {"Operations": {"CostCenter": "42"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getDefinedTags() {
        return definedTags;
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
        sb.append("UpdateAuditProfileDetails(");
        sb.append("super=").append(super.toString());
        sb.append("description=").append(String.valueOf(this.description));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", isPaidUsageEnabled=").append(String.valueOf(this.isPaidUsageEnabled));
        sb.append(", isOverrideGlobalPaidUsage=")
                .append(String.valueOf(this.isOverrideGlobalPaidUsage));
        sb.append(", isAuditTrailCollectionContinuedAfterMemberRemoval=")
                .append(String.valueOf(this.isAuditTrailCollectionContinuedAfterMemberRemoval));
        sb.append(", freeformTags=").append(String.valueOf(this.freeformTags));
        sb.append(", definedTags=").append(String.valueOf(this.definedTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateAuditProfileDetails)) {
            return false;
        }

        UpdateAuditProfileDetails other = (UpdateAuditProfileDetails) o;
        return java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.isPaidUsageEnabled, other.isPaidUsageEnabled)
                && java.util.Objects.equals(
                        this.isOverrideGlobalPaidUsage, other.isOverrideGlobalPaidUsage)
                && java.util.Objects.equals(
                        this.isAuditTrailCollectionContinuedAfterMemberRemoval,
                        other.isAuditTrailCollectionContinuedAfterMemberRemoval)
                && java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result =
                (result * PRIME)
                        + (this.isPaidUsageEnabled == null
                                ? 43
                                : this.isPaidUsageEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.isOverrideGlobalPaidUsage == null
                                ? 43
                                : this.isOverrideGlobalPaidUsage.hashCode());
        result =
                (result * PRIME)
                        + (this.isAuditTrailCollectionContinuedAfterMemberRemoval == null
                                ? 43
                                : this.isAuditTrailCollectionContinuedAfterMemberRemoval
                                        .hashCode());
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
