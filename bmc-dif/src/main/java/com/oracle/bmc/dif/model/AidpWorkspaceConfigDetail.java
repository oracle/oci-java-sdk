/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Additional configuration for an AIDP workspace. <br>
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
        builder = AidpWorkspaceConfigDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AidpWorkspaceConfigDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"defaultCatalogName", "network"})
    public AidpWorkspaceConfigDetail(
            String defaultCatalogName, AidpWorkspaceNetworkDetail network) {
        super();
        this.defaultCatalogName = defaultCatalogName;
        this.network = network;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Default catalog associated with the workspace. Required for {@code CREATE} and not
         * allowed for {@code UPDATE}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("defaultCatalogName")
        private String defaultCatalogName;

        /**
         * Default catalog associated with the workspace. Required for {@code CREATE} and not
         * allowed for {@code UPDATE}.
         *
         * @param defaultCatalogName the value to set
         * @return this builder
         */
        public Builder defaultCatalogName(String defaultCatalogName) {
            this.defaultCatalogName = defaultCatalogName;
            this.__explicitlySet__.add("defaultCatalogName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("network")
        private AidpWorkspaceNetworkDetail network;

        public Builder network(AidpWorkspaceNetworkDetail network) {
            this.network = network;
            this.__explicitlySet__.add("network");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AidpWorkspaceConfigDetail build() {
            AidpWorkspaceConfigDetail model =
                    new AidpWorkspaceConfigDetail(this.defaultCatalogName, this.network);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AidpWorkspaceConfigDetail model) {
            if (model.wasPropertyExplicitlySet("defaultCatalogName")) {
                this.defaultCatalogName(model.getDefaultCatalogName());
            }
            if (model.wasPropertyExplicitlySet("network")) {
                this.network(model.getNetwork());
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
     * Default catalog associated with the workspace. Required for {@code CREATE} and not allowed
     * for {@code UPDATE}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("defaultCatalogName")
    private final String defaultCatalogName;

    /**
     * Default catalog associated with the workspace. Required for {@code CREATE} and not allowed
     * for {@code UPDATE}.
     *
     * @return the value
     */
    public String getDefaultCatalogName() {
        return defaultCatalogName;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("network")
    private final AidpWorkspaceNetworkDetail network;

    public AidpWorkspaceNetworkDetail getNetwork() {
        return network;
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
        sb.append("AidpWorkspaceConfigDetail(");
        sb.append("super=").append(super.toString());
        sb.append("defaultCatalogName=").append(String.valueOf(this.defaultCatalogName));
        sb.append(", network=").append(String.valueOf(this.network));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AidpWorkspaceConfigDetail)) {
            return false;
        }

        AidpWorkspaceConfigDetail other = (AidpWorkspaceConfigDetail) o;
        return java.util.Objects.equals(this.defaultCatalogName, other.defaultCatalogName)
                && java.util.Objects.equals(this.network, other.network)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.defaultCatalogName == null
                                ? 43
                                : this.defaultCatalogName.hashCode());
        result = (result * PRIME) + (this.network == null ? 43 : this.network.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
