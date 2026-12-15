/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * A model saves test notification metadata. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = TestNotification.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TestNotification
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "occmDemandSignalNotificationConfId",
        "message",
        "status",
        "notificationRequestId"
    })
    public TestNotification(
            String occmDemandSignalNotificationConfId,
            String message,
            Status status,
            String notificationRequestId) {
        super();
        this.occmDemandSignalNotificationConfId = occmDemandSignalNotificationConfId;
        this.message = message;
        this.status = status;
        this.notificationRequestId = notificationRequestId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Notification configuration OCID where test notification will be send. */
        @com.fasterxml.jackson.annotation.JsonProperty("occmDemandSignalNotificationConfId")
        private String occmDemandSignalNotificationConfId;

        /**
         * Notification configuration OCID where test notification will be send.
         *
         * @param occmDemandSignalNotificationConfId the value to set
         * @return this builder
         */
        public Builder occmDemandSignalNotificationConfId(
                String occmDemandSignalNotificationConfId) {
            this.occmDemandSignalNotificationConfId = occmDemandSignalNotificationConfId;
            this.__explicitlySet__.add("occmDemandSignalNotificationConfId");
            return this;
        }
        /** message that sent to target topic saved in notification configuration. */
        @com.fasterxml.jackson.annotation.JsonProperty("message")
        private String message;

        /**
         * message that sent to target topic saved in notification configuration.
         *
         * @param message the value to set
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            this.__explicitlySet__.add("message");
            return this;
        }
        /** Request has been accepted for async processing. */
        @com.fasterxml.jackson.annotation.JsonProperty("status")
        private Status status;

        /**
         * Request has been accepted for async processing.
         *
         * @param status the value to set
         * @return this builder
         */
        public Builder status(Status status) {
            this.status = status;
            this.__explicitlySet__.add("status");
            return this;
        }
        /**
         * Oracle-assigned Notifications opc-request-id used to trace the downstream publish
         * operation.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("notificationRequestId")
        private String notificationRequestId;

        /**
         * Oracle-assigned Notifications opc-request-id used to trace the downstream publish
         * operation.
         *
         * @param notificationRequestId the value to set
         * @return this builder
         */
        public Builder notificationRequestId(String notificationRequestId) {
            this.notificationRequestId = notificationRequestId;
            this.__explicitlySet__.add("notificationRequestId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TestNotification build() {
            TestNotification model =
                    new TestNotification(
                            this.occmDemandSignalNotificationConfId,
                            this.message,
                            this.status,
                            this.notificationRequestId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TestNotification model) {
            if (model.wasPropertyExplicitlySet("occmDemandSignalNotificationConfId")) {
                this.occmDemandSignalNotificationConfId(
                        model.getOccmDemandSignalNotificationConfId());
            }
            if (model.wasPropertyExplicitlySet("message")) {
                this.message(model.getMessage());
            }
            if (model.wasPropertyExplicitlySet("status")) {
                this.status(model.getStatus());
            }
            if (model.wasPropertyExplicitlySet("notificationRequestId")) {
                this.notificationRequestId(model.getNotificationRequestId());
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

    /** Notification configuration OCID where test notification will be send. */
    @com.fasterxml.jackson.annotation.JsonProperty("occmDemandSignalNotificationConfId")
    private final String occmDemandSignalNotificationConfId;

    /**
     * Notification configuration OCID where test notification will be send.
     *
     * @return the value
     */
    public String getOccmDemandSignalNotificationConfId() {
        return occmDemandSignalNotificationConfId;
    }

    /** message that sent to target topic saved in notification configuration. */
    @com.fasterxml.jackson.annotation.JsonProperty("message")
    private final String message;

    /**
     * message that sent to target topic saved in notification configuration.
     *
     * @return the value
     */
    public String getMessage() {
        return message;
    }

    /** Request has been accepted for async processing. */
    public enum Status implements com.oracle.bmc.http.internal.BmcEnum {
        Accepted("ACCEPTED"),
        Succeeded("SUCCEEDED"),
        Failed("FAILED"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(Status.class);

        private final String value;
        private static java.util.Map<String, Status> map;

        static {
            map = new java.util.HashMap<>();
            for (Status v : Status.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        Status(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Status create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'Status', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** Request has been accepted for async processing. */
    @com.fasterxml.jackson.annotation.JsonProperty("status")
    private final Status status;

    /**
     * Request has been accepted for async processing.
     *
     * @return the value
     */
    public Status getStatus() {
        return status;
    }

    /**
     * Oracle-assigned Notifications opc-request-id used to trace the downstream publish operation.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("notificationRequestId")
    private final String notificationRequestId;

    /**
     * Oracle-assigned Notifications opc-request-id used to trace the downstream publish operation.
     *
     * @return the value
     */
    public String getNotificationRequestId() {
        return notificationRequestId;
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
        sb.append("TestNotification(");
        sb.append("super=").append(super.toString());
        sb.append("occmDemandSignalNotificationConfId=")
                .append(String.valueOf(this.occmDemandSignalNotificationConfId));
        sb.append(", message=").append(String.valueOf(this.message));
        sb.append(", status=").append(String.valueOf(this.status));
        sb.append(", notificationRequestId=").append(String.valueOf(this.notificationRequestId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TestNotification)) {
            return false;
        }

        TestNotification other = (TestNotification) o;
        return java.util.Objects.equals(
                        this.occmDemandSignalNotificationConfId,
                        other.occmDemandSignalNotificationConfId)
                && java.util.Objects.equals(this.message, other.message)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.notificationRequestId, other.notificationRequestId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.occmDemandSignalNotificationConfId == null
                                ? 43
                                : this.occmDemandSignalNotificationConfId.hashCode());
        result = (result * PRIME) + (this.message == null ? 43 : this.message.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result =
                (result * PRIME)
                        + (this.notificationRequestId == null
                                ? 43
                                : this.notificationRequestId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
