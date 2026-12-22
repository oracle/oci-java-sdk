/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details used to update an existing OKE node pool or add a new node pool to the existing OKE
 * cluster. nodePoolName identifies an existing pool when present in the stack service details;
 * otherwise it creates a new pool. <br>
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
        builder = OkeNodePoolUpdateDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OkeNodePoolUpdateDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "isVirtualNode",
        "nodePoolName",
        "kubernetesVersion",
        "nodeShape",
        "ocpus",
        "memoryInGBs",
        "imageId",
        "bootVolumeSizeInGBs",
        "size",
        "nodeNsgIds",
        "placementConfigs",
        "podShape",
        "podSubnetIds",
        "podNsgIds",
        "maxPodsPerNode",
        "nodeMetadata",
        "initialVirtualNodeLabels",
        "taints"
    })
    public OkeNodePoolUpdateDetails(
            Boolean isVirtualNode,
            String nodePoolName,
            String kubernetesVersion,
            String nodeShape,
            Double ocpus,
            Double memoryInGBs,
            String imageId,
            Long bootVolumeSizeInGBs,
            Integer size,
            java.util.List<String> nodeNsgIds,
            java.util.List<OkeNodePoolPlacementConfig> placementConfigs,
            String podShape,
            java.util.List<String> podSubnetIds,
            java.util.List<String> podNsgIds,
            Integer maxPodsPerNode,
            java.util.Map<String, String> nodeMetadata,
            java.util.List<InitialVirtualNodeLabels> initialVirtualNodeLabels,
            java.util.List<Taints> taints) {
        super();
        this.isVirtualNode = isVirtualNode;
        this.nodePoolName = nodePoolName;
        this.kubernetesVersion = kubernetesVersion;
        this.nodeShape = nodeShape;
        this.ocpus = ocpus;
        this.memoryInGBs = memoryInGBs;
        this.imageId = imageId;
        this.bootVolumeSizeInGBs = bootVolumeSizeInGBs;
        this.size = size;
        this.nodeNsgIds = nodeNsgIds;
        this.placementConfigs = placementConfigs;
        this.podShape = podShape;
        this.podSubnetIds = podSubnetIds;
        this.podNsgIds = podNsgIds;
        this.maxPodsPerNode = maxPodsPerNode;
        this.nodeMetadata = nodeMetadata;
        this.initialVirtualNodeLabels = initialVirtualNodeLabels;
        this.taints = taints;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Required when nodePoolName does not identify an existing pool. Selects managed (false) or
         * virtual (true) node-pool creation. For an existing node pool, the stored type is
         * authoritative and cannot be changed.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isVirtualNode")
        private Boolean isVirtualNode;

        /**
         * Required when nodePoolName does not identify an existing pool. Selects managed (false) or
         * virtual (true) node-pool creation. For an existing node pool, the stored type is
         * authoritative and cannot be changed.
         *
         * @param isVirtualNode the value to set
         * @return this builder
         */
        public Builder isVirtualNode(Boolean isVirtualNode) {
            this.isVirtualNode = isVirtualNode;
            this.__explicitlySet__.add("isVirtualNode");
            return this;
        }
        /** Name of the OKE node pool to update or create. Must not exceed 32 characters. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePoolName")
        private String nodePoolName;

        /**
         * Name of the OKE node pool to update or create. Must not exceed 32 characters.
         *
         * @param nodePoolName the value to set
         * @return this builder
         */
        public Builder nodePoolName(String nodePoolName) {
            this.nodePoolName = nodePoolName;
            this.__explicitlySet__.add("nodePoolName");
            return this;
        }
        /** Kubernetes version for the OKE node pool. */
        @com.fasterxml.jackson.annotation.JsonProperty("kubernetesVersion")
        private String kubernetesVersion;

        /**
         * Kubernetes version for the OKE node pool.
         *
         * @param kubernetesVersion the value to set
         * @return this builder
         */
        public Builder kubernetesVersion(String kubernetesVersion) {
            this.kubernetesVersion = kubernetesVersion;
            this.__explicitlySet__.add("kubernetesVersion");
            return this;
        }
        /** Shape to use for worker nodes in the node pool. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeShape")
        private String nodeShape;

        /**
         * Shape to use for worker nodes in the node pool.
         *
         * @param nodeShape the value to set
         * @return this builder
         */
        public Builder nodeShape(String nodeShape) {
            this.nodeShape = nodeShape;
            this.__explicitlySet__.add("nodeShape");
            return this;
        }
        /** Number of OCPUs for flexible node shapes. */
        @com.fasterxml.jackson.annotation.JsonProperty("ocpus")
        private Double ocpus;

        /**
         * Number of OCPUs for flexible node shapes.
         *
         * @param ocpus the value to set
         * @return this builder
         */
        public Builder ocpus(Double ocpus) {
            this.ocpus = ocpus;
            this.__explicitlySet__.add("ocpus");
            return this;
        }
        /** Memory in GBs for flexible node shapes. */
        @com.fasterxml.jackson.annotation.JsonProperty("memoryInGBs")
        private Double memoryInGBs;

        /**
         * Memory in GBs for flexible node shapes.
         *
         * @param memoryInGBs the value to set
         * @return this builder
         */
        public Builder memoryInGBs(Double memoryInGBs) {
            this.memoryInGBs = memoryInGBs;
            this.__explicitlySet__.add("memoryInGBs");
            return this;
        }
        /** OCID of the image to use for node pool workers. */
        @com.fasterxml.jackson.annotation.JsonProperty("imageId")
        private String imageId;

        /**
         * OCID of the image to use for node pool workers.
         *
         * @param imageId the value to set
         * @return this builder
         */
        public Builder imageId(String imageId) {
            this.imageId = imageId;
            this.__explicitlySet__.add("imageId");
            return this;
        }
        /** Boot volume size in GBs for worker nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("bootVolumeSizeInGBs")
        private Long bootVolumeSizeInGBs;

        /**
         * Boot volume size in GBs for worker nodes.
         *
         * @param bootVolumeSizeInGBs the value to set
         * @return this builder
         */
        public Builder bootVolumeSizeInGBs(Long bootVolumeSizeInGBs) {
            this.bootVolumeSizeInGBs = bootVolumeSizeInGBs;
            this.__explicitlySet__.add("bootVolumeSizeInGBs");
            return this;
        }
        /** Number of worker nodes in the node pool. */
        @com.fasterxml.jackson.annotation.JsonProperty("size")
        private Integer size;

        /**
         * Number of worker nodes in the node pool.
         *
         * @param size the value to set
         * @return this builder
         */
        public Builder size(Integer size) {
            this.size = size;
            this.__explicitlySet__.add("size");
            return this;
        }
        /** NSG OCIDs to associate with worker nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeNsgIds")
        private java.util.List<String> nodeNsgIds;

        /**
         * NSG OCIDs to associate with worker nodes.
         *
         * @param nodeNsgIds the value to set
         * @return this builder
         */
        public Builder nodeNsgIds(java.util.List<String> nodeNsgIds) {
            this.nodeNsgIds = nodeNsgIds;
            this.__explicitlySet__.add("nodeNsgIds");
            return this;
        }
        /** Placement configuration for worker nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("placementConfigs")
        private java.util.List<OkeNodePoolPlacementConfig> placementConfigs;

        /**
         * Placement configuration for worker nodes.
         *
         * @param placementConfigs the value to set
         * @return this builder
         */
        public Builder placementConfigs(
                java.util.List<OkeNodePoolPlacementConfig> placementConfigs) {
            this.placementConfigs = placementConfigs;
            this.__explicitlySet__.add("placementConfigs");
            return this;
        }
        /** Shape of a virtual node pod */
        @com.fasterxml.jackson.annotation.JsonProperty("podShape")
        private String podShape;

        /**
         * Shape of a virtual node pod
         *
         * @param podShape the value to set
         * @return this builder
         */
        public Builder podShape(String podShape) {
            this.podShape = podShape;
            this.__explicitlySet__.add("podShape");
            return this;
        }
        /** Pod subnet OCIDs used when the cluster uses VCN-native pod networking. */
        @com.fasterxml.jackson.annotation.JsonProperty("podSubnetIds")
        private java.util.List<String> podSubnetIds;

        /**
         * Pod subnet OCIDs used when the cluster uses VCN-native pod networking.
         *
         * @param podSubnetIds the value to set
         * @return this builder
         */
        public Builder podSubnetIds(java.util.List<String> podSubnetIds) {
            this.podSubnetIds = podSubnetIds;
            this.__explicitlySet__.add("podSubnetIds");
            return this;
        }
        /** NSG OCIDs to associate with pods. */
        @com.fasterxml.jackson.annotation.JsonProperty("podNsgIds")
        private java.util.List<String> podNsgIds;

        /**
         * NSG OCIDs to associate with pods.
         *
         * @param podNsgIds the value to set
         * @return this builder
         */
        public Builder podNsgIds(java.util.List<String> podNsgIds) {
            this.podNsgIds = podNsgIds;
            this.__explicitlySet__.add("podNsgIds");
            return this;
        }
        /** Maximum number of pods allowed per worker node. */
        @com.fasterxml.jackson.annotation.JsonProperty("maxPodsPerNode")
        private Integer maxPodsPerNode;

        /**
         * Maximum number of pods allowed per worker node.
         *
         * @param maxPodsPerNode the value to set
         * @return this builder
         */
        public Builder maxPodsPerNode(Integer maxPodsPerNode) {
            this.maxPodsPerNode = maxPodsPerNode;
            this.__explicitlySet__.add("maxPodsPerNode");
            return this;
        }
        /** Metadata to apply to worker nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeMetadata")
        private java.util.Map<String, String> nodeMetadata;

        /**
         * Metadata to apply to worker nodes.
         *
         * @param nodeMetadata the value to set
         * @return this builder
         */
        public Builder nodeMetadata(java.util.Map<String, String> nodeMetadata) {
            this.nodeMetadata = nodeMetadata;
            this.__explicitlySet__.add("nodeMetadata");
            return this;
        }
        /**
         * Initial labels that will be added to the Kubernetes Virtual Node object when it registers
         */
        @com.fasterxml.jackson.annotation.JsonProperty("initialVirtualNodeLabels")
        private java.util.List<InitialVirtualNodeLabels> initialVirtualNodeLabels;

        /**
         * Initial labels that will be added to the Kubernetes Virtual Node object when it registers
         *
         * @param initialVirtualNodeLabels the value to set
         * @return this builder
         */
        public Builder initialVirtualNodeLabels(
                java.util.List<InitialVirtualNodeLabels> initialVirtualNodeLabels) {
            this.initialVirtualNodeLabels = initialVirtualNodeLabels;
            this.__explicitlySet__.add("initialVirtualNodeLabels");
            return this;
        }
        /**
         * Taints will be applied to the Virtual Nodes of this Virtual Node Pool for Kubernetes
         * scheduling.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("taints")
        private java.util.List<Taints> taints;

        /**
         * Taints will be applied to the Virtual Nodes of this Virtual Node Pool for Kubernetes
         * scheduling.
         *
         * @param taints the value to set
         * @return this builder
         */
        public Builder taints(java.util.List<Taints> taints) {
            this.taints = taints;
            this.__explicitlySet__.add("taints");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OkeNodePoolUpdateDetails build() {
            OkeNodePoolUpdateDetails model =
                    new OkeNodePoolUpdateDetails(
                            this.isVirtualNode,
                            this.nodePoolName,
                            this.kubernetesVersion,
                            this.nodeShape,
                            this.ocpus,
                            this.memoryInGBs,
                            this.imageId,
                            this.bootVolumeSizeInGBs,
                            this.size,
                            this.nodeNsgIds,
                            this.placementConfigs,
                            this.podShape,
                            this.podSubnetIds,
                            this.podNsgIds,
                            this.maxPodsPerNode,
                            this.nodeMetadata,
                            this.initialVirtualNodeLabels,
                            this.taints);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OkeNodePoolUpdateDetails model) {
            if (model.wasPropertyExplicitlySet("isVirtualNode")) {
                this.isVirtualNode(model.getIsVirtualNode());
            }
            if (model.wasPropertyExplicitlySet("nodePoolName")) {
                this.nodePoolName(model.getNodePoolName());
            }
            if (model.wasPropertyExplicitlySet("kubernetesVersion")) {
                this.kubernetesVersion(model.getKubernetesVersion());
            }
            if (model.wasPropertyExplicitlySet("nodeShape")) {
                this.nodeShape(model.getNodeShape());
            }
            if (model.wasPropertyExplicitlySet("ocpus")) {
                this.ocpus(model.getOcpus());
            }
            if (model.wasPropertyExplicitlySet("memoryInGBs")) {
                this.memoryInGBs(model.getMemoryInGBs());
            }
            if (model.wasPropertyExplicitlySet("imageId")) {
                this.imageId(model.getImageId());
            }
            if (model.wasPropertyExplicitlySet("bootVolumeSizeInGBs")) {
                this.bootVolumeSizeInGBs(model.getBootVolumeSizeInGBs());
            }
            if (model.wasPropertyExplicitlySet("size")) {
                this.size(model.getSize());
            }
            if (model.wasPropertyExplicitlySet("nodeNsgIds")) {
                this.nodeNsgIds(model.getNodeNsgIds());
            }
            if (model.wasPropertyExplicitlySet("placementConfigs")) {
                this.placementConfigs(model.getPlacementConfigs());
            }
            if (model.wasPropertyExplicitlySet("podShape")) {
                this.podShape(model.getPodShape());
            }
            if (model.wasPropertyExplicitlySet("podSubnetIds")) {
                this.podSubnetIds(model.getPodSubnetIds());
            }
            if (model.wasPropertyExplicitlySet("podNsgIds")) {
                this.podNsgIds(model.getPodNsgIds());
            }
            if (model.wasPropertyExplicitlySet("maxPodsPerNode")) {
                this.maxPodsPerNode(model.getMaxPodsPerNode());
            }
            if (model.wasPropertyExplicitlySet("nodeMetadata")) {
                this.nodeMetadata(model.getNodeMetadata());
            }
            if (model.wasPropertyExplicitlySet("initialVirtualNodeLabels")) {
                this.initialVirtualNodeLabels(model.getInitialVirtualNodeLabels());
            }
            if (model.wasPropertyExplicitlySet("taints")) {
                this.taints(model.getTaints());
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
     * Required when nodePoolName does not identify an existing pool. Selects managed (false) or
     * virtual (true) node-pool creation. For an existing node pool, the stored type is
     * authoritative and cannot be changed.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isVirtualNode")
    private final Boolean isVirtualNode;

    /**
     * Required when nodePoolName does not identify an existing pool. Selects managed (false) or
     * virtual (true) node-pool creation. For an existing node pool, the stored type is
     * authoritative and cannot be changed.
     *
     * @return the value
     */
    public Boolean getIsVirtualNode() {
        return isVirtualNode;
    }

    /** Name of the OKE node pool to update or create. Must not exceed 32 characters. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePoolName")
    private final String nodePoolName;

    /**
     * Name of the OKE node pool to update or create. Must not exceed 32 characters.
     *
     * @return the value
     */
    public String getNodePoolName() {
        return nodePoolName;
    }

    /** Kubernetes version for the OKE node pool. */
    @com.fasterxml.jackson.annotation.JsonProperty("kubernetesVersion")
    private final String kubernetesVersion;

    /**
     * Kubernetes version for the OKE node pool.
     *
     * @return the value
     */
    public String getKubernetesVersion() {
        return kubernetesVersion;
    }

    /** Shape to use for worker nodes in the node pool. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeShape")
    private final String nodeShape;

    /**
     * Shape to use for worker nodes in the node pool.
     *
     * @return the value
     */
    public String getNodeShape() {
        return nodeShape;
    }

    /** Number of OCPUs for flexible node shapes. */
    @com.fasterxml.jackson.annotation.JsonProperty("ocpus")
    private final Double ocpus;

    /**
     * Number of OCPUs for flexible node shapes.
     *
     * @return the value
     */
    public Double getOcpus() {
        return ocpus;
    }

    /** Memory in GBs for flexible node shapes. */
    @com.fasterxml.jackson.annotation.JsonProperty("memoryInGBs")
    private final Double memoryInGBs;

    /**
     * Memory in GBs for flexible node shapes.
     *
     * @return the value
     */
    public Double getMemoryInGBs() {
        return memoryInGBs;
    }

    /** OCID of the image to use for node pool workers. */
    @com.fasterxml.jackson.annotation.JsonProperty("imageId")
    private final String imageId;

    /**
     * OCID of the image to use for node pool workers.
     *
     * @return the value
     */
    public String getImageId() {
        return imageId;
    }

    /** Boot volume size in GBs for worker nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("bootVolumeSizeInGBs")
    private final Long bootVolumeSizeInGBs;

    /**
     * Boot volume size in GBs for worker nodes.
     *
     * @return the value
     */
    public Long getBootVolumeSizeInGBs() {
        return bootVolumeSizeInGBs;
    }

    /** Number of worker nodes in the node pool. */
    @com.fasterxml.jackson.annotation.JsonProperty("size")
    private final Integer size;

    /**
     * Number of worker nodes in the node pool.
     *
     * @return the value
     */
    public Integer getSize() {
        return size;
    }

    /** NSG OCIDs to associate with worker nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeNsgIds")
    private final java.util.List<String> nodeNsgIds;

    /**
     * NSG OCIDs to associate with worker nodes.
     *
     * @return the value
     */
    public java.util.List<String> getNodeNsgIds() {
        return nodeNsgIds;
    }

    /** Placement configuration for worker nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("placementConfigs")
    private final java.util.List<OkeNodePoolPlacementConfig> placementConfigs;

    /**
     * Placement configuration for worker nodes.
     *
     * @return the value
     */
    public java.util.List<OkeNodePoolPlacementConfig> getPlacementConfigs() {
        return placementConfigs;
    }

    /** Shape of a virtual node pod */
    @com.fasterxml.jackson.annotation.JsonProperty("podShape")
    private final String podShape;

    /**
     * Shape of a virtual node pod
     *
     * @return the value
     */
    public String getPodShape() {
        return podShape;
    }

    /** Pod subnet OCIDs used when the cluster uses VCN-native pod networking. */
    @com.fasterxml.jackson.annotation.JsonProperty("podSubnetIds")
    private final java.util.List<String> podSubnetIds;

    /**
     * Pod subnet OCIDs used when the cluster uses VCN-native pod networking.
     *
     * @return the value
     */
    public java.util.List<String> getPodSubnetIds() {
        return podSubnetIds;
    }

    /** NSG OCIDs to associate with pods. */
    @com.fasterxml.jackson.annotation.JsonProperty("podNsgIds")
    private final java.util.List<String> podNsgIds;

    /**
     * NSG OCIDs to associate with pods.
     *
     * @return the value
     */
    public java.util.List<String> getPodNsgIds() {
        return podNsgIds;
    }

    /** Maximum number of pods allowed per worker node. */
    @com.fasterxml.jackson.annotation.JsonProperty("maxPodsPerNode")
    private final Integer maxPodsPerNode;

    /**
     * Maximum number of pods allowed per worker node.
     *
     * @return the value
     */
    public Integer getMaxPodsPerNode() {
        return maxPodsPerNode;
    }

    /** Metadata to apply to worker nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeMetadata")
    private final java.util.Map<String, String> nodeMetadata;

    /**
     * Metadata to apply to worker nodes.
     *
     * @return the value
     */
    public java.util.Map<String, String> getNodeMetadata() {
        return nodeMetadata;
    }

    /** Initial labels that will be added to the Kubernetes Virtual Node object when it registers */
    @com.fasterxml.jackson.annotation.JsonProperty("initialVirtualNodeLabels")
    private final java.util.List<InitialVirtualNodeLabels> initialVirtualNodeLabels;

    /**
     * Initial labels that will be added to the Kubernetes Virtual Node object when it registers
     *
     * @return the value
     */
    public java.util.List<InitialVirtualNodeLabels> getInitialVirtualNodeLabels() {
        return initialVirtualNodeLabels;
    }

    /**
     * Taints will be applied to the Virtual Nodes of this Virtual Node Pool for Kubernetes
     * scheduling.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("taints")
    private final java.util.List<Taints> taints;

    /**
     * Taints will be applied to the Virtual Nodes of this Virtual Node Pool for Kubernetes
     * scheduling.
     *
     * @return the value
     */
    public java.util.List<Taints> getTaints() {
        return taints;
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
        sb.append("OkeNodePoolUpdateDetails(");
        sb.append("super=").append(super.toString());
        sb.append("isVirtualNode=").append(String.valueOf(this.isVirtualNode));
        sb.append(", nodePoolName=").append(String.valueOf(this.nodePoolName));
        sb.append(", kubernetesVersion=").append(String.valueOf(this.kubernetesVersion));
        sb.append(", nodeShape=").append(String.valueOf(this.nodeShape));
        sb.append(", ocpus=").append(String.valueOf(this.ocpus));
        sb.append(", memoryInGBs=").append(String.valueOf(this.memoryInGBs));
        sb.append(", imageId=").append(String.valueOf(this.imageId));
        sb.append(", bootVolumeSizeInGBs=").append(String.valueOf(this.bootVolumeSizeInGBs));
        sb.append(", size=").append(String.valueOf(this.size));
        sb.append(", nodeNsgIds=").append(String.valueOf(this.nodeNsgIds));
        sb.append(", placementConfigs=").append(String.valueOf(this.placementConfigs));
        sb.append(", podShape=").append(String.valueOf(this.podShape));
        sb.append(", podSubnetIds=").append(String.valueOf(this.podSubnetIds));
        sb.append(", podNsgIds=").append(String.valueOf(this.podNsgIds));
        sb.append(", maxPodsPerNode=").append(String.valueOf(this.maxPodsPerNode));
        sb.append(", nodeMetadata=").append(String.valueOf(this.nodeMetadata));
        sb.append(", initialVirtualNodeLabels=")
                .append(String.valueOf(this.initialVirtualNodeLabels));
        sb.append(", taints=").append(String.valueOf(this.taints));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OkeNodePoolUpdateDetails)) {
            return false;
        }

        OkeNodePoolUpdateDetails other = (OkeNodePoolUpdateDetails) o;
        return java.util.Objects.equals(this.isVirtualNode, other.isVirtualNode)
                && java.util.Objects.equals(this.nodePoolName, other.nodePoolName)
                && java.util.Objects.equals(this.kubernetesVersion, other.kubernetesVersion)
                && java.util.Objects.equals(this.nodeShape, other.nodeShape)
                && java.util.Objects.equals(this.ocpus, other.ocpus)
                && java.util.Objects.equals(this.memoryInGBs, other.memoryInGBs)
                && java.util.Objects.equals(this.imageId, other.imageId)
                && java.util.Objects.equals(this.bootVolumeSizeInGBs, other.bootVolumeSizeInGBs)
                && java.util.Objects.equals(this.size, other.size)
                && java.util.Objects.equals(this.nodeNsgIds, other.nodeNsgIds)
                && java.util.Objects.equals(this.placementConfigs, other.placementConfigs)
                && java.util.Objects.equals(this.podShape, other.podShape)
                && java.util.Objects.equals(this.podSubnetIds, other.podSubnetIds)
                && java.util.Objects.equals(this.podNsgIds, other.podNsgIds)
                && java.util.Objects.equals(this.maxPodsPerNode, other.maxPodsPerNode)
                && java.util.Objects.equals(this.nodeMetadata, other.nodeMetadata)
                && java.util.Objects.equals(
                        this.initialVirtualNodeLabels, other.initialVirtualNodeLabels)
                && java.util.Objects.equals(this.taints, other.taints)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.isVirtualNode == null ? 43 : this.isVirtualNode.hashCode());
        result = (result * PRIME) + (this.nodePoolName == null ? 43 : this.nodePoolName.hashCode());
        result =
                (result * PRIME)
                        + (this.kubernetesVersion == null ? 43 : this.kubernetesVersion.hashCode());
        result = (result * PRIME) + (this.nodeShape == null ? 43 : this.nodeShape.hashCode());
        result = (result * PRIME) + (this.ocpus == null ? 43 : this.ocpus.hashCode());
        result = (result * PRIME) + (this.memoryInGBs == null ? 43 : this.memoryInGBs.hashCode());
        result = (result * PRIME) + (this.imageId == null ? 43 : this.imageId.hashCode());
        result =
                (result * PRIME)
                        + (this.bootVolumeSizeInGBs == null
                                ? 43
                                : this.bootVolumeSizeInGBs.hashCode());
        result = (result * PRIME) + (this.size == null ? 43 : this.size.hashCode());
        result = (result * PRIME) + (this.nodeNsgIds == null ? 43 : this.nodeNsgIds.hashCode());
        result =
                (result * PRIME)
                        + (this.placementConfigs == null ? 43 : this.placementConfigs.hashCode());
        result = (result * PRIME) + (this.podShape == null ? 43 : this.podShape.hashCode());
        result = (result * PRIME) + (this.podSubnetIds == null ? 43 : this.podSubnetIds.hashCode());
        result = (result * PRIME) + (this.podNsgIds == null ? 43 : this.podNsgIds.hashCode());
        result =
                (result * PRIME)
                        + (this.maxPodsPerNode == null ? 43 : this.maxPodsPerNode.hashCode());
        result = (result * PRIME) + (this.nodeMetadata == null ? 43 : this.nodeMetadata.hashCode());
        result =
                (result * PRIME)
                        + (this.initialVirtualNodeLabels == null
                                ? 43
                                : this.initialVirtualNodeLabels.hashCode());
        result = (result * PRIME) + (this.taints == null ? 43 : this.taints.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
