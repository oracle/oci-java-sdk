/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.containerengine.model;

/**
 * Configuration to be applied to load balancers created by Kubernetes services <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20180222")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ServiceLbConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ServiceLbConfigDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "freeformTags",
        "definedTags",
        "backendNsgIds",
        "loadBalancerSubnetSets"
    })
    public ServiceLbConfigDetails(
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags,
            java.util.List<String> backendNsgIds,
            java.util.List<LoadBalancerSubnetSetDetails> loadBalancerSubnetSets) {
        super();
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
        this.backendNsgIds = backendNsgIds;
        this.loadBalancerSubnetSets = loadBalancerSubnetSets;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
         * name, type, or namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
         * {@code {"Department": "Finance"}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
        private java.util.Map<String, String> freeformTags;

        /**
         * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
         * name, type, or namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
         * {@code {"Department": "Finance"}}
         *
         * @param freeformTags the value to set
         * @return this builder
         */
        public Builder freeformTags(java.util.Map<String, String> freeformTags) {
            this.freeformTags = freeformTags;
            this.__explicitlySet__.add("freeformTags");
            return this;
        }
        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace. For
         * more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
         * {@code {"Operations": {"CostCenter": "42"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
        private java.util.Map<String, java.util.Map<String, Object>> definedTags;

        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace. For
         * more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
         * {@code {"Operations": {"CostCenter": "42"}}}
         *
         * @param definedTags the value to set
         * @return this builder
         */
        public Builder definedTags(
                java.util.Map<String, java.util.Map<String, Object>> definedTags) {
            this.definedTags = definedTags;
            this.__explicitlySet__.add("definedTags");
            return this;
        }
        /**
         * A list of the OCIDs of the network security groups (NSGs) associated to backends to LBs
         * (pods/nodes/virtual pods, etc.). Rules necessary for LB to backend communication would be
         * added when rule management mode is set to NSG via annotations. see {@link
         * NetworkSecurityGroup}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("backendNsgIds")
        private java.util.List<String> backendNsgIds;

        /**
         * A list of the OCIDs of the network security groups (NSGs) associated to backends to LBs
         * (pods/nodes/virtual pods, etc.). Rules necessary for LB to backend communication would be
         * added when rule management mode is set to NSG via annotations. see {@link
         * NetworkSecurityGroup}.
         *
         * @param backendNsgIds the value to set
         * @return this builder
         */
        public Builder backendNsgIds(java.util.List<String> backendNsgIds) {
            this.backendNsgIds = backendNsgIds;
            this.__explicitlySet__.add("backendNsgIds");
            return this;
        }
        /**
         * Ordered default subnet selections for Kubernetes Service load balancers. Allows at most
         * one {@code PUBLIC} item and one {@code PRIVATE} item. Each item contains one regional
         * subnet or an ordered pair of AD-local subnets; the first subnet is used by Network Load
         * Balancers.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("loadBalancerSubnetSets")
        private java.util.List<LoadBalancerSubnetSetDetails> loadBalancerSubnetSets;

        /**
         * Ordered default subnet selections for Kubernetes Service load balancers. Allows at most
         * one {@code PUBLIC} item and one {@code PRIVATE} item. Each item contains one regional
         * subnet or an ordered pair of AD-local subnets; the first subnet is used by Network Load
         * Balancers.
         *
         * @param loadBalancerSubnetSets the value to set
         * @return this builder
         */
        public Builder loadBalancerSubnetSets(
                java.util.List<LoadBalancerSubnetSetDetails> loadBalancerSubnetSets) {
            this.loadBalancerSubnetSets = loadBalancerSubnetSets;
            this.__explicitlySet__.add("loadBalancerSubnetSets");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ServiceLbConfigDetails build() {
            ServiceLbConfigDetails model =
                    new ServiceLbConfigDetails(
                            this.freeformTags,
                            this.definedTags,
                            this.backendNsgIds,
                            this.loadBalancerSubnetSets);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ServiceLbConfigDetails model) {
            if (model.wasPropertyExplicitlySet("freeformTags")) {
                this.freeformTags(model.getFreeformTags());
            }
            if (model.wasPropertyExplicitlySet("definedTags")) {
                this.definedTags(model.getDefinedTags());
            }
            if (model.wasPropertyExplicitlySet("backendNsgIds")) {
                this.backendNsgIds(model.getBackendNsgIds());
            }
            if (model.wasPropertyExplicitlySet("loadBalancerSubnetSets")) {
                this.loadBalancerSubnetSets(model.getLoadBalancerSubnetSets());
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
     * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
     * name, type, or namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
     * {@code {"Department": "Finance"}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
    private final java.util.Map<String, String> freeformTags;

    /**
     * Free-form tags for this resource. Each tag is a simple key-value pair with no predefined
     * name, type, or namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
     * {@code {"Department": "Finance"}}
     *
     * @return the value
     */
    public java.util.Map<String, String> getFreeformTags() {
        return freeformTags;
    }

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. For more
     * information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
     * {@code {"Operations": {"CostCenter": "42"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
    private final java.util.Map<String, java.util.Map<String, Object>> definedTags;

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. For more
     * information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm). Example:
     * {@code {"Operations": {"CostCenter": "42"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getDefinedTags() {
        return definedTags;
    }

    /**
     * A list of the OCIDs of the network security groups (NSGs) associated to backends to LBs
     * (pods/nodes/virtual pods, etc.). Rules necessary for LB to backend communication would be
     * added when rule management mode is set to NSG via annotations. see {@link
     * NetworkSecurityGroup}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("backendNsgIds")
    private final java.util.List<String> backendNsgIds;

    /**
     * A list of the OCIDs of the network security groups (NSGs) associated to backends to LBs
     * (pods/nodes/virtual pods, etc.). Rules necessary for LB to backend communication would be
     * added when rule management mode is set to NSG via annotations. see {@link
     * NetworkSecurityGroup}.
     *
     * @return the value
     */
    public java.util.List<String> getBackendNsgIds() {
        return backendNsgIds;
    }

    /**
     * Ordered default subnet selections for Kubernetes Service load balancers. Allows at most one
     * {@code PUBLIC} item and one {@code PRIVATE} item. Each item contains one regional subnet or
     * an ordered pair of AD-local subnets; the first subnet is used by Network Load Balancers.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("loadBalancerSubnetSets")
    private final java.util.List<LoadBalancerSubnetSetDetails> loadBalancerSubnetSets;

    /**
     * Ordered default subnet selections for Kubernetes Service load balancers. Allows at most one
     * {@code PUBLIC} item and one {@code PRIVATE} item. Each item contains one regional subnet or
     * an ordered pair of AD-local subnets; the first subnet is used by Network Load Balancers.
     *
     * @return the value
     */
    public java.util.List<LoadBalancerSubnetSetDetails> getLoadBalancerSubnetSets() {
        return loadBalancerSubnetSets;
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
        sb.append("ServiceLbConfigDetails(");
        sb.append("super=").append(super.toString());
        sb.append("freeformTags=").append(String.valueOf(this.freeformTags));
        sb.append(", definedTags=").append(String.valueOf(this.definedTags));
        sb.append(", backendNsgIds=").append(String.valueOf(this.backendNsgIds));
        sb.append(", loadBalancerSubnetSets=").append(String.valueOf(this.loadBalancerSubnetSets));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ServiceLbConfigDetails)) {
            return false;
        }

        ServiceLbConfigDetails other = (ServiceLbConfigDetails) o;
        return java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && java.util.Objects.equals(this.backendNsgIds, other.backendNsgIds)
                && java.util.Objects.equals(
                        this.loadBalancerSubnetSets, other.loadBalancerSubnetSets)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result =
                (result * PRIME)
                        + (this.backendNsgIds == null ? 43 : this.backendNsgIds.hashCode());
        result =
                (result * PRIME)
                        + (this.loadBalancerSubnetSets == null
                                ? 43
                                : this.loadBalancerSubnetSets.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
