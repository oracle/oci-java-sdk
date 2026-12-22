/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Configuration settings to update for long-term memory behavior. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = EnterpriseAiLongTermMemoryConfigUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiLongTermMemoryConfigUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"extractionModelId", "embeddingModelId"})
    public EnterpriseAiLongTermMemoryConfigUpdateDetail(
            String extractionModelId, String embeddingModelId) {
        super();
        this.extractionModelId = extractionModelId;
        this.embeddingModelId = embeddingModelId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Identifier for the extraction model to use for long-term memory behavior. */
        @com.fasterxml.jackson.annotation.JsonProperty("extractionModelId")
        private String extractionModelId;

        /**
         * Identifier for the extraction model to use for long-term memory behavior.
         *
         * @param extractionModelId the value to set
         * @return this builder
         */
        public Builder extractionModelId(String extractionModelId) {
            this.extractionModelId = extractionModelId;
            this.__explicitlySet__.add("extractionModelId");
            return this;
        }
        /** Identifier for the embedding model to use for long-term memory behavior. */
        @com.fasterxml.jackson.annotation.JsonProperty("embeddingModelId")
        private String embeddingModelId;

        /**
         * Identifier for the embedding model to use for long-term memory behavior.
         *
         * @param embeddingModelId the value to set
         * @return this builder
         */
        public Builder embeddingModelId(String embeddingModelId) {
            this.embeddingModelId = embeddingModelId;
            this.__explicitlySet__.add("embeddingModelId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiLongTermMemoryConfigUpdateDetail build() {
            EnterpriseAiLongTermMemoryConfigUpdateDetail model =
                    new EnterpriseAiLongTermMemoryConfigUpdateDetail(
                            this.extractionModelId, this.embeddingModelId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiLongTermMemoryConfigUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("extractionModelId")) {
                this.extractionModelId(model.getExtractionModelId());
            }
            if (model.wasPropertyExplicitlySet("embeddingModelId")) {
                this.embeddingModelId(model.getEmbeddingModelId());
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

    /** Identifier for the extraction model to use for long-term memory behavior. */
    @com.fasterxml.jackson.annotation.JsonProperty("extractionModelId")
    private final String extractionModelId;

    /**
     * Identifier for the extraction model to use for long-term memory behavior.
     *
     * @return the value
     */
    public String getExtractionModelId() {
        return extractionModelId;
    }

    /** Identifier for the embedding model to use for long-term memory behavior. */
    @com.fasterxml.jackson.annotation.JsonProperty("embeddingModelId")
    private final String embeddingModelId;

    /**
     * Identifier for the embedding model to use for long-term memory behavior.
     *
     * @return the value
     */
    public String getEmbeddingModelId() {
        return embeddingModelId;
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
        sb.append("EnterpriseAiLongTermMemoryConfigUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("extractionModelId=").append(String.valueOf(this.extractionModelId));
        sb.append(", embeddingModelId=").append(String.valueOf(this.embeddingModelId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiLongTermMemoryConfigUpdateDetail)) {
            return false;
        }

        EnterpriseAiLongTermMemoryConfigUpdateDetail other =
                (EnterpriseAiLongTermMemoryConfigUpdateDetail) o;
        return java.util.Objects.equals(this.extractionModelId, other.extractionModelId)
                && java.util.Objects.equals(this.embeddingModelId, other.embeddingModelId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.extractionModelId == null ? 43 : this.extractionModelId.hashCode());
        result =
                (result * PRIME)
                        + (this.embeddingModelId == null ? 43 : this.embeddingModelId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
