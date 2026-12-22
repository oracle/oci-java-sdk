/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.queue.model;

/**
 * FIFO-specific configuration selected at creation and immutable after creation. This field is only
 * applicable when {@code queueType} is {@code FIFO}. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210201")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = FifoQueueConfig.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class FifoQueueConfig
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "isContentBasedDedupEnabled",
        "deduplicationWindowSeconds",
        "maxInflightPerChannel"
    })
    public FifoQueueConfig(
            IsContentBasedDedupEnabled isContentBasedDedupEnabled,
            Integer deduplicationWindowSeconds,
            Integer maxInflightPerChannel) {
        super();
        this.isContentBasedDedupEnabled = isContentBasedDedupEnabled;
        this.deduplicationWindowSeconds = deduplicationWindowSeconds;
        this.maxInflightPerChannel = maxInflightPerChannel;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * If TRUE, deduplication is derived from the message payload when a deduplication id is not
         * provided. This setting is immutable after creation.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isContentBasedDedupEnabled")
        private IsContentBasedDedupEnabled isContentBasedDedupEnabled;

        /**
         * If TRUE, deduplication is derived from the message payload when a deduplication id is not
         * provided. This setting is immutable after creation.
         *
         * @param isContentBasedDedupEnabled the value to set
         * @return this builder
         */
        public Builder isContentBasedDedupEnabled(
                IsContentBasedDedupEnabled isContentBasedDedupEnabled) {
            this.isContentBasedDedupEnabled = isContentBasedDedupEnabled;
            this.__explicitlySet__.add("isContentBasedDedupEnabled");
            return this;
        }
        /**
         * The deduplication window for FIFO queues, in seconds. This setting is immutable after
         * creation.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("deduplicationWindowSeconds")
        private Integer deduplicationWindowSeconds;

        /**
         * The deduplication window for FIFO queues, in seconds. This setting is immutable after
         * creation.
         *
         * @param deduplicationWindowSeconds the value to set
         * @return this builder
         */
        public Builder deduplicationWindowSeconds(Integer deduplicationWindowSeconds) {
            this.deduplicationWindowSeconds = deduplicationWindowSeconds;
            this.__explicitlySet__.add("deduplicationWindowSeconds");
            return this;
        }
        /**
         * The maximum number of in-flight messages per channel for a single-message receive. The
         * only supported value is 1. GetMessages can return one ordered batch of up to limit
         * messages from an idle channel, even when limit exceeds this setting. No further messages
         * can be received from that channel until all messages from the batch have left the
         * in-flight state, for example through deletion or visibility expiry.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("maxInflightPerChannel")
        private Integer maxInflightPerChannel;

        /**
         * The maximum number of in-flight messages per channel for a single-message receive. The
         * only supported value is 1. GetMessages can return one ordered batch of up to limit
         * messages from an idle channel, even when limit exceeds this setting. No further messages
         * can be received from that channel until all messages from the batch have left the
         * in-flight state, for example through deletion or visibility expiry.
         *
         * @param maxInflightPerChannel the value to set
         * @return this builder
         */
        public Builder maxInflightPerChannel(Integer maxInflightPerChannel) {
            this.maxInflightPerChannel = maxInflightPerChannel;
            this.__explicitlySet__.add("maxInflightPerChannel");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public FifoQueueConfig build() {
            FifoQueueConfig model =
                    new FifoQueueConfig(
                            this.isContentBasedDedupEnabled,
                            this.deduplicationWindowSeconds,
                            this.maxInflightPerChannel);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(FifoQueueConfig model) {
            if (model.wasPropertyExplicitlySet("isContentBasedDedupEnabled")) {
                this.isContentBasedDedupEnabled(model.getIsContentBasedDedupEnabled());
            }
            if (model.wasPropertyExplicitlySet("deduplicationWindowSeconds")) {
                this.deduplicationWindowSeconds(model.getDeduplicationWindowSeconds());
            }
            if (model.wasPropertyExplicitlySet("maxInflightPerChannel")) {
                this.maxInflightPerChannel(model.getMaxInflightPerChannel());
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
     * If TRUE, deduplication is derived from the message payload when a deduplication id is not
     * provided. This setting is immutable after creation.
     */
    public enum IsContentBasedDedupEnabled implements com.oracle.bmc.http.internal.BmcEnum {
        True("TRUE"),
        False("FALSE"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(IsContentBasedDedupEnabled.class);

        private final String value;
        private static java.util.Map<String, IsContentBasedDedupEnabled> map;

        static {
            map = new java.util.HashMap<>();
            for (IsContentBasedDedupEnabled v : IsContentBasedDedupEnabled.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        IsContentBasedDedupEnabled(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static IsContentBasedDedupEnabled create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'IsContentBasedDedupEnabled', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * If TRUE, deduplication is derived from the message payload when a deduplication id is not
     * provided. This setting is immutable after creation.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isContentBasedDedupEnabled")
    private final IsContentBasedDedupEnabled isContentBasedDedupEnabled;

    /**
     * If TRUE, deduplication is derived from the message payload when a deduplication id is not
     * provided. This setting is immutable after creation.
     *
     * @return the value
     */
    public IsContentBasedDedupEnabled getIsContentBasedDedupEnabled() {
        return isContentBasedDedupEnabled;
    }

    /**
     * The deduplication window for FIFO queues, in seconds. This setting is immutable after
     * creation.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("deduplicationWindowSeconds")
    private final Integer deduplicationWindowSeconds;

    /**
     * The deduplication window for FIFO queues, in seconds. This setting is immutable after
     * creation.
     *
     * @return the value
     */
    public Integer getDeduplicationWindowSeconds() {
        return deduplicationWindowSeconds;
    }

    /**
     * The maximum number of in-flight messages per channel for a single-message receive. The only
     * supported value is 1. GetMessages can return one ordered batch of up to limit messages from
     * an idle channel, even when limit exceeds this setting. No further messages can be received
     * from that channel until all messages from the batch have left the in-flight state, for
     * example through deletion or visibility expiry.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("maxInflightPerChannel")
    private final Integer maxInflightPerChannel;

    /**
     * The maximum number of in-flight messages per channel for a single-message receive. The only
     * supported value is 1. GetMessages can return one ordered batch of up to limit messages from
     * an idle channel, even when limit exceeds this setting. No further messages can be received
     * from that channel until all messages from the batch have left the in-flight state, for
     * example through deletion or visibility expiry.
     *
     * @return the value
     */
    public Integer getMaxInflightPerChannel() {
        return maxInflightPerChannel;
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
        sb.append("FifoQueueConfig(");
        sb.append("super=").append(super.toString());
        sb.append("isContentBasedDedupEnabled=")
                .append(String.valueOf(this.isContentBasedDedupEnabled));
        sb.append(", deduplicationWindowSeconds=")
                .append(String.valueOf(this.deduplicationWindowSeconds));
        sb.append(", maxInflightPerChannel=").append(String.valueOf(this.maxInflightPerChannel));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof FifoQueueConfig)) {
            return false;
        }

        FifoQueueConfig other = (FifoQueueConfig) o;
        return java.util.Objects.equals(
                        this.isContentBasedDedupEnabled, other.isContentBasedDedupEnabled)
                && java.util.Objects.equals(
                        this.deduplicationWindowSeconds, other.deduplicationWindowSeconds)
                && java.util.Objects.equals(this.maxInflightPerChannel, other.maxInflightPerChannel)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.isContentBasedDedupEnabled == null
                                ? 43
                                : this.isContentBasedDedupEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.deduplicationWindowSeconds == null
                                ? 43
                                : this.deduplicationWindowSeconds.hashCode());
        result =
                (result * PRIME)
                        + (this.maxInflightPerChannel == null
                                ? 43
                                : this.maxInflightPerChannel.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
