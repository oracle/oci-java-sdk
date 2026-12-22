/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.queue.model;

/**
 * Object that represents a message to publish into a queue. For FIFO queues, metadata and
 * metadata.channelId are required. The channel ID is the ordering key within the queue. For
 * Standard queues, channel metadata remains optional and identifies a fair subqueue. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = PutMessagesDetailsEntry.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class PutMessagesDetailsEntry
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"content", "messageDeduplicationId", "metadata"})
    public PutMessagesDetailsEntry(
            String content, String messageDeduplicationId, MessageMetadata metadata) {
        super();
        this.content = content;
        this.messageDeduplicationId = messageDeduplicationId;
        this.metadata = metadata;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The content of the message */
        @com.fasterxml.jackson.annotation.JsonProperty("content")
        private String content;

        /**
         * The content of the message
         *
         * @param content the value to set
         * @return this builder
         */
        public Builder content(String content) {
            this.content = content;
            this.__explicitlySet__.add("content");
            return this;
        }
        /**
         * For FIFO queues, identifies a message for deduplication within the configured window.
         * Deduplication is scoped to the queue and channel; the same ID in different channels
         * identifies independent messages. Messages are evaluated in request order. Required when
         * content-based deduplication is disabled. When enabled, an omitted ID uses the message
         * body; an explicit ID takes precedence.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("messageDeduplicationId")
        private String messageDeduplicationId;

        /**
         * For FIFO queues, identifies a message for deduplication within the configured window.
         * Deduplication is scoped to the queue and channel; the same ID in different channels
         * identifies independent messages. Messages are evaluated in request order. Required when
         * content-based deduplication is disabled. When enabled, an omitted ID uses the message
         * body; an explicit ID takes precedence.
         *
         * @param messageDeduplicationId the value to set
         * @return this builder
         */
        public Builder messageDeduplicationId(String messageDeduplicationId) {
            this.messageDeduplicationId = messageDeduplicationId;
            this.__explicitlySet__.add("messageDeduplicationId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("metadata")
        private MessageMetadata metadata;

        public Builder metadata(MessageMetadata metadata) {
            this.metadata = metadata;
            this.__explicitlySet__.add("metadata");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public PutMessagesDetailsEntry build() {
            PutMessagesDetailsEntry model =
                    new PutMessagesDetailsEntry(
                            this.content, this.messageDeduplicationId, this.metadata);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PutMessagesDetailsEntry model) {
            if (model.wasPropertyExplicitlySet("content")) {
                this.content(model.getContent());
            }
            if (model.wasPropertyExplicitlySet("messageDeduplicationId")) {
                this.messageDeduplicationId(model.getMessageDeduplicationId());
            }
            if (model.wasPropertyExplicitlySet("metadata")) {
                this.metadata(model.getMetadata());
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

    /** The content of the message */
    @com.fasterxml.jackson.annotation.JsonProperty("content")
    private final String content;

    /**
     * The content of the message
     *
     * @return the value
     */
    public String getContent() {
        return content;
    }

    /**
     * For FIFO queues, identifies a message for deduplication within the configured window.
     * Deduplication is scoped to the queue and channel; the same ID in different channels
     * identifies independent messages. Messages are evaluated in request order. Required when
     * content-based deduplication is disabled. When enabled, an omitted ID uses the message body;
     * an explicit ID takes precedence.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("messageDeduplicationId")
    private final String messageDeduplicationId;

    /**
     * For FIFO queues, identifies a message for deduplication within the configured window.
     * Deduplication is scoped to the queue and channel; the same ID in different channels
     * identifies independent messages. Messages are evaluated in request order. Required when
     * content-based deduplication is disabled. When enabled, an omitted ID uses the message body;
     * an explicit ID takes precedence.
     *
     * @return the value
     */
    public String getMessageDeduplicationId() {
        return messageDeduplicationId;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("metadata")
    private final MessageMetadata metadata;

    public MessageMetadata getMetadata() {
        return metadata;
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
        sb.append("PutMessagesDetailsEntry(");
        sb.append("super=").append(super.toString());
        sb.append("content=").append(String.valueOf(this.content));
        sb.append(", messageDeduplicationId=").append(String.valueOf(this.messageDeduplicationId));
        sb.append(", metadata=").append(String.valueOf(this.metadata));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PutMessagesDetailsEntry)) {
            return false;
        }

        PutMessagesDetailsEntry other = (PutMessagesDetailsEntry) o;
        return java.util.Objects.equals(this.content, other.content)
                && java.util.Objects.equals(
                        this.messageDeduplicationId, other.messageDeduplicationId)
                && java.util.Objects.equals(this.metadata, other.metadata)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.content == null ? 43 : this.content.hashCode());
        result =
                (result * PRIME)
                        + (this.messageDeduplicationId == null
                                ? 43
                                : this.messageDeduplicationId.hashCode());
        result = (result * PRIME) + (this.metadata == null ? 43 : this.metadata.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
