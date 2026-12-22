/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Private endpoint settings to update for the hosted application. For an existing private endpoint,
 * subnetId and resourceType are immutable. If a private endpoint is created through update, create
 * defaults are applied before execution. <br>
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
        builder = EnterpriseAiPrivateEndpointUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiPrivateEndpointUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "subnetId",
        "dnsPrefix",
        "isAllowOnDemand",
        "resourceType",
        "nsgIds"
    })
    public EnterpriseAiPrivateEndpointUpdateDetail(
            String subnetId,
            String dnsPrefix,
            Boolean isAllowOnDemand,
            ResourceType resourceType,
            java.util.List<String> nsgIds) {
        super();
        this.subnetId = subnetId;
        this.dnsPrefix = dnsPrefix;
        this.isAllowOnDemand = isAllowOnDemand;
        this.resourceType = resourceType;
        this.nsgIds = nsgIds;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** OCID of the customer's subnet where the private endpoint VNIC will reside. */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
        private String subnetId;

        /**
         * OCID of the customer's subnet where the private endpoint VNIC will reside.
         *
         * @param subnetId the value to set
         * @return this builder
         */
        public Builder subnetId(String subnetId) {
            this.subnetId = subnetId;
            this.__explicitlySet__.add("subnetId");
            return this;
        }
        /** DNS Prefix of the private endpoint FQDN. */
        @com.fasterxml.jackson.annotation.JsonProperty("dnsPrefix")
        private String dnsPrefix;

        /**
         * DNS Prefix of the private endpoint FQDN.
         *
         * @param dnsPrefix the value to set
         * @return this builder
         */
        public Builder dnsPrefix(String dnsPrefix) {
            this.dnsPrefix = dnsPrefix;
            this.__explicitlySet__.add("dnsPrefix");
            return this;
        }
        /** Flag that allows access to on-demand models using this private endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("isAllowOnDemand")
        private Boolean isAllowOnDemand;

        /**
         * Flag that allows access to on-demand models using this private endpoint.
         *
         * @param isAllowOnDemand the value to set
         * @return this builder
         */
        public Builder isAllowOnDemand(Boolean isAllowOnDemand) {
            this.isAllowOnDemand = isAllowOnDemand;
            this.__explicitlySet__.add("isAllowOnDemand");
            return this;
        }
        /** The resource type that Generative AI private endpoint can be used for. */
        @com.fasterxml.jackson.annotation.JsonProperty("resourceType")
        private ResourceType resourceType;

        /**
         * The resource type that Generative AI private endpoint can be used for.
         *
         * @param resourceType the value to set
         * @return this builder
         */
        public Builder resourceType(ResourceType resourceType) {
            this.resourceType = resourceType;
            this.__explicitlySet__.add("resourceType");
            return this;
        }
        /**
         * A list of the OCIDs of the network security groups (NSGs) to add the private endpoint's
         * VNIC to.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
        private java.util.List<String> nsgIds;

        /**
         * A list of the OCIDs of the network security groups (NSGs) to add the private endpoint's
         * VNIC to.
         *
         * @param nsgIds the value to set
         * @return this builder
         */
        public Builder nsgIds(java.util.List<String> nsgIds) {
            this.nsgIds = nsgIds;
            this.__explicitlySet__.add("nsgIds");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiPrivateEndpointUpdateDetail build() {
            EnterpriseAiPrivateEndpointUpdateDetail model =
                    new EnterpriseAiPrivateEndpointUpdateDetail(
                            this.subnetId,
                            this.dnsPrefix,
                            this.isAllowOnDemand,
                            this.resourceType,
                            this.nsgIds);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiPrivateEndpointUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("subnetId")) {
                this.subnetId(model.getSubnetId());
            }
            if (model.wasPropertyExplicitlySet("dnsPrefix")) {
                this.dnsPrefix(model.getDnsPrefix());
            }
            if (model.wasPropertyExplicitlySet("isAllowOnDemand")) {
                this.isAllowOnDemand(model.getIsAllowOnDemand());
            }
            if (model.wasPropertyExplicitlySet("resourceType")) {
                this.resourceType(model.getResourceType());
            }
            if (model.wasPropertyExplicitlySet("nsgIds")) {
                this.nsgIds(model.getNsgIds());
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

    /** OCID of the customer's subnet where the private endpoint VNIC will reside. */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
    private final String subnetId;

    /**
     * OCID of the customer's subnet where the private endpoint VNIC will reside.
     *
     * @return the value
     */
    public String getSubnetId() {
        return subnetId;
    }

    /** DNS Prefix of the private endpoint FQDN. */
    @com.fasterxml.jackson.annotation.JsonProperty("dnsPrefix")
    private final String dnsPrefix;

    /**
     * DNS Prefix of the private endpoint FQDN.
     *
     * @return the value
     */
    public String getDnsPrefix() {
        return dnsPrefix;
    }

    /** Flag that allows access to on-demand models using this private endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("isAllowOnDemand")
    private final Boolean isAllowOnDemand;

    /**
     * Flag that allows access to on-demand models using this private endpoint.
     *
     * @return the value
     */
    public Boolean getIsAllowOnDemand() {
        return isAllowOnDemand;
    }

    /** The resource type that Generative AI private endpoint can be used for. */
    @com.fasterxml.jackson.annotation.JsonProperty("resourceType")
    private final ResourceType resourceType;

    /**
     * The resource type that Generative AI private endpoint can be used for.
     *
     * @return the value
     */
    public ResourceType getResourceType() {
        return resourceType;
    }

    /**
     * A list of the OCIDs of the network security groups (NSGs) to add the private endpoint's VNIC
     * to.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
    private final java.util.List<String> nsgIds;

    /**
     * A list of the OCIDs of the network security groups (NSGs) to add the private endpoint's VNIC
     * to.
     *
     * @return the value
     */
    public java.util.List<String> getNsgIds() {
        return nsgIds;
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
        sb.append("EnterpriseAiPrivateEndpointUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("subnetId=").append(String.valueOf(this.subnetId));
        sb.append(", dnsPrefix=").append(String.valueOf(this.dnsPrefix));
        sb.append(", isAllowOnDemand=").append(String.valueOf(this.isAllowOnDemand));
        sb.append(", resourceType=").append(String.valueOf(this.resourceType));
        sb.append(", nsgIds=").append(String.valueOf(this.nsgIds));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiPrivateEndpointUpdateDetail)) {
            return false;
        }

        EnterpriseAiPrivateEndpointUpdateDetail other = (EnterpriseAiPrivateEndpointUpdateDetail) o;
        return java.util.Objects.equals(this.subnetId, other.subnetId)
                && java.util.Objects.equals(this.dnsPrefix, other.dnsPrefix)
                && java.util.Objects.equals(this.isAllowOnDemand, other.isAllowOnDemand)
                && java.util.Objects.equals(this.resourceType, other.resourceType)
                && java.util.Objects.equals(this.nsgIds, other.nsgIds)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.subnetId == null ? 43 : this.subnetId.hashCode());
        result = (result * PRIME) + (this.dnsPrefix == null ? 43 : this.dnsPrefix.hashCode());
        result =
                (result * PRIME)
                        + (this.isAllowOnDemand == null ? 43 : this.isAllowOnDemand.hashCode());
        result = (result * PRIME) + (this.resourceType == null ? 43 : this.resourceType.hashCode());
        result = (result * PRIME) + (this.nsgIds == null ? 43 : this.nsgIds.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
