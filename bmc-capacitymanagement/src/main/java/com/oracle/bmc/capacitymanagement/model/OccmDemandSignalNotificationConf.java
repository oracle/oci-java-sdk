/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * An occm demand signal notification configuration saves what kind of notification shall be sent to
 * target topic. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = OccmDemandSignalNotificationConf.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmDemandSignalNotificationConf
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "compartmentId",
        "id",
        "timeCreated",
        "timeUpdated",
        "region",
        "topicCompartmentId",
        "topicId",
        "notificationType",
        "lifecycleState",
        "validationStatus",
        "warning",
        "freeformTags",
        "systemTags",
        "definedTags"
    })
    public OccmDemandSignalNotificationConf(
            String compartmentId,
            String id,
            java.util.Date timeCreated,
            java.util.Date timeUpdated,
            String region,
            String topicCompartmentId,
            String topicId,
            NotificationType notificationType,
            LifecycleState lifecycleState,
            ValidationStatus validationStatus,
            String warning,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> systemTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags) {
        super();
        this.compartmentId = compartmentId;
        this.id = id;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
        this.region = region;
        this.topicCompartmentId = topicCompartmentId;
        this.topicId = topicId;
        this.notificationType = notificationType;
        this.lifecycleState = lifecycleState;
        this.validationStatus = validationStatus;
        this.warning = warning;
        this.freeformTags = freeformTags;
        this.systemTags = systemTags;
        this.definedTags = definedTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The OCID of the compartment or tenancy owning this notification configuration. Set at
         * creation and immutable. Authorization uses this ownership scope, independently of the
         * destination ONS topic's topicCompartmentId.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The OCID of the compartment or tenancy owning this notification configuration. Set at
         * creation and immutable. Authorization uses this ownership scope, independently of the
         * destination ONS topic's topicCompartmentId.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /** OCID of demand signal notification configuration */
        @com.fasterxml.jackson.annotation.JsonProperty("id")
        private String id;

        /**
         * OCID of demand signal notification configuration
         *
         * @param id the value to set
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            this.__explicitlySet__.add("id");
            return this;
        }
        /** The time when the demand signal notification configuration was created. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
        private java.util.Date timeCreated;

        /**
         * The time when the demand signal notification configuration was created.
         *
         * @param timeCreated the value to set
         * @return this builder
         */
        public Builder timeCreated(java.util.Date timeCreated) {
            this.timeCreated = timeCreated;
            this.__explicitlySet__.add("timeCreated");
            return this;
        }
        /** The time when the demand signal notification configuration was last updated. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
        private java.util.Date timeUpdated;

        /**
         * The time when the demand signal notification configuration was last updated.
         *
         * @param timeUpdated the value to set
         * @return this builder
         */
        public Builder timeUpdated(java.util.Date timeUpdated) {
            this.timeUpdated = timeUpdated;
            this.__explicitlySet__.add("timeUpdated");
            return this;
        }
        /** Customer topic region */
        @com.fasterxml.jackson.annotation.JsonProperty("region")
        private String region;

        /**
         * Customer topic region
         *
         * @param region the value to set
         * @return this builder
         */
        public Builder region(String region) {
            this.region = region;
            this.__explicitlySet__.add("region");
            return this;
        }
        /**
         * The OCID of the compartment containing the destination ONS topic. This is separate from
         * the notification configuration's owning tenancy.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("topicCompartmentId")
        private String topicCompartmentId;

        /**
         * The OCID of the compartment containing the destination ONS topic. This is separate from
         * the notification configuration's owning tenancy.
         *
         * @param topicCompartmentId the value to set
         * @return this builder
         */
        public Builder topicCompartmentId(String topicCompartmentId) {
            this.topicCompartmentId = topicCompartmentId;
            this.__explicitlySet__.add("topicCompartmentId");
            return this;
        }
        /** Customer topic OCID */
        @com.fasterxml.jackson.annotation.JsonProperty("topicId")
        private String topicId;

        /**
         * Customer topic OCID
         *
         * @param topicId the value to set
         * @return this builder
         */
        public Builder topicId(String topicId) {
            this.topicId = topicId;
            this.__explicitlySet__.add("topicId");
            return this;
        }
        /**
         * Notification type
         *
         * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
         * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
         * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
         * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
         */
        @com.fasterxml.jackson.annotation.JsonProperty("notificationType")
        private NotificationType notificationType;

        /**
         * Notification type
         *
         * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
         * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
         * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
         * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
         *
         * @param notificationType the value to set
         * @return this builder
         */
        public Builder notificationType(NotificationType notificationType) {
            this.notificationType = notificationType;
            this.__explicitlySet__.add("notificationType");
            return this;
        }
        /** The current lifecycle state of the demand signal notification configuration */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
        private LifecycleState lifecycleState;

        /**
         * The current lifecycle state of the demand signal notification configuration
         *
         * @param lifecycleState the value to set
         * @return this builder
         */
        public Builder lifecycleState(LifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            this.__explicitlySet__.add("lifecycleState");
            return this;
        }
        /** Validation status of the demand signal notification configuration */
        @com.fasterxml.jackson.annotation.JsonProperty("validationStatus")
        private ValidationStatus validationStatus;

        /**
         * Validation status of the demand signal notification configuration
         *
         * @param validationStatus the value to set
         * @return this builder
         */
        public Builder validationStatus(ValidationStatus validationStatus) {
            this.validationStatus = validationStatus;
            this.__explicitlySet__.add("validationStatus");
            return this;
        }
        /** Latest error message getting from OCI notification service */
        @com.fasterxml.jackson.annotation.JsonProperty("warning")
        private String warning;

        /**
         * Latest error message getting from OCI notification service
         *
         * @param warning the value to set
         * @return this builder
         */
        public Builder warning(String warning) {
            this.warning = warning;
            this.__explicitlySet__.add("warning");
            return this;
        }
        /**
         * Simple key-value pair that is applied without any predefined name, type or scope. Exists
         * for cross-compatibility only. Example: {@code {"bar-key": "value"}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
        private java.util.Map<String, String> freeformTags;

        /**
         * Simple key-value pair that is applied without any predefined name, type or scope. Exists
         * for cross-compatibility only. Example: {@code {"bar-key": "value"}}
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
         * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
         * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
        private java.util.Map<String, java.util.Map<String, Object>> systemTags;

        /**
         * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
         * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
         *
         * @param systemTags the value to set
         * @return this builder
         */
        public Builder systemTags(java.util.Map<String, java.util.Map<String, Object>> systemTags) {
            this.systemTags = systemTags;
            this.__explicitlySet__.add("systemTags");
            return this;
        }
        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace.
         * Example: {@code {"foo-namespace": {"bar-key": "value"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
        private java.util.Map<String, java.util.Map<String, Object>> definedTags;

        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace.
         * Example: {@code {"foo-namespace": {"bar-key": "value"}}}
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

        public OccmDemandSignalNotificationConf build() {
            OccmDemandSignalNotificationConf model =
                    new OccmDemandSignalNotificationConf(
                            this.compartmentId,
                            this.id,
                            this.timeCreated,
                            this.timeUpdated,
                            this.region,
                            this.topicCompartmentId,
                            this.topicId,
                            this.notificationType,
                            this.lifecycleState,
                            this.validationStatus,
                            this.warning,
                            this.freeformTags,
                            this.systemTags,
                            this.definedTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmDemandSignalNotificationConf model) {
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("id")) {
                this.id(model.getId());
            }
            if (model.wasPropertyExplicitlySet("timeCreated")) {
                this.timeCreated(model.getTimeCreated());
            }
            if (model.wasPropertyExplicitlySet("timeUpdated")) {
                this.timeUpdated(model.getTimeUpdated());
            }
            if (model.wasPropertyExplicitlySet("region")) {
                this.region(model.getRegion());
            }
            if (model.wasPropertyExplicitlySet("topicCompartmentId")) {
                this.topicCompartmentId(model.getTopicCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("topicId")) {
                this.topicId(model.getTopicId());
            }
            if (model.wasPropertyExplicitlySet("notificationType")) {
                this.notificationType(model.getNotificationType());
            }
            if (model.wasPropertyExplicitlySet("lifecycleState")) {
                this.lifecycleState(model.getLifecycleState());
            }
            if (model.wasPropertyExplicitlySet("validationStatus")) {
                this.validationStatus(model.getValidationStatus());
            }
            if (model.wasPropertyExplicitlySet("warning")) {
                this.warning(model.getWarning());
            }
            if (model.wasPropertyExplicitlySet("freeformTags")) {
                this.freeformTags(model.getFreeformTags());
            }
            if (model.wasPropertyExplicitlySet("systemTags")) {
                this.systemTags(model.getSystemTags());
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
     * The OCID of the compartment or tenancy owning this notification configuration. Set at
     * creation and immutable. Authorization uses this ownership scope, independently of the
     * destination ONS topic's topicCompartmentId.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The OCID of the compartment or tenancy owning this notification configuration. Set at
     * creation and immutable. Authorization uses this ownership scope, independently of the
     * destination ONS topic's topicCompartmentId.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** OCID of demand signal notification configuration */
    @com.fasterxml.jackson.annotation.JsonProperty("id")
    private final String id;

    /**
     * OCID of demand signal notification configuration
     *
     * @return the value
     */
    public String getId() {
        return id;
    }

    /** The time when the demand signal notification configuration was created. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

    /**
     * The time when the demand signal notification configuration was created.
     *
     * @return the value
     */
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }

    /** The time when the demand signal notification configuration was last updated. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

    /**
     * The time when the demand signal notification configuration was last updated.
     *
     * @return the value
     */
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
    }

    /** Customer topic region */
    @com.fasterxml.jackson.annotation.JsonProperty("region")
    private final String region;

    /**
     * Customer topic region
     *
     * @return the value
     */
    public String getRegion() {
        return region;
    }

    /**
     * The OCID of the compartment containing the destination ONS topic. This is separate from the
     * notification configuration's owning tenancy.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("topicCompartmentId")
    private final String topicCompartmentId;

    /**
     * The OCID of the compartment containing the destination ONS topic. This is separate from the
     * notification configuration's owning tenancy.
     *
     * @return the value
     */
    public String getTopicCompartmentId() {
        return topicCompartmentId;
    }

    /** Customer topic OCID */
    @com.fasterxml.jackson.annotation.JsonProperty("topicId")
    private final String topicId;

    /**
     * Customer topic OCID
     *
     * @return the value
     */
    public String getTopicId() {
        return topicId;
    }

    /**
     * Notification type
     *
     * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
     * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
     * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
     * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
     */
    public enum NotificationType implements com.oracle.bmc.http.internal.BmcEnum {
        CapacityAvailable("CAPACITY_AVAILABLE"),
        DeliveryScheduleUpdates("DELIVERY_SCHEDULE_UPDATES"),
        DemandSignalItemUpdates("DEMAND_SIGNAL_ITEM_UPDATES"),
        DemandSignalUpdates("DEMAND_SIGNAL_UPDATES"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(NotificationType.class);

        private final String value;
        private static java.util.Map<String, NotificationType> map;

        static {
            map = new java.util.HashMap<>();
            for (NotificationType v : NotificationType.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        NotificationType(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static NotificationType create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'NotificationType', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * Notification type
     *
     * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
     * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
     * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
     * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
     */
    @com.fasterxml.jackson.annotation.JsonProperty("notificationType")
    private final NotificationType notificationType;

    /**
     * Notification type
     *
     * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
     * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
     * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
     * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
     *
     * @return the value
     */
    public NotificationType getNotificationType() {
        return notificationType;
    }

    /** The current lifecycle state of the demand signal notification configuration */
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Active("ACTIVE"),
        Creating("CREATING"),
        Deleted("DELETED"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(LifecycleState.class);

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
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
            LOG.warn(
                    "Received unknown value '{}' for enum 'LifecycleState', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** The current lifecycle state of the demand signal notification configuration */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

    /**
     * The current lifecycle state of the demand signal notification configuration
     *
     * @return the value
     */
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }

    /** Validation status of the demand signal notification configuration */
    public enum ValidationStatus implements com.oracle.bmc.http.internal.BmcEnum {
        Succeeded("SUCCEEDED"),
        Validating("VALIDATING"),
        Failed("FAILED"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(ValidationStatus.class);

        private final String value;
        private static java.util.Map<String, ValidationStatus> map;

        static {
            map = new java.util.HashMap<>();
            for (ValidationStatus v : ValidationStatus.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        ValidationStatus(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static ValidationStatus create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'ValidationStatus', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** Validation status of the demand signal notification configuration */
    @com.fasterxml.jackson.annotation.JsonProperty("validationStatus")
    private final ValidationStatus validationStatus;

    /**
     * Validation status of the demand signal notification configuration
     *
     * @return the value
     */
    public ValidationStatus getValidationStatus() {
        return validationStatus;
    }

    /** Latest error message getting from OCI notification service */
    @com.fasterxml.jackson.annotation.JsonProperty("warning")
    private final String warning;

    /**
     * Latest error message getting from OCI notification service
     *
     * @return the value
     */
    public String getWarning() {
        return warning;
    }

    /**
     * Simple key-value pair that is applied without any predefined name, type or scope. Exists for
     * cross-compatibility only. Example: {@code {"bar-key": "value"}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
    private final java.util.Map<String, String> freeformTags;

    /**
     * Simple key-value pair that is applied without any predefined name, type or scope. Exists for
     * cross-compatibility only. Example: {@code {"bar-key": "value"}}
     *
     * @return the value
     */
    public java.util.Map<String, String> getFreeformTags() {
        return freeformTags;
    }

    /**
     * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
    private final java.util.Map<String, java.util.Map<String, Object>> systemTags;

    /**
     * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getSystemTags() {
        return systemTags;
    }

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"foo-namespace": {"bar-key": "value"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
    private final java.util.Map<String, java.util.Map<String, Object>> definedTags;

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"foo-namespace": {"bar-key": "value"}}}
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
        sb.append("OccmDemandSignalNotificationConf(");
        sb.append("super=").append(super.toString());
        sb.append("compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", id=").append(String.valueOf(this.id));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(", region=").append(String.valueOf(this.region));
        sb.append(", topicCompartmentId=").append(String.valueOf(this.topicCompartmentId));
        sb.append(", topicId=").append(String.valueOf(this.topicId));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", validationStatus=").append(String.valueOf(this.validationStatus));
        sb.append(", warning=").append(String.valueOf(this.warning));
        sb.append(", freeformTags=").append(String.valueOf(this.freeformTags));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(", definedTags=").append(String.valueOf(this.definedTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmDemandSignalNotificationConf)) {
            return false;
        }

        OccmDemandSignalNotificationConf other = (OccmDemandSignalNotificationConf) o;
        return java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.timeCreated, other.timeCreated)
                && java.util.Objects.equals(this.timeUpdated, other.timeUpdated)
                && java.util.Objects.equals(this.region, other.region)
                && java.util.Objects.equals(this.topicCompartmentId, other.topicCompartmentId)
                && java.util.Objects.equals(this.topicId, other.topicId)
                && java.util.Objects.equals(this.notificationType, other.notificationType)
                && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
                && java.util.Objects.equals(this.validationStatus, other.validationStatus)
                && java.util.Objects.equals(this.warning, other.warning)
                && java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.systemTags, other.systemTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result = (result * PRIME) + (this.id == null ? 43 : this.id.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        result = (result * PRIME) + (this.region == null ? 43 : this.region.hashCode());
        result =
                (result * PRIME)
                        + (this.topicCompartmentId == null
                                ? 43
                                : this.topicCompartmentId.hashCode());
        result = (result * PRIME) + (this.topicId == null ? 43 : this.topicId.hashCode());
        result =
                (result * PRIME)
                        + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result =
                (result * PRIME)
                        + (this.validationStatus == null ? 43 : this.validationStatus.hashCode());
        result = (result * PRIME) + (this.warning == null ? 43 : this.warning.hashCode());
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
