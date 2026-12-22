/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Additional details about the provisioned services <br>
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
        builder = AdditionalDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AdditionalDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "assignedConnections",
        "modelId",
        "modelVersion",
        "ociRegion",
        "endpointDetails",
        "privateEndpointId",
        "enterpriseAiPrivateEndpointId",
        "vectorStoreId",
        "projectId",
        "clusterId",
        "namespaceName",
        "nodePools",
        "helmReleases",
        "kafkaClusterConfigId",
        "managedBy",
        "configSet",
        "usersAttached"
    })
    public AdditionalDetails(
            java.util.List<AssignedConnectionDetails> assignedConnections,
            String modelId,
            String modelVersion,
            String ociRegion,
            java.util.List<EndpointAdditional> endpointDetails,
            String privateEndpointId,
            String enterpriseAiPrivateEndpointId,
            String vectorStoreId,
            String projectId,
            String clusterId,
            String namespaceName,
            java.util.List<OkeNodePoolAdditionalDetails> nodePools,
            java.util.List<HelmReleaseDetails> helmReleases,
            String kafkaClusterConfigId,
            String managedBy,
            CacheConfigSetAdditionalDetails configSet,
            java.util.List<CacheUserAttachmentDetails> usersAttached) {
        super();
        this.assignedConnections = assignedConnections;
        this.modelId = modelId;
        this.modelVersion = modelVersion;
        this.ociRegion = ociRegion;
        this.endpointDetails = endpointDetails;
        this.privateEndpointId = privateEndpointId;
        this.enterpriseAiPrivateEndpointId = enterpriseAiPrivateEndpointId;
        this.vectorStoreId = vectorStoreId;
        this.projectId = projectId;
        this.clusterId = clusterId;
        this.namespaceName = namespaceName;
        this.nodePools = nodePools;
        this.helmReleases = helmReleases;
        this.kafkaClusterConfigId = kafkaClusterConfigId;
        this.managedBy = managedBy;
        this.configSet = configSet;
        this.usersAttached = usersAttached;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** connections assigned to Golden Gate deployment */
        @com.fasterxml.jackson.annotation.JsonProperty("assignedConnections")
        private java.util.List<AssignedConnectionDetails> assignedConnections;

        /**
         * connections assigned to Golden Gate deployment
         *
         * @param assignedConnections the value to set
         * @return this builder
         */
        public Builder assignedConnections(
                java.util.List<AssignedConnectionDetails> assignedConnections) {
            this.assignedConnections = assignedConnections;
            this.__explicitlySet__.add("assignedConnections");
            return this;
        }
        /** OCID of model */
        @com.fasterxml.jackson.annotation.JsonProperty("modelId")
        private String modelId;

        /**
         * OCID of model
         *
         * @param modelId the value to set
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = modelId;
            this.__explicitlySet__.add("modelId");
            return this;
        }
        /** version of model */
        @com.fasterxml.jackson.annotation.JsonProperty("modelVersion")
        private String modelVersion;

        /**
         * version of model
         *
         * @param modelVersion the value to set
         * @return this builder
         */
        public Builder modelVersion(String modelVersion) {
            this.modelVersion = modelVersion;
            this.__explicitlySet__.add("modelVersion");
            return this;
        }
        /** region of cluster */
        @com.fasterxml.jackson.annotation.JsonProperty("ociRegion")
        private String ociRegion;

        /**
         * region of cluster
         *
         * @param ociRegion the value to set
         * @return this builder
         */
        public Builder ociRegion(String ociRegion) {
            this.ociRegion = ociRegion;
            this.__explicitlySet__.add("ociRegion");
            return this;
        }
        /** details of all endpoints assigned to cluster */
        @com.fasterxml.jackson.annotation.JsonProperty("endpointDetails")
        private java.util.List<EndpointAdditional> endpointDetails;

        /**
         * details of all endpoints assigned to cluster
         *
         * @param endpointDetails the value to set
         * @return this builder
         */
        public Builder endpointDetails(java.util.List<EndpointAdditional> endpointDetails) {
            this.endpointDetails = endpointDetails;
            this.__explicitlySet__.add("endpointDetails");
            return this;
        }
        /** OCID of model */
        @com.fasterxml.jackson.annotation.JsonProperty("privateEndpointId")
        private String privateEndpointId;

        /**
         * OCID of model
         *
         * @param privateEndpointId the value to set
         * @return this builder
         */
        public Builder privateEndpointId(String privateEndpointId) {
            this.privateEndpointId = privateEndpointId;
            this.__explicitlySet__.add("privateEndpointId");
            return this;
        }
        /** OCID of Enterprise AI private endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("enterpriseAiPrivateEndpointId")
        private String enterpriseAiPrivateEndpointId;

        /**
         * OCID of Enterprise AI private endpoint.
         *
         * @param enterpriseAiPrivateEndpointId the value to set
         * @return this builder
         */
        public Builder enterpriseAiPrivateEndpointId(String enterpriseAiPrivateEndpointId) {
            this.enterpriseAiPrivateEndpointId = enterpriseAiPrivateEndpointId;
            this.__explicitlySet__.add("enterpriseAiPrivateEndpointId");
            return this;
        }
        /**
         * Identifier of Enterprise AI vector store. Structured vector stores use OCIDs and
         * unstructured vector stores use vs_* identifiers.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("vectorStoreId")
        private String vectorStoreId;

        /**
         * Identifier of Enterprise AI vector store. Structured vector stores use OCIDs and
         * unstructured vector stores use vs_* identifiers.
         *
         * @param vectorStoreId the value to set
         * @return this builder
         */
        public Builder vectorStoreId(String vectorStoreId) {
            this.vectorStoreId = vectorStoreId;
            this.__explicitlySet__.add("vectorStoreId");
            return this;
        }
        /** OCID of Enterprise AI project. */
        @com.fasterxml.jackson.annotation.JsonProperty("projectId")
        private String projectId;

        /**
         * OCID of Enterprise AI project.
         *
         * @param projectId the value to set
         * @return this builder
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            this.__explicitlySet__.add("projectId");
            return this;
        }
        /** OCID of cluster assigned to OMK cluster-namespace. */
        @com.fasterxml.jackson.annotation.JsonProperty("clusterId")
        private String clusterId;

        /**
         * OCID of cluster assigned to OMK cluster-namespace.
         *
         * @param clusterId the value to set
         * @return this builder
         */
        public Builder clusterId(String clusterId) {
            this.clusterId = clusterId;
            this.__explicitlySet__.add("clusterId");
            return this;
        }
        /** Kubernetes namespace-name of omk cluster-namespace. */
        @com.fasterxml.jackson.annotation.JsonProperty("namespaceName")
        private String namespaceName;

        /**
         * Kubernetes namespace-name of omk cluster-namespace.
         *
         * @param namespaceName the value to set
         * @return this builder
         */
        public Builder namespaceName(String namespaceName) {
            this.namespaceName = namespaceName;
            this.__explicitlySet__.add("namespaceName");
            return this;
        }
        /** OKE node pools created for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
        private java.util.List<OkeNodePoolAdditionalDetails> nodePools;

        /**
         * OKE node pools created for the cluster.
         *
         * @param nodePools the value to set
         * @return this builder
         */
        public Builder nodePools(java.util.List<OkeNodePoolAdditionalDetails> nodePools) {
            this.nodePools = nodePools;
            this.__explicitlySet__.add("nodePools");
            return this;
        }
        /** Helm releases deployed to the OKE cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("helmReleases")
        private java.util.List<HelmReleaseDetails> helmReleases;

        /**
         * Helm releases deployed to the OKE cluster.
         *
         * @param helmReleases the value to set
         * @return this builder
         */
        public Builder helmReleases(java.util.List<HelmReleaseDetails> helmReleases) {
            this.helmReleases = helmReleases;
            this.__explicitlySet__.add("helmReleases");
            return this;
        }
        /** OCID of Cluster Config for the Kafka Cluster */
        @com.fasterxml.jackson.annotation.JsonProperty("kafkaClusterConfigId")
        private String kafkaClusterConfigId;

        /**
         * OCID of Cluster Config for the Kafka Cluster
         *
         * @param kafkaClusterConfigId the value to set
         * @return this builder
         */
        public Builder kafkaClusterConfigId(String kafkaClusterConfigId) {
            this.kafkaClusterConfigId = kafkaClusterConfigId;
            this.__explicitlySet__.add("kafkaClusterConfigId");
            return this;
        }
        /** Owner of the lifecycle management. */
        @com.fasterxml.jackson.annotation.JsonProperty("managedBy")
        private String managedBy;

        /**
         * Owner of the lifecycle management.
         *
         * @param managedBy the value to set
         * @return this builder
         */
        public Builder managedBy(String managedBy) {
            this.managedBy = managedBy;
            this.__explicitlySet__.add("managedBy");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("configSet")
        private CacheConfigSetAdditionalDetails configSet;

        public Builder configSet(CacheConfigSetAdditionalDetails configSet) {
            this.configSet = configSet;
            this.__explicitlySet__.add("configSet");
            return this;
        }
        /** OCI Cache Users attached to the Cache Cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("usersAttached")
        private java.util.List<CacheUserAttachmentDetails> usersAttached;

        /**
         * OCI Cache Users attached to the Cache Cluster.
         *
         * @param usersAttached the value to set
         * @return this builder
         */
        public Builder usersAttached(java.util.List<CacheUserAttachmentDetails> usersAttached) {
            this.usersAttached = usersAttached;
            this.__explicitlySet__.add("usersAttached");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AdditionalDetails build() {
            AdditionalDetails model =
                    new AdditionalDetails(
                            this.assignedConnections,
                            this.modelId,
                            this.modelVersion,
                            this.ociRegion,
                            this.endpointDetails,
                            this.privateEndpointId,
                            this.enterpriseAiPrivateEndpointId,
                            this.vectorStoreId,
                            this.projectId,
                            this.clusterId,
                            this.namespaceName,
                            this.nodePools,
                            this.helmReleases,
                            this.kafkaClusterConfigId,
                            this.managedBy,
                            this.configSet,
                            this.usersAttached);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AdditionalDetails model) {
            if (model.wasPropertyExplicitlySet("assignedConnections")) {
                this.assignedConnections(model.getAssignedConnections());
            }
            if (model.wasPropertyExplicitlySet("modelId")) {
                this.modelId(model.getModelId());
            }
            if (model.wasPropertyExplicitlySet("modelVersion")) {
                this.modelVersion(model.getModelVersion());
            }
            if (model.wasPropertyExplicitlySet("ociRegion")) {
                this.ociRegion(model.getOciRegion());
            }
            if (model.wasPropertyExplicitlySet("endpointDetails")) {
                this.endpointDetails(model.getEndpointDetails());
            }
            if (model.wasPropertyExplicitlySet("privateEndpointId")) {
                this.privateEndpointId(model.getPrivateEndpointId());
            }
            if (model.wasPropertyExplicitlySet("enterpriseAiPrivateEndpointId")) {
                this.enterpriseAiPrivateEndpointId(model.getEnterpriseAiPrivateEndpointId());
            }
            if (model.wasPropertyExplicitlySet("vectorStoreId")) {
                this.vectorStoreId(model.getVectorStoreId());
            }
            if (model.wasPropertyExplicitlySet("projectId")) {
                this.projectId(model.getProjectId());
            }
            if (model.wasPropertyExplicitlySet("clusterId")) {
                this.clusterId(model.getClusterId());
            }
            if (model.wasPropertyExplicitlySet("namespaceName")) {
                this.namespaceName(model.getNamespaceName());
            }
            if (model.wasPropertyExplicitlySet("nodePools")) {
                this.nodePools(model.getNodePools());
            }
            if (model.wasPropertyExplicitlySet("helmReleases")) {
                this.helmReleases(model.getHelmReleases());
            }
            if (model.wasPropertyExplicitlySet("kafkaClusterConfigId")) {
                this.kafkaClusterConfigId(model.getKafkaClusterConfigId());
            }
            if (model.wasPropertyExplicitlySet("managedBy")) {
                this.managedBy(model.getManagedBy());
            }
            if (model.wasPropertyExplicitlySet("configSet")) {
                this.configSet(model.getConfigSet());
            }
            if (model.wasPropertyExplicitlySet("usersAttached")) {
                this.usersAttached(model.getUsersAttached());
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

    /** connections assigned to Golden Gate deployment */
    @com.fasterxml.jackson.annotation.JsonProperty("assignedConnections")
    private final java.util.List<AssignedConnectionDetails> assignedConnections;

    /**
     * connections assigned to Golden Gate deployment
     *
     * @return the value
     */
    public java.util.List<AssignedConnectionDetails> getAssignedConnections() {
        return assignedConnections;
    }

    /** OCID of model */
    @com.fasterxml.jackson.annotation.JsonProperty("modelId")
    private final String modelId;

    /**
     * OCID of model
     *
     * @return the value
     */
    public String getModelId() {
        return modelId;
    }

    /** version of model */
    @com.fasterxml.jackson.annotation.JsonProperty("modelVersion")
    private final String modelVersion;

    /**
     * version of model
     *
     * @return the value
     */
    public String getModelVersion() {
        return modelVersion;
    }

    /** region of cluster */
    @com.fasterxml.jackson.annotation.JsonProperty("ociRegion")
    private final String ociRegion;

    /**
     * region of cluster
     *
     * @return the value
     */
    public String getOciRegion() {
        return ociRegion;
    }

    /** details of all endpoints assigned to cluster */
    @com.fasterxml.jackson.annotation.JsonProperty("endpointDetails")
    private final java.util.List<EndpointAdditional> endpointDetails;

    /**
     * details of all endpoints assigned to cluster
     *
     * @return the value
     */
    public java.util.List<EndpointAdditional> getEndpointDetails() {
        return endpointDetails;
    }

    /** OCID of model */
    @com.fasterxml.jackson.annotation.JsonProperty("privateEndpointId")
    private final String privateEndpointId;

    /**
     * OCID of model
     *
     * @return the value
     */
    public String getPrivateEndpointId() {
        return privateEndpointId;
    }

    /** OCID of Enterprise AI private endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("enterpriseAiPrivateEndpointId")
    private final String enterpriseAiPrivateEndpointId;

    /**
     * OCID of Enterprise AI private endpoint.
     *
     * @return the value
     */
    public String getEnterpriseAiPrivateEndpointId() {
        return enterpriseAiPrivateEndpointId;
    }

    /**
     * Identifier of Enterprise AI vector store. Structured vector stores use OCIDs and unstructured
     * vector stores use vs_* identifiers.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("vectorStoreId")
    private final String vectorStoreId;

    /**
     * Identifier of Enterprise AI vector store. Structured vector stores use OCIDs and unstructured
     * vector stores use vs_* identifiers.
     *
     * @return the value
     */
    public String getVectorStoreId() {
        return vectorStoreId;
    }

    /** OCID of Enterprise AI project. */
    @com.fasterxml.jackson.annotation.JsonProperty("projectId")
    private final String projectId;

    /**
     * OCID of Enterprise AI project.
     *
     * @return the value
     */
    public String getProjectId() {
        return projectId;
    }

    /** OCID of cluster assigned to OMK cluster-namespace. */
    @com.fasterxml.jackson.annotation.JsonProperty("clusterId")
    private final String clusterId;

    /**
     * OCID of cluster assigned to OMK cluster-namespace.
     *
     * @return the value
     */
    public String getClusterId() {
        return clusterId;
    }

    /** Kubernetes namespace-name of omk cluster-namespace. */
    @com.fasterxml.jackson.annotation.JsonProperty("namespaceName")
    private final String namespaceName;

    /**
     * Kubernetes namespace-name of omk cluster-namespace.
     *
     * @return the value
     */
    public String getNamespaceName() {
        return namespaceName;
    }

    /** OKE node pools created for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePools")
    private final java.util.List<OkeNodePoolAdditionalDetails> nodePools;

    /**
     * OKE node pools created for the cluster.
     *
     * @return the value
     */
    public java.util.List<OkeNodePoolAdditionalDetails> getNodePools() {
        return nodePools;
    }

    /** Helm releases deployed to the OKE cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("helmReleases")
    private final java.util.List<HelmReleaseDetails> helmReleases;

    /**
     * Helm releases deployed to the OKE cluster.
     *
     * @return the value
     */
    public java.util.List<HelmReleaseDetails> getHelmReleases() {
        return helmReleases;
    }

    /** OCID of Cluster Config for the Kafka Cluster */
    @com.fasterxml.jackson.annotation.JsonProperty("kafkaClusterConfigId")
    private final String kafkaClusterConfigId;

    /**
     * OCID of Cluster Config for the Kafka Cluster
     *
     * @return the value
     */
    public String getKafkaClusterConfigId() {
        return kafkaClusterConfigId;
    }

    /** Owner of the lifecycle management. */
    @com.fasterxml.jackson.annotation.JsonProperty("managedBy")
    private final String managedBy;

    /**
     * Owner of the lifecycle management.
     *
     * @return the value
     */
    public String getManagedBy() {
        return managedBy;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("configSet")
    private final CacheConfigSetAdditionalDetails configSet;

    public CacheConfigSetAdditionalDetails getConfigSet() {
        return configSet;
    }

    /** OCI Cache Users attached to the Cache Cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("usersAttached")
    private final java.util.List<CacheUserAttachmentDetails> usersAttached;

    /**
     * OCI Cache Users attached to the Cache Cluster.
     *
     * @return the value
     */
    public java.util.List<CacheUserAttachmentDetails> getUsersAttached() {
        return usersAttached;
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
        sb.append("AdditionalDetails(");
        sb.append("super=").append(super.toString());
        sb.append("assignedConnections=").append(String.valueOf(this.assignedConnections));
        sb.append(", modelId=").append(String.valueOf(this.modelId));
        sb.append(", modelVersion=").append(String.valueOf(this.modelVersion));
        sb.append(", ociRegion=").append(String.valueOf(this.ociRegion));
        sb.append(", endpointDetails=").append(String.valueOf(this.endpointDetails));
        sb.append(", privateEndpointId=").append(String.valueOf(this.privateEndpointId));
        sb.append(", enterpriseAiPrivateEndpointId=")
                .append(String.valueOf(this.enterpriseAiPrivateEndpointId));
        sb.append(", vectorStoreId=").append(String.valueOf(this.vectorStoreId));
        sb.append(", projectId=").append(String.valueOf(this.projectId));
        sb.append(", clusterId=").append(String.valueOf(this.clusterId));
        sb.append(", namespaceName=").append(String.valueOf(this.namespaceName));
        sb.append(", nodePools=").append(String.valueOf(this.nodePools));
        sb.append(", helmReleases=").append(String.valueOf(this.helmReleases));
        sb.append(", kafkaClusterConfigId=").append(String.valueOf(this.kafkaClusterConfigId));
        sb.append(", managedBy=").append(String.valueOf(this.managedBy));
        sb.append(", configSet=").append(String.valueOf(this.configSet));
        sb.append(", usersAttached=").append(String.valueOf(this.usersAttached));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdditionalDetails)) {
            return false;
        }

        AdditionalDetails other = (AdditionalDetails) o;
        return java.util.Objects.equals(this.assignedConnections, other.assignedConnections)
                && java.util.Objects.equals(this.modelId, other.modelId)
                && java.util.Objects.equals(this.modelVersion, other.modelVersion)
                && java.util.Objects.equals(this.ociRegion, other.ociRegion)
                && java.util.Objects.equals(this.endpointDetails, other.endpointDetails)
                && java.util.Objects.equals(this.privateEndpointId, other.privateEndpointId)
                && java.util.Objects.equals(
                        this.enterpriseAiPrivateEndpointId, other.enterpriseAiPrivateEndpointId)
                && java.util.Objects.equals(this.vectorStoreId, other.vectorStoreId)
                && java.util.Objects.equals(this.projectId, other.projectId)
                && java.util.Objects.equals(this.clusterId, other.clusterId)
                && java.util.Objects.equals(this.namespaceName, other.namespaceName)
                && java.util.Objects.equals(this.nodePools, other.nodePools)
                && java.util.Objects.equals(this.helmReleases, other.helmReleases)
                && java.util.Objects.equals(this.kafkaClusterConfigId, other.kafkaClusterConfigId)
                && java.util.Objects.equals(this.managedBy, other.managedBy)
                && java.util.Objects.equals(this.configSet, other.configSet)
                && java.util.Objects.equals(this.usersAttached, other.usersAttached)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.assignedConnections == null
                                ? 43
                                : this.assignedConnections.hashCode());
        result = (result * PRIME) + (this.modelId == null ? 43 : this.modelId.hashCode());
        result = (result * PRIME) + (this.modelVersion == null ? 43 : this.modelVersion.hashCode());
        result = (result * PRIME) + (this.ociRegion == null ? 43 : this.ociRegion.hashCode());
        result =
                (result * PRIME)
                        + (this.endpointDetails == null ? 43 : this.endpointDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.privateEndpointId == null ? 43 : this.privateEndpointId.hashCode());
        result =
                (result * PRIME)
                        + (this.enterpriseAiPrivateEndpointId == null
                                ? 43
                                : this.enterpriseAiPrivateEndpointId.hashCode());
        result =
                (result * PRIME)
                        + (this.vectorStoreId == null ? 43 : this.vectorStoreId.hashCode());
        result = (result * PRIME) + (this.projectId == null ? 43 : this.projectId.hashCode());
        result = (result * PRIME) + (this.clusterId == null ? 43 : this.clusterId.hashCode());
        result =
                (result * PRIME)
                        + (this.namespaceName == null ? 43 : this.namespaceName.hashCode());
        result = (result * PRIME) + (this.nodePools == null ? 43 : this.nodePools.hashCode());
        result = (result * PRIME) + (this.helmReleases == null ? 43 : this.helmReleases.hashCode());
        result =
                (result * PRIME)
                        + (this.kafkaClusterConfigId == null
                                ? 43
                                : this.kafkaClusterConfigId.hashCode());
        result = (result * PRIME) + (this.managedBy == null ? 43 : this.managedBy.hashCode());
        result = (result * PRIME) + (this.configSet == null ? 43 : this.configSet.hashCode());
        result =
                (result * PRIME)
                        + (this.usersAttached == null ? 43 : this.usersAttached.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
