/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.model;

/**
 * The classification result for a customer-defined topic. <br>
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
        builder = TopicModerationTopicResult.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TopicModerationTopicResult
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"name", "score", "isMatched"})
    public TopicModerationTopicResult(String name, Double score, String isMatched) {
        super();
        this.name = name;
        this.score = score;
        this.isMatched = isMatched;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The topic name, exactly as supplied in the request. The name contains 1 to 100
         * characters.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("name")
        private String name;

        /**
         * The topic name, exactly as supplied in the request. The name contains 1 to 100
         * characters.
         *
         * @param name the value to set
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            this.__explicitlySet__.add("name");
            return this;
        }
        /**
         * The binary topic score. A value of {@code 1.0} is always paired with {@code isMatched}
         * set to the string {@code "true"}; {@code 0.0} is always paired with {@code isMatched} set
         * to the string {@code "false"}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("score")
        private Double score;

        /**
         * The binary topic score. A value of {@code 1.0} is always paired with {@code isMatched}
         * set to the string {@code "true"}; {@code 0.0} is always paired with {@code isMatched} set
         * to the string {@code "false"}.
         *
         * @param score the value to set
         * @return this builder
         */
        public Builder score(Double score) {
            this.score = score;
            this.__explicitlySet__.add("score");
            return this;
        }
        /**
         * Indicates whether the input text was classified as matching this topic. The string {@code
         * "true"} is always paired with {@code score} set to {@code 1.0}; the string {@code
         * "false"} is always paired with {@code score} set to {@code 0.0}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isMatched")
        private String isMatched;

        /**
         * Indicates whether the input text was classified as matching this topic. The string {@code
         * "true"} is always paired with {@code score} set to {@code 1.0}; the string {@code
         * "false"} is always paired with {@code score} set to {@code 0.0}.
         *
         * @param isMatched the value to set
         * @return this builder
         */
        public Builder isMatched(String isMatched) {
            this.isMatched = isMatched;
            this.__explicitlySet__.add("isMatched");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TopicModerationTopicResult build() {
            TopicModerationTopicResult model =
                    new TopicModerationTopicResult(this.name, this.score, this.isMatched);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TopicModerationTopicResult model) {
            if (model.wasPropertyExplicitlySet("name")) {
                this.name(model.getName());
            }
            if (model.wasPropertyExplicitlySet("score")) {
                this.score(model.getScore());
            }
            if (model.wasPropertyExplicitlySet("isMatched")) {
                this.isMatched(model.getIsMatched());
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
     * The topic name, exactly as supplied in the request. The name contains 1 to 100 characters.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

    /**
     * The topic name, exactly as supplied in the request. The name contains 1 to 100 characters.
     *
     * @return the value
     */
    public String getName() {
        return name;
    }

    /**
     * The binary topic score. A value of {@code 1.0} is always paired with {@code isMatched} set to
     * the string {@code "true"}; {@code 0.0} is always paired with {@code isMatched} set to the
     * string {@code "false"}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("score")
    private final Double score;

    /**
     * The binary topic score. A value of {@code 1.0} is always paired with {@code isMatched} set to
     * the string {@code "true"}; {@code 0.0} is always paired with {@code isMatched} set to the
     * string {@code "false"}.
     *
     * @return the value
     */
    public Double getScore() {
        return score;
    }

    /**
     * Indicates whether the input text was classified as matching this topic. The string {@code
     * "true"} is always paired with {@code score} set to {@code 1.0}; the string {@code "false"} is
     * always paired with {@code score} set to {@code 0.0}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isMatched")
    private final String isMatched;

    /**
     * Indicates whether the input text was classified as matching this topic. The string {@code
     * "true"} is always paired with {@code score} set to {@code 1.0}; the string {@code "false"} is
     * always paired with {@code score} set to {@code 0.0}.
     *
     * @return the value
     */
    public String getIsMatched() {
        return isMatched;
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
        sb.append("TopicModerationTopicResult(");
        sb.append("super=").append(super.toString());
        sb.append("name=").append(String.valueOf(this.name));
        sb.append(", score=").append(String.valueOf(this.score));
        sb.append(", isMatched=").append(String.valueOf(this.isMatched));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TopicModerationTopicResult)) {
            return false;
        }

        TopicModerationTopicResult other = (TopicModerationTopicResult) o;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.score, other.score)
                && java.util.Objects.equals(this.isMatched, other.isMatched)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.score == null ? 43 : this.score.hashCode());
        result = (result * PRIME) + (this.isMatched == null ? 43 : this.isMatched.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
