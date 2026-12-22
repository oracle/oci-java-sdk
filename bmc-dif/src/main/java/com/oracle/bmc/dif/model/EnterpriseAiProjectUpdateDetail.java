/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Configuration to update for Enterprise AI Project. <br>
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
        builder = EnterpriseAiProjectUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiProjectUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "conversationConfig",
        "longTermMemoryConfig",
        "shortTermMemoryOptimizationConfig"
    })
    public EnterpriseAiProjectUpdateDetail(
            EnterpriseAiConversationConfig conversationConfig,
            EnterpriseAiLongTermMemoryConfigUpdateDetail longTermMemoryConfig,
            EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
                    shortTermMemoryOptimizationConfig) {
        super();
        this.conversationConfig = conversationConfig;
        this.longTermMemoryConfig = longTermMemoryConfig;
        this.shortTermMemoryOptimizationConfig = shortTermMemoryOptimizationConfig;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {

        @com.fasterxml.jackson.annotation.JsonProperty("conversationConfig")
        private EnterpriseAiConversationConfig conversationConfig;

        public Builder conversationConfig(EnterpriseAiConversationConfig conversationConfig) {
            this.conversationConfig = conversationConfig;
            this.__explicitlySet__.add("conversationConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("longTermMemoryConfig")
        private EnterpriseAiLongTermMemoryConfigUpdateDetail longTermMemoryConfig;

        public Builder longTermMemoryConfig(
                EnterpriseAiLongTermMemoryConfigUpdateDetail longTermMemoryConfig) {
            this.longTermMemoryConfig = longTermMemoryConfig;
            this.__explicitlySet__.add("longTermMemoryConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("shortTermMemoryOptimizationConfig")
        private EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
                shortTermMemoryOptimizationConfig;

        public Builder shortTermMemoryOptimizationConfig(
                EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
                        shortTermMemoryOptimizationConfig) {
            this.shortTermMemoryOptimizationConfig = shortTermMemoryOptimizationConfig;
            this.__explicitlySet__.add("shortTermMemoryOptimizationConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiProjectUpdateDetail build() {
            EnterpriseAiProjectUpdateDetail model =
                    new EnterpriseAiProjectUpdateDetail(
                            this.conversationConfig,
                            this.longTermMemoryConfig,
                            this.shortTermMemoryOptimizationConfig);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiProjectUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("conversationConfig")) {
                this.conversationConfig(model.getConversationConfig());
            }
            if (model.wasPropertyExplicitlySet("longTermMemoryConfig")) {
                this.longTermMemoryConfig(model.getLongTermMemoryConfig());
            }
            if (model.wasPropertyExplicitlySet("shortTermMemoryOptimizationConfig")) {
                this.shortTermMemoryOptimizationConfig(
                        model.getShortTermMemoryOptimizationConfig());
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

    @com.fasterxml.jackson.annotation.JsonProperty("conversationConfig")
    private final EnterpriseAiConversationConfig conversationConfig;

    public EnterpriseAiConversationConfig getConversationConfig() {
        return conversationConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("longTermMemoryConfig")
    private final EnterpriseAiLongTermMemoryConfigUpdateDetail longTermMemoryConfig;

    public EnterpriseAiLongTermMemoryConfigUpdateDetail getLongTermMemoryConfig() {
        return longTermMemoryConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("shortTermMemoryOptimizationConfig")
    private final EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
            shortTermMemoryOptimizationConfig;

    public EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
            getShortTermMemoryOptimizationConfig() {
        return shortTermMemoryOptimizationConfig;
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
        sb.append("EnterpriseAiProjectUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("conversationConfig=").append(String.valueOf(this.conversationConfig));
        sb.append(", longTermMemoryConfig=").append(String.valueOf(this.longTermMemoryConfig));
        sb.append(", shortTermMemoryOptimizationConfig=")
                .append(String.valueOf(this.shortTermMemoryOptimizationConfig));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiProjectUpdateDetail)) {
            return false;
        }

        EnterpriseAiProjectUpdateDetail other = (EnterpriseAiProjectUpdateDetail) o;
        return java.util.Objects.equals(this.conversationConfig, other.conversationConfig)
                && java.util.Objects.equals(this.longTermMemoryConfig, other.longTermMemoryConfig)
                && java.util.Objects.equals(
                        this.shortTermMemoryOptimizationConfig,
                        other.shortTermMemoryOptimizationConfig)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.conversationConfig == null
                                ? 43
                                : this.conversationConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.longTermMemoryConfig == null
                                ? 43
                                : this.longTermMemoryConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.shortTermMemoryOptimizationConfig == null
                                ? 43
                                : this.shortTermMemoryOptimizationConfig.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
