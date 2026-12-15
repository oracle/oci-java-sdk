/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Details about different fields that can be used to update the demand signal notification
 * configuration <br>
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
        builder = UpdateOccmDemandSignalNotificationConfDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UpdateOccmDemandSignalNotificationConfDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "region",
        "topicId",
        "topicCompartmentId",
        "notificationType",
        "freeformTags",
        "definedTags"
    })
    public UpdateOccmDemandSignalNotificationConfDetails(
            String region,
            String topicId,
            String topicCompartmentId,
            OccmDemandSignalNotificationConf.NotificationType notificationType,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags) {
        super();
        this.region = region;
        this.topicId = topicId;
        this.topicCompartmentId = topicCompartmentId;
        this.notificationType = notificationType;
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Use this field to update customer topic region in the demand signal notification
         * configuration.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("region")
        private String region;

        /**
         * Use this field to update customer topic region in the demand signal notification
         * configuration.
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
         * Use this field to update customer topic id in demand signal notification configuration.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("topicId")
        private String topicId;

        /**
         * Use this field to update customer topic id in demand signal notification configuration.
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
         * The OCID of the compartment containing the destination ONS topic. Updating this field
         * changes the topic reference, not the configuration's owning tenancy.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("topicCompartmentId")
        private String topicCompartmentId;

        /**
         * The OCID of the compartment containing the destination ONS topic. Updating this field
         * changes the topic reference, not the configuration's owning tenancy.
         *
         * @param topicCompartmentId the value to set
         * @return this builder
         */
        public Builder topicCompartmentId(String topicCompartmentId) {
            this.topicCompartmentId = topicCompartmentId;
            this.__explicitlySet__.add("topicCompartmentId");
            return this;
        }
        /**
         * Use this field to update notification type of the demand signal notification
         * configuration
         *
         * <p>Notification type
         *
         * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
         * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
         * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
         * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
         */
        @com.fasterxml.jackson.annotation.JsonProperty("notificationType")
        private OccmDemandSignalNotificationConf.NotificationType notificationType;

        /**
         * Use this field to update notification type of the demand signal notification
         * configuration
         *
         * <p>Notification type
         *
         * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
         * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
         * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
         * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
         *
         * @param notificationType the value to set
         * @return this builder
         */
        public Builder notificationType(
                OccmDemandSignalNotificationConf.NotificationType notificationType) {
            this.notificationType = notificationType;
            this.__explicitlySet__.add("notificationType");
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

        public UpdateOccmDemandSignalNotificationConfDetails build() {
            UpdateOccmDemandSignalNotificationConfDetails model =
                    new UpdateOccmDemandSignalNotificationConfDetails(
                            this.region,
                            this.topicId,
                            this.topicCompartmentId,
                            this.notificationType,
                            this.freeformTags,
                            this.definedTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateOccmDemandSignalNotificationConfDetails model) {
            if (model.wasPropertyExplicitlySet("region")) {
                this.region(model.getRegion());
            }
            if (model.wasPropertyExplicitlySet("topicId")) {
                this.topicId(model.getTopicId());
            }
            if (model.wasPropertyExplicitlySet("topicCompartmentId")) {
                this.topicCompartmentId(model.getTopicCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("notificationType")) {
                this.notificationType(model.getNotificationType());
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
     * Use this field to update customer topic region in the demand signal notification
     * configuration.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("region")
    private final String region;

    /**
     * Use this field to update customer topic region in the demand signal notification
     * configuration.
     *
     * @return the value
     */
    public String getRegion() {
        return region;
    }

    /** Use this field to update customer topic id in demand signal notification configuration. */
    @com.fasterxml.jackson.annotation.JsonProperty("topicId")
    private final String topicId;

    /**
     * Use this field to update customer topic id in demand signal notification configuration.
     *
     * @return the value
     */
    public String getTopicId() {
        return topicId;
    }

    /**
     * The OCID of the compartment containing the destination ONS topic. Updating this field changes
     * the topic reference, not the configuration's owning tenancy.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("topicCompartmentId")
    private final String topicCompartmentId;

    /**
     * The OCID of the compartment containing the destination ONS topic. Updating this field changes
     * the topic reference, not the configuration's owning tenancy.
     *
     * @return the value
     */
    public String getTopicCompartmentId() {
        return topicCompartmentId;
    }

    /**
     * Use this field to update notification type of the demand signal notification configuration
     *
     * <p>Notification type
     *
     * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
     * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
     * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
     * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
     */
    @com.fasterxml.jackson.annotation.JsonProperty("notificationType")
    private final OccmDemandSignalNotificationConf.NotificationType notificationType;

    /**
     * Use this field to update notification type of the demand signal notification configuration
     *
     * <p>Notification type
     *
     * <p>CAPACITY_AVAILABLE -> Notification about capacity availability changes
     * DELIVERY_SCHEDULE_UPDATES -> Notification about delivery schedule updates
     * DEMAND_SIGNAL_ITEM_UPDATES -> Notifications about demand signal item updates
     * DEMAND_SIGNAL_UPDATES -> Notifications about demand signal updates
     *
     * @return the value
     */
    public OccmDemandSignalNotificationConf.NotificationType getNotificationType() {
        return notificationType;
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
        sb.append("UpdateOccmDemandSignalNotificationConfDetails(");
        sb.append("super=").append(super.toString());
        sb.append("region=").append(String.valueOf(this.region));
        sb.append(", topicId=").append(String.valueOf(this.topicId));
        sb.append(", topicCompartmentId=").append(String.valueOf(this.topicCompartmentId));
        sb.append(", notificationType=").append(String.valueOf(this.notificationType));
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
        if (!(o instanceof UpdateOccmDemandSignalNotificationConfDetails)) {
            return false;
        }

        UpdateOccmDemandSignalNotificationConfDetails other =
                (UpdateOccmDemandSignalNotificationConfDetails) o;
        return java.util.Objects.equals(this.region, other.region)
                && java.util.Objects.equals(this.topicId, other.topicId)
                && java.util.Objects.equals(this.topicCompartmentId, other.topicCompartmentId)
                && java.util.Objects.equals(this.notificationType, other.notificationType)
                && java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.region == null ? 43 : this.region.hashCode());
        result = (result * PRIME) + (this.topicId == null ? 43 : this.topicId.hashCode());
        result =
                (result * PRIME)
                        + (this.topicCompartmentId == null
                                ? 43
                                : this.topicCompartmentId.hashCode());
        result =
                (result * PRIME)
                        + (this.notificationType == null ? 43 : this.notificationType.hashCode());
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
