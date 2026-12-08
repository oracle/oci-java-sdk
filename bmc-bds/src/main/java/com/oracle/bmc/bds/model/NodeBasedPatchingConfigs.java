/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.bds.model;

/**
 * This patching configuration will patch the nodes identified by the specified OCIDs. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20190531")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = NodeBasedPatchingConfigs.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "patchingConfigStrategy")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class NodeBasedPatchingConfigs extends PatchingConfigs {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** A list of OCIDs identifying the nodes to be OS patched. */
        @com.fasterxml.jackson.annotation.JsonProperty("nodeIds")
        private java.util.List<String> nodeIds;

        /**
         * A list of OCIDs identifying the nodes to be OS patched.
         *
         * @param nodeIds the value to set
         * @return this builder
         */
        public Builder nodeIds(java.util.List<String> nodeIds) {
            this.nodeIds = nodeIds;
            this.__explicitlySet__.add("nodeIds");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public NodeBasedPatchingConfigs build() {
            NodeBasedPatchingConfigs model = new NodeBasedPatchingConfigs(this.nodeIds);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NodeBasedPatchingConfigs model) {
            if (model.wasPropertyExplicitlySet("nodeIds")) {
                this.nodeIds(model.getNodeIds());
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

    @Deprecated
    public NodeBasedPatchingConfigs(java.util.List<String> nodeIds) {
        super();
        this.nodeIds = nodeIds;
    }

    /** A list of OCIDs identifying the nodes to be OS patched. */
    @com.fasterxml.jackson.annotation.JsonProperty("nodeIds")
    private final java.util.List<String> nodeIds;

    /**
     * A list of OCIDs identifying the nodes to be OS patched.
     *
     * @return the value
     */
    public java.util.List<String> getNodeIds() {
        return nodeIds;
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
        sb.append("NodeBasedPatchingConfigs(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", nodeIds=").append(String.valueOf(this.nodeIds));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NodeBasedPatchingConfigs)) {
            return false;
        }

        NodeBasedPatchingConfigs other = (NodeBasedPatchingConfigs) o;
        return java.util.Objects.equals(this.nodeIds, other.nodeIds) && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.nodeIds == null ? 43 : this.nodeIds.hashCode());
        return result;
    }
}
