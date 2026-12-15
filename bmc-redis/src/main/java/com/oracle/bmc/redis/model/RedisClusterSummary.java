/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.redis.model;

/**
 * Summary of information about a cluster. A cluster is a memory-based storage solution. For more
 * information, see [OCI Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm). <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20220315")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = RedisClusterSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class RedisClusterSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "id",
        "displayName",
        "compartmentId",
        "lifecycleState",
        "lifecycleDetails",
        "nodeCount",
        "nodeMemoryInGBs",
        "primaryFqdn",
        "primaryEndpointIpAddress",
        "primaryEndpointIpv6Address",
        "replicasFqdn",
        "replicasEndpointIpAddress",
        "replicasEndpointIpv6Address",
        "discoveryFqdn",
        "discoveryEndpointIpAddress",
        "discoveryEndpointIpv6Address",
        "softwareVersion",
        "subnetId",
        "timeCreated",
        "timeUpdated",
        "ociCacheConfigSetId",
        "clusterMode",
        "shardCount",
        "nsgIds",
        "backupId",
        "securityAttributes",
        "clusterRole",
        "primaryClusterId",
        "freeformTags",
        "definedTags",
        "systemTags"
    })
    public RedisClusterSummary(
            String id,
            String displayName,
            String compartmentId,
            RedisCluster.LifecycleState lifecycleState,
            String lifecycleDetails,
            Integer nodeCount,
            Float nodeMemoryInGBs,
            String primaryFqdn,
            String primaryEndpointIpAddress,
            String primaryEndpointIpv6Address,
            String replicasFqdn,
            String replicasEndpointIpAddress,
            String replicasEndpointIpv6Address,
            String discoveryFqdn,
            String discoveryEndpointIpAddress,
            String discoveryEndpointIpv6Address,
            RedisCluster.SoftwareVersion softwareVersion,
            String subnetId,
            java.util.Date timeCreated,
            java.util.Date timeUpdated,
            String ociCacheConfigSetId,
            RedisCluster.ClusterMode clusterMode,
            Integer shardCount,
            java.util.List<String> nsgIds,
            String backupId,
            java.util.Map<String, java.util.Map<String, Object>> securityAttributes,
            RedisCluster.ClusterRole clusterRole,
            String primaryClusterId,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags,
            java.util.Map<String, java.util.Map<String, Object>> systemTags) {
        super();
        this.id = id;
        this.displayName = displayName;
        this.compartmentId = compartmentId;
        this.lifecycleState = lifecycleState;
        this.lifecycleDetails = lifecycleDetails;
        this.nodeCount = nodeCount;
        this.nodeMemoryInGBs = nodeMemoryInGBs;
        this.primaryFqdn = primaryFqdn;
        this.primaryEndpointIpAddress = primaryEndpointIpAddress;
        this.primaryEndpointIpv6Address = primaryEndpointIpv6Address;
        this.replicasFqdn = replicasFqdn;
        this.replicasEndpointIpAddress = replicasEndpointIpAddress;
        this.replicasEndpointIpv6Address = replicasEndpointIpv6Address;
        this.discoveryFqdn = discoveryFqdn;
        this.discoveryEndpointIpAddress = discoveryEndpointIpAddress;
        this.discoveryEndpointIpv6Address = discoveryEndpointIpv6Address;
        this.softwareVersion = softwareVersion;
        this.subnetId = subnetId;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
        this.ociCacheConfigSetId = ociCacheConfigSetId;
        this.clusterMode = clusterMode;
        this.shardCount = shardCount;
        this.nsgIds = nsgIds;
        this.backupId = backupId;
        this.securityAttributes = securityAttributes;
        this.clusterRole = clusterRole;
        this.primaryClusterId = primaryClusterId;
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
        this.systemTags = systemTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the cluster.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("id")
        private String id;

        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the cluster.
         *
         * @param id the value to set
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            this.__explicitlySet__.add("id");
            return this;
        }
        /**
         * A user-friendly name. Does not have to be unique, and it's changeable. Avoid entering
         * confidential information.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * A user-friendly name. Does not have to be unique, and it's changeable. Avoid entering
         * confidential information.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the compartment that contains the cluster.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the compartment that contains the cluster.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /** The current state of the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
        private RedisCluster.LifecycleState lifecycleState;

        /**
         * The current state of the cluster.
         *
         * @param lifecycleState the value to set
         * @return this builder
         */
        public Builder lifecycleState(RedisCluster.LifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            this.__explicitlySet__.add("lifecycleState");
            return this;
        }
        /**
         * A message describing the current state in more detail. For example, the message might
         * provide actionable information for a resource in {@code FAILED} state.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
        private String lifecycleDetails;

        /**
         * A message describing the current state in more detail. For example, the message might
         * provide actionable information for a resource in {@code FAILED} state.
         *
         * @param lifecycleDetails the value to set
         * @return this builder
         */
        public Builder lifecycleDetails(String lifecycleDetails) {
            this.lifecycleDetails = lifecycleDetails;
            this.__explicitlySet__.add("lifecycleDetails");
            return this;
        }
        /**
         * The number of nodes per shard in the cluster when clusterMode is SHARDED. This is the
         * total number of nodes when clusterMode is NONSHARDED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
        private Integer nodeCount;

        /**
         * The number of nodes per shard in the cluster when clusterMode is SHARDED. This is the
         * total number of nodes when clusterMode is NONSHARDED.
         *
         * @param nodeCount the value to set
         * @return this builder
         */
        public Builder nodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            this.__explicitlySet__.add("nodeCount");
            return this;
        }
        /** The amount of memory allocated to the cluster's nodes, in gigabytes. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeMemoryInGBs")
        private Float nodeMemoryInGBs;

        /**
         * The amount of memory allocated to the cluster's nodes, in gigabytes.
         *
         * @param nodeMemoryInGBs the value to set
         * @return this builder
         */
        public Builder nodeMemoryInGBs(Float nodeMemoryInGBs) {
            this.nodeMemoryInGBs = nodeMemoryInGBs;
            this.__explicitlySet__.add("nodeMemoryInGBs");
            return this;
        }
        /**
         * The fully qualified domain name (FQDN) of the API endpoint for the cluster's primary
         * node.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("primaryFqdn")
        private String primaryFqdn;

        /**
         * The fully qualified domain name (FQDN) of the API endpoint for the cluster's primary
         * node.
         *
         * @param primaryFqdn the value to set
         * @return this builder
         */
        public Builder primaryFqdn(String primaryFqdn) {
            this.primaryFqdn = primaryFqdn;
            this.__explicitlySet__.add("primaryFqdn");
            return this;
        }
        /** The private IP address of the API endpoint for the cluster's primary node. */
        @com.fasterxml.jackson.annotation.JsonProperty("primaryEndpointIpAddress")
        private String primaryEndpointIpAddress;

        /**
         * The private IP address of the API endpoint for the cluster's primary node.
         *
         * @param primaryEndpointIpAddress the value to set
         * @return this builder
         */
        public Builder primaryEndpointIpAddress(String primaryEndpointIpAddress) {
            this.primaryEndpointIpAddress = primaryEndpointIpAddress;
            this.__explicitlySet__.add("primaryEndpointIpAddress");
            return this;
        }
        /** The private IPv6 address of the API endpoint for the cluster's primary node. */
        @com.fasterxml.jackson.annotation.JsonProperty("primaryEndpointIpv6Address")
        private String primaryEndpointIpv6Address;

        /**
         * The private IPv6 address of the API endpoint for the cluster's primary node.
         *
         * @param primaryEndpointIpv6Address the value to set
         * @return this builder
         */
        public Builder primaryEndpointIpv6Address(String primaryEndpointIpv6Address) {
            this.primaryEndpointIpv6Address = primaryEndpointIpv6Address;
            this.__explicitlySet__.add("primaryEndpointIpv6Address");
            return this;
        }
        /**
         * The fully qualified domain name (FQDN) of the API endpoint for the cluster's replica
         * nodes.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("replicasFqdn")
        private String replicasFqdn;

        /**
         * The fully qualified domain name (FQDN) of the API endpoint for the cluster's replica
         * nodes.
         *
         * @param replicasFqdn the value to set
         * @return this builder
         */
        public Builder replicasFqdn(String replicasFqdn) {
            this.replicasFqdn = replicasFqdn;
            this.__explicitlySet__.add("replicasFqdn");
            return this;
        }
        /** The private IP address of the API endpoint for the cluster's replica nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("replicasEndpointIpAddress")
        private String replicasEndpointIpAddress;

        /**
         * The private IP address of the API endpoint for the cluster's replica nodes.
         *
         * @param replicasEndpointIpAddress the value to set
         * @return this builder
         */
        public Builder replicasEndpointIpAddress(String replicasEndpointIpAddress) {
            this.replicasEndpointIpAddress = replicasEndpointIpAddress;
            this.__explicitlySet__.add("replicasEndpointIpAddress");
            return this;
        }
        /** The private IPv6 address of the API endpoint for the cluster's replica nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("replicasEndpointIpv6Address")
        private String replicasEndpointIpv6Address;

        /**
         * The private IPv6 address of the API endpoint for the cluster's replica nodes.
         *
         * @param replicasEndpointIpv6Address the value to set
         * @return this builder
         */
        public Builder replicasEndpointIpv6Address(String replicasEndpointIpv6Address) {
            this.replicasEndpointIpv6Address = replicasEndpointIpv6Address;
            this.__explicitlySet__.add("replicasEndpointIpv6Address");
            return this;
        }
        /**
         * The fully qualified domain name (FQDN) of the API endpoint for sharded cluster discovery.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("discoveryFqdn")
        private String discoveryFqdn;

        /**
         * The fully qualified domain name (FQDN) of the API endpoint for sharded cluster discovery.
         *
         * @param discoveryFqdn the value to set
         * @return this builder
         */
        public Builder discoveryFqdn(String discoveryFqdn) {
            this.discoveryFqdn = discoveryFqdn;
            this.__explicitlySet__.add("discoveryFqdn");
            return this;
        }
        /** The private IP address of the API endpoint for shareded cluster discovery. */
        @com.fasterxml.jackson.annotation.JsonProperty("discoveryEndpointIpAddress")
        private String discoveryEndpointIpAddress;

        /**
         * The private IP address of the API endpoint for shareded cluster discovery.
         *
         * @param discoveryEndpointIpAddress the value to set
         * @return this builder
         */
        public Builder discoveryEndpointIpAddress(String discoveryEndpointIpAddress) {
            this.discoveryEndpointIpAddress = discoveryEndpointIpAddress;
            this.__explicitlySet__.add("discoveryEndpointIpAddress");
            return this;
        }
        /** The private IPv6 address of the API endpoint for sharded cluster discovery. */
        @com.fasterxml.jackson.annotation.JsonProperty("discoveryEndpointIpv6Address")
        private String discoveryEndpointIpv6Address;

        /**
         * The private IPv6 address of the API endpoint for sharded cluster discovery.
         *
         * @param discoveryEndpointIpv6Address the value to set
         * @return this builder
         */
        public Builder discoveryEndpointIpv6Address(String discoveryEndpointIpv6Address) {
            this.discoveryEndpointIpv6Address = discoveryEndpointIpv6Address;
            this.__explicitlySet__.add("discoveryEndpointIpv6Address");
            return this;
        }
        /** The OCI Cache engine version that the cluster is running. */
        @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
        private RedisCluster.SoftwareVersion softwareVersion;

        /**
         * The OCI Cache engine version that the cluster is running.
         *
         * @param softwareVersion the value to set
         * @return this builder
         */
        public Builder softwareVersion(RedisCluster.SoftwareVersion softwareVersion) {
            this.softwareVersion = softwareVersion;
            this.__explicitlySet__.add("softwareVersion");
            return this;
        }
        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the cluster's subnet.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
        private String subnetId;

        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the cluster's subnet.
         *
         * @param subnetId the value to set
         * @return this builder
         */
        public Builder subnetId(String subnetId) {
            this.subnetId = subnetId;
            this.__explicitlySet__.add("subnetId");
            return this;
        }
        /**
         * The date and time the cluster was created. An
         * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
        private java.util.Date timeCreated;

        /**
         * The date and time the cluster was created. An
         * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
         *
         * @param timeCreated the value to set
         * @return this builder
         */
        public Builder timeCreated(java.util.Date timeCreated) {
            this.timeCreated = timeCreated;
            this.__explicitlySet__.add("timeCreated");
            return this;
        }
        /**
         * The date and time the cluster was updated. An
         * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
        private java.util.Date timeUpdated;

        /**
         * The date and time the cluster was updated. An
         * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
         *
         * @param timeUpdated the value to set
         * @return this builder
         */
        public Builder timeUpdated(java.util.Date timeUpdated) {
            this.timeUpdated = timeUpdated;
            this.__explicitlySet__.add("timeUpdated");
            return this;
        }
        /** The ID of the corresponding OCI Cache Config Set for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("ociCacheConfigSetId")
        private String ociCacheConfigSetId;

        /**
         * The ID of the corresponding OCI Cache Config Set for the cluster.
         *
         * @param ociCacheConfigSetId the value to set
         * @return this builder
         */
        public Builder ociCacheConfigSetId(String ociCacheConfigSetId) {
            this.ociCacheConfigSetId = ociCacheConfigSetId;
            this.__explicitlySet__.add("ociCacheConfigSetId");
            return this;
        }
        /** Specifies whether the cluster is sharded or non-sharded. */
        @com.fasterxml.jackson.annotation.JsonProperty("clusterMode")
        private RedisCluster.ClusterMode clusterMode;

        /**
         * Specifies whether the cluster is sharded or non-sharded.
         *
         * @param clusterMode the value to set
         * @return this builder
         */
        public Builder clusterMode(RedisCluster.ClusterMode clusterMode) {
            this.clusterMode = clusterMode;
            this.__explicitlySet__.add("clusterMode");
            return this;
        }
        /**
         * The number of shards in a sharded cluster. Only applicable when clusterMode is SHARDED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("shardCount")
        private Integer shardCount;

        /**
         * The number of shards in a sharded cluster. Only applicable when clusterMode is SHARDED.
         *
         * @param shardCount the value to set
         * @return this builder
         */
        public Builder shardCount(Integer shardCount) {
            this.shardCount = shardCount;
            this.__explicitlySet__.add("shardCount");
            return this;
        }
        /**
         * A list of Network Security Group (NSG)
         * [OCIDs](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) associated
         * with this cluster. For more information, see [Using an NSG for
         * Clusters](https://docs.oracle.com/iaas/Content/ocicache/connecttocluster.htm#connecttocluster__networksecuritygroup).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
        private java.util.List<String> nsgIds;

        /**
         * A list of Network Security Group (NSG)
         * [OCIDs](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) associated
         * with this cluster. For more information, see [Using an NSG for
         * Clusters](https://docs.oracle.com/iaas/Content/ocicache/connecttocluster.htm#connecttocluster__networksecuritygroup).
         *
         * @param nsgIds the value to set
         * @return this builder
         */
        public Builder nsgIds(java.util.List<String> nsgIds) {
            this.nsgIds = nsgIds;
            this.__explicitlySet__.add("nsgIds");
            return this;
        }
        /** The ID of the OCI Cache Backup from which this cluster was created. */
        @com.fasterxml.jackson.annotation.JsonProperty("backupId")
        private String backupId;

        /**
         * The ID of the OCI Cache Backup from which this cluster was created.
         *
         * @param backupId the value to set
         * @return this builder
         */
        public Builder backupId(String backupId) {
            this.backupId = backupId;
            this.__explicitlySet__.add("backupId");
            return this;
        }
        /**
         * Security attributes for redis cluster resource. Each key is predefined and scoped to a
         * namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
         *
         * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode":
         * "enforce"}}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("securityAttributes")
        private java.util.Map<String, java.util.Map<String, Object>> securityAttributes;

        /**
         * Security attributes for redis cluster resource. Each key is predefined and scoped to a
         * namespace. For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
         *
         * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode":
         * "enforce"}}}}
         *
         * @param securityAttributes the value to set
         * @return this builder
         */
        public Builder securityAttributes(
                java.util.Map<String, java.util.Map<String, Object>> securityAttributes) {
            this.securityAttributes = securityAttributes;
            this.__explicitlySet__.add("securityAttributes");
            return this;
        }
        /** The current role of the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("clusterRole")
        private RedisCluster.ClusterRole clusterRole;

        /**
         * The current role of the cluster.
         *
         * @param clusterRole the value to set
         * @return this builder
         */
        public Builder clusterRole(RedisCluster.ClusterRole clusterRole) {
            this.clusterRole = clusterRole;
            this.__explicitlySet__.add("clusterRole");
            return this;
        }
        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the primary cluster in CRR.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("primaryClusterId")
        private String primaryClusterId;

        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle)
         * of the primary cluster in CRR.
         *
         * @param primaryClusterId the value to set
         * @return this builder
         */
        public Builder primaryClusterId(String primaryClusterId) {
            this.primaryClusterId = primaryClusterId;
            this.__explicitlySet__.add("primaryClusterId");
            return this;
        }
        /**
         * Simple key-value pair that is applied without any predefined name, type or scope. Exists
         * for cross-compatibility only. Example: {@code {"bar-key": "value"}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
        private java.util.Map<String, String> freeformTags;

        /**
         * Simple key-value pair that is applied without any predefined name, type or scope. Exists
         * for cross-compatibility only. Example: {@code {"bar-key": "value"}}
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
         * Defined tags for this resource. Each key is predefined and scoped to a namespace.
         * Example: {@code {"foo-namespace": {"bar-key": "value"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
        private java.util.Map<String, java.util.Map<String, Object>> definedTags;

        /**
         * Defined tags for this resource. Each key is predefined and scoped to a namespace.
         * Example: {@code {"foo-namespace": {"bar-key": "value"}}}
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
         * Usage of system tag keys. These predefined keys are scoped to namespaces. Example: {@code
         * {"orcl-cloud": {"free-tier-retained": "true"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
        private java.util.Map<String, java.util.Map<String, Object>> systemTags;

        /**
         * Usage of system tag keys. These predefined keys are scoped to namespaces. Example: {@code
         * {"orcl-cloud": {"free-tier-retained": "true"}}}
         *
         * @param systemTags the value to set
         * @return this builder
         */
        public Builder systemTags(java.util.Map<String, java.util.Map<String, Object>> systemTags) {
            this.systemTags = systemTags;
            this.__explicitlySet__.add("systemTags");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public RedisClusterSummary build() {
            RedisClusterSummary model =
                    new RedisClusterSummary(
                            this.id,
                            this.displayName,
                            this.compartmentId,
                            this.lifecycleState,
                            this.lifecycleDetails,
                            this.nodeCount,
                            this.nodeMemoryInGBs,
                            this.primaryFqdn,
                            this.primaryEndpointIpAddress,
                            this.primaryEndpointIpv6Address,
                            this.replicasFqdn,
                            this.replicasEndpointIpAddress,
                            this.replicasEndpointIpv6Address,
                            this.discoveryFqdn,
                            this.discoveryEndpointIpAddress,
                            this.discoveryEndpointIpv6Address,
                            this.softwareVersion,
                            this.subnetId,
                            this.timeCreated,
                            this.timeUpdated,
                            this.ociCacheConfigSetId,
                            this.clusterMode,
                            this.shardCount,
                            this.nsgIds,
                            this.backupId,
                            this.securityAttributes,
                            this.clusterRole,
                            this.primaryClusterId,
                            this.freeformTags,
                            this.definedTags,
                            this.systemTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(RedisClusterSummary model) {
            if (model.wasPropertyExplicitlySet("id")) {
                this.id(model.getId());
            }
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("lifecycleState")) {
                this.lifecycleState(model.getLifecycleState());
            }
            if (model.wasPropertyExplicitlySet("lifecycleDetails")) {
                this.lifecycleDetails(model.getLifecycleDetails());
            }
            if (model.wasPropertyExplicitlySet("nodeCount")) {
                this.nodeCount(model.getNodeCount());
            }
            if (model.wasPropertyExplicitlySet("nodeMemoryInGBs")) {
                this.nodeMemoryInGBs(model.getNodeMemoryInGBs());
            }
            if (model.wasPropertyExplicitlySet("primaryFqdn")) {
                this.primaryFqdn(model.getPrimaryFqdn());
            }
            if (model.wasPropertyExplicitlySet("primaryEndpointIpAddress")) {
                this.primaryEndpointIpAddress(model.getPrimaryEndpointIpAddress());
            }
            if (model.wasPropertyExplicitlySet("primaryEndpointIpv6Address")) {
                this.primaryEndpointIpv6Address(model.getPrimaryEndpointIpv6Address());
            }
            if (model.wasPropertyExplicitlySet("replicasFqdn")) {
                this.replicasFqdn(model.getReplicasFqdn());
            }
            if (model.wasPropertyExplicitlySet("replicasEndpointIpAddress")) {
                this.replicasEndpointIpAddress(model.getReplicasEndpointIpAddress());
            }
            if (model.wasPropertyExplicitlySet("replicasEndpointIpv6Address")) {
                this.replicasEndpointIpv6Address(model.getReplicasEndpointIpv6Address());
            }
            if (model.wasPropertyExplicitlySet("discoveryFqdn")) {
                this.discoveryFqdn(model.getDiscoveryFqdn());
            }
            if (model.wasPropertyExplicitlySet("discoveryEndpointIpAddress")) {
                this.discoveryEndpointIpAddress(model.getDiscoveryEndpointIpAddress());
            }
            if (model.wasPropertyExplicitlySet("discoveryEndpointIpv6Address")) {
                this.discoveryEndpointIpv6Address(model.getDiscoveryEndpointIpv6Address());
            }
            if (model.wasPropertyExplicitlySet("softwareVersion")) {
                this.softwareVersion(model.getSoftwareVersion());
            }
            if (model.wasPropertyExplicitlySet("subnetId")) {
                this.subnetId(model.getSubnetId());
            }
            if (model.wasPropertyExplicitlySet("timeCreated")) {
                this.timeCreated(model.getTimeCreated());
            }
            if (model.wasPropertyExplicitlySet("timeUpdated")) {
                this.timeUpdated(model.getTimeUpdated());
            }
            if (model.wasPropertyExplicitlySet("ociCacheConfigSetId")) {
                this.ociCacheConfigSetId(model.getOciCacheConfigSetId());
            }
            if (model.wasPropertyExplicitlySet("clusterMode")) {
                this.clusterMode(model.getClusterMode());
            }
            if (model.wasPropertyExplicitlySet("shardCount")) {
                this.shardCount(model.getShardCount());
            }
            if (model.wasPropertyExplicitlySet("nsgIds")) {
                this.nsgIds(model.getNsgIds());
            }
            if (model.wasPropertyExplicitlySet("backupId")) {
                this.backupId(model.getBackupId());
            }
            if (model.wasPropertyExplicitlySet("securityAttributes")) {
                this.securityAttributes(model.getSecurityAttributes());
            }
            if (model.wasPropertyExplicitlySet("clusterRole")) {
                this.clusterRole(model.getClusterRole());
            }
            if (model.wasPropertyExplicitlySet("primaryClusterId")) {
                this.primaryClusterId(model.getPrimaryClusterId());
            }
            if (model.wasPropertyExplicitlySet("freeformTags")) {
                this.freeformTags(model.getFreeformTags());
            }
            if (model.wasPropertyExplicitlySet("definedTags")) {
                this.definedTags(model.getDefinedTags());
            }
            if (model.wasPropertyExplicitlySet("systemTags")) {
                this.systemTags(model.getSystemTags());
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
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the cluster.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("id")
    private final String id;

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the cluster.
     *
     * @return the value
     */
    public String getId() {
        return id;
    }

    /**
     * A user-friendly name. Does not have to be unique, and it's changeable. Avoid entering
     * confidential information.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * A user-friendly name. Does not have to be unique, and it's changeable. Avoid entering
     * confidential information.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the compartment that contains the cluster.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the compartment that contains the cluster.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** The current state of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final RedisCluster.LifecycleState lifecycleState;

    /**
     * The current state of the cluster.
     *
     * @return the value
     */
    public RedisCluster.LifecycleState getLifecycleState() {
        return lifecycleState;
    }

    /**
     * A message describing the current state in more detail. For example, the message might provide
     * actionable information for a resource in {@code FAILED} state.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
    private final String lifecycleDetails;

    /**
     * A message describing the current state in more detail. For example, the message might provide
     * actionable information for a resource in {@code FAILED} state.
     *
     * @return the value
     */
    public String getLifecycleDetails() {
        return lifecycleDetails;
    }

    /**
     * The number of nodes per shard in the cluster when clusterMode is SHARDED. This is the total
     * number of nodes when clusterMode is NONSHARDED.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
    private final Integer nodeCount;

    /**
     * The number of nodes per shard in the cluster when clusterMode is SHARDED. This is the total
     * number of nodes when clusterMode is NONSHARDED.
     *
     * @return the value
     */
    public Integer getNodeCount() {
        return nodeCount;
    }

    /** The amount of memory allocated to the cluster's nodes, in gigabytes. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeMemoryInGBs")
    private final Float nodeMemoryInGBs;

    /**
     * The amount of memory allocated to the cluster's nodes, in gigabytes.
     *
     * @return the value
     */
    public Float getNodeMemoryInGBs() {
        return nodeMemoryInGBs;
    }

    /**
     * The fully qualified domain name (FQDN) of the API endpoint for the cluster's primary node.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("primaryFqdn")
    private final String primaryFqdn;

    /**
     * The fully qualified domain name (FQDN) of the API endpoint for the cluster's primary node.
     *
     * @return the value
     */
    public String getPrimaryFqdn() {
        return primaryFqdn;
    }

    /** The private IP address of the API endpoint for the cluster's primary node. */
    @com.fasterxml.jackson.annotation.JsonProperty("primaryEndpointIpAddress")
    private final String primaryEndpointIpAddress;

    /**
     * The private IP address of the API endpoint for the cluster's primary node.
     *
     * @return the value
     */
    public String getPrimaryEndpointIpAddress() {
        return primaryEndpointIpAddress;
    }

    /** The private IPv6 address of the API endpoint for the cluster's primary node. */
    @com.fasterxml.jackson.annotation.JsonProperty("primaryEndpointIpv6Address")
    private final String primaryEndpointIpv6Address;

    /**
     * The private IPv6 address of the API endpoint for the cluster's primary node.
     *
     * @return the value
     */
    public String getPrimaryEndpointIpv6Address() {
        return primaryEndpointIpv6Address;
    }

    /**
     * The fully qualified domain name (FQDN) of the API endpoint for the cluster's replica nodes.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("replicasFqdn")
    private final String replicasFqdn;

    /**
     * The fully qualified domain name (FQDN) of the API endpoint for the cluster's replica nodes.
     *
     * @return the value
     */
    public String getReplicasFqdn() {
        return replicasFqdn;
    }

    /** The private IP address of the API endpoint for the cluster's replica nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("replicasEndpointIpAddress")
    private final String replicasEndpointIpAddress;

    /**
     * The private IP address of the API endpoint for the cluster's replica nodes.
     *
     * @return the value
     */
    public String getReplicasEndpointIpAddress() {
        return replicasEndpointIpAddress;
    }

    /** The private IPv6 address of the API endpoint for the cluster's replica nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("replicasEndpointIpv6Address")
    private final String replicasEndpointIpv6Address;

    /**
     * The private IPv6 address of the API endpoint for the cluster's replica nodes.
     *
     * @return the value
     */
    public String getReplicasEndpointIpv6Address() {
        return replicasEndpointIpv6Address;
    }

    /** The fully qualified domain name (FQDN) of the API endpoint for sharded cluster discovery. */
    @com.fasterxml.jackson.annotation.JsonProperty("discoveryFqdn")
    private final String discoveryFqdn;

    /**
     * The fully qualified domain name (FQDN) of the API endpoint for sharded cluster discovery.
     *
     * @return the value
     */
    public String getDiscoveryFqdn() {
        return discoveryFqdn;
    }

    /** The private IP address of the API endpoint for shareded cluster discovery. */
    @com.fasterxml.jackson.annotation.JsonProperty("discoveryEndpointIpAddress")
    private final String discoveryEndpointIpAddress;

    /**
     * The private IP address of the API endpoint for shareded cluster discovery.
     *
     * @return the value
     */
    public String getDiscoveryEndpointIpAddress() {
        return discoveryEndpointIpAddress;
    }

    /** The private IPv6 address of the API endpoint for sharded cluster discovery. */
    @com.fasterxml.jackson.annotation.JsonProperty("discoveryEndpointIpv6Address")
    private final String discoveryEndpointIpv6Address;

    /**
     * The private IPv6 address of the API endpoint for sharded cluster discovery.
     *
     * @return the value
     */
    public String getDiscoveryEndpointIpv6Address() {
        return discoveryEndpointIpv6Address;
    }

    /** The OCI Cache engine version that the cluster is running. */
    @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
    private final RedisCluster.SoftwareVersion softwareVersion;

    /**
     * The OCI Cache engine version that the cluster is running.
     *
     * @return the value
     */
    public RedisCluster.SoftwareVersion getSoftwareVersion() {
        return softwareVersion;
    }

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the cluster's subnet.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
    private final String subnetId;

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the cluster's subnet.
     *
     * @return the value
     */
    public String getSubnetId() {
        return subnetId;
    }

    /**
     * The date and time the cluster was created. An
     * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

    /**
     * The date and time the cluster was created. An
     * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
     *
     * @return the value
     */
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }

    /**
     * The date and time the cluster was updated. An
     * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

    /**
     * The date and time the cluster was updated. An
     * [RFC3339](https://datatracker.ietf.org/doc/html/rfc3339) formatted datetime string.
     *
     * @return the value
     */
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
    }

    /** The ID of the corresponding OCI Cache Config Set for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("ociCacheConfigSetId")
    private final String ociCacheConfigSetId;

    /**
     * The ID of the corresponding OCI Cache Config Set for the cluster.
     *
     * @return the value
     */
    public String getOciCacheConfigSetId() {
        return ociCacheConfigSetId;
    }

    /** Specifies whether the cluster is sharded or non-sharded. */
    @com.fasterxml.jackson.annotation.JsonProperty("clusterMode")
    private final RedisCluster.ClusterMode clusterMode;

    /**
     * Specifies whether the cluster is sharded or non-sharded.
     *
     * @return the value
     */
    public RedisCluster.ClusterMode getClusterMode() {
        return clusterMode;
    }

    /** The number of shards in a sharded cluster. Only applicable when clusterMode is SHARDED. */
    @com.fasterxml.jackson.annotation.JsonProperty("shardCount")
    private final Integer shardCount;

    /**
     * The number of shards in a sharded cluster. Only applicable when clusterMode is SHARDED.
     *
     * @return the value
     */
    public Integer getShardCount() {
        return shardCount;
    }

    /**
     * A list of Network Security Group (NSG)
     * [OCIDs](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) associated
     * with this cluster. For more information, see [Using an NSG for
     * Clusters](https://docs.oracle.com/iaas/Content/ocicache/connecttocluster.htm#connecttocluster__networksecuritygroup).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
    private final java.util.List<String> nsgIds;

    /**
     * A list of Network Security Group (NSG)
     * [OCIDs](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) associated
     * with this cluster. For more information, see [Using an NSG for
     * Clusters](https://docs.oracle.com/iaas/Content/ocicache/connecttocluster.htm#connecttocluster__networksecuritygroup).
     *
     * @return the value
     */
    public java.util.List<String> getNsgIds() {
        return nsgIds;
    }

    /** The ID of the OCI Cache Backup from which this cluster was created. */
    @com.fasterxml.jackson.annotation.JsonProperty("backupId")
    private final String backupId;

    /**
     * The ID of the OCI Cache Backup from which this cluster was created.
     *
     * @return the value
     */
    public String getBackupId() {
        return backupId;
    }

    /**
     * Security attributes for redis cluster resource. Each key is predefined and scoped to a
     * namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
     *
     * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode": "enforce"}}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("securityAttributes")
    private final java.util.Map<String, java.util.Map<String, Object>> securityAttributes;

    /**
     * Security attributes for redis cluster resource. Each key is predefined and scoped to a
     * namespace. For more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
     *
     * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode": "enforce"}}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getSecurityAttributes() {
        return securityAttributes;
    }

    /** The current role of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("clusterRole")
    private final RedisCluster.ClusterRole clusterRole;

    /**
     * The current role of the cluster.
     *
     * @return the value
     */
    public RedisCluster.ClusterRole getClusterRole() {
        return clusterRole;
    }

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the primary cluster in CRR.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("primaryClusterId")
    private final String primaryClusterId;

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm#Oracle) of
     * the primary cluster in CRR.
     *
     * @return the value
     */
    public String getPrimaryClusterId() {
        return primaryClusterId;
    }

    /**
     * Simple key-value pair that is applied without any predefined name, type or scope. Exists for
     * cross-compatibility only. Example: {@code {"bar-key": "value"}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("freeformTags")
    private final java.util.Map<String, String> freeformTags;

    /**
     * Simple key-value pair that is applied without any predefined name, type or scope. Exists for
     * cross-compatibility only. Example: {@code {"bar-key": "value"}}
     *
     * @return the value
     */
    public java.util.Map<String, String> getFreeformTags() {
        return freeformTags;
    }

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"foo-namespace": {"bar-key": "value"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("definedTags")
    private final java.util.Map<String, java.util.Map<String, Object>> definedTags;

    /**
     * Defined tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"foo-namespace": {"bar-key": "value"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getDefinedTags() {
        return definedTags;
    }

    /**
     * Usage of system tag keys. These predefined keys are scoped to namespaces. Example: {@code
     * {"orcl-cloud": {"free-tier-retained": "true"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
    private final java.util.Map<String, java.util.Map<String, Object>> systemTags;

    /**
     * Usage of system tag keys. These predefined keys are scoped to namespaces. Example: {@code
     * {"orcl-cloud": {"free-tier-retained": "true"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getSystemTags() {
        return systemTags;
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
        sb.append("RedisClusterSummary(");
        sb.append("super=").append(super.toString());
        sb.append("id=").append(String.valueOf(this.id));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", lifecycleDetails=").append(String.valueOf(this.lifecycleDetails));
        sb.append(", nodeCount=").append(String.valueOf(this.nodeCount));
        sb.append(", nodeMemoryInGBs=").append(String.valueOf(this.nodeMemoryInGBs));
        sb.append(", primaryFqdn=").append(String.valueOf(this.primaryFqdn));
        sb.append(", primaryEndpointIpAddress=")
                .append(String.valueOf(this.primaryEndpointIpAddress));
        sb.append(", primaryEndpointIpv6Address=")
                .append(String.valueOf(this.primaryEndpointIpv6Address));
        sb.append(", replicasFqdn=").append(String.valueOf(this.replicasFqdn));
        sb.append(", replicasEndpointIpAddress=")
                .append(String.valueOf(this.replicasEndpointIpAddress));
        sb.append(", replicasEndpointIpv6Address=")
                .append(String.valueOf(this.replicasEndpointIpv6Address));
        sb.append(", discoveryFqdn=").append(String.valueOf(this.discoveryFqdn));
        sb.append(", discoveryEndpointIpAddress=")
                .append(String.valueOf(this.discoveryEndpointIpAddress));
        sb.append(", discoveryEndpointIpv6Address=")
                .append(String.valueOf(this.discoveryEndpointIpv6Address));
        sb.append(", softwareVersion=").append(String.valueOf(this.softwareVersion));
        sb.append(", subnetId=").append(String.valueOf(this.subnetId));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(", ociCacheConfigSetId=").append(String.valueOf(this.ociCacheConfigSetId));
        sb.append(", clusterMode=").append(String.valueOf(this.clusterMode));
        sb.append(", shardCount=").append(String.valueOf(this.shardCount));
        sb.append(", nsgIds=").append(String.valueOf(this.nsgIds));
        sb.append(", backupId=").append(String.valueOf(this.backupId));
        sb.append(", securityAttributes=").append(String.valueOf(this.securityAttributes));
        sb.append(", clusterRole=").append(String.valueOf(this.clusterRole));
        sb.append(", primaryClusterId=").append(String.valueOf(this.primaryClusterId));
        sb.append(", freeformTags=").append(String.valueOf(this.freeformTags));
        sb.append(", definedTags=").append(String.valueOf(this.definedTags));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RedisClusterSummary)) {
            return false;
        }

        RedisClusterSummary other = (RedisClusterSummary) o;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
                && java.util.Objects.equals(this.lifecycleDetails, other.lifecycleDetails)
                && java.util.Objects.equals(this.nodeCount, other.nodeCount)
                && java.util.Objects.equals(this.nodeMemoryInGBs, other.nodeMemoryInGBs)
                && java.util.Objects.equals(this.primaryFqdn, other.primaryFqdn)
                && java.util.Objects.equals(
                        this.primaryEndpointIpAddress, other.primaryEndpointIpAddress)
                && java.util.Objects.equals(
                        this.primaryEndpointIpv6Address, other.primaryEndpointIpv6Address)
                && java.util.Objects.equals(this.replicasFqdn, other.replicasFqdn)
                && java.util.Objects.equals(
                        this.replicasEndpointIpAddress, other.replicasEndpointIpAddress)
                && java.util.Objects.equals(
                        this.replicasEndpointIpv6Address, other.replicasEndpointIpv6Address)
                && java.util.Objects.equals(this.discoveryFqdn, other.discoveryFqdn)
                && java.util.Objects.equals(
                        this.discoveryEndpointIpAddress, other.discoveryEndpointIpAddress)
                && java.util.Objects.equals(
                        this.discoveryEndpointIpv6Address, other.discoveryEndpointIpv6Address)
                && java.util.Objects.equals(this.softwareVersion, other.softwareVersion)
                && java.util.Objects.equals(this.subnetId, other.subnetId)
                && java.util.Objects.equals(this.timeCreated, other.timeCreated)
                && java.util.Objects.equals(this.timeUpdated, other.timeUpdated)
                && java.util.Objects.equals(this.ociCacheConfigSetId, other.ociCacheConfigSetId)
                && java.util.Objects.equals(this.clusterMode, other.clusterMode)
                && java.util.Objects.equals(this.shardCount, other.shardCount)
                && java.util.Objects.equals(this.nsgIds, other.nsgIds)
                && java.util.Objects.equals(this.backupId, other.backupId)
                && java.util.Objects.equals(this.securityAttributes, other.securityAttributes)
                && java.util.Objects.equals(this.clusterRole, other.clusterRole)
                && java.util.Objects.equals(this.primaryClusterId, other.primaryClusterId)
                && java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && java.util.Objects.equals(this.systemTags, other.systemTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.id == null ? 43 : this.id.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleDetails == null ? 43 : this.lifecycleDetails.hashCode());
        result = (result * PRIME) + (this.nodeCount == null ? 43 : this.nodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.nodeMemoryInGBs == null ? 43 : this.nodeMemoryInGBs.hashCode());
        result = (result * PRIME) + (this.primaryFqdn == null ? 43 : this.primaryFqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.primaryEndpointIpAddress == null
                                ? 43
                                : this.primaryEndpointIpAddress.hashCode());
        result =
                (result * PRIME)
                        + (this.primaryEndpointIpv6Address == null
                                ? 43
                                : this.primaryEndpointIpv6Address.hashCode());
        result = (result * PRIME) + (this.replicasFqdn == null ? 43 : this.replicasFqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.replicasEndpointIpAddress == null
                                ? 43
                                : this.replicasEndpointIpAddress.hashCode());
        result =
                (result * PRIME)
                        + (this.replicasEndpointIpv6Address == null
                                ? 43
                                : this.replicasEndpointIpv6Address.hashCode());
        result =
                (result * PRIME)
                        + (this.discoveryFqdn == null ? 43 : this.discoveryFqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.discoveryEndpointIpAddress == null
                                ? 43
                                : this.discoveryEndpointIpAddress.hashCode());
        result =
                (result * PRIME)
                        + (this.discoveryEndpointIpv6Address == null
                                ? 43
                                : this.discoveryEndpointIpv6Address.hashCode());
        result =
                (result * PRIME)
                        + (this.softwareVersion == null ? 43 : this.softwareVersion.hashCode());
        result = (result * PRIME) + (this.subnetId == null ? 43 : this.subnetId.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        result =
                (result * PRIME)
                        + (this.ociCacheConfigSetId == null
                                ? 43
                                : this.ociCacheConfigSetId.hashCode());
        result = (result * PRIME) + (this.clusterMode == null ? 43 : this.clusterMode.hashCode());
        result = (result * PRIME) + (this.shardCount == null ? 43 : this.shardCount.hashCode());
        result = (result * PRIME) + (this.nsgIds == null ? 43 : this.nsgIds.hashCode());
        result = (result * PRIME) + (this.backupId == null ? 43 : this.backupId.hashCode());
        result =
                (result * PRIME)
                        + (this.securityAttributes == null
                                ? 43
                                : this.securityAttributes.hashCode());
        result = (result * PRIME) + (this.clusterRole == null ? 43 : this.clusterRole.hashCode());
        result =
                (result * PRIME)
                        + (this.primaryClusterId == null ? 43 : this.primaryClusterId.hashCode());
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
