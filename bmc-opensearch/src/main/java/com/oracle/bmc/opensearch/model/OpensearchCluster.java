/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.opensearch.model;

/**
 * An OpenSearch cluster resource. An OpenSearch cluster is set of instances that provide OpenSearch
 * functionality in OCI Search Service with OpenSearch. For more information, see [About Search
 * Service with
 * OpenSearch](https://docs.oracle.com/iaas/Content/search-opensearch/Concepts/ociopensearch.htm).
 * <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20180828")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = OpensearchCluster.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OpensearchCluster
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "id",
        "displayName",
        "compartmentId",
        "lifecycleState",
        "timeCreated",
        "timeUpdated",
        "timeDeleted",
        "lifecycleDetails",
        "freeformTags",
        "definedTags",
        "systemTags",
        "securityAttributes",
        "softwareVersion",
        "totalStorageGB",
        "opensearchFqdn",
        "opensearchPrivateIp",
        "opendashboardFqdn",
        "opendashboardPrivateIp",
        "masterNodeCount",
        "masterNodeHostType",
        "masterNodeHostBareMetalShape",
        "masterNodeHostShape",
        "masterNodeHostOcpuCount",
        "masterNodeHostMemoryGB",
        "dataNodeCount",
        "dataNodeHostType",
        "dataNodeHostBareMetalShape",
        "dataNodeHostShape",
        "dataNodeHostOcpuCount",
        "dataNodeHostMemoryGB",
        "dataNodeStorageGB",
        "searchNodeCount",
        "searchNodeHostType",
        "searchNodeHostShape",
        "searchNodeHostOcpuCount",
        "searchNodeHostMemoryGB",
        "searchNodeStorageGB",
        "coordinatorNodeCount",
        "coordinatorNodeHostType",
        "coordinatorNodeHostShape",
        "coordinatorNodeHostOcpuCount",
        "coordinatorNodeHostMemoryGB",
        "mlNodeCount",
        "mlNodeHostType",
        "mlNodeHostShape",
        "mlNodeHostOcpuCount",
        "mlNodeHostMemoryGB",
        "mlNodeStorageGB",
        "opendashboardNodeHostShape",
        "opendashboardNodeCount",
        "opendashboardNodeHostOcpuCount",
        "opendashboardNodeHostMemoryGB",
        "vcnId",
        "subnetId",
        "vcnCompartmentId",
        "subnetCompartmentId",
        "fqdn",
        "availabilityDomains",
        "securityMode",
        "securityMasterUserName",
        "securityMasterUserPasswordHash",
        "securitySamlConfig",
        "backupPolicy",
        "nsgId",
        "reverseConnectionEndpointCustomerIps",
        "reverseConnectionEndpoints",
        "outboundClusterConfig",
        "inboundClusterIds",
        "maintenanceDetails",
        "loadBalancerConfig",
        "certificateConfig",
        "remoteReindexTrustConfig",
        "loggingConfig"
    })
    public OpensearchCluster(
            String id,
            String displayName,
            String compartmentId,
            LifecycleState lifecycleState,
            java.util.Date timeCreated,
            java.util.Date timeUpdated,
            java.util.Date timeDeleted,
            String lifecycleDetails,
            java.util.Map<String, String> freeformTags,
            java.util.Map<String, java.util.Map<String, Object>> definedTags,
            java.util.Map<String, java.util.Map<String, Object>> systemTags,
            java.util.Map<String, java.util.Map<String, Object>> securityAttributes,
            String softwareVersion,
            Integer totalStorageGB,
            String opensearchFqdn,
            String opensearchPrivateIp,
            String opendashboardFqdn,
            String opendashboardPrivateIp,
            Integer masterNodeCount,
            MasterNodeHostType masterNodeHostType,
            String masterNodeHostBareMetalShape,
            String masterNodeHostShape,
            Integer masterNodeHostOcpuCount,
            Integer masterNodeHostMemoryGB,
            Integer dataNodeCount,
            DataNodeHostType dataNodeHostType,
            String dataNodeHostBareMetalShape,
            String dataNodeHostShape,
            Integer dataNodeHostOcpuCount,
            Integer dataNodeHostMemoryGB,
            Integer dataNodeStorageGB,
            Integer searchNodeCount,
            SearchNodeHostType searchNodeHostType,
            String searchNodeHostShape,
            Integer searchNodeHostOcpuCount,
            Integer searchNodeHostMemoryGB,
            Integer searchNodeStorageGB,
            Integer coordinatorNodeCount,
            CoordinatorNodeHostType coordinatorNodeHostType,
            String coordinatorNodeHostShape,
            Integer coordinatorNodeHostOcpuCount,
            Integer coordinatorNodeHostMemoryGB,
            Integer mlNodeCount,
            MlNodeHostType mlNodeHostType,
            String mlNodeHostShape,
            Integer mlNodeHostOcpuCount,
            Integer mlNodeHostMemoryGB,
            Integer mlNodeStorageGB,
            String opendashboardNodeHostShape,
            Integer opendashboardNodeCount,
            Integer opendashboardNodeHostOcpuCount,
            Integer opendashboardNodeHostMemoryGB,
            String vcnId,
            String subnetId,
            String vcnCompartmentId,
            String subnetCompartmentId,
            String fqdn,
            java.util.List<String> availabilityDomains,
            SecurityMode securityMode,
            String securityMasterUserName,
            String securityMasterUserPasswordHash,
            SecuritySamlConfig securitySamlConfig,
            BackupPolicy backupPolicy,
            String nsgId,
            java.util.List<String> reverseConnectionEndpointCustomerIps,
            java.util.List<ReverseConnectionEndpoint> reverseConnectionEndpoints,
            OutboundClusterConfig outboundClusterConfig,
            java.util.List<String> inboundClusterIds,
            MaintenanceDetails maintenanceDetails,
            LoadBalancerConfig loadBalancerConfig,
            CertificateConfig certificateConfig,
            RemoteReindexTrustConfig remoteReindexTrustConfig,
            LoggingConfig loggingConfig) {
        super();
        this.id = id;
        this.displayName = displayName;
        this.compartmentId = compartmentId;
        this.lifecycleState = lifecycleState;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
        this.timeDeleted = timeDeleted;
        this.lifecycleDetails = lifecycleDetails;
        this.freeformTags = freeformTags;
        this.definedTags = definedTags;
        this.systemTags = systemTags;
        this.securityAttributes = securityAttributes;
        this.softwareVersion = softwareVersion;
        this.totalStorageGB = totalStorageGB;
        this.opensearchFqdn = opensearchFqdn;
        this.opensearchPrivateIp = opensearchPrivateIp;
        this.opendashboardFqdn = opendashboardFqdn;
        this.opendashboardPrivateIp = opendashboardPrivateIp;
        this.masterNodeCount = masterNodeCount;
        this.masterNodeHostType = masterNodeHostType;
        this.masterNodeHostBareMetalShape = masterNodeHostBareMetalShape;
        this.masterNodeHostShape = masterNodeHostShape;
        this.masterNodeHostOcpuCount = masterNodeHostOcpuCount;
        this.masterNodeHostMemoryGB = masterNodeHostMemoryGB;
        this.dataNodeCount = dataNodeCount;
        this.dataNodeHostType = dataNodeHostType;
        this.dataNodeHostBareMetalShape = dataNodeHostBareMetalShape;
        this.dataNodeHostShape = dataNodeHostShape;
        this.dataNodeHostOcpuCount = dataNodeHostOcpuCount;
        this.dataNodeHostMemoryGB = dataNodeHostMemoryGB;
        this.dataNodeStorageGB = dataNodeStorageGB;
        this.searchNodeCount = searchNodeCount;
        this.searchNodeHostType = searchNodeHostType;
        this.searchNodeHostShape = searchNodeHostShape;
        this.searchNodeHostOcpuCount = searchNodeHostOcpuCount;
        this.searchNodeHostMemoryGB = searchNodeHostMemoryGB;
        this.searchNodeStorageGB = searchNodeStorageGB;
        this.coordinatorNodeCount = coordinatorNodeCount;
        this.coordinatorNodeHostType = coordinatorNodeHostType;
        this.coordinatorNodeHostShape = coordinatorNodeHostShape;
        this.coordinatorNodeHostOcpuCount = coordinatorNodeHostOcpuCount;
        this.coordinatorNodeHostMemoryGB = coordinatorNodeHostMemoryGB;
        this.mlNodeCount = mlNodeCount;
        this.mlNodeHostType = mlNodeHostType;
        this.mlNodeHostShape = mlNodeHostShape;
        this.mlNodeHostOcpuCount = mlNodeHostOcpuCount;
        this.mlNodeHostMemoryGB = mlNodeHostMemoryGB;
        this.mlNodeStorageGB = mlNodeStorageGB;
        this.opendashboardNodeHostShape = opendashboardNodeHostShape;
        this.opendashboardNodeCount = opendashboardNodeCount;
        this.opendashboardNodeHostOcpuCount = opendashboardNodeHostOcpuCount;
        this.opendashboardNodeHostMemoryGB = opendashboardNodeHostMemoryGB;
        this.vcnId = vcnId;
        this.subnetId = subnetId;
        this.vcnCompartmentId = vcnCompartmentId;
        this.subnetCompartmentId = subnetCompartmentId;
        this.fqdn = fqdn;
        this.availabilityDomains = availabilityDomains;
        this.securityMode = securityMode;
        this.securityMasterUserName = securityMasterUserName;
        this.securityMasterUserPasswordHash = securityMasterUserPasswordHash;
        this.securitySamlConfig = securitySamlConfig;
        this.backupPolicy = backupPolicy;
        this.nsgId = nsgId;
        this.reverseConnectionEndpointCustomerIps = reverseConnectionEndpointCustomerIps;
        this.reverseConnectionEndpoints = reverseConnectionEndpoints;
        this.outboundClusterConfig = outboundClusterConfig;
        this.inboundClusterIds = inboundClusterIds;
        this.maintenanceDetails = maintenanceDetails;
        this.loadBalancerConfig = loadBalancerConfig;
        this.certificateConfig = certificateConfig;
        this.remoteReindexTrustConfig = remoteReindexTrustConfig;
        this.loggingConfig = loggingConfig;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The OCID of the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("id")
        private String id;

        /**
         * The OCID of the cluster.
         *
         * @param id the value to set
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            this.__explicitlySet__.add("id");
            return this;
        }
        /** The name of the cluster. Avoid entering confidential information. */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * The name of the cluster. Avoid entering confidential information.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /** The OCID of the compartment where the cluster is located. */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The OCID of the compartment where the cluster is located.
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
        private LifecycleState lifecycleState;

        /**
         * The current state of the cluster.
         *
         * @param lifecycleState the value to set
         * @return this builder
         */
        public Builder lifecycleState(LifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            this.__explicitlySet__.add("lifecycleState");
            return this;
        }
        /** The amount of time in milliseconds since the cluster was created. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
        private java.util.Date timeCreated;

        /**
         * The amount of time in milliseconds since the cluster was created.
         *
         * @param timeCreated the value to set
         * @return this builder
         */
        public Builder timeCreated(java.util.Date timeCreated) {
            this.timeCreated = timeCreated;
            this.__explicitlySet__.add("timeCreated");
            return this;
        }
        /** The amount of time in milliseconds since the cluster was updated. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
        private java.util.Date timeUpdated;

        /**
         * The amount of time in milliseconds since the cluster was updated.
         *
         * @param timeUpdated the value to set
         * @return this builder
         */
        public Builder timeUpdated(java.util.Date timeUpdated) {
            this.timeUpdated = timeUpdated;
            this.__explicitlySet__.add("timeUpdated");
            return this;
        }
        /** The amount of time in milliseconds since the cluster was updated. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeDeleted")
        private java.util.Date timeDeleted;

        /**
         * The amount of time in milliseconds since the cluster was updated.
         *
         * @param timeDeleted the value to set
         * @return this builder
         */
        public Builder timeDeleted(java.util.Date timeDeleted) {
            this.timeDeleted = timeDeleted;
            this.__explicitlySet__.add("timeDeleted");
            return this;
        }
        /** Additional information about the current lifecycle state of the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
        private String lifecycleDetails;

        /**
         * Additional information about the current lifecycle state of the cluster.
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
        /**
         * Security attributes for this resource. Each key is predefined and scoped to a namespace.
         * For more information, see [Resource
         * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
         *
         * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode":
         * "enforce"}}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("securityAttributes")
        private java.util.Map<String, java.util.Map<String, Object>> securityAttributes;

        /**
         * Security attributes for this resource. Each key is predefined and scoped to a namespace.
         * For more information, see [Resource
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
        /** The software version the cluster is running. */
        @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
        private String softwareVersion;

        /**
         * The software version the cluster is running.
         *
         * @param softwareVersion the value to set
         * @return this builder
         */
        public Builder softwareVersion(String softwareVersion) {
            this.softwareVersion = softwareVersion;
            this.__explicitlySet__.add("softwareVersion");
            return this;
        }
        /** The size in GB of the cluster's total storage. */
        @com.fasterxml.jackson.annotation.JsonProperty("totalStorageGB")
        private Integer totalStorageGB;

        /**
         * The size in GB of the cluster's total storage.
         *
         * @param totalStorageGB the value to set
         * @return this builder
         */
        public Builder totalStorageGB(Integer totalStorageGB) {
            this.totalStorageGB = totalStorageGB;
            this.__explicitlySet__.add("totalStorageGB");
            return this;
        }
        /** The fully qualified domain name (FQDN) for the cluster's API endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("opensearchFqdn")
        private String opensearchFqdn;

        /**
         * The fully qualified domain name (FQDN) for the cluster's API endpoint.
         *
         * @param opensearchFqdn the value to set
         * @return this builder
         */
        public Builder opensearchFqdn(String opensearchFqdn) {
            this.opensearchFqdn = opensearchFqdn;
            this.__explicitlySet__.add("opensearchFqdn");
            return this;
        }
        /** The cluster's private IP address. */
        @com.fasterxml.jackson.annotation.JsonProperty("opensearchPrivateIp")
        private String opensearchPrivateIp;

        /**
         * The cluster's private IP address.
         *
         * @param opensearchPrivateIp the value to set
         * @return this builder
         */
        public Builder opensearchPrivateIp(String opensearchPrivateIp) {
            this.opensearchPrivateIp = opensearchPrivateIp;
            this.__explicitlySet__.add("opensearchPrivateIp");
            return this;
        }
        /**
         * The fully qualified domain name (FQDN) for the cluster's OpenSearch Dashboard API
         * endpoint.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardFqdn")
        private String opendashboardFqdn;

        /**
         * The fully qualified domain name (FQDN) for the cluster's OpenSearch Dashboard API
         * endpoint.
         *
         * @param opendashboardFqdn the value to set
         * @return this builder
         */
        public Builder opendashboardFqdn(String opendashboardFqdn) {
            this.opendashboardFqdn = opendashboardFqdn;
            this.__explicitlySet__.add("opendashboardFqdn");
            return this;
        }
        /** The private IP address for the cluster's OpenSearch Dashboard. */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardPrivateIp")
        private String opendashboardPrivateIp;

        /**
         * The private IP address for the cluster's OpenSearch Dashboard.
         *
         * @param opendashboardPrivateIp the value to set
         * @return this builder
         */
        public Builder opendashboardPrivateIp(String opendashboardPrivateIp) {
            this.opendashboardPrivateIp = opendashboardPrivateIp;
            this.__explicitlySet__.add("opendashboardPrivateIp");
            return this;
        }
        /** The number of master nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeCount")
        private Integer masterNodeCount;

        /**
         * The number of master nodes configured for the cluster.
         *
         * @param masterNodeCount the value to set
         * @return this builder
         */
        public Builder masterNodeCount(Integer masterNodeCount) {
            this.masterNodeCount = masterNodeCount;
            this.__explicitlySet__.add("masterNodeCount");
            return this;
        }
        /** The instance type for the cluster's master nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostType")
        private MasterNodeHostType masterNodeHostType;

        /**
         * The instance type for the cluster's master nodes.
         *
         * @param masterNodeHostType the value to set
         * @return this builder
         */
        public Builder masterNodeHostType(MasterNodeHostType masterNodeHostType) {
            this.masterNodeHostType = masterNodeHostType;
            this.__explicitlySet__.add("masterNodeHostType");
            return this;
        }
        /** The bare metal shape for the cluster's master nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostBareMetalShape")
        private String masterNodeHostBareMetalShape;

        /**
         * The bare metal shape for the cluster's master nodes.
         *
         * @param masterNodeHostBareMetalShape the value to set
         * @return this builder
         */
        public Builder masterNodeHostBareMetalShape(String masterNodeHostBareMetalShape) {
            this.masterNodeHostBareMetalShape = masterNodeHostBareMetalShape;
            this.__explicitlySet__.add("masterNodeHostBareMetalShape");
            return this;
        }
        /** The node shape for the cluster's master nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostShape")
        private String masterNodeHostShape;

        /**
         * The node shape for the cluster's master nodes.
         *
         * @param masterNodeHostShape the value to set
         * @return this builder
         */
        public Builder masterNodeHostShape(String masterNodeHostShape) {
            this.masterNodeHostShape = masterNodeHostShape;
            this.__explicitlySet__.add("masterNodeHostShape");
            return this;
        }
        /** The number of OCPUs configured for cluster's master nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostOcpuCount")
        private Integer masterNodeHostOcpuCount;

        /**
         * The number of OCPUs configured for cluster's master nodes.
         *
         * @param masterNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder masterNodeHostOcpuCount(Integer masterNodeHostOcpuCount) {
            this.masterNodeHostOcpuCount = masterNodeHostOcpuCount;
            this.__explicitlySet__.add("masterNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's master nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostMemoryGB")
        private Integer masterNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's master nodes.
         *
         * @param masterNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder masterNodeHostMemoryGB(Integer masterNodeHostMemoryGB) {
            this.masterNodeHostMemoryGB = masterNodeHostMemoryGB;
            this.__explicitlySet__.add("masterNodeHostMemoryGB");
            return this;
        }
        /** The number of data nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeCount")
        private Integer dataNodeCount;

        /**
         * The number of data nodes configured for the cluster.
         *
         * @param dataNodeCount the value to set
         * @return this builder
         */
        public Builder dataNodeCount(Integer dataNodeCount) {
            this.dataNodeCount = dataNodeCount;
            this.__explicitlySet__.add("dataNodeCount");
            return this;
        }
        /** The instance type for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostType")
        private DataNodeHostType dataNodeHostType;

        /**
         * The instance type for the cluster's data nodes.
         *
         * @param dataNodeHostType the value to set
         * @return this builder
         */
        public Builder dataNodeHostType(DataNodeHostType dataNodeHostType) {
            this.dataNodeHostType = dataNodeHostType;
            this.__explicitlySet__.add("dataNodeHostType");
            return this;
        }
        /** The bare metal shape for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostBareMetalShape")
        private String dataNodeHostBareMetalShape;

        /**
         * The bare metal shape for the cluster's data nodes.
         *
         * @param dataNodeHostBareMetalShape the value to set
         * @return this builder
         */
        public Builder dataNodeHostBareMetalShape(String dataNodeHostBareMetalShape) {
            this.dataNodeHostBareMetalShape = dataNodeHostBareMetalShape;
            this.__explicitlySet__.add("dataNodeHostBareMetalShape");
            return this;
        }
        /** The node shape for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostShape")
        private String dataNodeHostShape;

        /**
         * The node shape for the cluster's data nodes.
         *
         * @param dataNodeHostShape the value to set
         * @return this builder
         */
        public Builder dataNodeHostShape(String dataNodeHostShape) {
            this.dataNodeHostShape = dataNodeHostShape;
            this.__explicitlySet__.add("dataNodeHostShape");
            return this;
        }
        /** The number of OCPUs configured for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostOcpuCount")
        private Integer dataNodeHostOcpuCount;

        /**
         * The number of OCPUs configured for the cluster's data nodes.
         *
         * @param dataNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder dataNodeHostOcpuCount(Integer dataNodeHostOcpuCount) {
            this.dataNodeHostOcpuCount = dataNodeHostOcpuCount;
            this.__explicitlySet__.add("dataNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostMemoryGB")
        private Integer dataNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's data nodes.
         *
         * @param dataNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder dataNodeHostMemoryGB(Integer dataNodeHostMemoryGB) {
            this.dataNodeHostMemoryGB = dataNodeHostMemoryGB;
            this.__explicitlySet__.add("dataNodeHostMemoryGB");
            return this;
        }
        /** The amount of storage in GB, to configure per node for the cluster's data nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataNodeStorageGB")
        private Integer dataNodeStorageGB;

        /**
         * The amount of storage in GB, to configure per node for the cluster's data nodes.
         *
         * @param dataNodeStorageGB the value to set
         * @return this builder
         */
        public Builder dataNodeStorageGB(Integer dataNodeStorageGB) {
            this.dataNodeStorageGB = dataNodeStorageGB;
            this.__explicitlySet__.add("dataNodeStorageGB");
            return this;
        }
        /** The number of search nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeCount")
        private Integer searchNodeCount;

        /**
         * The number of search nodes configured for the cluster.
         *
         * @param searchNodeCount the value to set
         * @return this builder
         */
        public Builder searchNodeCount(Integer searchNodeCount) {
            this.searchNodeCount = searchNodeCount;
            this.__explicitlySet__.add("searchNodeCount");
            return this;
        }
        /** The instance type for the cluster's search nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostType")
        private SearchNodeHostType searchNodeHostType;

        /**
         * The instance type for the cluster's search nodes.
         *
         * @param searchNodeHostType the value to set
         * @return this builder
         */
        public Builder searchNodeHostType(SearchNodeHostType searchNodeHostType) {
            this.searchNodeHostType = searchNodeHostType;
            this.__explicitlySet__.add("searchNodeHostType");
            return this;
        }
        /** The node shape for the cluster's search nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostShape")
        private String searchNodeHostShape;

        /**
         * The node shape for the cluster's search nodes.
         *
         * @param searchNodeHostShape the value to set
         * @return this builder
         */
        public Builder searchNodeHostShape(String searchNodeHostShape) {
            this.searchNodeHostShape = searchNodeHostShape;
            this.__explicitlySet__.add("searchNodeHostShape");
            return this;
        }
        /** The number of OCPUs configured for the cluster's search nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostOcpuCount")
        private Integer searchNodeHostOcpuCount;

        /**
         * The number of OCPUs configured for the cluster's search nodes.
         *
         * @param searchNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder searchNodeHostOcpuCount(Integer searchNodeHostOcpuCount) {
            this.searchNodeHostOcpuCount = searchNodeHostOcpuCount;
            this.__explicitlySet__.add("searchNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's search nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostMemoryGB")
        private Integer searchNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's search nodes.
         *
         * @param searchNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder searchNodeHostMemoryGB(Integer searchNodeHostMemoryGB) {
            this.searchNodeHostMemoryGB = searchNodeHostMemoryGB;
            this.__explicitlySet__.add("searchNodeHostMemoryGB");
            return this;
        }
        /** The amount of storage in GB, to configure per node for the cluster's search nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("searchNodeStorageGB")
        private Integer searchNodeStorageGB;

        /**
         * The amount of storage in GB, to configure per node for the cluster's search nodes.
         *
         * @param searchNodeStorageGB the value to set
         * @return this builder
         */
        public Builder searchNodeStorageGB(Integer searchNodeStorageGB) {
            this.searchNodeStorageGB = searchNodeStorageGB;
            this.__explicitlySet__.add("searchNodeStorageGB");
            return this;
        }
        /** The number of coordinator nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeCount")
        private Integer coordinatorNodeCount;

        /**
         * The number of coordinator nodes configured for the cluster.
         *
         * @param coordinatorNodeCount the value to set
         * @return this builder
         */
        public Builder coordinatorNodeCount(Integer coordinatorNodeCount) {
            this.coordinatorNodeCount = coordinatorNodeCount;
            this.__explicitlySet__.add("coordinatorNodeCount");
            return this;
        }
        /** The instance type for the cluster's coordinator nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostType")
        private CoordinatorNodeHostType coordinatorNodeHostType;

        /**
         * The instance type for the cluster's coordinator nodes.
         *
         * @param coordinatorNodeHostType the value to set
         * @return this builder
         */
        public Builder coordinatorNodeHostType(CoordinatorNodeHostType coordinatorNodeHostType) {
            this.coordinatorNodeHostType = coordinatorNodeHostType;
            this.__explicitlySet__.add("coordinatorNodeHostType");
            return this;
        }
        /** The node shape for the cluster's coordinator nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostShape")
        private String coordinatorNodeHostShape;

        /**
         * The node shape for the cluster's coordinator nodes.
         *
         * @param coordinatorNodeHostShape the value to set
         * @return this builder
         */
        public Builder coordinatorNodeHostShape(String coordinatorNodeHostShape) {
            this.coordinatorNodeHostShape = coordinatorNodeHostShape;
            this.__explicitlySet__.add("coordinatorNodeHostShape");
            return this;
        }
        /** The number of OCPUs configured for the cluster's coordinator nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostOcpuCount")
        private Integer coordinatorNodeHostOcpuCount;

        /**
         * The number of OCPUs configured for the cluster's coordinator nodes.
         *
         * @param coordinatorNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder coordinatorNodeHostOcpuCount(Integer coordinatorNodeHostOcpuCount) {
            this.coordinatorNodeHostOcpuCount = coordinatorNodeHostOcpuCount;
            this.__explicitlySet__.add("coordinatorNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's coordinator nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostMemoryGB")
        private Integer coordinatorNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's coordinator nodes.
         *
         * @param coordinatorNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder coordinatorNodeHostMemoryGB(Integer coordinatorNodeHostMemoryGB) {
            this.coordinatorNodeHostMemoryGB = coordinatorNodeHostMemoryGB;
            this.__explicitlySet__.add("coordinatorNodeHostMemoryGB");
            return this;
        }
        /** The number of ML nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeCount")
        private Integer mlNodeCount;

        /**
         * The number of ML nodes configured for the cluster.
         *
         * @param mlNodeCount the value to set
         * @return this builder
         */
        public Builder mlNodeCount(Integer mlNodeCount) {
            this.mlNodeCount = mlNodeCount;
            this.__explicitlySet__.add("mlNodeCount");
            return this;
        }
        /** The instance type for the cluster's ML nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostType")
        private MlNodeHostType mlNodeHostType;

        /**
         * The instance type for the cluster's ML nodes.
         *
         * @param mlNodeHostType the value to set
         * @return this builder
         */
        public Builder mlNodeHostType(MlNodeHostType mlNodeHostType) {
            this.mlNodeHostType = mlNodeHostType;
            this.__explicitlySet__.add("mlNodeHostType");
            return this;
        }
        /** The node shape for the cluster's ML nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostShape")
        private String mlNodeHostShape;

        /**
         * The node shape for the cluster's ML nodes.
         *
         * @param mlNodeHostShape the value to set
         * @return this builder
         */
        public Builder mlNodeHostShape(String mlNodeHostShape) {
            this.mlNodeHostShape = mlNodeHostShape;
            this.__explicitlySet__.add("mlNodeHostShape");
            return this;
        }
        /** The number of OCPUs configured for the cluster's ML nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostOcpuCount")
        private Integer mlNodeHostOcpuCount;

        /**
         * The number of OCPUs configured for the cluster's ML nodes.
         *
         * @param mlNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder mlNodeHostOcpuCount(Integer mlNodeHostOcpuCount) {
            this.mlNodeHostOcpuCount = mlNodeHostOcpuCount;
            this.__explicitlySet__.add("mlNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's ML nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostMemoryGB")
        private Integer mlNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's ML nodes.
         *
         * @param mlNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder mlNodeHostMemoryGB(Integer mlNodeHostMemoryGB) {
            this.mlNodeHostMemoryGB = mlNodeHostMemoryGB;
            this.__explicitlySet__.add("mlNodeHostMemoryGB");
            return this;
        }
        /** The amount of storage in GB, to configure per node for the cluster's ML nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("mlNodeStorageGB")
        private Integer mlNodeStorageGB;

        /**
         * The amount of storage in GB, to configure per node for the cluster's ML nodes.
         *
         * @param mlNodeStorageGB the value to set
         * @return this builder
         */
        public Builder mlNodeStorageGB(Integer mlNodeStorageGB) {
            this.mlNodeStorageGB = mlNodeStorageGB;
            this.__explicitlySet__.add("mlNodeStorageGB");
            return this;
        }
        /** The node shape for the cluster's OpenSearch Dashboard nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostShape")
        private String opendashboardNodeHostShape;

        /**
         * The node shape for the cluster's OpenSearch Dashboard nodes.
         *
         * @param opendashboardNodeHostShape the value to set
         * @return this builder
         */
        public Builder opendashboardNodeHostShape(String opendashboardNodeHostShape) {
            this.opendashboardNodeHostShape = opendashboardNodeHostShape;
            this.__explicitlySet__.add("opendashboardNodeHostShape");
            return this;
        }
        /** The number of OpenSearch Dashboard nodes configured for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeCount")
        private Integer opendashboardNodeCount;

        /**
         * The number of OpenSearch Dashboard nodes configured for the cluster.
         *
         * @param opendashboardNodeCount the value to set
         * @return this builder
         */
        public Builder opendashboardNodeCount(Integer opendashboardNodeCount) {
            this.opendashboardNodeCount = opendashboardNodeCount;
            this.__explicitlySet__.add("opendashboardNodeCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostOcpuCount")
        private Integer opendashboardNodeHostOcpuCount;

        /**
         * The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes.
         *
         * @param opendashboardNodeHostOcpuCount the value to set
         * @return this builder
         */
        public Builder opendashboardNodeHostOcpuCount(Integer opendashboardNodeHostOcpuCount) {
            this.opendashboardNodeHostOcpuCount = opendashboardNodeHostOcpuCount;
            this.__explicitlySet__.add("opendashboardNodeHostOcpuCount");
            return this;
        }
        /** The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostMemoryGB")
        private Integer opendashboardNodeHostMemoryGB;

        /**
         * The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes.
         *
         * @param opendashboardNodeHostMemoryGB the value to set
         * @return this builder
         */
        public Builder opendashboardNodeHostMemoryGB(Integer opendashboardNodeHostMemoryGB) {
            this.opendashboardNodeHostMemoryGB = opendashboardNodeHostMemoryGB;
            this.__explicitlySet__.add("opendashboardNodeHostMemoryGB");
            return this;
        }
        /** The OCID of the cluster's VCN. */
        @com.fasterxml.jackson.annotation.JsonProperty("vcnId")
        private String vcnId;

        /**
         * The OCID of the cluster's VCN.
         *
         * @param vcnId the value to set
         * @return this builder
         */
        public Builder vcnId(String vcnId) {
            this.vcnId = vcnId;
            this.__explicitlySet__.add("vcnId");
            return this;
        }
        /** The OCID of the cluster's subnet. */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
        private String subnetId;

        /**
         * The OCID of the cluster's subnet.
         *
         * @param subnetId the value to set
         * @return this builder
         */
        public Builder subnetId(String subnetId) {
            this.subnetId = subnetId;
            this.__explicitlySet__.add("subnetId");
            return this;
        }
        /** The OCID for the compartment where the cluster's VCN is located. */
        @com.fasterxml.jackson.annotation.JsonProperty("vcnCompartmentId")
        private String vcnCompartmentId;

        /**
         * The OCID for the compartment where the cluster's VCN is located.
         *
         * @param vcnCompartmentId the value to set
         * @return this builder
         */
        public Builder vcnCompartmentId(String vcnCompartmentId) {
            this.vcnCompartmentId = vcnCompartmentId;
            this.__explicitlySet__.add("vcnCompartmentId");
            return this;
        }
        /** The OCID for the compartment where the cluster's subnet is located. */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetCompartmentId")
        private String subnetCompartmentId;

        /**
         * The OCID for the compartment where the cluster's subnet is located.
         *
         * @param subnetCompartmentId the value to set
         * @return this builder
         */
        public Builder subnetCompartmentId(String subnetCompartmentId) {
            this.subnetCompartmentId = subnetCompartmentId;
            this.__explicitlySet__.add("subnetCompartmentId");
            return this;
        }
        /** The fully qualified domain name (FQDN) for the cluster's API endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("fqdn")
        private String fqdn;

        /**
         * The fully qualified domain name (FQDN) for the cluster's API endpoint.
         *
         * @param fqdn the value to set
         * @return this builder
         */
        public Builder fqdn(String fqdn) {
            this.fqdn = fqdn;
            this.__explicitlySet__.add("fqdn");
            return this;
        }
        /** The availability domains to distribute the cluser nodes across. */
        @com.fasterxml.jackson.annotation.JsonProperty("availabilityDomains")
        private java.util.List<String> availabilityDomains;

        /**
         * The availability domains to distribute the cluser nodes across.
         *
         * @param availabilityDomains the value to set
         * @return this builder
         */
        public Builder availabilityDomains(java.util.List<String> availabilityDomains) {
            this.availabilityDomains = availabilityDomains;
            this.__explicitlySet__.add("availabilityDomains");
            return this;
        }
        /** The security mode of the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("securityMode")
        private SecurityMode securityMode;

        /**
         * The security mode of the cluster.
         *
         * @param securityMode the value to set
         * @return this builder
         */
        public Builder securityMode(SecurityMode securityMode) {
            this.securityMode = securityMode;
            this.__explicitlySet__.add("securityMode");
            return this;
        }
        /** The name of the master user that are used to manage security config */
        @com.fasterxml.jackson.annotation.JsonProperty("securityMasterUserName")
        private String securityMasterUserName;

        /**
         * The name of the master user that are used to manage security config
         *
         * @param securityMasterUserName the value to set
         * @return this builder
         */
        public Builder securityMasterUserName(String securityMasterUserName) {
            this.securityMasterUserName = securityMasterUserName;
            this.__explicitlySet__.add("securityMasterUserName");
            return this;
        }
        /** The password hash of the master user that are used to manage security config */
        @com.fasterxml.jackson.annotation.JsonProperty("securityMasterUserPasswordHash")
        private String securityMasterUserPasswordHash;

        /**
         * The password hash of the master user that are used to manage security config
         *
         * @param securityMasterUserPasswordHash the value to set
         * @return this builder
         */
        public Builder securityMasterUserPasswordHash(String securityMasterUserPasswordHash) {
            this.securityMasterUserPasswordHash = securityMasterUserPasswordHash;
            this.__explicitlySet__.add("securityMasterUserPasswordHash");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("securitySamlConfig")
        private SecuritySamlConfig securitySamlConfig;

        public Builder securitySamlConfig(SecuritySamlConfig securitySamlConfig) {
            this.securitySamlConfig = securitySamlConfig;
            this.__explicitlySet__.add("securitySamlConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("backupPolicy")
        private BackupPolicy backupPolicy;

        public Builder backupPolicy(BackupPolicy backupPolicy) {
            this.backupPolicy = backupPolicy;
            this.__explicitlySet__.add("backupPolicy");
            return this;
        }
        /** The OCID of the NSG where the private endpoint vnic will be attached. */
        @com.fasterxml.jackson.annotation.JsonProperty("nsgId")
        private String nsgId;

        /**
         * The OCID of the NSG where the private endpoint vnic will be attached.
         *
         * @param nsgId the value to set
         * @return this builder
         */
        public Builder nsgId(String nsgId) {
            this.nsgId = nsgId;
            this.__explicitlySet__.add("nsgId");
            return this;
        }
        /** The customer IP addresses of the endpoint in customer VCN */
        @com.fasterxml.jackson.annotation.JsonProperty("reverseConnectionEndpointCustomerIps")
        private java.util.List<String> reverseConnectionEndpointCustomerIps;

        /**
         * The customer IP addresses of the endpoint in customer VCN
         *
         * @param reverseConnectionEndpointCustomerIps the value to set
         * @return this builder
         */
        public Builder reverseConnectionEndpointCustomerIps(
                java.util.List<String> reverseConnectionEndpointCustomerIps) {
            this.reverseConnectionEndpointCustomerIps = reverseConnectionEndpointCustomerIps;
            this.__explicitlySet__.add("reverseConnectionEndpointCustomerIps");
            return this;
        }
        /** The list of reverse connection endpoints. */
        @com.fasterxml.jackson.annotation.JsonProperty("reverseConnectionEndpoints")
        private java.util.List<ReverseConnectionEndpoint> reverseConnectionEndpoints;

        /**
         * The list of reverse connection endpoints.
         *
         * @param reverseConnectionEndpoints the value to set
         * @return this builder
         */
        public Builder reverseConnectionEndpoints(
                java.util.List<ReverseConnectionEndpoint> reverseConnectionEndpoints) {
            this.reverseConnectionEndpoints = reverseConnectionEndpoints;
            this.__explicitlySet__.add("reverseConnectionEndpoints");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("outboundClusterConfig")
        private OutboundClusterConfig outboundClusterConfig;

        public Builder outboundClusterConfig(OutboundClusterConfig outboundClusterConfig) {
            this.outboundClusterConfig = outboundClusterConfig;
            this.__explicitlySet__.add("outboundClusterConfig");
            return this;
        }
        /** List of inbound clusters for which this cluster is an outbound cluster */
        @com.fasterxml.jackson.annotation.JsonProperty("inboundClusterIds")
        private java.util.List<String> inboundClusterIds;

        /**
         * List of inbound clusters for which this cluster is an outbound cluster
         *
         * @param inboundClusterIds the value to set
         * @return this builder
         */
        public Builder inboundClusterIds(java.util.List<String> inboundClusterIds) {
            this.inboundClusterIds = inboundClusterIds;
            this.__explicitlySet__.add("inboundClusterIds");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("maintenanceDetails")
        private MaintenanceDetails maintenanceDetails;

        public Builder maintenanceDetails(MaintenanceDetails maintenanceDetails) {
            this.maintenanceDetails = maintenanceDetails;
            this.__explicitlySet__.add("maintenanceDetails");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("loadBalancerConfig")
        private LoadBalancerConfig loadBalancerConfig;

        public Builder loadBalancerConfig(LoadBalancerConfig loadBalancerConfig) {
            this.loadBalancerConfig = loadBalancerConfig;
            this.__explicitlySet__.add("loadBalancerConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("certificateConfig")
        private CertificateConfig certificateConfig;

        public Builder certificateConfig(CertificateConfig certificateConfig) {
            this.certificateConfig = certificateConfig;
            this.__explicitlySet__.add("certificateConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("remoteReindexTrustConfig")
        private RemoteReindexTrustConfig remoteReindexTrustConfig;

        public Builder remoteReindexTrustConfig(RemoteReindexTrustConfig remoteReindexTrustConfig) {
            this.remoteReindexTrustConfig = remoteReindexTrustConfig;
            this.__explicitlySet__.add("remoteReindexTrustConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("loggingConfig")
        private LoggingConfig loggingConfig;

        public Builder loggingConfig(LoggingConfig loggingConfig) {
            this.loggingConfig = loggingConfig;
            this.__explicitlySet__.add("loggingConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OpensearchCluster build() {
            OpensearchCluster model =
                    new OpensearchCluster(
                            this.id,
                            this.displayName,
                            this.compartmentId,
                            this.lifecycleState,
                            this.timeCreated,
                            this.timeUpdated,
                            this.timeDeleted,
                            this.lifecycleDetails,
                            this.freeformTags,
                            this.definedTags,
                            this.systemTags,
                            this.securityAttributes,
                            this.softwareVersion,
                            this.totalStorageGB,
                            this.opensearchFqdn,
                            this.opensearchPrivateIp,
                            this.opendashboardFqdn,
                            this.opendashboardPrivateIp,
                            this.masterNodeCount,
                            this.masterNodeHostType,
                            this.masterNodeHostBareMetalShape,
                            this.masterNodeHostShape,
                            this.masterNodeHostOcpuCount,
                            this.masterNodeHostMemoryGB,
                            this.dataNodeCount,
                            this.dataNodeHostType,
                            this.dataNodeHostBareMetalShape,
                            this.dataNodeHostShape,
                            this.dataNodeHostOcpuCount,
                            this.dataNodeHostMemoryGB,
                            this.dataNodeStorageGB,
                            this.searchNodeCount,
                            this.searchNodeHostType,
                            this.searchNodeHostShape,
                            this.searchNodeHostOcpuCount,
                            this.searchNodeHostMemoryGB,
                            this.searchNodeStorageGB,
                            this.coordinatorNodeCount,
                            this.coordinatorNodeHostType,
                            this.coordinatorNodeHostShape,
                            this.coordinatorNodeHostOcpuCount,
                            this.coordinatorNodeHostMemoryGB,
                            this.mlNodeCount,
                            this.mlNodeHostType,
                            this.mlNodeHostShape,
                            this.mlNodeHostOcpuCount,
                            this.mlNodeHostMemoryGB,
                            this.mlNodeStorageGB,
                            this.opendashboardNodeHostShape,
                            this.opendashboardNodeCount,
                            this.opendashboardNodeHostOcpuCount,
                            this.opendashboardNodeHostMemoryGB,
                            this.vcnId,
                            this.subnetId,
                            this.vcnCompartmentId,
                            this.subnetCompartmentId,
                            this.fqdn,
                            this.availabilityDomains,
                            this.securityMode,
                            this.securityMasterUserName,
                            this.securityMasterUserPasswordHash,
                            this.securitySamlConfig,
                            this.backupPolicy,
                            this.nsgId,
                            this.reverseConnectionEndpointCustomerIps,
                            this.reverseConnectionEndpoints,
                            this.outboundClusterConfig,
                            this.inboundClusterIds,
                            this.maintenanceDetails,
                            this.loadBalancerConfig,
                            this.certificateConfig,
                            this.remoteReindexTrustConfig,
                            this.loggingConfig);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OpensearchCluster model) {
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
            if (model.wasPropertyExplicitlySet("timeCreated")) {
                this.timeCreated(model.getTimeCreated());
            }
            if (model.wasPropertyExplicitlySet("timeUpdated")) {
                this.timeUpdated(model.getTimeUpdated());
            }
            if (model.wasPropertyExplicitlySet("timeDeleted")) {
                this.timeDeleted(model.getTimeDeleted());
            }
            if (model.wasPropertyExplicitlySet("lifecycleDetails")) {
                this.lifecycleDetails(model.getLifecycleDetails());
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
            if (model.wasPropertyExplicitlySet("securityAttributes")) {
                this.securityAttributes(model.getSecurityAttributes());
            }
            if (model.wasPropertyExplicitlySet("softwareVersion")) {
                this.softwareVersion(model.getSoftwareVersion());
            }
            if (model.wasPropertyExplicitlySet("totalStorageGB")) {
                this.totalStorageGB(model.getTotalStorageGB());
            }
            if (model.wasPropertyExplicitlySet("opensearchFqdn")) {
                this.opensearchFqdn(model.getOpensearchFqdn());
            }
            if (model.wasPropertyExplicitlySet("opensearchPrivateIp")) {
                this.opensearchPrivateIp(model.getOpensearchPrivateIp());
            }
            if (model.wasPropertyExplicitlySet("opendashboardFqdn")) {
                this.opendashboardFqdn(model.getOpendashboardFqdn());
            }
            if (model.wasPropertyExplicitlySet("opendashboardPrivateIp")) {
                this.opendashboardPrivateIp(model.getOpendashboardPrivateIp());
            }
            if (model.wasPropertyExplicitlySet("masterNodeCount")) {
                this.masterNodeCount(model.getMasterNodeCount());
            }
            if (model.wasPropertyExplicitlySet("masterNodeHostType")) {
                this.masterNodeHostType(model.getMasterNodeHostType());
            }
            if (model.wasPropertyExplicitlySet("masterNodeHostBareMetalShape")) {
                this.masterNodeHostBareMetalShape(model.getMasterNodeHostBareMetalShape());
            }
            if (model.wasPropertyExplicitlySet("masterNodeHostShape")) {
                this.masterNodeHostShape(model.getMasterNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("masterNodeHostOcpuCount")) {
                this.masterNodeHostOcpuCount(model.getMasterNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("masterNodeHostMemoryGB")) {
                this.masterNodeHostMemoryGB(model.getMasterNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("dataNodeCount")) {
                this.dataNodeCount(model.getDataNodeCount());
            }
            if (model.wasPropertyExplicitlySet("dataNodeHostType")) {
                this.dataNodeHostType(model.getDataNodeHostType());
            }
            if (model.wasPropertyExplicitlySet("dataNodeHostBareMetalShape")) {
                this.dataNodeHostBareMetalShape(model.getDataNodeHostBareMetalShape());
            }
            if (model.wasPropertyExplicitlySet("dataNodeHostShape")) {
                this.dataNodeHostShape(model.getDataNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("dataNodeHostOcpuCount")) {
                this.dataNodeHostOcpuCount(model.getDataNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("dataNodeHostMemoryGB")) {
                this.dataNodeHostMemoryGB(model.getDataNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("dataNodeStorageGB")) {
                this.dataNodeStorageGB(model.getDataNodeStorageGB());
            }
            if (model.wasPropertyExplicitlySet("searchNodeCount")) {
                this.searchNodeCount(model.getSearchNodeCount());
            }
            if (model.wasPropertyExplicitlySet("searchNodeHostType")) {
                this.searchNodeHostType(model.getSearchNodeHostType());
            }
            if (model.wasPropertyExplicitlySet("searchNodeHostShape")) {
                this.searchNodeHostShape(model.getSearchNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("searchNodeHostOcpuCount")) {
                this.searchNodeHostOcpuCount(model.getSearchNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("searchNodeHostMemoryGB")) {
                this.searchNodeHostMemoryGB(model.getSearchNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("searchNodeStorageGB")) {
                this.searchNodeStorageGB(model.getSearchNodeStorageGB());
            }
            if (model.wasPropertyExplicitlySet("coordinatorNodeCount")) {
                this.coordinatorNodeCount(model.getCoordinatorNodeCount());
            }
            if (model.wasPropertyExplicitlySet("coordinatorNodeHostType")) {
                this.coordinatorNodeHostType(model.getCoordinatorNodeHostType());
            }
            if (model.wasPropertyExplicitlySet("coordinatorNodeHostShape")) {
                this.coordinatorNodeHostShape(model.getCoordinatorNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("coordinatorNodeHostOcpuCount")) {
                this.coordinatorNodeHostOcpuCount(model.getCoordinatorNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("coordinatorNodeHostMemoryGB")) {
                this.coordinatorNodeHostMemoryGB(model.getCoordinatorNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("mlNodeCount")) {
                this.mlNodeCount(model.getMlNodeCount());
            }
            if (model.wasPropertyExplicitlySet("mlNodeHostType")) {
                this.mlNodeHostType(model.getMlNodeHostType());
            }
            if (model.wasPropertyExplicitlySet("mlNodeHostShape")) {
                this.mlNodeHostShape(model.getMlNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("mlNodeHostOcpuCount")) {
                this.mlNodeHostOcpuCount(model.getMlNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("mlNodeHostMemoryGB")) {
                this.mlNodeHostMemoryGB(model.getMlNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("mlNodeStorageGB")) {
                this.mlNodeStorageGB(model.getMlNodeStorageGB());
            }
            if (model.wasPropertyExplicitlySet("opendashboardNodeHostShape")) {
                this.opendashboardNodeHostShape(model.getOpendashboardNodeHostShape());
            }
            if (model.wasPropertyExplicitlySet("opendashboardNodeCount")) {
                this.opendashboardNodeCount(model.getOpendashboardNodeCount());
            }
            if (model.wasPropertyExplicitlySet("opendashboardNodeHostOcpuCount")) {
                this.opendashboardNodeHostOcpuCount(model.getOpendashboardNodeHostOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("opendashboardNodeHostMemoryGB")) {
                this.opendashboardNodeHostMemoryGB(model.getOpendashboardNodeHostMemoryGB());
            }
            if (model.wasPropertyExplicitlySet("vcnId")) {
                this.vcnId(model.getVcnId());
            }
            if (model.wasPropertyExplicitlySet("subnetId")) {
                this.subnetId(model.getSubnetId());
            }
            if (model.wasPropertyExplicitlySet("vcnCompartmentId")) {
                this.vcnCompartmentId(model.getVcnCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("subnetCompartmentId")) {
                this.subnetCompartmentId(model.getSubnetCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("fqdn")) {
                this.fqdn(model.getFqdn());
            }
            if (model.wasPropertyExplicitlySet("availabilityDomains")) {
                this.availabilityDomains(model.getAvailabilityDomains());
            }
            if (model.wasPropertyExplicitlySet("securityMode")) {
                this.securityMode(model.getSecurityMode());
            }
            if (model.wasPropertyExplicitlySet("securityMasterUserName")) {
                this.securityMasterUserName(model.getSecurityMasterUserName());
            }
            if (model.wasPropertyExplicitlySet("securityMasterUserPasswordHash")) {
                this.securityMasterUserPasswordHash(model.getSecurityMasterUserPasswordHash());
            }
            if (model.wasPropertyExplicitlySet("securitySamlConfig")) {
                this.securitySamlConfig(model.getSecuritySamlConfig());
            }
            if (model.wasPropertyExplicitlySet("backupPolicy")) {
                this.backupPolicy(model.getBackupPolicy());
            }
            if (model.wasPropertyExplicitlySet("nsgId")) {
                this.nsgId(model.getNsgId());
            }
            if (model.wasPropertyExplicitlySet("reverseConnectionEndpointCustomerIps")) {
                this.reverseConnectionEndpointCustomerIps(
                        model.getReverseConnectionEndpointCustomerIps());
            }
            if (model.wasPropertyExplicitlySet("reverseConnectionEndpoints")) {
                this.reverseConnectionEndpoints(model.getReverseConnectionEndpoints());
            }
            if (model.wasPropertyExplicitlySet("outboundClusterConfig")) {
                this.outboundClusterConfig(model.getOutboundClusterConfig());
            }
            if (model.wasPropertyExplicitlySet("inboundClusterIds")) {
                this.inboundClusterIds(model.getInboundClusterIds());
            }
            if (model.wasPropertyExplicitlySet("maintenanceDetails")) {
                this.maintenanceDetails(model.getMaintenanceDetails());
            }
            if (model.wasPropertyExplicitlySet("loadBalancerConfig")) {
                this.loadBalancerConfig(model.getLoadBalancerConfig());
            }
            if (model.wasPropertyExplicitlySet("certificateConfig")) {
                this.certificateConfig(model.getCertificateConfig());
            }
            if (model.wasPropertyExplicitlySet("remoteReindexTrustConfig")) {
                this.remoteReindexTrustConfig(model.getRemoteReindexTrustConfig());
            }
            if (model.wasPropertyExplicitlySet("loggingConfig")) {
                this.loggingConfig(model.getLoggingConfig());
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

    /** The OCID of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("id")
    private final String id;

    /**
     * The OCID of the cluster.
     *
     * @return the value
     */
    public String getId() {
        return id;
    }

    /** The name of the cluster. Avoid entering confidential information. */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * The name of the cluster. Avoid entering confidential information.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /** The OCID of the compartment where the cluster is located. */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The OCID of the compartment where the cluster is located.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** The current state of the cluster. */
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Active("ACTIVE"),
        Creating("CREATING"),
        Updating("UPDATING"),
        Deleting("DELETING"),
        Deleted("DELETED"),
        Failed("FAILED"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(LifecycleState.class);

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        LifecycleState(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static LifecycleState create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'LifecycleState', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** The current state of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

    /**
     * The current state of the cluster.
     *
     * @return the value
     */
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }

    /** The amount of time in milliseconds since the cluster was created. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

    /**
     * The amount of time in milliseconds since the cluster was created.
     *
     * @return the value
     */
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }

    /** The amount of time in milliseconds since the cluster was updated. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

    /**
     * The amount of time in milliseconds since the cluster was updated.
     *
     * @return the value
     */
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
    }

    /** The amount of time in milliseconds since the cluster was updated. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeDeleted")
    private final java.util.Date timeDeleted;

    /**
     * The amount of time in milliseconds since the cluster was updated.
     *
     * @return the value
     */
    public java.util.Date getTimeDeleted() {
        return timeDeleted;
    }

    /** Additional information about the current lifecycle state of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
    private final String lifecycleDetails;

    /**
     * Additional information about the current lifecycle state of the cluster.
     *
     * @return the value
     */
    public String getLifecycleDetails() {
        return lifecycleDetails;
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

    /**
     * Security attributes for this resource. Each key is predefined and scoped to a namespace. For
     * more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
     *
     * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode": "enforce"}}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("securityAttributes")
    private final java.util.Map<String, java.util.Map<String, Object>> securityAttributes;

    /**
     * Security attributes for this resource. Each key is predefined and scoped to a namespace. For
     * more information, see [Resource
     * Tags](https://docs.oracle.com/iaas/Content/General/Concepts/resourcetags.htm).
     *
     * <p>Example: {@code {"Oracle-ZPR": {"MaxEgressCount": {"value": "42", "mode": "enforce"}}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getSecurityAttributes() {
        return securityAttributes;
    }

    /** The software version the cluster is running. */
    @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
    private final String softwareVersion;

    /**
     * The software version the cluster is running.
     *
     * @return the value
     */
    public String getSoftwareVersion() {
        return softwareVersion;
    }

    /** The size in GB of the cluster's total storage. */
    @com.fasterxml.jackson.annotation.JsonProperty("totalStorageGB")
    private final Integer totalStorageGB;

    /**
     * The size in GB of the cluster's total storage.
     *
     * @return the value
     */
    public Integer getTotalStorageGB() {
        return totalStorageGB;
    }

    /** The fully qualified domain name (FQDN) for the cluster's API endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("opensearchFqdn")
    private final String opensearchFqdn;

    /**
     * The fully qualified domain name (FQDN) for the cluster's API endpoint.
     *
     * @return the value
     */
    public String getOpensearchFqdn() {
        return opensearchFqdn;
    }

    /** The cluster's private IP address. */
    @com.fasterxml.jackson.annotation.JsonProperty("opensearchPrivateIp")
    private final String opensearchPrivateIp;

    /**
     * The cluster's private IP address.
     *
     * @return the value
     */
    public String getOpensearchPrivateIp() {
        return opensearchPrivateIp;
    }

    /**
     * The fully qualified domain name (FQDN) for the cluster's OpenSearch Dashboard API endpoint.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardFqdn")
    private final String opendashboardFqdn;

    /**
     * The fully qualified domain name (FQDN) for the cluster's OpenSearch Dashboard API endpoint.
     *
     * @return the value
     */
    public String getOpendashboardFqdn() {
        return opendashboardFqdn;
    }

    /** The private IP address for the cluster's OpenSearch Dashboard. */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardPrivateIp")
    private final String opendashboardPrivateIp;

    /**
     * The private IP address for the cluster's OpenSearch Dashboard.
     *
     * @return the value
     */
    public String getOpendashboardPrivateIp() {
        return opendashboardPrivateIp;
    }

    /** The number of master nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeCount")
    private final Integer masterNodeCount;

    /**
     * The number of master nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getMasterNodeCount() {
        return masterNodeCount;
    }

    /** The instance type for the cluster's master nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostType")
    private final MasterNodeHostType masterNodeHostType;

    /**
     * The instance type for the cluster's master nodes.
     *
     * @return the value
     */
    public MasterNodeHostType getMasterNodeHostType() {
        return masterNodeHostType;
    }

    /** The bare metal shape for the cluster's master nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostBareMetalShape")
    private final String masterNodeHostBareMetalShape;

    /**
     * The bare metal shape for the cluster's master nodes.
     *
     * @return the value
     */
    public String getMasterNodeHostBareMetalShape() {
        return masterNodeHostBareMetalShape;
    }

    /** The node shape for the cluster's master nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostShape")
    private final String masterNodeHostShape;

    /**
     * The node shape for the cluster's master nodes.
     *
     * @return the value
     */
    public String getMasterNodeHostShape() {
        return masterNodeHostShape;
    }

    /** The number of OCPUs configured for cluster's master nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostOcpuCount")
    private final Integer masterNodeHostOcpuCount;

    /**
     * The number of OCPUs configured for cluster's master nodes.
     *
     * @return the value
     */
    public Integer getMasterNodeHostOcpuCount() {
        return masterNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's master nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterNodeHostMemoryGB")
    private final Integer masterNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's master nodes.
     *
     * @return the value
     */
    public Integer getMasterNodeHostMemoryGB() {
        return masterNodeHostMemoryGB;
    }

    /** The number of data nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeCount")
    private final Integer dataNodeCount;

    /**
     * The number of data nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getDataNodeCount() {
        return dataNodeCount;
    }

    /** The instance type for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostType")
    private final DataNodeHostType dataNodeHostType;

    /**
     * The instance type for the cluster's data nodes.
     *
     * @return the value
     */
    public DataNodeHostType getDataNodeHostType() {
        return dataNodeHostType;
    }

    /** The bare metal shape for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostBareMetalShape")
    private final String dataNodeHostBareMetalShape;

    /**
     * The bare metal shape for the cluster's data nodes.
     *
     * @return the value
     */
    public String getDataNodeHostBareMetalShape() {
        return dataNodeHostBareMetalShape;
    }

    /** The node shape for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostShape")
    private final String dataNodeHostShape;

    /**
     * The node shape for the cluster's data nodes.
     *
     * @return the value
     */
    public String getDataNodeHostShape() {
        return dataNodeHostShape;
    }

    /** The number of OCPUs configured for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostOcpuCount")
    private final Integer dataNodeHostOcpuCount;

    /**
     * The number of OCPUs configured for the cluster's data nodes.
     *
     * @return the value
     */
    public Integer getDataNodeHostOcpuCount() {
        return dataNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeHostMemoryGB")
    private final Integer dataNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's data nodes.
     *
     * @return the value
     */
    public Integer getDataNodeHostMemoryGB() {
        return dataNodeHostMemoryGB;
    }

    /** The amount of storage in GB, to configure per node for the cluster's data nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataNodeStorageGB")
    private final Integer dataNodeStorageGB;

    /**
     * The amount of storage in GB, to configure per node for the cluster's data nodes.
     *
     * @return the value
     */
    public Integer getDataNodeStorageGB() {
        return dataNodeStorageGB;
    }

    /** The number of search nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeCount")
    private final Integer searchNodeCount;

    /**
     * The number of search nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getSearchNodeCount() {
        return searchNodeCount;
    }

    /** The instance type for the cluster's search nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostType")
    private final SearchNodeHostType searchNodeHostType;

    /**
     * The instance type for the cluster's search nodes.
     *
     * @return the value
     */
    public SearchNodeHostType getSearchNodeHostType() {
        return searchNodeHostType;
    }

    /** The node shape for the cluster's search nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostShape")
    private final String searchNodeHostShape;

    /**
     * The node shape for the cluster's search nodes.
     *
     * @return the value
     */
    public String getSearchNodeHostShape() {
        return searchNodeHostShape;
    }

    /** The number of OCPUs configured for the cluster's search nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostOcpuCount")
    private final Integer searchNodeHostOcpuCount;

    /**
     * The number of OCPUs configured for the cluster's search nodes.
     *
     * @return the value
     */
    public Integer getSearchNodeHostOcpuCount() {
        return searchNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's search nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeHostMemoryGB")
    private final Integer searchNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's search nodes.
     *
     * @return the value
     */
    public Integer getSearchNodeHostMemoryGB() {
        return searchNodeHostMemoryGB;
    }

    /** The amount of storage in GB, to configure per node for the cluster's search nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("searchNodeStorageGB")
    private final Integer searchNodeStorageGB;

    /**
     * The amount of storage in GB, to configure per node for the cluster's search nodes.
     *
     * @return the value
     */
    public Integer getSearchNodeStorageGB() {
        return searchNodeStorageGB;
    }

    /** The number of coordinator nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeCount")
    private final Integer coordinatorNodeCount;

    /**
     * The number of coordinator nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getCoordinatorNodeCount() {
        return coordinatorNodeCount;
    }

    /** The instance type for the cluster's coordinator nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostType")
    private final CoordinatorNodeHostType coordinatorNodeHostType;

    /**
     * The instance type for the cluster's coordinator nodes.
     *
     * @return the value
     */
    public CoordinatorNodeHostType getCoordinatorNodeHostType() {
        return coordinatorNodeHostType;
    }

    /** The node shape for the cluster's coordinator nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostShape")
    private final String coordinatorNodeHostShape;

    /**
     * The node shape for the cluster's coordinator nodes.
     *
     * @return the value
     */
    public String getCoordinatorNodeHostShape() {
        return coordinatorNodeHostShape;
    }

    /** The number of OCPUs configured for the cluster's coordinator nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostOcpuCount")
    private final Integer coordinatorNodeHostOcpuCount;

    /**
     * The number of OCPUs configured for the cluster's coordinator nodes.
     *
     * @return the value
     */
    public Integer getCoordinatorNodeHostOcpuCount() {
        return coordinatorNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's coordinator nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinatorNodeHostMemoryGB")
    private final Integer coordinatorNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's coordinator nodes.
     *
     * @return the value
     */
    public Integer getCoordinatorNodeHostMemoryGB() {
        return coordinatorNodeHostMemoryGB;
    }

    /** The number of ML nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeCount")
    private final Integer mlNodeCount;

    /**
     * The number of ML nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getMlNodeCount() {
        return mlNodeCount;
    }

    /** The instance type for the cluster's ML nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostType")
    private final MlNodeHostType mlNodeHostType;

    /**
     * The instance type for the cluster's ML nodes.
     *
     * @return the value
     */
    public MlNodeHostType getMlNodeHostType() {
        return mlNodeHostType;
    }

    /** The node shape for the cluster's ML nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostShape")
    private final String mlNodeHostShape;

    /**
     * The node shape for the cluster's ML nodes.
     *
     * @return the value
     */
    public String getMlNodeHostShape() {
        return mlNodeHostShape;
    }

    /** The number of OCPUs configured for the cluster's ML nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostOcpuCount")
    private final Integer mlNodeHostOcpuCount;

    /**
     * The number of OCPUs configured for the cluster's ML nodes.
     *
     * @return the value
     */
    public Integer getMlNodeHostOcpuCount() {
        return mlNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's ML nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeHostMemoryGB")
    private final Integer mlNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's ML nodes.
     *
     * @return the value
     */
    public Integer getMlNodeHostMemoryGB() {
        return mlNodeHostMemoryGB;
    }

    /** The amount of storage in GB, to configure per node for the cluster's ML nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("mlNodeStorageGB")
    private final Integer mlNodeStorageGB;

    /**
     * The amount of storage in GB, to configure per node for the cluster's ML nodes.
     *
     * @return the value
     */
    public Integer getMlNodeStorageGB() {
        return mlNodeStorageGB;
    }

    /** The node shape for the cluster's OpenSearch Dashboard nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostShape")
    private final String opendashboardNodeHostShape;

    /**
     * The node shape for the cluster's OpenSearch Dashboard nodes.
     *
     * @return the value
     */
    public String getOpendashboardNodeHostShape() {
        return opendashboardNodeHostShape;
    }

    /** The number of OpenSearch Dashboard nodes configured for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeCount")
    private final Integer opendashboardNodeCount;

    /**
     * The number of OpenSearch Dashboard nodes configured for the cluster.
     *
     * @return the value
     */
    public Integer getOpendashboardNodeCount() {
        return opendashboardNodeCount;
    }

    /** The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostOcpuCount")
    private final Integer opendashboardNodeHostOcpuCount;

    /**
     * The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes.
     *
     * @return the value
     */
    public Integer getOpendashboardNodeHostOcpuCount() {
        return opendashboardNodeHostOcpuCount;
    }

    /** The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("opendashboardNodeHostMemoryGB")
    private final Integer opendashboardNodeHostMemoryGB;

    /**
     * The amount of memory in GB, for the cluster's OpenSearch Dashboard nodes.
     *
     * @return the value
     */
    public Integer getOpendashboardNodeHostMemoryGB() {
        return opendashboardNodeHostMemoryGB;
    }

    /** The OCID of the cluster's VCN. */
    @com.fasterxml.jackson.annotation.JsonProperty("vcnId")
    private final String vcnId;

    /**
     * The OCID of the cluster's VCN.
     *
     * @return the value
     */
    public String getVcnId() {
        return vcnId;
    }

    /** The OCID of the cluster's subnet. */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
    private final String subnetId;

    /**
     * The OCID of the cluster's subnet.
     *
     * @return the value
     */
    public String getSubnetId() {
        return subnetId;
    }

    /** The OCID for the compartment where the cluster's VCN is located. */
    @com.fasterxml.jackson.annotation.JsonProperty("vcnCompartmentId")
    private final String vcnCompartmentId;

    /**
     * The OCID for the compartment where the cluster's VCN is located.
     *
     * @return the value
     */
    public String getVcnCompartmentId() {
        return vcnCompartmentId;
    }

    /** The OCID for the compartment where the cluster's subnet is located. */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetCompartmentId")
    private final String subnetCompartmentId;

    /**
     * The OCID for the compartment where the cluster's subnet is located.
     *
     * @return the value
     */
    public String getSubnetCompartmentId() {
        return subnetCompartmentId;
    }

    /** The fully qualified domain name (FQDN) for the cluster's API endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("fqdn")
    private final String fqdn;

    /**
     * The fully qualified domain name (FQDN) for the cluster's API endpoint.
     *
     * @return the value
     */
    public String getFqdn() {
        return fqdn;
    }

    /** The availability domains to distribute the cluser nodes across. */
    @com.fasterxml.jackson.annotation.JsonProperty("availabilityDomains")
    private final java.util.List<String> availabilityDomains;

    /**
     * The availability domains to distribute the cluser nodes across.
     *
     * @return the value
     */
    public java.util.List<String> getAvailabilityDomains() {
        return availabilityDomains;
    }

    /** The security mode of the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("securityMode")
    private final SecurityMode securityMode;

    /**
     * The security mode of the cluster.
     *
     * @return the value
     */
    public SecurityMode getSecurityMode() {
        return securityMode;
    }

    /** The name of the master user that are used to manage security config */
    @com.fasterxml.jackson.annotation.JsonProperty("securityMasterUserName")
    private final String securityMasterUserName;

    /**
     * The name of the master user that are used to manage security config
     *
     * @return the value
     */
    public String getSecurityMasterUserName() {
        return securityMasterUserName;
    }

    /** The password hash of the master user that are used to manage security config */
    @com.fasterxml.jackson.annotation.JsonProperty("securityMasterUserPasswordHash")
    private final String securityMasterUserPasswordHash;

    /**
     * The password hash of the master user that are used to manage security config
     *
     * @return the value
     */
    public String getSecurityMasterUserPasswordHash() {
        return securityMasterUserPasswordHash;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("securitySamlConfig")
    private final SecuritySamlConfig securitySamlConfig;

    public SecuritySamlConfig getSecuritySamlConfig() {
        return securitySamlConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("backupPolicy")
    private final BackupPolicy backupPolicy;

    public BackupPolicy getBackupPolicy() {
        return backupPolicy;
    }

    /** The OCID of the NSG where the private endpoint vnic will be attached. */
    @com.fasterxml.jackson.annotation.JsonProperty("nsgId")
    private final String nsgId;

    /**
     * The OCID of the NSG where the private endpoint vnic will be attached.
     *
     * @return the value
     */
    public String getNsgId() {
        return nsgId;
    }

    /** The customer IP addresses of the endpoint in customer VCN */
    @com.fasterxml.jackson.annotation.JsonProperty("reverseConnectionEndpointCustomerIps")
    private final java.util.List<String> reverseConnectionEndpointCustomerIps;

    /**
     * The customer IP addresses of the endpoint in customer VCN
     *
     * @return the value
     */
    public java.util.List<String> getReverseConnectionEndpointCustomerIps() {
        return reverseConnectionEndpointCustomerIps;
    }

    /** The list of reverse connection endpoints. */
    @com.fasterxml.jackson.annotation.JsonProperty("reverseConnectionEndpoints")
    private final java.util.List<ReverseConnectionEndpoint> reverseConnectionEndpoints;

    /**
     * The list of reverse connection endpoints.
     *
     * @return the value
     */
    public java.util.List<ReverseConnectionEndpoint> getReverseConnectionEndpoints() {
        return reverseConnectionEndpoints;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("outboundClusterConfig")
    private final OutboundClusterConfig outboundClusterConfig;

    public OutboundClusterConfig getOutboundClusterConfig() {
        return outboundClusterConfig;
    }

    /** List of inbound clusters for which this cluster is an outbound cluster */
    @com.fasterxml.jackson.annotation.JsonProperty("inboundClusterIds")
    private final java.util.List<String> inboundClusterIds;

    /**
     * List of inbound clusters for which this cluster is an outbound cluster
     *
     * @return the value
     */
    public java.util.List<String> getInboundClusterIds() {
        return inboundClusterIds;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("maintenanceDetails")
    private final MaintenanceDetails maintenanceDetails;

    public MaintenanceDetails getMaintenanceDetails() {
        return maintenanceDetails;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("loadBalancerConfig")
    private final LoadBalancerConfig loadBalancerConfig;

    public LoadBalancerConfig getLoadBalancerConfig() {
        return loadBalancerConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("certificateConfig")
    private final CertificateConfig certificateConfig;

    public CertificateConfig getCertificateConfig() {
        return certificateConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("remoteReindexTrustConfig")
    private final RemoteReindexTrustConfig remoteReindexTrustConfig;

    public RemoteReindexTrustConfig getRemoteReindexTrustConfig() {
        return remoteReindexTrustConfig;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("loggingConfig")
    private final LoggingConfig loggingConfig;

    public LoggingConfig getLoggingConfig() {
        return loggingConfig;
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
        sb.append("OpensearchCluster(");
        sb.append("super=").append(super.toString());
        sb.append("id=").append(String.valueOf(this.id));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(", timeDeleted=").append(String.valueOf(this.timeDeleted));
        sb.append(", lifecycleDetails=").append(String.valueOf(this.lifecycleDetails));
        sb.append(", freeformTags=").append(String.valueOf(this.freeformTags));
        sb.append(", definedTags=").append(String.valueOf(this.definedTags));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(", securityAttributes=").append(String.valueOf(this.securityAttributes));
        sb.append(", softwareVersion=").append(String.valueOf(this.softwareVersion));
        sb.append(", totalStorageGB=").append(String.valueOf(this.totalStorageGB));
        sb.append(", opensearchFqdn=").append(String.valueOf(this.opensearchFqdn));
        sb.append(", opensearchPrivateIp=").append(String.valueOf(this.opensearchPrivateIp));
        sb.append(", opendashboardFqdn=").append(String.valueOf(this.opendashboardFqdn));
        sb.append(", opendashboardPrivateIp=").append(String.valueOf(this.opendashboardPrivateIp));
        sb.append(", masterNodeCount=").append(String.valueOf(this.masterNodeCount));
        sb.append(", masterNodeHostType=").append(String.valueOf(this.masterNodeHostType));
        sb.append(", masterNodeHostBareMetalShape=")
                .append(String.valueOf(this.masterNodeHostBareMetalShape));
        sb.append(", masterNodeHostShape=").append(String.valueOf(this.masterNodeHostShape));
        sb.append(", masterNodeHostOcpuCount=")
                .append(String.valueOf(this.masterNodeHostOcpuCount));
        sb.append(", masterNodeHostMemoryGB=").append(String.valueOf(this.masterNodeHostMemoryGB));
        sb.append(", dataNodeCount=").append(String.valueOf(this.dataNodeCount));
        sb.append(", dataNodeHostType=").append(String.valueOf(this.dataNodeHostType));
        sb.append(", dataNodeHostBareMetalShape=")
                .append(String.valueOf(this.dataNodeHostBareMetalShape));
        sb.append(", dataNodeHostShape=").append(String.valueOf(this.dataNodeHostShape));
        sb.append(", dataNodeHostOcpuCount=").append(String.valueOf(this.dataNodeHostOcpuCount));
        sb.append(", dataNodeHostMemoryGB=").append(String.valueOf(this.dataNodeHostMemoryGB));
        sb.append(", dataNodeStorageGB=").append(String.valueOf(this.dataNodeStorageGB));
        sb.append(", searchNodeCount=").append(String.valueOf(this.searchNodeCount));
        sb.append(", searchNodeHostType=").append(String.valueOf(this.searchNodeHostType));
        sb.append(", searchNodeHostShape=").append(String.valueOf(this.searchNodeHostShape));
        sb.append(", searchNodeHostOcpuCount=")
                .append(String.valueOf(this.searchNodeHostOcpuCount));
        sb.append(", searchNodeHostMemoryGB=").append(String.valueOf(this.searchNodeHostMemoryGB));
        sb.append(", searchNodeStorageGB=").append(String.valueOf(this.searchNodeStorageGB));
        sb.append(", coordinatorNodeCount=").append(String.valueOf(this.coordinatorNodeCount));
        sb.append(", coordinatorNodeHostType=")
                .append(String.valueOf(this.coordinatorNodeHostType));
        sb.append(", coordinatorNodeHostShape=")
                .append(String.valueOf(this.coordinatorNodeHostShape));
        sb.append(", coordinatorNodeHostOcpuCount=")
                .append(String.valueOf(this.coordinatorNodeHostOcpuCount));
        sb.append(", coordinatorNodeHostMemoryGB=")
                .append(String.valueOf(this.coordinatorNodeHostMemoryGB));
        sb.append(", mlNodeCount=").append(String.valueOf(this.mlNodeCount));
        sb.append(", mlNodeHostType=").append(String.valueOf(this.mlNodeHostType));
        sb.append(", mlNodeHostShape=").append(String.valueOf(this.mlNodeHostShape));
        sb.append(", mlNodeHostOcpuCount=").append(String.valueOf(this.mlNodeHostOcpuCount));
        sb.append(", mlNodeHostMemoryGB=").append(String.valueOf(this.mlNodeHostMemoryGB));
        sb.append(", mlNodeStorageGB=").append(String.valueOf(this.mlNodeStorageGB));
        sb.append(", opendashboardNodeHostShape=")
                .append(String.valueOf(this.opendashboardNodeHostShape));
        sb.append(", opendashboardNodeCount=").append(String.valueOf(this.opendashboardNodeCount));
        sb.append(", opendashboardNodeHostOcpuCount=")
                .append(String.valueOf(this.opendashboardNodeHostOcpuCount));
        sb.append(", opendashboardNodeHostMemoryGB=")
                .append(String.valueOf(this.opendashboardNodeHostMemoryGB));
        sb.append(", vcnId=").append(String.valueOf(this.vcnId));
        sb.append(", subnetId=").append(String.valueOf(this.subnetId));
        sb.append(", vcnCompartmentId=").append(String.valueOf(this.vcnCompartmentId));
        sb.append(", subnetCompartmentId=").append(String.valueOf(this.subnetCompartmentId));
        sb.append(", fqdn=").append(String.valueOf(this.fqdn));
        sb.append(", availabilityDomains=").append(String.valueOf(this.availabilityDomains));
        sb.append(", securityMode=").append(String.valueOf(this.securityMode));
        sb.append(", securityMasterUserName=").append(String.valueOf(this.securityMasterUserName));
        sb.append(", securityMasterUserPasswordHash=")
                .append(String.valueOf(this.securityMasterUserPasswordHash));
        sb.append(", securitySamlConfig=").append(String.valueOf(this.securitySamlConfig));
        sb.append(", backupPolicy=").append(String.valueOf(this.backupPolicy));
        sb.append(", nsgId=").append(String.valueOf(this.nsgId));
        sb.append(", reverseConnectionEndpointCustomerIps=")
                .append(String.valueOf(this.reverseConnectionEndpointCustomerIps));
        sb.append(", reverseConnectionEndpoints=")
                .append(String.valueOf(this.reverseConnectionEndpoints));
        sb.append(", outboundClusterConfig=").append(String.valueOf(this.outboundClusterConfig));
        sb.append(", inboundClusterIds=").append(String.valueOf(this.inboundClusterIds));
        sb.append(", maintenanceDetails=").append(String.valueOf(this.maintenanceDetails));
        sb.append(", loadBalancerConfig=").append(String.valueOf(this.loadBalancerConfig));
        sb.append(", certificateConfig=").append(String.valueOf(this.certificateConfig));
        sb.append(", remoteReindexTrustConfig=")
                .append(String.valueOf(this.remoteReindexTrustConfig));
        sb.append(", loggingConfig=").append(String.valueOf(this.loggingConfig));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OpensearchCluster)) {
            return false;
        }

        OpensearchCluster other = (OpensearchCluster) o;
        return java.util.Objects.equals(this.id, other.id)
                && java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
                && java.util.Objects.equals(this.timeCreated, other.timeCreated)
                && java.util.Objects.equals(this.timeUpdated, other.timeUpdated)
                && java.util.Objects.equals(this.timeDeleted, other.timeDeleted)
                && java.util.Objects.equals(this.lifecycleDetails, other.lifecycleDetails)
                && java.util.Objects.equals(this.freeformTags, other.freeformTags)
                && java.util.Objects.equals(this.definedTags, other.definedTags)
                && java.util.Objects.equals(this.systemTags, other.systemTags)
                && java.util.Objects.equals(this.securityAttributes, other.securityAttributes)
                && java.util.Objects.equals(this.softwareVersion, other.softwareVersion)
                && java.util.Objects.equals(this.totalStorageGB, other.totalStorageGB)
                && java.util.Objects.equals(this.opensearchFqdn, other.opensearchFqdn)
                && java.util.Objects.equals(this.opensearchPrivateIp, other.opensearchPrivateIp)
                && java.util.Objects.equals(this.opendashboardFqdn, other.opendashboardFqdn)
                && java.util.Objects.equals(
                        this.opendashboardPrivateIp, other.opendashboardPrivateIp)
                && java.util.Objects.equals(this.masterNodeCount, other.masterNodeCount)
                && java.util.Objects.equals(this.masterNodeHostType, other.masterNodeHostType)
                && java.util.Objects.equals(
                        this.masterNodeHostBareMetalShape, other.masterNodeHostBareMetalShape)
                && java.util.Objects.equals(this.masterNodeHostShape, other.masterNodeHostShape)
                && java.util.Objects.equals(
                        this.masterNodeHostOcpuCount, other.masterNodeHostOcpuCount)
                && java.util.Objects.equals(
                        this.masterNodeHostMemoryGB, other.masterNodeHostMemoryGB)
                && java.util.Objects.equals(this.dataNodeCount, other.dataNodeCount)
                && java.util.Objects.equals(this.dataNodeHostType, other.dataNodeHostType)
                && java.util.Objects.equals(
                        this.dataNodeHostBareMetalShape, other.dataNodeHostBareMetalShape)
                && java.util.Objects.equals(this.dataNodeHostShape, other.dataNodeHostShape)
                && java.util.Objects.equals(this.dataNodeHostOcpuCount, other.dataNodeHostOcpuCount)
                && java.util.Objects.equals(this.dataNodeHostMemoryGB, other.dataNodeHostMemoryGB)
                && java.util.Objects.equals(this.dataNodeStorageGB, other.dataNodeStorageGB)
                && java.util.Objects.equals(this.searchNodeCount, other.searchNodeCount)
                && java.util.Objects.equals(this.searchNodeHostType, other.searchNodeHostType)
                && java.util.Objects.equals(this.searchNodeHostShape, other.searchNodeHostShape)
                && java.util.Objects.equals(
                        this.searchNodeHostOcpuCount, other.searchNodeHostOcpuCount)
                && java.util.Objects.equals(
                        this.searchNodeHostMemoryGB, other.searchNodeHostMemoryGB)
                && java.util.Objects.equals(this.searchNodeStorageGB, other.searchNodeStorageGB)
                && java.util.Objects.equals(this.coordinatorNodeCount, other.coordinatorNodeCount)
                && java.util.Objects.equals(
                        this.coordinatorNodeHostType, other.coordinatorNodeHostType)
                && java.util.Objects.equals(
                        this.coordinatorNodeHostShape, other.coordinatorNodeHostShape)
                && java.util.Objects.equals(
                        this.coordinatorNodeHostOcpuCount, other.coordinatorNodeHostOcpuCount)
                && java.util.Objects.equals(
                        this.coordinatorNodeHostMemoryGB, other.coordinatorNodeHostMemoryGB)
                && java.util.Objects.equals(this.mlNodeCount, other.mlNodeCount)
                && java.util.Objects.equals(this.mlNodeHostType, other.mlNodeHostType)
                && java.util.Objects.equals(this.mlNodeHostShape, other.mlNodeHostShape)
                && java.util.Objects.equals(this.mlNodeHostOcpuCount, other.mlNodeHostOcpuCount)
                && java.util.Objects.equals(this.mlNodeHostMemoryGB, other.mlNodeHostMemoryGB)
                && java.util.Objects.equals(this.mlNodeStorageGB, other.mlNodeStorageGB)
                && java.util.Objects.equals(
                        this.opendashboardNodeHostShape, other.opendashboardNodeHostShape)
                && java.util.Objects.equals(
                        this.opendashboardNodeCount, other.opendashboardNodeCount)
                && java.util.Objects.equals(
                        this.opendashboardNodeHostOcpuCount, other.opendashboardNodeHostOcpuCount)
                && java.util.Objects.equals(
                        this.opendashboardNodeHostMemoryGB, other.opendashboardNodeHostMemoryGB)
                && java.util.Objects.equals(this.vcnId, other.vcnId)
                && java.util.Objects.equals(this.subnetId, other.subnetId)
                && java.util.Objects.equals(this.vcnCompartmentId, other.vcnCompartmentId)
                && java.util.Objects.equals(this.subnetCompartmentId, other.subnetCompartmentId)
                && java.util.Objects.equals(this.fqdn, other.fqdn)
                && java.util.Objects.equals(this.availabilityDomains, other.availabilityDomains)
                && java.util.Objects.equals(this.securityMode, other.securityMode)
                && java.util.Objects.equals(
                        this.securityMasterUserName, other.securityMasterUserName)
                && java.util.Objects.equals(
                        this.securityMasterUserPasswordHash, other.securityMasterUserPasswordHash)
                && java.util.Objects.equals(this.securitySamlConfig, other.securitySamlConfig)
                && java.util.Objects.equals(this.backupPolicy, other.backupPolicy)
                && java.util.Objects.equals(this.nsgId, other.nsgId)
                && java.util.Objects.equals(
                        this.reverseConnectionEndpointCustomerIps,
                        other.reverseConnectionEndpointCustomerIps)
                && java.util.Objects.equals(
                        this.reverseConnectionEndpoints, other.reverseConnectionEndpoints)
                && java.util.Objects.equals(this.outboundClusterConfig, other.outboundClusterConfig)
                && java.util.Objects.equals(this.inboundClusterIds, other.inboundClusterIds)
                && java.util.Objects.equals(this.maintenanceDetails, other.maintenanceDetails)
                && java.util.Objects.equals(this.loadBalancerConfig, other.loadBalancerConfig)
                && java.util.Objects.equals(this.certificateConfig, other.certificateConfig)
                && java.util.Objects.equals(
                        this.remoteReindexTrustConfig, other.remoteReindexTrustConfig)
                && java.util.Objects.equals(this.loggingConfig, other.loggingConfig)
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
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        result = (result * PRIME) + (this.timeDeleted == null ? 43 : this.timeDeleted.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleDetails == null ? 43 : this.lifecycleDetails.hashCode());
        result = (result * PRIME) + (this.freeformTags == null ? 43 : this.freeformTags.hashCode());
        result = (result * PRIME) + (this.definedTags == null ? 43 : this.definedTags.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result =
                (result * PRIME)
                        + (this.securityAttributes == null
                                ? 43
                                : this.securityAttributes.hashCode());
        result =
                (result * PRIME)
                        + (this.softwareVersion == null ? 43 : this.softwareVersion.hashCode());
        result =
                (result * PRIME)
                        + (this.totalStorageGB == null ? 43 : this.totalStorageGB.hashCode());
        result =
                (result * PRIME)
                        + (this.opensearchFqdn == null ? 43 : this.opensearchFqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.opensearchPrivateIp == null
                                ? 43
                                : this.opensearchPrivateIp.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardFqdn == null ? 43 : this.opendashboardFqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardPrivateIp == null
                                ? 43
                                : this.opendashboardPrivateIp.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeCount == null ? 43 : this.masterNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeHostType == null
                                ? 43
                                : this.masterNodeHostType.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeHostBareMetalShape == null
                                ? 43
                                : this.masterNodeHostBareMetalShape.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeHostShape == null
                                ? 43
                                : this.masterNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeHostOcpuCount == null
                                ? 43
                                : this.masterNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.masterNodeHostMemoryGB == null
                                ? 43
                                : this.masterNodeHostMemoryGB.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeCount == null ? 43 : this.dataNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeHostType == null ? 43 : this.dataNodeHostType.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeHostBareMetalShape == null
                                ? 43
                                : this.dataNodeHostBareMetalShape.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeHostShape == null ? 43 : this.dataNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeHostOcpuCount == null
                                ? 43
                                : this.dataNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeHostMemoryGB == null
                                ? 43
                                : this.dataNodeHostMemoryGB.hashCode());
        result =
                (result * PRIME)
                        + (this.dataNodeStorageGB == null ? 43 : this.dataNodeStorageGB.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeCount == null ? 43 : this.searchNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeHostType == null
                                ? 43
                                : this.searchNodeHostType.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeHostShape == null
                                ? 43
                                : this.searchNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeHostOcpuCount == null
                                ? 43
                                : this.searchNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeHostMemoryGB == null
                                ? 43
                                : this.searchNodeHostMemoryGB.hashCode());
        result =
                (result * PRIME)
                        + (this.searchNodeStorageGB == null
                                ? 43
                                : this.searchNodeStorageGB.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinatorNodeCount == null
                                ? 43
                                : this.coordinatorNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinatorNodeHostType == null
                                ? 43
                                : this.coordinatorNodeHostType.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinatorNodeHostShape == null
                                ? 43
                                : this.coordinatorNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinatorNodeHostOcpuCount == null
                                ? 43
                                : this.coordinatorNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinatorNodeHostMemoryGB == null
                                ? 43
                                : this.coordinatorNodeHostMemoryGB.hashCode());
        result = (result * PRIME) + (this.mlNodeCount == null ? 43 : this.mlNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.mlNodeHostType == null ? 43 : this.mlNodeHostType.hashCode());
        result =
                (result * PRIME)
                        + (this.mlNodeHostShape == null ? 43 : this.mlNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.mlNodeHostOcpuCount == null
                                ? 43
                                : this.mlNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.mlNodeHostMemoryGB == null
                                ? 43
                                : this.mlNodeHostMemoryGB.hashCode());
        result =
                (result * PRIME)
                        + (this.mlNodeStorageGB == null ? 43 : this.mlNodeStorageGB.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardNodeHostShape == null
                                ? 43
                                : this.opendashboardNodeHostShape.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardNodeCount == null
                                ? 43
                                : this.opendashboardNodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardNodeHostOcpuCount == null
                                ? 43
                                : this.opendashboardNodeHostOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.opendashboardNodeHostMemoryGB == null
                                ? 43
                                : this.opendashboardNodeHostMemoryGB.hashCode());
        result = (result * PRIME) + (this.vcnId == null ? 43 : this.vcnId.hashCode());
        result = (result * PRIME) + (this.subnetId == null ? 43 : this.subnetId.hashCode());
        result =
                (result * PRIME)
                        + (this.vcnCompartmentId == null ? 43 : this.vcnCompartmentId.hashCode());
        result =
                (result * PRIME)
                        + (this.subnetCompartmentId == null
                                ? 43
                                : this.subnetCompartmentId.hashCode());
        result = (result * PRIME) + (this.fqdn == null ? 43 : this.fqdn.hashCode());
        result =
                (result * PRIME)
                        + (this.availabilityDomains == null
                                ? 43
                                : this.availabilityDomains.hashCode());
        result = (result * PRIME) + (this.securityMode == null ? 43 : this.securityMode.hashCode());
        result =
                (result * PRIME)
                        + (this.securityMasterUserName == null
                                ? 43
                                : this.securityMasterUserName.hashCode());
        result =
                (result * PRIME)
                        + (this.securityMasterUserPasswordHash == null
                                ? 43
                                : this.securityMasterUserPasswordHash.hashCode());
        result =
                (result * PRIME)
                        + (this.securitySamlConfig == null
                                ? 43
                                : this.securitySamlConfig.hashCode());
        result = (result * PRIME) + (this.backupPolicy == null ? 43 : this.backupPolicy.hashCode());
        result = (result * PRIME) + (this.nsgId == null ? 43 : this.nsgId.hashCode());
        result =
                (result * PRIME)
                        + (this.reverseConnectionEndpointCustomerIps == null
                                ? 43
                                : this.reverseConnectionEndpointCustomerIps.hashCode());
        result =
                (result * PRIME)
                        + (this.reverseConnectionEndpoints == null
                                ? 43
                                : this.reverseConnectionEndpoints.hashCode());
        result =
                (result * PRIME)
                        + (this.outboundClusterConfig == null
                                ? 43
                                : this.outboundClusterConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.inboundClusterIds == null ? 43 : this.inboundClusterIds.hashCode());
        result =
                (result * PRIME)
                        + (this.maintenanceDetails == null
                                ? 43
                                : this.maintenanceDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.loadBalancerConfig == null
                                ? 43
                                : this.loadBalancerConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.certificateConfig == null ? 43 : this.certificateConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.remoteReindexTrustConfig == null
                                ? 43
                                : this.remoteReindexTrustConfig.hashCode());
        result =
                (result * PRIME)
                        + (this.loggingConfig == null ? 43 : this.loggingConfig.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
