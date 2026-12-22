/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details about a provisioned OKE node pool. <br>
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
        builder = OkeNodePoolAdditionalDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OkeNodePoolAdditionalDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"nodePoolName", "nodePoolId", "type"})
    public OkeNodePoolAdditionalDetails(String nodePoolName, String nodePoolId, String type) {
        super();
        this.nodePoolName = nodePoolName;
        this.nodePoolId = nodePoolId;
        this.type = type;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Name of the OKE node pool. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePoolName")
        private String nodePoolName;

        /**
         * Name of the OKE node pool.
         *
         * @param nodePoolName the value to set
         * @return this builder
         */
        public Builder nodePoolName(String nodePoolName) {
            this.nodePoolName = nodePoolName;
            this.__explicitlySet__.add("nodePoolName");
            return this;
        }
        /** OCID of the OKE node pool. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodePoolId")
        private String nodePoolId;

        /**
         * OCID of the OKE node pool.
         *
         * @param nodePoolId the value to set
         * @return this builder
         */
        public Builder nodePoolId(String nodePoolId) {
            this.nodePoolId = nodePoolId;
            this.__explicitlySet__.add("nodePoolId");
            return this;
        }
        /** Type of node pool created. */
        @com.fasterxml.jackson.annotation.JsonProperty("type")
        private String type;

        /**
         * Type of node pool created.
         *
         * @param type the value to set
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            this.__explicitlySet__.add("type");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OkeNodePoolAdditionalDetails build() {
            OkeNodePoolAdditionalDetails model =
                    new OkeNodePoolAdditionalDetails(this.nodePoolName, this.nodePoolId, this.type);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OkeNodePoolAdditionalDetails model) {
            if (model.wasPropertyExplicitlySet("nodePoolName")) {
                this.nodePoolName(model.getNodePoolName());
            }
            if (model.wasPropertyExplicitlySet("nodePoolId")) {
                this.nodePoolId(model.getNodePoolId());
            }
            if (model.wasPropertyExplicitlySet("type")) {
                this.type(model.getType());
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

    /** Name of the OKE node pool. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePoolName")
    private final String nodePoolName;

    /**
     * Name of the OKE node pool.
     *
     * @return the value
     */
    public String getNodePoolName() {
        return nodePoolName;
    }

    /** OCID of the OKE node pool. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodePoolId")
    private final String nodePoolId;

    /**
     * OCID of the OKE node pool.
     *
     * @return the value
     */
    public String getNodePoolId() {
        return nodePoolId;
    }

    /** Type of node pool created. */
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final String type;

    /**
     * Type of node pool created.
     *
     * @return the value
     */
    public String getType() {
        return type;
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
        sb.append("OkeNodePoolAdditionalDetails(");
        sb.append("super=").append(super.toString());
        sb.append("nodePoolName=").append(String.valueOf(this.nodePoolName));
        sb.append(", nodePoolId=").append(String.valueOf(this.nodePoolId));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OkeNodePoolAdditionalDetails)) {
            return false;
        }

        OkeNodePoolAdditionalDetails other = (OkeNodePoolAdditionalDetails) o;
        return java.util.Objects.equals(this.nodePoolName, other.nodePoolName)
                && java.util.Objects.equals(this.nodePoolId, other.nodePoolId)
                && java.util.Objects.equals(this.type, other.type)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.nodePoolName == null ? 43 : this.nodePoolName.hashCode());
        result = (result * PRIME) + (this.nodePoolId == null ? 43 : this.nodePoolId.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
