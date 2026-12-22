/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * AI Data Platform Details required to provision AIDP instance. <br>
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
        builder = AiDataPlatformDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AiDataPlatformDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"instanceId", "defaultWorkspaceName", "alhConfiguration"})
    public AiDataPlatformDetail(
            String instanceId,
            String defaultWorkspaceName,
            AidpAlhConfigurationDetails alhConfiguration) {
        super();
        this.instanceId = instanceId;
        this.defaultWorkspaceName = defaultWorkspaceName;
        this.alhConfiguration = alhConfiguration;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Identifier for AIDP instance to be provisioned. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Identifier for AIDP instance to be provisioned.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** A default workspace will be created with this name. */
        @com.fasterxml.jackson.annotation.JsonProperty("defaultWorkspaceName")
        private String defaultWorkspaceName;

        /**
         * A default workspace will be created with this name.
         *
         * @param defaultWorkspaceName the value to set
         * @return this builder
         */
        public Builder defaultWorkspaceName(String defaultWorkspaceName) {
            this.defaultWorkspaceName = defaultWorkspaceName;
            this.__explicitlySet__.add("defaultWorkspaceName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("alhConfiguration")
        private AidpAlhConfigurationDetails alhConfiguration;

        public Builder alhConfiguration(AidpAlhConfigurationDetails alhConfiguration) {
            this.alhConfiguration = alhConfiguration;
            this.__explicitlySet__.add("alhConfiguration");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AiDataPlatformDetail build() {
            AiDataPlatformDetail model =
                    new AiDataPlatformDetail(
                            this.instanceId, this.defaultWorkspaceName, this.alhConfiguration);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AiDataPlatformDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("defaultWorkspaceName")) {
                this.defaultWorkspaceName(model.getDefaultWorkspaceName());
            }
            if (model.wasPropertyExplicitlySet("alhConfiguration")) {
                this.alhConfiguration(model.getAlhConfiguration());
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

    /** Identifier for AIDP instance to be provisioned. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Identifier for AIDP instance to be provisioned.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** A default workspace will be created with this name. */
    @com.fasterxml.jackson.annotation.JsonProperty("defaultWorkspaceName")
    private final String defaultWorkspaceName;

    /**
     * A default workspace will be created with this name.
     *
     * @return the value
     */
    public String getDefaultWorkspaceName() {
        return defaultWorkspaceName;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("alhConfiguration")
    private final AidpAlhConfigurationDetails alhConfiguration;

    public AidpAlhConfigurationDetails getAlhConfiguration() {
        return alhConfiguration;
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
        sb.append("AiDataPlatformDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", defaultWorkspaceName=").append(String.valueOf(this.defaultWorkspaceName));
        sb.append(", alhConfiguration=").append(String.valueOf(this.alhConfiguration));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AiDataPlatformDetail)) {
            return false;
        }

        AiDataPlatformDetail other = (AiDataPlatformDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.defaultWorkspaceName, other.defaultWorkspaceName)
                && java.util.Objects.equals(this.alhConfiguration, other.alhConfiguration)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.defaultWorkspaceName == null
                                ? 43
                                : this.defaultWorkspaceName.hashCode());
        result =
                (result * PRIME)
                        + (this.alhConfiguration == null ? 43 : this.alhConfiguration.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
