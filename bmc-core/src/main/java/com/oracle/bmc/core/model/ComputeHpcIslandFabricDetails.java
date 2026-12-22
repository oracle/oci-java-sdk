/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.core.model;

/**
 * RDMA fabric configuration for a compute HPC island. When fabric details are enabled, the response
 * includes this object even if all attributes are unknown. Each unknown attribute is returned as
 * null. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20160918")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ComputeHpcIslandFabricDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ComputeHpcIslandFabricDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"fabricType", "isIpv6Enabled", "planes"})
    public ComputeHpcIslandFabricDetails(String fabricType, Boolean isIpv6Enabled, Integer planes) {
        super();
        this.fabricType = fabricType;
        this.isIpv6Enabled = isIpv6Enabled;
        this.planes = planes;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The RDMA fabric type. Example: {@code GFAB}. */
        @com.fasterxml.jackson.annotation.JsonProperty("fabricType")
        private String fabricType;

        /**
         * The RDMA fabric type. Example: {@code GFAB}.
         *
         * @param fabricType the value to set
         * @return this builder
         */
        public Builder fabricType(String fabricType) {
            this.fabricType = fabricType;
            this.__explicitlySet__.add("fabricType");
            return this;
        }
        /** Whether the RDMA fabric uses IPv6. VNIC addressing is configured separately. */
        @com.fasterxml.jackson.annotation.JsonProperty("isIpv6Enabled")
        private Boolean isIpv6Enabled;

        /**
         * Whether the RDMA fabric uses IPv6. VNIC addressing is configured separately.
         *
         * @param isIpv6Enabled the value to set
         * @return this builder
         */
        public Builder isIpv6Enabled(Boolean isIpv6Enabled) {
            this.isIpv6Enabled = isIpv6Enabled;
            this.__explicitlySet__.add("isIpv6Enabled");
            return this;
        }
        /** The number of RDMA fabric planes. Zero indicates a fabric without multiple planes. */
        @com.fasterxml.jackson.annotation.JsonProperty("planes")
        private Integer planes;

        /**
         * The number of RDMA fabric planes. Zero indicates a fabric without multiple planes.
         *
         * @param planes the value to set
         * @return this builder
         */
        public Builder planes(Integer planes) {
            this.planes = planes;
            this.__explicitlySet__.add("planes");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ComputeHpcIslandFabricDetails build() {
            ComputeHpcIslandFabricDetails model =
                    new ComputeHpcIslandFabricDetails(
                            this.fabricType, this.isIpv6Enabled, this.planes);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ComputeHpcIslandFabricDetails model) {
            if (model.wasPropertyExplicitlySet("fabricType")) {
                this.fabricType(model.getFabricType());
            }
            if (model.wasPropertyExplicitlySet("isIpv6Enabled")) {
                this.isIpv6Enabled(model.getIsIpv6Enabled());
            }
            if (model.wasPropertyExplicitlySet("planes")) {
                this.planes(model.getPlanes());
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

    /** The RDMA fabric type. Example: {@code GFAB}. */
    @com.fasterxml.jackson.annotation.JsonProperty("fabricType")
    private final String fabricType;

    /**
     * The RDMA fabric type. Example: {@code GFAB}.
     *
     * @return the value
     */
    public String getFabricType() {
        return fabricType;
    }

    /** Whether the RDMA fabric uses IPv6. VNIC addressing is configured separately. */
    @com.fasterxml.jackson.annotation.JsonProperty("isIpv6Enabled")
    private final Boolean isIpv6Enabled;

    /**
     * Whether the RDMA fabric uses IPv6. VNIC addressing is configured separately.
     *
     * @return the value
     */
    public Boolean getIsIpv6Enabled() {
        return isIpv6Enabled;
    }

    /** The number of RDMA fabric planes. Zero indicates a fabric without multiple planes. */
    @com.fasterxml.jackson.annotation.JsonProperty("planes")
    private final Integer planes;

    /**
     * The number of RDMA fabric planes. Zero indicates a fabric without multiple planes.
     *
     * @return the value
     */
    public Integer getPlanes() {
        return planes;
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
        sb.append("ComputeHpcIslandFabricDetails(");
        sb.append("super=").append(super.toString());
        sb.append("fabricType=").append(String.valueOf(this.fabricType));
        sb.append(", isIpv6Enabled=").append(String.valueOf(this.isIpv6Enabled));
        sb.append(", planes=").append(String.valueOf(this.planes));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ComputeHpcIslandFabricDetails)) {
            return false;
        }

        ComputeHpcIslandFabricDetails other = (ComputeHpcIslandFabricDetails) o;
        return java.util.Objects.equals(this.fabricType, other.fabricType)
                && java.util.Objects.equals(this.isIpv6Enabled, other.isIpv6Enabled)
                && java.util.Objects.equals(this.planes, other.planes)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.fabricType == null ? 43 : this.fabricType.hashCode());
        result =
                (result * PRIME)
                        + (this.isIpv6Enabled == null ? 43 : this.isIpv6Enabled.hashCode());
        result = (result * PRIME) + (this.planes == null ? 43 : this.planes.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
