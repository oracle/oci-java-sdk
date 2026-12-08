/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.model;

/**
 * Request-scoped configuration for classifying customer-defined topics in text input. This
 * configuration is not stored as a reusable customer resource. The service evaluates the input
 * against all supplied topics and returns one classification result for each topic, in the same
 * order as the request. The request's {@code input} field must be omitted, {@code multimodalInput}
 * must contain exactly one text item, and {@code guardrailVersionConfig.guardrailVersion} must
 * specify a topic-supported guardrail version. The text item's {@code languageCode} is optional;
 * when provided, it must be {@code en} or an English regional variant. An invalid or non-English
 * language code produces an {@code UNSUPPORTED_LANGUAGE} error. Images in a mixed request are not
 * evaluated for customer-defined topics. <br>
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
        builder = TopicConfiguration.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TopicConfiguration
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"topics", "fewShotExamples"})
    public TopicConfiguration(
            java.util.List<TopicDefinition> topics,
            java.util.List<TopicModerationExample> fewShotExamples) {
        super();
        this.topics = topics;
        this.fewShotExamples = fewShotExamples;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The customer-defined topics to classify. A request can contain at most 25 topics. Topic
         * names must be unique after trimming leading and trailing whitespace and comparing
         * case-insensitively.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("topics")
        private java.util.List<TopicDefinition> topics;

        /**
         * The customer-defined topics to classify. A request can contain at most 25 topics. Topic
         * names must be unique after trimming leading and trailing whitespace and comparing
         * case-insensitively.
         *
         * @param topics the value to set
         * @return this builder
         */
        public Builder topics(java.util.List<TopicDefinition> topics) {
            this.topics = topics;
            this.__explicitlySet__.add("topics");
            return this;
        }
        /**
         * Optional labeled examples used to guide topic classification. Every classification must
         * contain exactly the names of the topics supplied in this request. Each value must be the
         * string {@code "true"} when its topic applies to the example text and {@code "false"}
         * otherwise.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("fewShotExamples")
        private java.util.List<TopicModerationExample> fewShotExamples;

        /**
         * Optional labeled examples used to guide topic classification. Every classification must
         * contain exactly the names of the topics supplied in this request. Each value must be the
         * string {@code "true"} when its topic applies to the example text and {@code "false"}
         * otherwise.
         *
         * @param fewShotExamples the value to set
         * @return this builder
         */
        public Builder fewShotExamples(java.util.List<TopicModerationExample> fewShotExamples) {
            this.fewShotExamples = fewShotExamples;
            this.__explicitlySet__.add("fewShotExamples");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TopicConfiguration build() {
            TopicConfiguration model = new TopicConfiguration(this.topics, this.fewShotExamples);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TopicConfiguration model) {
            if (model.wasPropertyExplicitlySet("topics")) {
                this.topics(model.getTopics());
            }
            if (model.wasPropertyExplicitlySet("fewShotExamples")) {
                this.fewShotExamples(model.getFewShotExamples());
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
     * The customer-defined topics to classify. A request can contain at most 25 topics. Topic names
     * must be unique after trimming leading and trailing whitespace and comparing
     * case-insensitively.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("topics")
    private final java.util.List<TopicDefinition> topics;

    /**
     * The customer-defined topics to classify. A request can contain at most 25 topics. Topic names
     * must be unique after trimming leading and trailing whitespace and comparing
     * case-insensitively.
     *
     * @return the value
     */
    public java.util.List<TopicDefinition> getTopics() {
        return topics;
    }

    /**
     * Optional labeled examples used to guide topic classification. Every classification must
     * contain exactly the names of the topics supplied in this request. Each value must be the
     * string {@code "true"} when its topic applies to the example text and {@code "false"}
     * otherwise.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("fewShotExamples")
    private final java.util.List<TopicModerationExample> fewShotExamples;

    /**
     * Optional labeled examples used to guide topic classification. Every classification must
     * contain exactly the names of the topics supplied in this request. Each value must be the
     * string {@code "true"} when its topic applies to the example text and {@code "false"}
     * otherwise.
     *
     * @return the value
     */
    public java.util.List<TopicModerationExample> getFewShotExamples() {
        return fewShotExamples;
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
        sb.append("TopicConfiguration(");
        sb.append("super=").append(super.toString());
        sb.append("topics=").append(String.valueOf(this.topics));
        sb.append(", fewShotExamples=").append(String.valueOf(this.fewShotExamples));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TopicConfiguration)) {
            return false;
        }

        TopicConfiguration other = (TopicConfiguration) o;
        return java.util.Objects.equals(this.topics, other.topics)
                && java.util.Objects.equals(this.fewShotExamples, other.fewShotExamples)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.topics == null ? 43 : this.topics.hashCode());
        result =
                (result * PRIME)
                        + (this.fewShotExamples == null ? 43 : this.fewShotExamples.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
