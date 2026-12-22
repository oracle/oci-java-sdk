/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details to update an OpenSearch cluster. <br>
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
        builder = OpenSearchUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OpenSearchUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "dataNode",
        "masterNode",
        "dashboardNode",
        "masterSecretId",
        "version"
    })
    public OpenSearchUpdateDetail(
            String instanceId,
            OpenSearchUpdateDataNode dataNode,
            OpenSearchUpdateMasterNode masterNode,
            OpenSearchUpdateDashboardNode dashboardNode,
            String masterSecretId,
            String version) {
        super();
        this.instanceId = instanceId;
        this.dataNode = dataNode;
        this.masterNode = masterNode;
        this.dashboardNode = dashboardNode;
        this.masterSecretId = masterSecretId;
        this.version = version;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Identifier for the OpenSearch cluster to be provisioned. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Identifier for the OpenSearch cluster to be provisioned.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("dataNode")
        private OpenSearchUpdateDataNode dataNode;

        public Builder dataNode(OpenSearchUpdateDataNode dataNode) {
            this.dataNode = dataNode;
            this.__explicitlySet__.add("dataNode");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("masterNode")
        private OpenSearchUpdateMasterNode masterNode;

        public Builder masterNode(OpenSearchUpdateMasterNode masterNode) {
            this.masterNode = masterNode;
            this.__explicitlySet__.add("masterNode");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("dashboardNode")
        private OpenSearchUpdateDashboardNode dashboardNode;

        public Builder dashboardNode(OpenSearchUpdateDashboardNode dashboardNode) {
            this.dashboardNode = dashboardNode;
            this.__explicitlySet__.add("dashboardNode");
            return this;
        }
        /** OCID of the secret containing the OpenSearch master user credentials. */
        @com.fasterxml.jackson.annotation.JsonProperty("masterSecretId")
        private String masterSecretId;

        /**
         * OCID of the secret containing the OpenSearch master user credentials.
         *
         * @param masterSecretId the value to set
         * @return this builder
         */
        public Builder masterSecretId(String masterSecretId) {
            this.masterSecretId = masterSecretId;
            this.__explicitlySet__.add("masterSecretId");
            return this;
        }
        /** OpenSearch version to deploy. */
        @com.fasterxml.jackson.annotation.JsonProperty("version")
        private String version;

        /**
         * OpenSearch version to deploy.
         *
         * @param version the value to set
         * @return this builder
         */
        public Builder version(String version) {
            this.version = version;
            this.__explicitlySet__.add("version");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OpenSearchUpdateDetail build() {
            OpenSearchUpdateDetail model =
                    new OpenSearchUpdateDetail(
                            this.instanceId,
                            this.dataNode,
                            this.masterNode,
                            this.dashboardNode,
                            this.masterSecretId,
                            this.version);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OpenSearchUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("dataNode")) {
                this.dataNode(model.getDataNode());
            }
            if (model.wasPropertyExplicitlySet("masterNode")) {
                this.masterNode(model.getMasterNode());
            }
            if (model.wasPropertyExplicitlySet("dashboardNode")) {
                this.dashboardNode(model.getDashboardNode());
            }
            if (model.wasPropertyExplicitlySet("masterSecretId")) {
                this.masterSecretId(model.getMasterSecretId());
            }
            if (model.wasPropertyExplicitlySet("version")) {
                this.version(model.getVersion());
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

    /** Identifier for the OpenSearch cluster to be provisioned. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Identifier for the OpenSearch cluster to be provisioned.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("dataNode")
    private final OpenSearchUpdateDataNode dataNode;

    public OpenSearchUpdateDataNode getDataNode() {
        return dataNode;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("masterNode")
    private final OpenSearchUpdateMasterNode masterNode;

    public OpenSearchUpdateMasterNode getMasterNode() {
        return masterNode;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("dashboardNode")
    private final OpenSearchUpdateDashboardNode dashboardNode;

    public OpenSearchUpdateDashboardNode getDashboardNode() {
        return dashboardNode;
    }

    /** OCID of the secret containing the OpenSearch master user credentials. */
    @com.fasterxml.jackson.annotation.JsonProperty("masterSecretId")
    private final String masterSecretId;

    /**
     * OCID of the secret containing the OpenSearch master user credentials.
     *
     * @return the value
     */
    public String getMasterSecretId() {
        return masterSecretId;
    }

    /** OpenSearch version to deploy. */
    @com.fasterxml.jackson.annotation.JsonProperty("version")
    private final String version;

    /**
     * OpenSearch version to deploy.
     *
     * @return the value
     */
    public String getVersion() {
        return version;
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
        sb.append("OpenSearchUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", dataNode=").append(String.valueOf(this.dataNode));
        sb.append(", masterNode=").append(String.valueOf(this.masterNode));
        sb.append(", dashboardNode=").append(String.valueOf(this.dashboardNode));
        sb.append(", masterSecretId=").append(String.valueOf(this.masterSecretId));
        sb.append(", version=").append(String.valueOf(this.version));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OpenSearchUpdateDetail)) {
            return false;
        }

        OpenSearchUpdateDetail other = (OpenSearchUpdateDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.dataNode, other.dataNode)
                && java.util.Objects.equals(this.masterNode, other.masterNode)
                && java.util.Objects.equals(this.dashboardNode, other.dashboardNode)
                && java.util.Objects.equals(this.masterSecretId, other.masterSecretId)
                && java.util.Objects.equals(this.version, other.version)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result = (result * PRIME) + (this.dataNode == null ? 43 : this.dataNode.hashCode());
        result = (result * PRIME) + (this.masterNode == null ? 43 : this.masterNode.hashCode());
        result =
                (result * PRIME)
                        + (this.dashboardNode == null ? 43 : this.dashboardNode.hashCode());
        result =
                (result * PRIME)
                        + (this.masterSecretId == null ? 43 : this.masterSecretId.hashCode());
        result = (result * PRIME) + (this.version == null ? 43 : this.version.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
