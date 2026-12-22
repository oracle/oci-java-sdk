/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details used to update an existing Oracle Kubernetes Engine cluster. Uses create payload field
 * names, but only includes updateable fields. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = UpdateOkeDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UpdateOkeDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "kubernetesVersion",
        "isEndpointPublicIpEnabled",
        "endpointNsgIds",
        "nodePools"
    })
    public UpdateOkeDetails(
            String kubernetesVersion,
            Boolean isEndpointPublicIpEnabled,
            java.util.List<String> endpointNsgIds,
            java.util.List<OkeNodePoolUpdateDetails> nodePools) {
        super();
        this.kubernetesVersion = kubernetesVersion;
        this.isEndpointPublicIpEnabled = isEndpointPublicIpEnabled;
        this.endpointNsgIds = endpointNsgIds;
        this.nodePools = nodePools;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Kubernetes version for the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("kubernetesVersion")
        private String kubernetesVersion;

        /**
         * Kubernetes version for the OKE cluster.
         *
         * @param kubernetesVersion the value to set
         * @return this builder
         */
        public Builder kubernetesVersion(String kubernetesVersion) {
            this.kubernetesVersion = kubernetesVersion;
            this.__explicitlySet__.add("kubernetesVersion");
            return this;
        }
        /** Whether a public IP should be enabled for the Kubernetes API endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("isEndpointPublicIpEnabled")
        private Boolean isEndpointPublicIpEnabled;

        /**
         * Whether a public IP should be enabled for the Kubernetes API endpoint.
         *
         * @param isEndpointPublicIpEnabled the value to set
         * @return this builder
         */
        public Builder isEndpointPublicIpEnabled(Boolean isEndpointPublicIpEnabled) {
            this.isEndpointPublicIpEnabled = isEndpointPublicIpEnabled;
            this.__explicitlySet__.add("isEndpointPublicIpEnabled");
            return this;
        }
        /** NSG OCIDs to associate with the Kubernetes API endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("endpointNsgIds")
        private java.util.List<String> endpointNsgIds;

        /**
         * NSG OCIDs to associate with the Kubernetes API endpoint.
         *
         * @param endpointNsgIds the value to set
         * @return this builder
         */
        public Builder endpointNsgIds(java.util.List<String> endpointNsgIds) {
            this.endpointNsgIds = endpointNsgIds;
            this.__explicitlySet__.add("endpointNsgIds");
            return this;
        }
        /** Node pools to update for the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
        private java.util.List<OkeNodePoolUpdateDetails> nodePools;

        /**
         * Node pools to update for the OKE cluster.
         *
         * @param nodePools the value to set
         * @return this builder
         */
        public Builder nodePools(java.util.List<OkeNodePoolUpdateDetails> nodePools) {
            this.nodePools = nodePools;
            this.__explicitlySet__.add("nodePools");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UpdateOkeDetails build() {
            UpdateOkeDetails model =
                    new UpdateOkeDetails(
                            this.kubernetesVersion,
                            this.isEndpointPublicIpEnabled,
                            this.endpointNsgIds,
                            this.nodePools);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateOkeDetails model) {
            if (model.wasPropertyExplicitlySet("kubernetesVersion")) {
                this.kubernetesVersion(model.getKubernetesVersion());
            }
            if (model.wasPropertyExplicitlySet("isEndpointPublicIpEnabled")) {
                this.isEndpointPublicIpEnabled(model.getIsEndpointPublicIpEnabled());
            }
            if (model.wasPropertyExplicitlySet("endpointNsgIds")) {
                this.endpointNsgIds(model.getEndpointNsgIds());
            }
            if (model.wasPropertyExplicitlySet("nodePools")) {
                this.nodePools(model.getNodePools());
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

    /** Kubernetes version for the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("kubernetesVersion")
    private final String kubernetesVersion;

    /**
     * Kubernetes version for the OKE cluster.
     *
     * @return the value
     */
    public String getKubernetesVersion() {
        return kubernetesVersion;
    }

    /** Whether a public IP should be enabled for the Kubernetes API endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("isEndpointPublicIpEnabled")
    private final Boolean isEndpointPublicIpEnabled;

    /**
     * Whether a public IP should be enabled for the Kubernetes API endpoint.
     *
     * @return the value
     */
    public Boolean getIsEndpointPublicIpEnabled() {
        return isEndpointPublicIpEnabled;
    }

    /** NSG OCIDs to associate with the Kubernetes API endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("endpointNsgIds")
    private final java.util.List<String> endpointNsgIds;

    /**
     * NSG OCIDs to associate with the Kubernetes API endpoint.
     *
     * @return the value
     */
    public java.util.List<String> getEndpointNsgIds() {
        return endpointNsgIds;
    }

    /** Node pools to update for the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
    private final java.util.List<OkeNodePoolUpdateDetails> nodePools;

    /**
     * Node pools to update for the OKE cluster.
     *
     * @return the value
     */
    public java.util.List<OkeNodePoolUpdateDetails> getNodePools() {
        return nodePools;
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
        sb.append("UpdateOkeDetails(");
        sb.append("super=").append(super.toString());
        sb.append("kubernetesVersion=").append(String.valueOf(this.kubernetesVersion));
        sb.append(", isEndpointPublicIpEnabled=")
                .append(String.valueOf(this.isEndpointPublicIpEnabled));
        sb.append(", endpointNsgIds=").append(String.valueOf(this.endpointNsgIds));
        sb.append(", nodePools=").append(String.valueOf(this.nodePools));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateOkeDetails)) {
            return false;
        }

        UpdateOkeDetails other = (UpdateOkeDetails) o;
        return java.util.Objects.equals(this.kubernetesVersion, other.kubernetesVersion)
                && java.util.Objects.equals(
                        this.isEndpointPublicIpEnabled, other.isEndpointPublicIpEnabled)
                && java.util.Objects.equals(this.endpointNsgIds, other.endpointNsgIds)
                && java.util.Objects.equals(this.nodePools, other.nodePools)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.kubernetesVersion == null ? 43 : this.kubernetesVersion.hashCode());
        result =
                (result * PRIME)
                        + (this.isEndpointPublicIpEnabled == null
                                ? 43
                                : this.isEndpointPublicIpEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.endpointNsgIds == null ? 43 : this.endpointNsgIds.hashCode());
        result = (result * PRIME) + (this.nodePools == null ? 43 : this.nodePools.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
