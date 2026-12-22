/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details to update an existing OCI Database with PostgreSql DB System. <br>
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
        builder = PostgreSqlDbSystemUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class PostgreSqlDbSystemUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "shape",
        "instanceOcpuCount",
        "instanceMemorySizeInGBs",
        "iops",
        "networkDetails"
    })
    public PostgreSqlDbSystemUpdateDetail(
            String instanceId,
            String shape,
            Integer instanceOcpuCount,
            Integer instanceMemorySizeInGBs,
            Long iops,
            PostgreSqlNetworkUpdateDetails networkDetails) {
        super();
        this.instanceId = instanceId;
        this.shape = shape;
        this.instanceOcpuCount = instanceOcpuCount;
        this.instanceMemorySizeInGBs = instanceMemorySizeInGBs;
        this.iops = iops;
        this.networkDetails = networkDetails;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Logical identifier of the existing PostgreSql DB System within the stack. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Logical identifier of the existing PostgreSql DB System within the stack.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** New OCI PostgreSql shape. The shape must remain in the existing shape series. */
        @com.fasterxml.jackson.annotation.JsonProperty("shape")
        private String shape;

        /**
         * New OCI PostgreSql shape. The shape must remain in the existing shape series.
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
         * New OCPU count for each node. It is allowed only for flexible shapes, and the resulting
         * compute configuration must be valid.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceOcpuCount")
        private Integer instanceOcpuCount;

        /**
         * New OCPU count for each node. It is allowed only for flexible shapes, and the resulting
         * compute configuration must be valid.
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
         * New memory size in GB for each node. It is allowed only for flexible shapes, and the
         * resulting compute configuration must be valid.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceMemorySizeInGBs")
        private Integer instanceMemorySizeInGBs;

        /**
         * New memory size in GB for each node. It is allowed only for flexible shapes, and the
         * resulting compute configuration must be valid.
         *
         * @param instanceMemorySizeInGBs the value to set
         * @return this builder
         */
        public Builder instanceMemorySizeInGBs(Integer instanceMemorySizeInGBs) {
            this.instanceMemorySizeInGBs = instanceMemorySizeInGBs;
            this.__explicitlySet__.add("instanceMemorySizeInGBs");
            return this;
        }
        /**
         * New storage performance tier in IOPS. Values of 375000 or greater require at least 16
         * effective OCPUs.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("iops")
        private Long iops;

        /**
         * New storage performance tier in IOPS. Values of 375000 or greater require at least 16
         * effective OCPUs.
         *
         * @param iops the value to set
         * @return this builder
         */
        public Builder iops(Long iops) {
            this.iops = iops;
            this.__explicitlySet__.add("iops");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("networkDetails")
        private PostgreSqlNetworkUpdateDetails networkDetails;

        public Builder networkDetails(PostgreSqlNetworkUpdateDetails networkDetails) {
            this.networkDetails = networkDetails;
            this.__explicitlySet__.add("networkDetails");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public PostgreSqlDbSystemUpdateDetail build() {
            PostgreSqlDbSystemUpdateDetail model =
                    new PostgreSqlDbSystemUpdateDetail(
                            this.instanceId,
                            this.shape,
                            this.instanceOcpuCount,
                            this.instanceMemorySizeInGBs,
                            this.iops,
                            this.networkDetails);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PostgreSqlDbSystemUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("shape")) {
                this.shape(model.getShape());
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

    /** Logical identifier of the existing PostgreSql DB System within the stack. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Logical identifier of the existing PostgreSql DB System within the stack.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** New OCI PostgreSql shape. The shape must remain in the existing shape series. */
    @com.fasterxml.jackson.annotation.JsonProperty("shape")
    private final String shape;

    /**
     * New OCI PostgreSql shape. The shape must remain in the existing shape series.
     *
     * @return the value
     */
    public String getShape() {
        return shape;
    }

    /**
     * New OCPU count for each node. It is allowed only for flexible shapes, and the resulting
     * compute configuration must be valid.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceOcpuCount")
    private final Integer instanceOcpuCount;

    /**
     * New OCPU count for each node. It is allowed only for flexible shapes, and the resulting
     * compute configuration must be valid.
     *
     * @return the value
     */
    public Integer getInstanceOcpuCount() {
        return instanceOcpuCount;
    }

    /**
     * New memory size in GB for each node. It is allowed only for flexible shapes, and the
     * resulting compute configuration must be valid.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceMemorySizeInGBs")
    private final Integer instanceMemorySizeInGBs;

    /**
     * New memory size in GB for each node. It is allowed only for flexible shapes, and the
     * resulting compute configuration must be valid.
     *
     * @return the value
     */
    public Integer getInstanceMemorySizeInGBs() {
        return instanceMemorySizeInGBs;
    }

    /**
     * New storage performance tier in IOPS. Values of 375000 or greater require at least 16
     * effective OCPUs.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("iops")
    private final Long iops;

    /**
     * New storage performance tier in IOPS. Values of 375000 or greater require at least 16
     * effective OCPUs.
     *
     * @return the value
     */
    public Long getIops() {
        return iops;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("networkDetails")
    private final PostgreSqlNetworkUpdateDetails networkDetails;

    public PostgreSqlNetworkUpdateDetails getNetworkDetails() {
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
        sb.append("PostgreSqlDbSystemUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", shape=").append(String.valueOf(this.shape));
        sb.append(", instanceOcpuCount=").append(String.valueOf(this.instanceOcpuCount));
        sb.append(", instanceMemorySizeInGBs=")
                .append(String.valueOf(this.instanceMemorySizeInGBs));
        sb.append(", iops=").append(String.valueOf(this.iops));
        sb.append(", networkDetails=").append(String.valueOf(this.networkDetails));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PostgreSqlDbSystemUpdateDetail)) {
            return false;
        }

        PostgreSqlDbSystemUpdateDetail other = (PostgreSqlDbSystemUpdateDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.shape, other.shape)
                && java.util.Objects.equals(this.instanceOcpuCount, other.instanceOcpuCount)
                && java.util.Objects.equals(
                        this.instanceMemorySizeInGBs, other.instanceMemorySizeInGBs)
                && java.util.Objects.equals(this.iops, other.iops)
                && java.util.Objects.equals(this.networkDetails, other.networkDetails)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result = (result * PRIME) + (this.shape == null ? 43 : this.shape.hashCode());
        result =
                (result * PRIME)
                        + (this.instanceOcpuCount == null ? 43 : this.instanceOcpuCount.hashCode());
        result =
                (result * PRIME)
                        + (this.instanceMemorySizeInGBs == null
                                ? 43
                                : this.instanceMemorySizeInGBs.hashCode());
        result = (result * PRIME) + (this.iops == null ? 43 : this.iops.hashCode());
        result =
                (result * PRIME)
                        + (this.networkDetails == null ? 43 : this.networkDetails.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
