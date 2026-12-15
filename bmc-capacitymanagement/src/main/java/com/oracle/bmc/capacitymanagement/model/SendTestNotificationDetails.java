/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Details about test notification will be sent to target topic <br>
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
        builder = SendTestNotificationDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class SendTestNotificationDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"occmDemandSignalNotificationConfId", "message"})
    public SendTestNotificationDetails(String occmDemandSignalNotificationConfId, String message) {
        super();
        this.occmDemandSignalNotificationConfId = occmDemandSignalNotificationConfId;
        this.message = message;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Notification configuration OCID */
        @com.fasterxml.jackson.annotation.JsonProperty("occmDemandSignalNotificationConfId")
        private String occmDemandSignalNotificationConfId;

        /**
         * Notification configuration OCID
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
        /**
         * The message to send to the configured topic. When omitted, sends "This is a test
         * notification."
         */
        @com.fasterxml.jackson.annotation.JsonProperty("message")
        private String message;

        /**
         * The message to send to the configured topic. When omitted, sends "This is a test
         * notification."
         *
         * @param message the value to set
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            this.__explicitlySet__.add("message");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public SendTestNotificationDetails build() {
            SendTestNotificationDetails model =
                    new SendTestNotificationDetails(
                            this.occmDemandSignalNotificationConfId, this.message);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(SendTestNotificationDetails model) {
            if (model.wasPropertyExplicitlySet("occmDemandSignalNotificationConfId")) {
                this.occmDemandSignalNotificationConfId(
                        model.getOccmDemandSignalNotificationConfId());
            }
            if (model.wasPropertyExplicitlySet("message")) {
                this.message(model.getMessage());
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

    /** Notification configuration OCID */
    @com.fasterxml.jackson.annotation.JsonProperty("occmDemandSignalNotificationConfId")
    private final String occmDemandSignalNotificationConfId;

    /**
     * Notification configuration OCID
     *
     * @return the value
     */
    public String getOccmDemandSignalNotificationConfId() {
        return occmDemandSignalNotificationConfId;
    }

    /**
     * The message to send to the configured topic. When omitted, sends "This is a test
     * notification."
     */
    @com.fasterxml.jackson.annotation.JsonProperty("message")
    private final String message;

    /**
     * The message to send to the configured topic. When omitted, sends "This is a test
     * notification."
     *
     * @return the value
     */
    public String getMessage() {
        return message;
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
        sb.append("SendTestNotificationDetails(");
        sb.append("super=").append(super.toString());
        sb.append("occmDemandSignalNotificationConfId=")
                .append(String.valueOf(this.occmDemandSignalNotificationConfId));
        sb.append(", message=").append(String.valueOf(this.message));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SendTestNotificationDetails)) {
            return false;
        }

        SendTestNotificationDetails other = (SendTestNotificationDetails) o;
        return java.util.Objects.equals(
                        this.occmDemandSignalNotificationConfId,
                        other.occmDemandSignalNotificationConfId)
                && java.util.Objects.equals(this.message, other.message)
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
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
