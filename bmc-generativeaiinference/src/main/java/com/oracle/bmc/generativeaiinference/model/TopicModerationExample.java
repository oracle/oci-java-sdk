/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.model;

/**
 * A labeled text example for the complete set of topics in a topic moderation configuration. <br>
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
        builder = TopicModerationExample.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TopicModerationExample
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"userText", "classification"})
    public TopicModerationExample(String userText, java.util.Map<String, String> classification) {
        super();
        this.userText = userText;
        this.classification = classification;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The example text to classify. */
        @com.fasterxml.jackson.annotation.JsonProperty("userText")
        private String userText;

        /**
         * The example text to classify.
         *
         * @param userText the value to set
         * @return this builder
         */
        public Builder userText(String userText) {
            this.userText = userText;
            this.__explicitlySet__.add("userText");
            return this;
        }
        /**
         * A map whose keys exactly match the configured topic names. Each value must be the string
         * {@code "true"} when its topic applies to {@code userText} and {@code "false"} otherwise.
         * The service validates the keys against {@code topics} and rejects values other than these
         * two lowercase strings.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("classification")
        private java.util.Map<String, String> classification;

        /**
         * A map whose keys exactly match the configured topic names. Each value must be the string
         * {@code "true"} when its topic applies to {@code userText} and {@code "false"} otherwise.
         * The service validates the keys against {@code topics} and rejects values other than these
         * two lowercase strings.
         *
         * @param classification the value to set
         * @return this builder
         */
        public Builder classification(java.util.Map<String, String> classification) {
            this.classification = classification;
            this.__explicitlySet__.add("classification");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TopicModerationExample build() {
            TopicModerationExample model =
                    new TopicModerationExample(this.userText, this.classification);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TopicModerationExample model) {
            if (model.wasPropertyExplicitlySet("userText")) {
                this.userText(model.getUserText());
            }
            if (model.wasPropertyExplicitlySet("classification")) {
                this.classification(model.getClassification());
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

    /** The example text to classify. */
    @com.fasterxml.jackson.annotation.JsonProperty("userText")
    private final String userText;

    /**
     * The example text to classify.
     *
     * @return the value
     */
    public String getUserText() {
        return userText;
    }

    /**
     * A map whose keys exactly match the configured topic names. Each value must be the string
     * {@code "true"} when its topic applies to {@code userText} and {@code "false"} otherwise. The
     * service validates the keys against {@code topics} and rejects values other than these two
     * lowercase strings.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("classification")
    private final java.util.Map<String, String> classification;

    /**
     * A map whose keys exactly match the configured topic names. Each value must be the string
     * {@code "true"} when its topic applies to {@code userText} and {@code "false"} otherwise. The
     * service validates the keys against {@code topics} and rejects values other than these two
     * lowercase strings.
     *
     * @return the value
     */
    public java.util.Map<String, String> getClassification() {
        return classification;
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
        sb.append("TopicModerationExample(");
        sb.append("super=").append(super.toString());
        sb.append("userText=").append(String.valueOf(this.userText));
        sb.append(", classification=").append(String.valueOf(this.classification));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TopicModerationExample)) {
            return false;
        }

        TopicModerationExample other = (TopicModerationExample) o;
        return java.util.Objects.equals(this.userText, other.userText)
                && java.util.Objects.equals(this.classification, other.classification)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.userText == null ? 43 : this.userText.hashCode());
        result =
                (result * PRIME)
                        + (this.classification == null ? 43 : this.classification.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
