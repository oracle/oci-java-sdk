/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.queue.model;

/**
 * A message that has been published to a queue. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = PutMessage.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class PutMessage extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"id", "sequenceNumber", "isDeduplicated", "expireAfter"})
    public PutMessage(
            Long id, Long sequenceNumber, Boolean isDeduplicated, java.util.Date expireAfter) {
        super();
        this.id = id;
        this.sequenceNumber = sequenceNumber;
        this.isDeduplicated = isDeduplicated;
        this.expireAfter = expireAfter;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The ID of the message. */
        @com.fasterxml.jackson.annotation.JsonProperty("id")
        private Long id;

        /**
         * The ID of the message.
         *
         * @param id the value to set
         * @return this builder
         */
        public Builder id(Long id) {
            this.id = id;
            this.__explicitlySet__.add("id");
            return this;
        }
        /**
         * For FIFO queues, the sequence number assigned to this message within its channel.
         * Sequence numbers increase for newly inserted messages in the same queue and channel and
         * remain stable for the lifetime of each message. They do not define an order across
         * channels. Newly inserted FIFO messages consume new sequence numbers in request order.
         * Deduplicated FIFO messages return the existing sequence number of the matching message
         * and do not consume a new sequence number.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("sequenceNumber")
        private Long sequenceNumber;

        /**
         * For FIFO queues, the sequence number assigned to this message within its channel.
         * Sequence numbers increase for newly inserted messages in the same queue and channel and
         * remain stable for the lifetime of each message. They do not define an order across
         * channels. Newly inserted FIFO messages consume new sequence numbers in request order.
         * Deduplicated FIFO messages return the existing sequence number of the matching message
         * and do not consume a new sequence number.
         *
         * @param sequenceNumber the value to set
         * @return this builder
         */
        public Builder sequenceNumber(Long sequenceNumber) {
            this.sequenceNumber = sequenceNumber;
            this.__explicitlySet__.add("sequenceNumber");
            return this;
        }
        /**
         * For FIFO queues, indicates whether this message entry was deduplicated against an
         * existing message. A deduplicated entry is not an error and returns the existing message
         * identifier and sequence number.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isDeduplicated")
        private Boolean isDeduplicated;

        /**
         * For FIFO queues, indicates whether this message entry was deduplicated against an
         * existing message. A deduplicated entry is not an error and returns the existing message
         * identifier and sequence number.
         *
         * @param isDeduplicated the value to set
         * @return this builder
         */
        public Builder isDeduplicated(Boolean isDeduplicated) {
            this.isDeduplicated = isDeduplicated;
            this.__explicitlySet__.add("isDeduplicated");
            return this;
        }
        /**
         * The time after which the message will be automatically deleted, expressed in [RFC
         * 3339](https://tools.ietf.org/rfc/rfc3339) timestamp format.
         *
         * <p>Example: {@code 2018-04-20T00:00:07.405Z}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("expireAfter")
        private java.util.Date expireAfter;

        /**
         * The time after which the message will be automatically deleted, expressed in [RFC
         * 3339](https://tools.ietf.org/rfc/rfc3339) timestamp format.
         *
         * <p>Example: {@code 2018-04-20T00:00:07.405Z}
         *
         * @param expireAfter the value to set
         * @return this builder
         */
        public Builder expireAfter(java.util.Date expireAfter) {
            this.expireAfter = expireAfter;
            this.__explicitlySet__.add("expireAfter");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public PutMessage build() {
            PutMessage model =
                    new PutMessage(
                            this.id, this.sequenceNumber, this.isDeduplicated, this.expireAfter);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PutMessage model) {
            if (model.wasPropertyExplicitlySet("id")) {
                this.id(model.getId());
            }
            if (model.wasPropertyExplicitlySet("sequenceNumber")) {
                this.sequenceNumber(model.getSequenceNumber());
            }
            if (model.wasPropertyExplicitlySet("isDeduplicated")) {
                this.isDeduplicated(model.getIsDeduplicated());
            }
            if (model.wasPropertyExplicitlySet("expireAfter")) {
                this.expireAfter(model.getExpireAfter());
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

    /** The ID of the message. */
    @com.fasterxml.jackson.annotation.JsonProperty("id")
    private final Long id;

    /**
     * The ID of the message.
     *
     * @return the value
     */
    public Long getId() {
        return id;
    }

    /**
     * For FIFO queues, the sequence number assigned to this message within its channel. Sequence
     * numbers increase for newly inserted messages in the same queue and channel and remain stable
     * for the lifetime of each message. They do not define an order across channels. Newly inserted
     * FIFO messages consume new sequence numbers in request order. Deduplicated FIFO messages
     * return the existing sequence number of the matching message and do not consume a new sequence
     * number.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("sequenceNumber")
    private final Long sequenceNumber;

    /**
     * For FIFO queues, the sequence number assigned to this message within its channel. Sequence
     * numbers increase for newly inserted messages in the same queue and channel and remain stable
     * for the lifetime of each message. They do not define an order across channels. Newly inserted
     * FIFO messages consume new sequence numbers in request order. Deduplicated FIFO messages
     * return the existing sequence number of the matching message and do not consume a new sequence
     * number.
     *
     * @return the value
     */
    public Long getSequenceNumber() {
        return sequenceNumber;
    }

    /**
     * For FIFO queues, indicates whether this message entry was deduplicated against an existing
     * message. A deduplicated entry is not an error and returns the existing message identifier and
     * sequence number.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isDeduplicated")
    private final Boolean isDeduplicated;

    /**
     * For FIFO queues, indicates whether this message entry was deduplicated against an existing
     * message. A deduplicated entry is not an error and returns the existing message identifier and
     * sequence number.
     *
     * @return the value
     */
    public Boolean getIsDeduplicated() {
        return isDeduplicated;
    }

    /**
     * The time after which the message will be automatically deleted, expressed in [RFC
     * 3339](https://tools.ietf.org/rfc/rfc3339) timestamp format.
     *
     * <p>Example: {@code 2018-04-20T00:00:07.405Z}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("expireAfter")
    private final java.util.Date expireAfter;

    /**
     * The time after which the message will be automatically deleted, expressed in [RFC
     * 3339](https://tools.ietf.org/rfc/rfc3339) timestamp format.
     *
     * <p>Example: {@code 2018-04-20T00:00:07.405Z}
     *
     * @return the value
     */
    public java.util.Date getExpireAfter() {
        return expireAfter;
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
        sb.append("PutMessage(");
        sb.append("super=").append(super.toString());
        sb.append("id=").append(String.valueOf(this.id));
        sb.append(", sequenceNumber=").append(String.valueOf(this.sequenceNumber));
        sb.append(", isDeduplicated=").append(String.valueOf(this.isDeduplicated));
        sb.append(", expireAfter=").append(String.valueOf(this.expireAfter));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PutMessage)) {
            return false;
        }

        PutMessage other = (PutMessage) o;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.sequenceNumber, other.sequenceNumber)
                && java.util.Objects.equals(this.isDeduplicated, other.isDeduplicated)
                && java.util.Objects.equals(this.expireAfter, other.expireAfter)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.id == null ? 43 : this.id.hashCode());
        result =
                (result * PRIME)
                        + (this.sequenceNumber == null ? 43 : this.sequenceNumber.hashCode());
        result =
                (result * PRIME)
                        + (this.isDeduplicated == null ? 43 : this.isDeduplicated.hashCode());
        result = (result * PRIME) + (this.expireAfter == null ? 43 : this.expireAfter.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
