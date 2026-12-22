/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Enterprise AI hosted application configuration to update. When a nested object is provided,
 * omitted fields are not merged from the existing stack configuration. Fields with create defaults
 * are defaulted before execution. <br>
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
        builder = EnterpriseAiApplicationUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiApplicationUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "inboundAuthConfig",
        "inboundNetworkingConfig",
        "outboundNetworkingConfig",
        "scalingConfig",
        "environmentVariables",
        "storageConfigs"
    })
    public EnterpriseAiApplicationUpdateDetail(
            EnterpriseAiInboundAuthConfigUpdateDetail inboundAuthConfig,
            EnterpriseAiInboundNetworkingConfigUpdateDetail inboundNetworkingConfig,
            EnterpriseAiOutboundNetworkingConfigUpdateDetail outboundNetworkingConfig,
            EnterpriseAiScalingConfig scalingConfig,
            java.util.List<EnterpriseAiEnvVarUpdateDetail> environmentVariables,
            java.util.List<EnterpriseAiStorageConfigUpdateDetail> storageConfigs) {
        super();
        this.inboundAuthConfig = inboundAuthConfig;
        this.inboundNetworkingConfig = inboundNetworkingConfig;
        this.outboundNetworkingConfig = outboundNetworkingConfig;
        this.scalingConfig = scalingConfig;
        this.environmentVariables = environmentVariables;
        this.storageConfigs = storageConfigs;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {

        @com.fasterxml.jackson.annotation.JsonProperty("inboundAuthConfig")
        private EnterpriseAiInboundAuthConfigUpdateDetail inboundAuthConfig;

        public Builder inboundAuthConfig(
                EnterpriseAiInboundAuthConfigUpdateDetail inboundAuthConfig) {
            this.inboundAuthConfig = inboundAuthConfig;
            this.__explicitlySet__.add("inboundAuthConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("inboundNetworkingConfig")
        private EnterpriseAiInboundNetworkingConfigUpdateDetail inboundNetworkingConfig;

        public Builder inboundNetworkingConfig(
                EnterpriseAiInboundNetworkingConfigUpdateDetail inboundNetworkingConfig) {
            this.inboundNetworkingConfig = inboundNetworkingConfig;
            this.__explicitlySet__.add("inboundNetworkingConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("outboundNetworkingConfig")
        private EnterpriseAiOutboundNetworkingConfigUpdateDetail outboundNetworkingConfig;

        public Builder outboundNetworkingConfig(
                EnterpriseAiOutboundNetworkingConfigUpdateDetail outboundNetworkingConfig) {
            this.outboundNetworkingConfig = outboundNetworkingConfig;
            this.__explicitlySet__.add("outboundNetworkingConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("scalingConfig")
        private EnterpriseAiScalingConfig scalingConfig;

        public Builder scalingConfig(EnterpriseAiScalingConfig scalingConfig) {
            this.scalingConfig = scalingConfig;
            this.__explicitlySet__.add("scalingConfig");
            return this;
        }
        /** Environment variables for the application runtime. */
        @com.fasterxml.jackson.annotation.JsonProperty("environmentVariables")
        private java.util.List<EnterpriseAiEnvVarUpdateDetail> environmentVariables;

        /**
         * Environment variables for the application runtime.
         *
         * @param environmentVariables the value to set
         * @return this builder
         */
        public Builder environmentVariables(
                java.util.List<EnterpriseAiEnvVarUpdateDetail> environmentVariables) {
            this.environmentVariables = environmentVariables;
            this.__explicitlySet__.add("environmentVariables");
            return this;
        }
        /** Storage bindings to be injected into the application through environment variables. */
        @com.fasterxml.jackson.annotation.JsonProperty("storageConfigs")
        private java.util.List<EnterpriseAiStorageConfigUpdateDetail> storageConfigs;

        /**
         * Storage bindings to be injected into the application through environment variables.
         *
         * @param storageConfigs the value to set
         * @return this builder
         */
        public Builder storageConfigs(
                java.util.List<EnterpriseAiStorageConfigUpdateDetail> storageConfigs) {
            this.storageConfigs = storageConfigs;
            this.__explicitlySet__.add("storageConfigs");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiApplicationUpdateDetail build() {
            EnterpriseAiApplicationUpdateDetail model =
                    new EnterpriseAiApplicationUpdateDetail(
                            this.inboundAuthConfig,
                            this.inboundNetworkingConfig,
                            this.outboundNetworkingConfig,
                            this.scalingConfig,
                            this.environmentVariables,
                            this.storageConfigs);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiApplicationUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("inboundAuthConfig")) {
                this.inboundAuthConfig(model.getInboundAuthConfig());
            }
            if (model.wasPropertyExplicitlySet("inboundNetworkingConfig")) {
                this.inboundNetworkingConfig(model.getInboundNetworkingConfig());
            }
            if (model.wasPropertyExplicitlySet("outboundNetworkingConfig")) {
                this.outboundNetworkingConfig(model.getOutboundNetworkingConfig());
            }
            if (model.wasPropertyExplicitlySet("scalingConfig")) {
                this.scalingConfig(model.getScalingConfig());
            }
            if (model.wasPropertyExplicitlySet("environmentVariables")) {
                this.environmentVariables(model.getEnvironmentVariables());
            }
            if (model.wasPropertyExplicitlySet("storageConfigs")) {
                this.storageConfigs(model.getStorageConfigs());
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

    @com.fasterxml.jackson.annotation.JsonProperty("inboundAuthConfig")
    private final EnterpriseAiInboundAuthConfigUpdateDetail inboundAuthConfig;

    public EnterpriseAiInboundAuthConfigUpdateDetail getInboundAuthConfig() {
        return inboundAuthConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("inboundNetworkingConfig")
    private final EnterpriseAiInboundNetworkingConfigUpdateDetail inboundNetworkingConfig;

    public EnterpriseAiInboundNetworkingConfigUpdateDetail getInboundNetworkingConfig() {
        return inboundNetworkingConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("outboundNetworkingConfig")
    private final EnterpriseAiOutboundNetworkingConfigUpdateDetail outboundNetworkingConfig;

    public EnterpriseAiOutboundNetworkingConfigUpdateDetail getOutboundNetworkingConfig() {
        return outboundNetworkingConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("scalingConfig")
    private final EnterpriseAiScalingConfig scalingConfig;

    public EnterpriseAiScalingConfig getScalingConfig() {
        return scalingConfig;
    }

    /** Environment variables for the application runtime. */
    @com.fasterxml.jackson.annotation.JsonProperty("environmentVariables")
    private final java.util.List<EnterpriseAiEnvVarUpdateDetail> environmentVariables;

    /**
     * Environment variables for the application runtime.
     *
     * @return the value
     */
    public java.util.List<EnterpriseAiEnvVarUpdateDetail> getEnvironmentVariables() {
        return environmentVariables;
    }

    /** Storage bindings to be injected into the application through environment variables. */
    @com.fasterxml.jackson.annotation.JsonProperty("storageConfigs")
    private final java.util.List<EnterpriseAiStorageConfigUpdateDetail> storageConfigs;

    /**
     * Storage bindings to be injected into the application through environment variables.
     *
     * @return the value
     */
    public java.util.List<EnterpriseAiStorageConfigUpdateDetail> getStorageConfigs() {
        return storageConfigs;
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
        sb.append("EnterpriseAiApplicationUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("inboundAuthConfig=").append(String.valueOf(this.inboundAuthConfig));
        sb.append(", inboundNetworkingConfig=")
                .append(String.valueOf(this.inboundNetworkingConfig));
        sb.append(", outboundNetworkingConfig=")
                .append(String.valueOf(this.outboundNetworkingConfig));
        sb.append(", scalingConfig=").append(String.valueOf(this.scalingConfig));
        sb.append(", environmentVariables=").append(String.valueOf(this.environmentVariables));
        sb.append(", storageConfigs=").append(String.valueOf(this.storageConfigs));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiApplicationUpdateDetail)) {
            return false;
        }

        EnterpriseAiApplicationUpdateDetail other = (EnterpriseAiApplicationUpdateDetail) o;
        return java.util.Objects.equals(this.inboundAuthConfig, other.inboundAuthConfig)
                && java.util.Objects.equals(
                        this.inboundNetworkingConfig, other.inboundNetworkingConfig)
                && java.util.Objects.equals(
                        this.outboundNetworkingConfig, other.outboundNetworkingConfig)
                && java.util.Objects.equals(this.scalingConfig, other.scalingConfig)
                && java.util.Objects.equals(this.environmentVariables, other.environmentVariables)
                && java.util.Objects.equals(this.storageConfigs, other.storageConfigs)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.inboundAuthConfig == null ? 43 : this.inboundAuthConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.inboundNetworkingConfig == null
                                ? 43
                                : this.inboundNetworkingConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.outboundNetworkingConfig == null
                                ? 43
                                : this.outboundNetworkingConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.scalingConfig == null ? 43 : this.scalingConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.environmentVariables == null
                                ? 43
                                : this.environmentVariables.hashCode());
        result =
                (result * PRIME)
                        + (this.storageConfigs == null ? 43 : this.storageConfigs.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
