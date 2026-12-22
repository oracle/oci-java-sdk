/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details to create a fresh OCI Database with PostgreSql DB System. <br>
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
        builder = PostgreSqlDbSystemDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class PostgreSqlDbSystemDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "dbVersion",
        "shape",
        "configId",
        "instanceOcpuCount",
        "instanceMemorySizeInGBs",
        "iops",
        "nodeCount",
        "nodeDetails",
        "credentials",
        "networkDetails"
    })
    public PostgreSqlDbSystemDetail(
            String instanceId,
            String dbVersion,
            String shape,
            String configId,
            Integer instanceOcpuCount,
            Integer instanceMemorySizeInGBs,
            Long iops,
            Integer nodeCount,
            java.util.List<PostgreSqlNodeDetail> nodeDetails,
            PostgreSqlCredentials credentials,
            PostgreSqlNetworkDetails networkDetails) {
        super();
        this.instanceId = instanceId;
        this.dbVersion = dbVersion;
        this.shape = shape;
        this.configId = configId;
        this.instanceOcpuCount = instanceOcpuCount;
        this.instanceMemorySizeInGBs = instanceMemorySizeInGBs;
        this.iops = iops;
        this.nodeCount = nodeCount;
        this.nodeDetails = nodeDetails;
        this.credentials = credentials;
        this.networkDetails = networkDetails;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Logical identifier of the PostgreSql DB System within the stack. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Logical identifier of the PostgreSql DB System within the stack.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** PostgreSql version supported by OCI in the selected region. */
        @com.fasterxml.jackson.annotation.JsonProperty("dbVersion")
        private String dbVersion;

        /**
         * PostgreSql version supported by OCI in the selected region.
         *
         * @param dbVersion the value to set
         * @return this builder
         */
        public Builder dbVersion(String dbVersion) {
            this.dbVersion = dbVersion;
            this.__explicitlySet__.add("dbVersion");
            return this;
        }
        /** OCI PostgreSql shape returned by the ListShapes operation in the selected region. */
        @com.fasterxml.jackson.annotation.JsonProperty("shape")
        private String shape;

        /**
         * OCI PostgreSql shape returned by the ListShapes operation in the selected region.
         *
         * @param shape the value to set
         * @return this builder
         */
        public Builder shape(String shape) {
            this.shape = shape;
            this.__explicitlySet__.add("shape");
            return this;
        }
        /**
         * OCID of a compatible PostgreSql configuration. OCI applies a compatible default
         * configuration when omitted.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("configId")
        private String configId;

        /**
         * OCID of a compatible PostgreSql configuration. OCI applies a compatible default
         * configuration when omitted.
         *
         * @param configId the value to set
         * @return this builder
         */
        public Builder configId(String configId) {
            this.configId = configId;
            this.__explicitlySet__.add("configId");
            return this;
        }
        /**
         * Number of OCPUs allocated to each node. Required for flexible shapes and not allowed for
         * fixed shapes.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceOcpuCount")
        private Integer instanceOcpuCount;

        /**
         * Number of OCPUs allocated to each node. Required for flexible shapes and not allowed for
         * fixed shapes.
         *
         * @param instanceOcpuCount the value to set
         * @return this builder
         */
        public Builder instanceOcpuCount(Integer instanceOcpuCount) {
            this.instanceOcpuCount = instanceOcpuCount;
            this.__explicitlySet__.add("instanceOcpuCount");
            return this;
        }
        /**
         * Memory in GB allocated to each node. Required for flexible shapes and not allowed for
         * fixed shapes.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceMemorySizeInGBs")
        private Integer instanceMemorySizeInGBs;

        /**
         * Memory in GB allocated to each node. Required for flexible shapes and not allowed for
         * fixed shapes.
         *
         * @param instanceMemorySizeInGBs the value to set
         * @return this builder
         */
        public Builder instanceMemorySizeInGBs(Integer instanceMemorySizeInGBs) {
            this.instanceMemorySizeInGBs = instanceMemorySizeInGBs;
            this.__explicitlySet__.add("instanceMemorySizeInGBs");
            return this;
        }
        /** Storage performance in IOPS. Values of 375000 or greater require at least 16 OCPUs. */
        @com.fasterxml.jackson.annotation.JsonProperty("iops")
        private Long iops;

        /**
         * Storage performance in IOPS. Values of 375000 or greater require at least 16 OCPUs.
         *
         * @param iops the value to set
         * @return this builder
         */
        public Builder iops(Long iops) {
            this.iops = iops;
            this.__explicitlySet__.add("iops");
            return this;
        }
        /** Number of database nodes. One node is primary and additional nodes are read replicas. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
        private Integer nodeCount;

        /**
         * Number of database nodes. One node is primary and additional nodes are read replicas.
         *
         * @param nodeCount the value to set
         * @return this builder
         */
        public Builder nodeCount(Integer nodeCount) {
            this.nodeCount = nodeCount;
            this.__explicitlySet__.add("nodeCount");
            return this;
        }
        /** Optional node details. When provided, the number of entries must match nodeCount. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeDetails")
        private java.util.List<PostgreSqlNodeDetail> nodeDetails;

        /**
         * Optional node details. When provided, the number of entries must match nodeCount.
         *
         * @param nodeDetails the value to set
         * @return this builder
         */
        public Builder nodeDetails(java.util.List<PostgreSqlNodeDetail> nodeDetails) {
            this.nodeDetails = nodeDetails;
            this.__explicitlySet__.add("nodeDetails");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("credentials")
        private PostgreSqlCredentials credentials;

        public Builder credentials(PostgreSqlCredentials credentials) {
            this.credentials = credentials;
            this.__explicitlySet__.add("credentials");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("networkDetails")
        private PostgreSqlNetworkDetails networkDetails;

        public Builder networkDetails(PostgreSqlNetworkDetails networkDetails) {
            this.networkDetails = networkDetails;
            this.__explicitlySet__.add("networkDetails");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public PostgreSqlDbSystemDetail build() {
            PostgreSqlDbSystemDetail model =
                    new PostgreSqlDbSystemDetail(
                            this.instanceId,
                            this.dbVersion,
                            this.shape,
                            this.configId,
                            this.instanceOcpuCount,
                            this.instanceMemorySizeInGBs,
                            this.iops,
                            this.nodeCount,
                            this.nodeDetails,
                            this.credentials,
                            this.networkDetails);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PostgreSqlDbSystemDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("dbVersion")) {
                this.dbVersion(model.getDbVersion());
            }
            if (model.wasPropertyExplicitlySet("shape")) {
                this.shape(model.getShape());
            }
            if (model.wasPropertyExplicitlySet("configId")) {
                this.configId(model.getConfigId());
            }
            if (model.wasPropertyExplicitlySet("instanceOcpuCount")) {
                this.instanceOcpuCount(model.getInstanceOcpuCount());
            }
            if (model.wasPropertyExplicitlySet("instanceMemorySizeInGBs")) {
                this.instanceMemorySizeInGBs(model.getInstanceMemorySizeInGBs());
            }
            if (model.wasPropertyExplicitlySet("iops")) {
                this.iops(model.getIops());
            }
            if (model.wasPropertyExplicitlySet("nodeCount")) {
                this.nodeCount(model.getNodeCount());
            }
            if (model.wasPropertyExplicitlySet("nodeDetails")) {
                this.nodeDetails(model.getNodeDetails());
            }
            if (model.wasPropertyExplicitlySet("credentials")) {
                this.credentials(model.getCredentials());
            }
            if (model.wasPropertyExplicitlySet("networkDetails")) {
                this.networkDetails(model.getNetworkDetails());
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

    /** Logical identifier of the PostgreSql DB System within the stack. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Logical identifier of the PostgreSql DB System within the stack.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** PostgreSql version supported by OCI in the selected region. */
    @com.fasterxml.jackson.annotation.JsonProperty("dbVersion")
    private final String dbVersion;

    /**
     * PostgreSql version supported by OCI in the selected region.
     *
     * @return the value
     */
    public String getDbVersion() {
        return dbVersion;
    }

    /** OCI PostgreSql shape returned by the ListShapes operation in the selected region. */
    @com.fasterxml.jackson.annotation.JsonProperty("shape")
    private final String shape;

    /**
     * OCI PostgreSql shape returned by the ListShapes operation in the selected region.
     *
     * @return the value
     */
    public String getShape() {
        return shape;
    }

    /**
     * OCID of a compatible PostgreSql configuration. OCI applies a compatible default configuration
     * when omitted.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("configId")
    private final String configId;

    /**
     * OCID of a compatible PostgreSql configuration. OCI applies a compatible default configuration
     * when omitted.
     *
     * @return the value
     */
    public String getConfigId() {
        return configId;
    }

    /**
     * Number of OCPUs allocated to each node. Required for flexible shapes and not allowed for
     * fixed shapes.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceOcpuCount")
    private final Integer instanceOcpuCount;

    /**
     * Number of OCPUs allocated to each node. Required for flexible shapes and not allowed for
     * fixed shapes.
     *
     * @return the value
     */
    public Integer getInstanceOcpuCount() {
        return instanceOcpuCount;
    }

    /**
     * Memory in GB allocated to each node. Required for flexible shapes and not allowed for fixed
     * shapes.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceMemorySizeInGBs")
    private final Integer instanceMemorySizeInGBs;

    /**
     * Memory in GB allocated to each node. Required for flexible shapes and not allowed for fixed
     * shapes.
     *
     * @return the value
     */
    public Integer getInstanceMemorySizeInGBs() {
        return instanceMemorySizeInGBs;
    }

    /** Storage performance in IOPS. Values of 375000 or greater require at least 16 OCPUs. */
    @com.fasterxml.jackson.annotation.JsonProperty("iops")
    private final Long iops;

    /**
     * Storage performance in IOPS. Values of 375000 or greater require at least 16 OCPUs.
     *
     * @return the value
     */
    public Long getIops() {
        return iops;
    }

    /** Number of database nodes. One node is primary and additional nodes are read replicas. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeCount")
    private final Integer nodeCount;

    /**
     * Number of database nodes. One node is primary and additional nodes are read replicas.
     *
     * @return the value
     */
    public Integer getNodeCount() {
        return nodeCount;
    }

    /** Optional node details. When provided, the number of entries must match nodeCount. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeDetails")
    private final java.util.List<PostgreSqlNodeDetail> nodeDetails;

    /**
     * Optional node details. When provided, the number of entries must match nodeCount.
     *
     * @return the value
     */
    public java.util.List<PostgreSqlNodeDetail> getNodeDetails() {
        return nodeDetails;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("credentials")
    private final PostgreSqlCredentials credentials;

    public PostgreSqlCredentials getCredentials() {
        return credentials;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("networkDetails")
    private final PostgreSqlNetworkDetails networkDetails;

    public PostgreSqlNetworkDetails getNetworkDetails() {
        return networkDetails;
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
        sb.append("PostgreSqlDbSystemDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", dbVersion=").append(String.valueOf(this.dbVersion));
        sb.append(", shape=").append(String.valueOf(this.shape));
        sb.append(", configId=").append(String.valueOf(this.configId));
        sb.append(", instanceOcpuCount=").append(String.valueOf(this.instanceOcpuCount));
        sb.append(", instanceMemorySizeInGBs=")
                .append(String.valueOf(this.instanceMemorySizeInGBs));
        sb.append(", iops=").append(String.valueOf(this.iops));
        sb.append(", nodeCount=").append(String.valueOf(this.nodeCount));
        sb.append(", nodeDetails=").append(String.valueOf(this.nodeDetails));
        sb.append(", credentials=").append(String.valueOf(this.credentials));
        sb.append(", networkDetails=").append(String.valueOf(this.networkDetails));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PostgreSqlDbSystemDetail)) {
            return false;
        }

        PostgreSqlDbSystemDetail other = (PostgreSqlDbSystemDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.dbVersion, other.dbVersion)
                && java.util.Objects.equals(this.shape, other.shape)
                && java.util.Objects.equals(this.configId, other.configId)
                && java.util.Objects.equals(this.instanceOcpuCount, other.instanceOcpuCount)
                && java.util.Objects.equals(
                        this.instanceMemorySizeInGBs, other.instanceMemorySizeInGBs)
                && java.util.Objects.equals(this.iops, other.iops)
                && java.util.Objects.equals(this.nodeCount, other.nodeCount)
                && java.util.Objects.equals(this.nodeDetails, other.nodeDetails)
                && java.util.Objects.equals(this.credentials, other.credentials)
                && java.util.Objects.equals(this.networkDetails, other.networkDetails)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result = (result * PRIME) + (this.dbVersion == null ? 43 : this.dbVersion.hashCode());
        result = (result * PRIME) + (this.shape == null ? 43 : this.shape.hashCode());
        result = (result * PRIME) + (this.configId == null ? 43 : this.configId.hashCode());
        result =
                (result * PRIME)
                        + (this.instanceOcpuCount == null ? 43 : this.instanceOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.instanceMemorySizeInGBs == null
                                ? 43
                                : this.instanceMemorySizeInGBs.hashCode());
        result = (result * PRIME) + (this.iops == null ? 43 : this.iops.hashCode());
        result = (result * PRIME) + (this.nodeCount == null ? 43 : this.nodeCount.hashCode());
        result = (result * PRIME) + (this.nodeDetails == null ? 43 : this.nodeDetails.hashCode());
        result = (result * PRIME) + (this.credentials == null ? 43 : this.credentials.hashCode());
        result =
                (result * PRIME)
                        + (this.networkDetails == null ? 43 : this.networkDetails.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
