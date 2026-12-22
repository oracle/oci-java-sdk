/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * OCI Cache Cluster definition. <br>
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
        builder = CacheClusterDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CacheClusterDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "softwareVersion",
        "clusterMode",
        "shardCount",
        "nodeCount",
        "nodeMemoryInGBs",
        "subnetId",
        "nsgIds",
        "configSetId",
        "configSetDetail",
        "difDependencies"
    })
    public CacheClusterDetail(
            String instanceId,
            String softwareVersion,
            CacheClusterMode clusterMode,
            Integer shardCount,
            Integer nodeCount,
            Float nodeMemoryInGBs,
            String subnetId,
            java.util.List<String> nsgIds,
            String configSetId,
            java.util.List<CacheConfigSetDetail> configSetDetail,
            java.util.List<DifDependencyDetails> difDependencies) {
        super();
        this.instanceId = instanceId;
        this.softwareVersion = softwareVersion;
        this.clusterMode = clusterMode;
        this.shardCount = shardCount;
        this.nodeCount = nodeCount;
        this.nodeMemoryInGBs = nodeMemoryInGBs;
        this.subnetId = subnetId;
        this.nsgIds = nsgIds;
        this.configSetId = configSetId;
        this.configSetDetail = configSetDetail;
        this.difDependencies = difDependencies;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Identifier for the OCI Cache Cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Identifier for the OCI Cache Cluster.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** OCI Cache software version. */
        @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
        private String softwareVersion;

        /**
         * OCI Cache software version.
         *
         * @param softwareVersion the value to set
         * @return this builder
         */
        public Builder softwareVersion(String softwareVersion) {
            this.softwareVersion = softwareVersion;
            this.__explicitlySet__.add("softwareVersion");
            return this;
        }
        /** OCI Cache cluster topology mode. */
        @com.fasterxml.jackson.annotation.JsonProperty("clusterMode")
        private CacheClusterMode clusterMode;

        /**
         * OCI Cache cluster topology mode.
         *
         * @param clusterMode the value to set
         * @return this builder
         */
        public Builder clusterMode(CacheClusterMode clusterMode) {
            this.clusterMode = clusterMode;
            this.__explicitlySet__.add("clusterMode");
            return this;
        }
        /** Required for SHARDED Cluster mode and not allowed for NONSHARDED Cluster mode. */
        @com.fasterxml.jackson.annotation.JsonProperty("shardCount")
        private Integer shardCount;

        /**
         * Required for SHARDED Cluster mode and not allowed for NONSHARDED Cluster mode.
         *
         * @param shardCount the value to set
         * @return this builder
         */
        public Builder shardCount(Integer shardCount) {
            this.shardCount = shardCount;
            this.__explicitlySet__.add("shardCount");
            return this;
        }
        /** Number of nodes per shard or Cluster, depending on clusterMode. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
        private Integer nodeCount;

        /**
         * Number of nodes per shard or Cluster, depending on clusterMode.
         *
         * @param nodeCount the value to set
         * @return this builder
         */
        public Builder nodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            this.__explicitlySet__.add("nodeCount");
            return this;
        }
        /** Memory in GB available to each node. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeMemoryInGBs")
        private Float nodeMemoryInGBs;

        /**
         * Memory in GB available to each node.
         *
         * @param nodeMemoryInGBs the value to set
         * @return this builder
         */
        public Builder nodeMemoryInGBs(Float nodeMemoryInGBs) {
            this.nodeMemoryInGBs = nodeMemoryInGBs;
            this.__explicitlySet__.add("nodeMemoryInGBs");
            return this;
        }
        /** OCID of the subnet for OCI Cache Cluster nodes. */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
        private String subnetId;

        /**
         * OCID of the subnet for OCI Cache Cluster nodes.
         *
         * @param subnetId the value to set
         * @return this builder
         */
        public Builder subnetId(String subnetId) {
            this.subnetId = subnetId;
            this.__explicitlySet__.add("subnetId");
            return this;
        }
        /** Optional network security group OCIDs for the Cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
        private java.util.List<String> nsgIds;

        /**
         * Optional network security group OCIDs for the Cluster.
         *
         * @param nsgIds the value to set
         * @return this builder
         */
        public Builder nsgIds(java.util.List<String> nsgIds) {
            this.nsgIds = nsgIds;
            this.__explicitlySet__.add("nsgIds");
            return this;
        }
        /**
         * Existing OCI Cache Config Set OCID. Only one of configSetId and configSetDetail can be
         * provided.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("configSetId")
        private String configSetId;

        /**
         * Existing OCI Cache Config Set OCID. Only one of configSetId and configSetDetail can be
         * provided.
         *
         * @param configSetId the value to set
         * @return this builder
         */
        public Builder configSetId(String configSetId) {
            this.configSetId = configSetId;
            this.__explicitlySet__.add("configSetId");
            return this;
        }
        /**
         * Inline Config Set parameter values. Only one of configSetId and configSetDetail can be
         * provided.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("configSetDetail")
        private java.util.List<CacheConfigSetDetail> configSetDetail;

        /**
         * Inline Config Set parameter values. Only one of configSetId and configSetDetail can be
         * provided.
         *
         * @param configSetDetail the value to set
         * @return this builder
         */
        public Builder configSetDetail(java.util.List<CacheConfigSetDetail> configSetDetail) {
            this.configSetDetail = configSetDetail;
            this.__explicitlySet__.add("configSetDetail");
            return this;
        }
        /** Cache users to attach to this Cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("difDependencies")
        private java.util.List<DifDependencyDetails> difDependencies;

        /**
         * Cache users to attach to this Cluster.
         *
         * @param difDependencies the value to set
         * @return this builder
         */
        public Builder difDependencies(java.util.List<DifDependencyDetails> difDependencies) {
            this.difDependencies = difDependencies;
            this.__explicitlySet__.add("difDependencies");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public CacheClusterDetail build() {
            CacheClusterDetail model =
                    new CacheClusterDetail(
                            this.instanceId,
                            this.softwareVersion,
                            this.clusterMode,
                            this.shardCount,
                            this.nodeCount,
                            this.nodeMemoryInGBs,
                            this.subnetId,
                            this.nsgIds,
                            this.configSetId,
                            this.configSetDetail,
                            this.difDependencies);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CacheClusterDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("softwareVersion")) {
                this.softwareVersion(model.getSoftwareVersion());
            }
            if (model.wasPropertyExplicitlySet("clusterMode")) {
                this.clusterMode(model.getClusterMode());
            }
            if (model.wasPropertyExplicitlySet("shardCount")) {
                this.shardCount(model.getShardCount());
            }
            if (model.wasPropertyExplicitlySet("nodeCount")) {
                this.nodeCount(model.getNodeCount());
            }
            if (model.wasPropertyExplicitlySet("nodeMemoryInGBs")) {
                this.nodeMemoryInGBs(model.getNodeMemoryInGBs());
            }
            if (model.wasPropertyExplicitlySet("subnetId")) {
                this.subnetId(model.getSubnetId());
            }
            if (model.wasPropertyExplicitlySet("nsgIds")) {
                this.nsgIds(model.getNsgIds());
            }
            if (model.wasPropertyExplicitlySet("configSetId")) {
                this.configSetId(model.getConfigSetId());
            }
            if (model.wasPropertyExplicitlySet("configSetDetail")) {
                this.configSetDetail(model.getConfigSetDetail());
            }
            if (model.wasPropertyExplicitlySet("difDependencies")) {
                this.difDependencies(model.getDifDependencies());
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

    /** Identifier for the OCI Cache Cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Identifier for the OCI Cache Cluster.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** OCI Cache software version. */
    @com.fasterxml.jackson.annotation.JsonProperty("softwareVersion")
    private final String softwareVersion;

    /**
     * OCI Cache software version.
     *
     * @return the value
     */
    public String getSoftwareVersion() {
        return softwareVersion;
    }

    /** OCI Cache cluster topology mode. */
    @com.fasterxml.jackson.annotation.JsonProperty("clusterMode")
    private final CacheClusterMode clusterMode;

    /**
     * OCI Cache cluster topology mode.
     *
     * @return the value
     */
    public CacheClusterMode getClusterMode() {
        return clusterMode;
    }

    /** Required for SHARDED Cluster mode and not allowed for NONSHARDED Cluster mode. */
    @com.fasterxml.jackson.annotation.JsonProperty("shardCount")
    private final Integer shardCount;

    /**
     * Required for SHARDED Cluster mode and not allowed for NONSHARDED Cluster mode.
     *
     * @return the value
     */
    public Integer getShardCount() {
        return shardCount;
    }

    /** Number of nodes per shard or Cluster, depending on clusterMode. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
    private final Integer nodeCount;

    /**
     * Number of nodes per shard or Cluster, depending on clusterMode.
     *
     * @return the value
     */
    public Integer getNodeCount() {
        return nodeCount;
    }

    /** Memory in GB available to each node. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeMemoryInGBs")
    private final Float nodeMemoryInGBs;

    /**
     * Memory in GB available to each node.
     *
     * @return the value
     */
    public Float getNodeMemoryInGBs() {
        return nodeMemoryInGBs;
    }

    /** OCID of the subnet for OCI Cache Cluster nodes. */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetId")
    private final String subnetId;

    /**
     * OCID of the subnet for OCI Cache Cluster nodes.
     *
     * @return the value
     */
    public String getSubnetId() {
        return subnetId;
    }

    /** Optional network security group OCIDs for the Cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
    private final java.util.List<String> nsgIds;

    /**
     * Optional network security group OCIDs for the Cluster.
     *
     * @return the value
     */
    public java.util.List<String> getNsgIds() {
        return nsgIds;
    }

    /**
     * Existing OCI Cache Config Set OCID. Only one of configSetId and configSetDetail can be
     * provided.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("configSetId")
    private final String configSetId;

    /**
     * Existing OCI Cache Config Set OCID. Only one of configSetId and configSetDetail can be
     * provided.
     *
     * @return the value
     */
    public String getConfigSetId() {
        return configSetId;
    }

    /**
     * Inline Config Set parameter values. Only one of configSetId and configSetDetail can be
     * provided.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("configSetDetail")
    private final java.util.List<CacheConfigSetDetail> configSetDetail;

    /**
     * Inline Config Set parameter values. Only one of configSetId and configSetDetail can be
     * provided.
     *
     * @return the value
     */
    public java.util.List<CacheConfigSetDetail> getConfigSetDetail() {
        return configSetDetail;
    }

    /** Cache users to attach to this Cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("difDependencies")
    private final java.util.List<DifDependencyDetails> difDependencies;

    /**
     * Cache users to attach to this Cluster.
     *
     * @return the value
     */
    public java.util.List<DifDependencyDetails> getDifDependencies() {
        return difDependencies;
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
        sb.append("CacheClusterDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", softwareVersion=").append(String.valueOf(this.softwareVersion));
        sb.append(", clusterMode=").append(String.valueOf(this.clusterMode));
        sb.append(", shardCount=").append(String.valueOf(this.shardCount));
        sb.append(", nodeCount=").append(String.valueOf(this.nodeCount));
        sb.append(", nodeMemoryInGBs=").append(String.valueOf(this.nodeMemoryInGBs));
        sb.append(", subnetId=").append(String.valueOf(this.subnetId));
        sb.append(", nsgIds=").append(String.valueOf(this.nsgIds));
        sb.append(", configSetId=").append(String.valueOf(this.configSetId));
        sb.append(", configSetDetail=").append(String.valueOf(this.configSetDetail));
        sb.append(", difDependencies=").append(String.valueOf(this.difDependencies));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CacheClusterDetail)) {
            return false;
        }

        CacheClusterDetail other = (CacheClusterDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.softwareVersion, other.softwareVersion)
                && java.util.Objects.equals(this.clusterMode, other.clusterMode)
                && java.util.Objects.equals(this.shardCount, other.shardCount)
                && java.util.Objects.equals(this.nodeCount, other.nodeCount)
                && java.util.Objects.equals(this.nodeMemoryInGBs, other.nodeMemoryInGBs)
                && java.util.Objects.equals(this.subnetId, other.subnetId)
                && java.util.Objects.equals(this.nsgIds, other.nsgIds)
                && java.util.Objects.equals(this.configSetId, other.configSetId)
                && java.util.Objects.equals(this.configSetDetail, other.configSetDetail)
                && java.util.Objects.equals(this.difDependencies, other.difDependencies)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.softwareVersion == null ? 43 : this.softwareVersion.hashCode());
        result = (result * PRIME) + (this.clusterMode == null ? 43 : this.clusterMode.hashCode());
        result = (result * PRIME) + (this.shardCount == null ? 43 : this.shardCount.hashCode());
        result = (result * PRIME) + (this.nodeCount == null ? 43 : this.nodeCount.hashCode());
        result =
                (result * PRIME)
                        + (this.nodeMemoryInGBs == null ? 43 : this.nodeMemoryInGBs.hashCode());
        result = (result * PRIME) + (this.subnetId == null ? 43 : this.subnetId.hashCode());
        result = (result * PRIME) + (this.nsgIds == null ? 43 : this.nsgIds.hashCode());
        result = (result * PRIME) + (this.configSetId == null ? 43 : this.configSetId.hashCode());
        result =
                (result * PRIME)
                        + (this.configSetDetail == null ? 43 : this.configSetDetail.hashCode());
        result =
                (result * PRIME)
                        + (this.difDependencies == null ? 43 : this.difDependencies.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
