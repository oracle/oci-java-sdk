/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * The client-side inbound networking configuration to update for the Hosted Application. <br>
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
        builder = EnterpriseAiInboundNetworkingConfigUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiInboundNetworkingConfigUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"endpointMode", "privateEndpointId"})
    public EnterpriseAiInboundNetworkingConfigUpdateDetail(
            EndpointMode endpointMode, String privateEndpointId) {
        super();
        this.endpointMode = endpointMode;
        this.privateEndpointId = privateEndpointId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Inbounding from public or private endpoint. */
        @com.fasterxml.jackson.annotation.JsonProperty("endpointMode")
        private EndpointMode endpointMode;

        /**
         * Inbounding from public or private endpoint.
         *
         * @param endpointMode the value to set
         * @return this builder
         */
        public Builder endpointMode(EndpointMode endpointMode) {
            this.endpointMode = endpointMode;
            this.__explicitlySet__.add("endpointMode");
            return this;
        }
        /** The OCID of Private Endpoint when endpointMode=Private. */
        @com.fasterxml.jackson.annotation.JsonProperty("privateEndpointId")
        private String privateEndpointId;

        /**
         * The OCID of Private Endpoint when endpointMode=Private.
         *
         * @param privateEndpointId the value to set
         * @return this builder
         */
        public Builder privateEndpointId(String privateEndpointId) {
            this.privateEndpointId = privateEndpointId;
            this.__explicitlySet__.add("privateEndpointId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiInboundNetworkingConfigUpdateDetail build() {
            EnterpriseAiInboundNetworkingConfigUpdateDetail model =
                    new EnterpriseAiInboundNetworkingConfigUpdateDetail(
                            this.endpointMode, this.privateEndpointId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiInboundNetworkingConfigUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("endpointMode")) {
                this.endpointMode(model.getEndpointMode());
            }
            if (model.wasPropertyExplicitlySet("privateEndpointId")) {
                this.privateEndpointId(model.getPrivateEndpointId());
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

    /** Inbounding from public or private endpoint. */
    @com.fasterxml.jackson.annotation.JsonProperty("endpointMode")
    private final EndpointMode endpointMode;

    /**
     * Inbounding from public or private endpoint.
     *
     * @return the value
     */
    public EndpointMode getEndpointMode() {
        return endpointMode;
    }

    /** The OCID of Private Endpoint when endpointMode=Private. */
    @com.fasterxml.jackson.annotation.JsonProperty("privateEndpointId")
    private final String privateEndpointId;

    /**
     * The OCID of Private Endpoint when endpointMode=Private.
     *
     * @return the value
     */
    public String getPrivateEndpointId() {
        return privateEndpointId;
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
        sb.append("EnterpriseAiInboundNetworkingConfigUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("endpointMode=").append(String.valueOf(this.endpointMode));
        sb.append(", privateEndpointId=").append(String.valueOf(this.privateEndpointId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiInboundNetworkingConfigUpdateDetail)) {
            return false;
        }

        EnterpriseAiInboundNetworkingConfigUpdateDetail other =
                (EnterpriseAiInboundNetworkingConfigUpdateDetail) o;
        return java.util.Objects.equals(this.endpointMode, other.endpointMode)
                && java.util.Objects.equals(this.privateEndpointId, other.privateEndpointId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.endpointMode == null ? 43 : this.endpointMode.hashCode());
        result =
                (result * PRIME)
                        + (this.privateEndpointId == null ? 43 : this.privateEndpointId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
