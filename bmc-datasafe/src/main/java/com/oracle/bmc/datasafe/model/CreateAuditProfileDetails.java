/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/**
 * The details used to create a new audit profile. <br>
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
        builder = CreateAuditProfileDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CreateAuditProfileDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "displayName",
        "compartmentId",
        "targetId",
        "description",
        "targetType",
        "isPaidUsageEnabled",
        "onlineMonths",
        "offlineMonths",
        "isOverrideGlobalPaidUsage",
        "isOverrideGlobalRetentionSetting",
        "isAuditTrailCollectionContinuedAfterMemberRemoval",
        "freeformTags",
        "definedTags"
    })
    public CreateAuditProfileDetails(
            String displayName,
            String compartmentId,
            String targetId,
            String description,
            AuditProfileTargetType targetType,
            Boolean isPaidUsageEnabled,
            Integer onlineMonths,
            Integer offlineMonths,
            Boolean isOverrideGlobalPaidUsage,
            Boolean isOverrideGlobalRetentionSetting,
            Boolean isAuditTrailCollectionContinuedAfterMemberRemoval,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags) {
        super();
        this.displayName = displayName;
        this.compartmentId = compartmentId;
        this.targetId = targetId;
        this.description = description;
        this.targetType = targetType;
        this.isPaidUsageEnabled = isPaidUsageEnabled;
        this.onlineMonths = onlineMonths;
        this.offlineMonths = offlineMonths;
        this.isOverrideGlobalPaidUsage = isOverrideGlobalPaidUsage;
        this.isOverrideGlobalRetentionSetting = isOverrideGlobalRetentionSetting;
        this.isAuditTrailCollectionContinuedAfterMemberRemoval =
                isAuditTrailCollectionContinuedAfterMemberRemoval;
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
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
        /** The OCID of the compartment where you want to create the audit profile. */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The OCID of the compartment where you want to create the audit profile.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /**
         * The OCID of the target database or target database group for which the audit profile is
         * created.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("targetId")
        private String targetId;

        /**
         * The OCID of the target database or target database group for which the audit profile is
         * created.
         *
         * @param targetId the value to set
         * @return this builder
         */
        public Builder targetId(String targetId) {
            this.targetId = targetId;
            this.__explicitlySet__.add("targetId");
            return this;
        }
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
        /** The resource type that is represented by the audit profile. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetType")
        private AuditProfileTargetType targetType;

        /**
         * The resource type that is represented by the audit profile.
         *
         * @param targetType the value to set
         * @return this builder
         */
        public Builder targetType(AuditProfileTargetType targetType) {
            this.targetType = targetType;
            this.__explicitlySet__.add("targetType");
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
         * Number of months the audit records will be stored online in the audit repository for
         * immediate reporting and analysis. Minimum: 1; Maximum: 12 months
         */
        @com.fasterxml.jackson.annotation.JsonProperty("onlineMonths")
        private Integer onlineMonths;

        /**
         * Number of months the audit records will be stored online in the audit repository for
         * immediate reporting and analysis. Minimum: 1; Maximum: 12 months
         *
         * @param onlineMonths the value to set
         * @return this builder
         */
        public Builder onlineMonths(Integer onlineMonths) {
            this.onlineMonths = onlineMonths;
            this.__explicitlySet__.add("onlineMonths");
            return this;
        }
        /**
         * Number of months the audit records will be stored offline in the offline archive.
         * Minimum: 0; Maximum: 72 months. If you have a requirement to store the audit data even
         * longer in the offline archive, please contact the Oracle Support.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("offlineMonths")
        private Integer offlineMonths;

        /**
         * Number of months the audit records will be stored offline in the offline archive.
         * Minimum: 0; Maximum: 72 months. If you have a requirement to store the audit data even
         * longer in the offline archive, please contact the Oracle Support.
         *
         * @param offlineMonths the value to set
         * @return this builder
         */
        public Builder offlineMonths(Integer offlineMonths) {
            this.offlineMonths = offlineMonths;
            this.__explicitlySet__.add("offlineMonths");
            return this;
        }
        /**
         * Indicates whether audit paid usage settings specified at the target database level
         * override both the global and the target database group level paid usage settings.
         * Enabling paid usage continues the collection of audit records beyond the free limit of
         * one million audit records per month per target database, potentially incurring additional
         * charges. For more information, see [Data Safe Price
         * List](https://www.oracle.com/cloud/price-list/#data-safe).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalPaidUsage")
        private Boolean isOverrideGlobalPaidUsage;

        /**
         * Indicates whether audit paid usage settings specified at the target database level
         * override both the global and the target database group level paid usage settings.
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
         * Indicates whether audit retention settings specified at the target database or target
         * database group level override the global retention settings. Target database group level
         * retention settings will only override the target database level retention settings if
         * isOverrideGlobalRetentionSetting is not set at target database level.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalRetentionSetting")
        private Boolean isOverrideGlobalRetentionSetting;

        /**
         * Indicates whether audit retention settings specified at the target database or target
         * database group level override the global retention settings. Target database group level
         * retention settings will only override the target database level retention settings if
         * isOverrideGlobalRetentionSetting is not set at target database level.
         *
         * @param isOverrideGlobalRetentionSetting the value to set
         * @return this builder
         */
        public Builder isOverrideGlobalRetentionSetting(Boolean isOverrideGlobalRetentionSetting) {
            this.isOverrideGlobalRetentionSetting = isOverrideGlobalRetentionSetting;
            this.__explicitlySet__.add("isOverrideGlobalRetentionSetting");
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

        public CreateAuditProfileDetails build() {
            CreateAuditProfileDetails model =
                    new CreateAuditProfileDetails(
                            this.displayName,
                            this.compartmentId,
                            this.targetId,
                            this.description,
                            this.targetType,
                            this.isPaidUsageEnabled,
                            this.onlineMonths,
                            this.offlineMonths,
                            this.isOverrideGlobalPaidUsage,
                            this.isOverrideGlobalRetentionSetting,
                            this.isAuditTrailCollectionContinuedAfterMemberRemoval,
                            this.freeformTags,
                            this.definedTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CreateAuditProfileDetails model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("targetId")) {
                this.targetId(model.getTargetId());
            }
            if (model.wasPropertyExplicitlySet("description")) {
                this.description(model.getDescription());
            }
            if (model.wasPropertyExplicitlySet("targetType")) {
                this.targetType(model.getTargetType());
            }
            if (model.wasPropertyExplicitlySet("isPaidUsageEnabled")) {
                this.isPaidUsageEnabled(model.getIsPaidUsageEnabled());
            }
            if (model.wasPropertyExplicitlySet("onlineMonths")) {
                this.onlineMonths(model.getOnlineMonths());
            }
            if (model.wasPropertyExplicitlySet("offlineMonths")) {
                this.offlineMonths(model.getOfflineMonths());
            }
            if (model.wasPropertyExplicitlySet("isOverrideGlobalPaidUsage")) {
                this.isOverrideGlobalPaidUsage(model.getIsOverrideGlobalPaidUsage());
            }
            if (model.wasPropertyExplicitlySet("isOverrideGlobalRetentionSetting")) {
                this.isOverrideGlobalRetentionSetting(model.getIsOverrideGlobalRetentionSetting());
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

    /** The OCID of the compartment where you want to create the audit profile. */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The OCID of the compartment where you want to create the audit profile.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /**
     * The OCID of the target database or target database group for which the audit profile is
     * created.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("targetId")
    private final String targetId;

    /**
     * The OCID of the target database or target database group for which the audit profile is
     * created.
     *
     * @return the value
     */
    public String getTargetId() {
        return targetId;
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

    /** The resource type that is represented by the audit profile. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetType")
    private final AuditProfileTargetType targetType;

    /**
     * The resource type that is represented by the audit profile.
     *
     * @return the value
     */
    public AuditProfileTargetType getTargetType() {
        return targetType;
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
     * Number of months the audit records will be stored online in the audit repository for
     * immediate reporting and analysis. Minimum: 1; Maximum: 12 months
     */
    @com.fasterxml.jackson.annotation.JsonProperty("onlineMonths")
    private final Integer onlineMonths;

    /**
     * Number of months the audit records will be stored online in the audit repository for
     * immediate reporting and analysis. Minimum: 1; Maximum: 12 months
     *
     * @return the value
     */
    public Integer getOnlineMonths() {
        return onlineMonths;
    }

    /**
     * Number of months the audit records will be stored offline in the offline archive. Minimum: 0;
     * Maximum: 72 months. If you have a requirement to store the audit data even longer in the
     * offline archive, please contact the Oracle Support.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("offlineMonths")
    private final Integer offlineMonths;

    /**
     * Number of months the audit records will be stored offline in the offline archive. Minimum: 0;
     * Maximum: 72 months. If you have a requirement to store the audit data even longer in the
     * offline archive, please contact the Oracle Support.
     *
     * @return the value
     */
    public Integer getOfflineMonths() {
        return offlineMonths;
    }

    /**
     * Indicates whether audit paid usage settings specified at the target database level override
     * both the global and the target database group level paid usage settings. Enabling paid usage
     * continues the collection of audit records beyond the free limit of one million audit records
     * per month per target database, potentially incurring additional charges. For more
     * information, see [Data Safe Price List](https://www.oracle.com/cloud/price-list/#data-safe).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalPaidUsage")
    private final Boolean isOverrideGlobalPaidUsage;

    /**
     * Indicates whether audit paid usage settings specified at the target database level override
     * both the global and the target database group level paid usage settings. Enabling paid usage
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
     * Indicates whether audit retention settings specified at the target database or target
     * database group level override the global retention settings. Target database group level
     * retention settings will only override the target database level retention settings if
     * isOverrideGlobalRetentionSetting is not set at target database level.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isOverrideGlobalRetentionSetting")
    private final Boolean isOverrideGlobalRetentionSetting;

    /**
     * Indicates whether audit retention settings specified at the target database or target
     * database group level override the global retention settings. Target database group level
     * retention settings will only override the target database level retention settings if
     * isOverrideGlobalRetentionSetting is not set at target database level.
     *
     * @return the value
     */
    public Boolean getIsOverrideGlobalRetentionSetting() {
        return isOverrideGlobalRetentionSetting;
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
        sb.append("CreateAuditProfileDetails(");
        sb.append("super=").append(super.toString());
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", targetId=").append(String.valueOf(this.targetId));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", targetType=").append(String.valueOf(this.targetType));
        sb.append(", isPaidUsageEnabled=").append(String.valueOf(this.isPaidUsageEnabled));
        sb.append(", onlineMonths=").append(String.valueOf(this.onlineMonths));
        sb.append(", offlineMonths=").append(String.valueOf(this.offlineMonths));
        sb.append(", isOverrideGlobalPaidUsage=")
                .append(String.valueOf(this.isOverrideGlobalPaidUsage));
        sb.append(", isOverrideGlobalRetentionSetting=")
                .append(String.valueOf(this.isOverrideGlobalRetentionSetting));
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
        if (!(o instanceof CreateAuditProfileDetails)) {
            return false;
        }

        CreateAuditProfileDetails other = (CreateAuditProfileDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.targetId, other.targetId)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.targetType, other.targetType)
                && java.util.Objects.equals(this.isPaidUsageEnabled, other.isPaidUsageEnabled)
                && java.util.Objects.equals(this.onlineMonths, other.onlineMonths)
                && java.util.Objects.equals(this.offlineMonths, other.offlineMonths)
                && java.util.Objects.equals(
                        this.isOverrideGlobalPaidUsage, other.isOverrideGlobalPaidUsage)
                && java.util.Objects.equals(
                        this.isOverrideGlobalRetentionSetting,
                        other.isOverrideGlobalRetentionSetting)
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
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result = (result * PRIME) + (this.targetId == null ? 43 : this.targetId.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.targetType == null ? 43 : this.targetType.hashCode());
        result =
                (result * PRIME)
                        + (this.isPaidUsageEnabled == null
                                ? 43
                                : this.isPaidUsageEnabled.hashCode());
        result = (result * PRIME) + (this.onlineMonths == null ? 43 : this.onlineMonths.hashCode());
        result =
                (result * PRIME)
                        + (this.offlineMonths == null ? 43 : this.offlineMonths.hashCode());
        result =
                (result * PRIME)
                        + (this.isOverrideGlobalPaidUsage == null
                                ? 43
                                : this.isOverrideGlobalPaidUsage.hashCode());
        result =
                (result * PRIME)
                        + (this.isOverrideGlobalRetentionSetting == null
                                ? 43
                                : this.isOverrideGlobalRetentionSetting.hashCode());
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
