/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details used to create a new Oracle Kubernetes Engine cluster. When this object is provided,
 * clusterId must not be provided. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = NewOkeDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class NewOkeDetails extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "vcnId",
        "kubernetesVersion",
        "type",
        "endpointSubnetId",
        "isEndpointPublicIpEnabled",
        "endpointNsgIds",
        "cniType",
        "serviceLbSubnetIds",
        "ipFamilies",
        "podsCidr",
        "servicesCidr",
        "nodePools"
    })
    public NewOkeDetails(
            String vcnId,
            String kubernetesVersion,
            OkeClusterType type,
            String endpointSubnetId,
            Boolean isEndpointPublicIpEnabled,
            java.util.List<String> endpointNsgIds,
            OkeCniType cniType,
            java.util.List<String> serviceLbSubnetIds,
            java.util.List<OkeIpFamily> ipFamilies,
            String podsCidr,
            String servicesCidr,
            java.util.List<OkeNodePoolDetails> nodePools) {
        super();
        this.vcnId = vcnId;
        this.kubernetesVersion = kubernetesVersion;
        this.type = type;
        this.endpointSubnetId = endpointSubnetId;
        this.isEndpointPublicIpEnabled = isEndpointPublicIpEnabled;
        this.endpointNsgIds = endpointNsgIds;
        this.cniType = cniType;
        this.serviceLbSubnetIds = serviceLbSubnetIds;
        this.ipFamilies = ipFamilies;
        this.podsCidr = podsCidr;
        this.servicesCidr = servicesCidr;
        this.nodePools = nodePools;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * OCID of the VCN used for the OKE cluster endpoint, load balancer subnets, worker subnets,
         * and pod subnets.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("vcnId")
        private String vcnId;

        /**
         * OCID of the VCN used for the OKE cluster endpoint, load balancer subnets, worker subnets,
         * and pod subnets.
         *
         * @param vcnId the value to set
         * @return this builder
         */
        public Builder vcnId(String vcnId) {
            this.vcnId = vcnId;
            this.__explicitlySet__.add("vcnId");
            return this;
        }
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
        /** OKE cluster type. If omitted, OKE service defaults may apply. */
        @com.fasterxml.jackson.annotation.JsonProperty("type")
        private OkeClusterType type;

        /**
         * OKE cluster type. If omitted, OKE service defaults may apply.
         *
         * @param type the value to set
         * @return this builder
         */
        public Builder type(OkeClusterType type) {
            this.type = type;
            this.__explicitlySet__.add("type");
            return this;
        }
        /**
         * OCID of the subnet used for the Kubernetes API endpoint. Required when type is
         * ENHANCED_CLUSTER.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("endpointSubnetId")
        private String endpointSubnetId;

        /**
         * OCID of the subnet used for the Kubernetes API endpoint. Required when type is
         * ENHANCED_CLUSTER.
         *
         * @param endpointSubnetId the value to set
         * @return this builder
         */
        public Builder endpointSubnetId(String endpointSubnetId) {
            this.endpointSubnetId = endpointSubnetId;
            this.__explicitlySet__.add("endpointSubnetId");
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
        /** CNI type for the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("cniType")
        private OkeCniType cniType;

        /**
         * CNI type for the OKE cluster.
         *
         * @param cniType the value to set
         * @return this builder
         */
        public Builder cniType(OkeCniType cniType) {
            this.cniType = cniType;
            this.__explicitlySet__.add("cniType");
            return this;
        }
        /** Subnet OCIDs used for Kubernetes service load balancers. */
        @com.fasterxml.jackson.annotation.JsonProperty("serviceLbSubnetIds")
        private java.util.List<String> serviceLbSubnetIds;

        /**
         * Subnet OCIDs used for Kubernetes service load balancers.
         *
         * @param serviceLbSubnetIds the value to set
         * @return this builder
         */
        public Builder serviceLbSubnetIds(java.util.List<String> serviceLbSubnetIds) {
            this.serviceLbSubnetIds = serviceLbSubnetIds;
            this.__explicitlySet__.add("serviceLbSubnetIds");
            return this;
        }
        /** IP families for the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("ipFamilies")
        private java.util.List<OkeIpFamily> ipFamilies;

        /**
         * IP families for the OKE cluster.
         *
         * @param ipFamilies the value to set
         * @return this builder
         */
        public Builder ipFamilies(java.util.List<OkeIpFamily> ipFamilies) {
            this.ipFamilies = ipFamilies;
            this.__explicitlySet__.add("ipFamilies");
            return this;
        }
        /** CIDR block used for pod IP addresses when applicable. */
        @com.fasterxml.jackson.annotation.JsonProperty("podsCidr")
        private String podsCidr;

        /**
         * CIDR block used for pod IP addresses when applicable.
         *
         * @param podsCidr the value to set
         * @return this builder
         */
        public Builder podsCidr(String podsCidr) {
            this.podsCidr = podsCidr;
            this.__explicitlySet__.add("podsCidr");
            return this;
        }
        /** CIDR block used for Kubernetes service IP addresses. */
        @com.fasterxml.jackson.annotation.JsonProperty("servicesCidr")
        private String servicesCidr;

        /**
         * CIDR block used for Kubernetes service IP addresses.
         *
         * @param servicesCidr the value to set
         * @return this builder
         */
        public Builder servicesCidr(String servicesCidr) {
            this.servicesCidr = servicesCidr;
            this.__explicitlySet__.add("servicesCidr");
            return this;
        }
        /** Node pools to create for the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
        private java.util.List<OkeNodePoolDetails> nodePools;

        /**
         * Node pools to create for the OKE cluster.
         *
         * @param nodePools the value to set
         * @return this builder
         */
        public Builder nodePools(java.util.List<OkeNodePoolDetails> nodePools) {
            this.nodePools = nodePools;
            this.__explicitlySet__.add("nodePools");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public NewOkeDetails build() {
            NewOkeDetails model =
                    new NewOkeDetails(
                            this.vcnId,
                            this.kubernetesVersion,
                            this.type,
                            this.endpointSubnetId,
                            this.isEndpointPublicIpEnabled,
                            this.endpointNsgIds,
                            this.cniType,
                            this.serviceLbSubnetIds,
                            this.ipFamilies,
                            this.podsCidr,
                            this.servicesCidr,
                            this.nodePools);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NewOkeDetails model) {
            if (model.wasPropertyExplicitlySet("vcnId")) {
                this.vcnId(model.getVcnId());
            }
            if (model.wasPropertyExplicitlySet("kubernetesVersion")) {
                this.kubernetesVersion(model.getKubernetesVersion());
            }
            if (model.wasPropertyExplicitlySet("type")) {
                this.type(model.getType());
            }
            if (model.wasPropertyExplicitlySet("endpointSubnetId")) {
                this.endpointSubnetId(model.getEndpointSubnetId());
            }
            if (model.wasPropertyExplicitlySet("isEndpointPublicIpEnabled")) {
                this.isEndpointPublicIpEnabled(model.getIsEndpointPublicIpEnabled());
            }
            if (model.wasPropertyExplicitlySet("endpointNsgIds")) {
                this.endpointNsgIds(model.getEndpointNsgIds());
            }
            if (model.wasPropertyExplicitlySet("cniType")) {
                this.cniType(model.getCniType());
            }
            if (model.wasPropertyExplicitlySet("serviceLbSubnetIds")) {
                this.serviceLbSubnetIds(model.getServiceLbSubnetIds());
            }
            if (model.wasPropertyExplicitlySet("ipFamilies")) {
                this.ipFamilies(model.getIpFamilies());
            }
            if (model.wasPropertyExplicitlySet("podsCidr")) {
                this.podsCidr(model.getPodsCidr());
            }
            if (model.wasPropertyExplicitlySet("servicesCidr")) {
                this.servicesCidr(model.getServicesCidr());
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

    /**
     * OCID of the VCN used for the OKE cluster endpoint, load balancer subnets, worker subnets, and
     * pod subnets.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("vcnId")
    private final String vcnId;

    /**
     * OCID of the VCN used for the OKE cluster endpoint, load balancer subnets, worker subnets, and
     * pod subnets.
     *
     * @return the value
     */
    public String getVcnId() {
        return vcnId;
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

    /** OKE cluster type. If omitted, OKE service defaults may apply. */
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final OkeClusterType type;

    /**
     * OKE cluster type. If omitted, OKE service defaults may apply.
     *
     * @return the value
     */
    public OkeClusterType getType() {
        return type;
    }

    /**
     * OCID of the subnet used for the Kubernetes API endpoint. Required when type is
     * ENHANCED_CLUSTER.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("endpointSubnetId")
    private final String endpointSubnetId;

    /**
     * OCID of the subnet used for the Kubernetes API endpoint. Required when type is
     * ENHANCED_CLUSTER.
     *
     * @return the value
     */
    public String getEndpointSubnetId() {
        return endpointSubnetId;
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

    /** CNI type for the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("cniType")
    private final OkeCniType cniType;

    /**
     * CNI type for the OKE cluster.
     *
     * @return the value
     */
    public OkeCniType getCniType() {
        return cniType;
    }

    /** Subnet OCIDs used for Kubernetes service load balancers. */
    @com.fasterxml.jackson.annotation.JsonProperty("serviceLbSubnetIds")
    private final java.util.List<String> serviceLbSubnetIds;

    /**
     * Subnet OCIDs used for Kubernetes service load balancers.
     *
     * @return the value
     */
    public java.util.List<String> getServiceLbSubnetIds() {
        return serviceLbSubnetIds;
    }

    /** IP families for the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("ipFamilies")
    private final java.util.List<OkeIpFamily> ipFamilies;

    /**
     * IP families for the OKE cluster.
     *
     * @return the value
     */
    public java.util.List<OkeIpFamily> getIpFamilies() {
        return ipFamilies;
    }

    /** CIDR block used for pod IP addresses when applicable. */
    @com.fasterxml.jackson.annotation.JsonProperty("podsCidr")
    private final String podsCidr;

    /**
     * CIDR block used for pod IP addresses when applicable.
     *
     * @return the value
     */
    public String getPodsCidr() {
        return podsCidr;
    }

    /** CIDR block used for Kubernetes service IP addresses. */
    @com.fasterxml.jackson.annotation.JsonProperty("servicesCidr")
    private final String servicesCidr;

    /**
     * CIDR block used for Kubernetes service IP addresses.
     *
     * @return the value
     */
    public String getServicesCidr() {
        return servicesCidr;
    }

    /** Node pools to create for the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
    private final java.util.List<OkeNodePoolDetails> nodePools;

    /**
     * Node pools to create for the OKE cluster.
     *
     * @return the value
     */
    public java.util.List<OkeNodePoolDetails> getNodePools() {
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
        sb.append("NewOkeDetails(");
        sb.append("super=").append(super.toString());
        sb.append("vcnId=").append(String.valueOf(this.vcnId));
        sb.append(", kubernetesVersion=").append(String.valueOf(this.kubernetesVersion));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(", endpointSubnetId=").append(String.valueOf(this.endpointSubnetId));
        sb.append(", isEndpointPublicIpEnabled=")
                .append(String.valueOf(this.isEndpointPublicIpEnabled));
        sb.append(", endpointNsgIds=").append(String.valueOf(this.endpointNsgIds));
        sb.append(", cniType=").append(String.valueOf(this.cniType));
        sb.append(", serviceLbSubnetIds=").append(String.valueOf(this.serviceLbSubnetIds));
        sb.append(", ipFamilies=").append(String.valueOf(this.ipFamilies));
        sb.append(", podsCidr=").append(String.valueOf(this.podsCidr));
        sb.append(", servicesCidr=").append(String.valueOf(this.servicesCidr));
        sb.append(", nodePools=").append(String.valueOf(this.nodePools));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NewOkeDetails)) {
            return false;
        }

        NewOkeDetails other = (NewOkeDetails) o;
        return java.util.Objects.equals(this.vcnId, other.vcnId)
                && java.util.Objects.equals(this.kubernetesVersion, other.kubernetesVersion)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.endpointSubnetId, other.endpointSubnetId)
                && java.util.Objects.equals(
                        this.isEndpointPublicIpEnabled, other.isEndpointPublicIpEnabled)
                && java.util.Objects.equals(this.endpointNsgIds, other.endpointNsgIds)
                && java.util.Objects.equals(this.cniType, other.cniType)
                && java.util.Objects.equals(this.serviceLbSubnetIds, other.serviceLbSubnetIds)
                && java.util.Objects.equals(this.ipFamilies, other.ipFamilies)
                && java.util.Objects.equals(this.podsCidr, other.podsCidr)
                && java.util.Objects.equals(this.servicesCidr, other.servicesCidr)
                && java.util.Objects.equals(this.nodePools, other.nodePools)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.vcnId == null ? 43 : this.vcnId.hashCode());
        result =
                (result * PRIME)
                        + (this.kubernetesVersion == null ? 43 : this.kubernetesVersion.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result =
                (result * PRIME)
                        + (this.endpointSubnetId == null ? 43 : this.endpointSubnetId.hashCode());
        result =
                (result * PRIME)
                        + (this.isEndpointPublicIpEnabled == null
                                ? 43
                                : this.isEndpointPublicIpEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.endpointNsgIds == null ? 43 : this.endpointNsgIds.hashCode());
        result = (result * PRIME) + (this.cniType == null ? 43 : this.cniType.hashCode());
        result =
                (result * PRIME)
                        + (this.serviceLbSubnetIds == null
                                ? 43
                                : this.serviceLbSubnetIds.hashCode());
        result = (result * PRIME) + (this.ipFamilies == null ? 43 : this.ipFamilies.hashCode());
        result = (result * PRIME) + (this.podsCidr == null ? 43 : this.podsCidr.hashCode());
        result = (result * PRIME) + (this.servicesCidr == null ? 43 : this.servicesCidr.hashCode());
        result = (result * PRIME) + (this.nodePools == null ? 43 : this.nodePools.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
