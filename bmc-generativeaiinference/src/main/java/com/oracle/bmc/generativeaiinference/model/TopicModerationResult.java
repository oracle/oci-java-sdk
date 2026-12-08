/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.model;

/**
 * The topic classification results for the text input. This property is present only when {@code
 * topicConfig} is supplied in the request. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231130")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = TopicModerationResult.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TopicModerationResult
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"topics"})
    public TopicModerationResult(java.util.List<TopicModerationTopicResult> topics) {
        super();
        this.topics = topics;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The classification results for all configured topics, returned in the same order as the
         * topics in the request.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("topics")
        private java.util.List<TopicModerationTopicResult> topics;

        /**
         * The classification results for all configured topics, returned in the same order as the
         * topics in the request.
         *
         * @param topics the value to set
         * @return this builder
         */
        public Builder topics(java.util.List<TopicModerationTopicResult> topics) {
            this.topics = topics;
            this.__explicitlySet__.add("topics");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TopicModerationResult build() {
            TopicModerationResult model = new TopicModerationResult(this.topics);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TopicModerationResult model) {
            if (model.wasPropertyExplicitlySet("topics")) {
                this.topics(model.getTopics());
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
     * The classification results for all configured topics, returned in the same order as the
     * topics in the request.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("topics")
    private final java.util.List<TopicModerationTopicResult> topics;

    /**
     * The classification results for all configured topics, returned in the same order as the
     * topics in the request.
     *
     * @return the value
     */
    public java.util.List<TopicModerationTopicResult> getTopics() {
        return topics;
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
        sb.append("TopicModerationResult(");
        sb.append("super=").append(super.toString());
        sb.append("topics=").append(String.valueOf(this.topics));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TopicModerationResult)) {
            return false;
        }

        TopicModerationResult other = (TopicModerationResult) o;
        return java.util.Objects.equals(this.topics, other.topics) && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.topics == null ? 43 : this.topics.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
