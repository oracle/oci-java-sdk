/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Mutable network settings of the PostgreSql DB System. <br>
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
        builder = PostgreSqlNetworkUpdateDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class PostgreSqlNetworkUpdateDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"nsgIds", "isReaderEndpointEnabled"})
    public PostgreSqlNetworkUpdateDetails(
            java.util.List<String> nsgIds, Boolean isReaderEndpointEnabled) {
        super();
        this.nsgIds = nsgIds;
        this.isReaderEndpointEnabled = isReaderEndpointEnabled;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Complete list of Network Security Group OCIDs. An empty list removes existing
         * associations.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
        private java.util.List<String> nsgIds;

        /**
         * Complete list of Network Security Group OCIDs. An empty list removes existing
         * associations.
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
         * Enables or disables the reader endpoint. For a single-node DB System, connections are
         * routed to the primary node.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isReaderEndpointEnabled")
        private Boolean isReaderEndpointEnabled;

        /**
         * Enables or disables the reader endpoint. For a single-node DB System, connections are
         * routed to the primary node.
         *
         * @param isReaderEndpointEnabled the value to set
         * @return this builder
         */
        public Builder isReaderEndpointEnabled(Boolean isReaderEndpointEnabled) {
            this.isReaderEndpointEnabled = isReaderEndpointEnabled;
            this.__explicitlySet__.add("isReaderEndpointEnabled");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public PostgreSqlNetworkUpdateDetails build() {
            PostgreSqlNetworkUpdateDetails model =
                    new PostgreSqlNetworkUpdateDetails(this.nsgIds, this.isReaderEndpointEnabled);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(PostgreSqlNetworkUpdateDetails model) {
            if (model.wasPropertyExplicitlySet("nsgIds")) {
                this.nsgIds(model.getNsgIds());
            }
            if (model.wasPropertyExplicitlySet("isReaderEndpointEnabled")) {
                this.isReaderEndpointEnabled(model.getIsReaderEndpointEnabled());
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
     * Complete list of Network Security Group OCIDs. An empty list removes existing associations.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("nsgIds")
    private final java.util.List<String> nsgIds;

    /**
     * Complete list of Network Security Group OCIDs. An empty list removes existing associations.
     *
     * @return the value
     */
    public java.util.List<String> getNsgIds() {
        return nsgIds;
    }

    /**
     * Enables or disables the reader endpoint. For a single-node DB System, connections are routed
     * to the primary node.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isReaderEndpointEnabled")
    private final Boolean isReaderEndpointEnabled;

    /**
     * Enables or disables the reader endpoint. For a single-node DB System, connections are routed
     * to the primary node.
     *
     * @return the value
     */
    public Boolean getIsReaderEndpointEnabled() {
        return isReaderEndpointEnabled;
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
        sb.append("PostgreSqlNetworkUpdateDetails(");
        sb.append("super=").append(super.toString());
        sb.append("nsgIds=").append(String.valueOf(this.nsgIds));
        sb.append(", isReaderEndpointEnabled=")
                .append(String.valueOf(this.isReaderEndpointEnabled));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PostgreSqlNetworkUpdateDetails)) {
            return false;
        }

        PostgreSqlNetworkUpdateDetails other = (PostgreSqlNetworkUpdateDetails) o;
        return java.util.Objects.equals(this.nsgIds, other.nsgIds)
                && java.util.Objects.equals(
                        this.isReaderEndpointEnabled, other.isReaderEndpointEnabled)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.nsgIds == null ? 43 : this.nsgIds.hashCode());
        result =
                (result * PRIME)
                        + (this.isReaderEndpointEnabled == null
                                ? 43
                                : this.isReaderEndpointEnabled.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
