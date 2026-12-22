/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Connection details for an AIDP catalog. <br>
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
        builder = AidpCatalogConnectionDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AidpCatalogConnectionDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"difDependency", "connectionProperties"})
    public AidpCatalogConnectionDetail(
            DifDependencyDetails difDependency,
            AidpCatalogConnectionProperties connectionProperties) {
        super();
        this.difDependency = difDependency;
        this.connectionProperties = connectionProperties;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {

        @com.fasterxml.jackson.annotation.JsonProperty("difDependency")
        private DifDependencyDetails difDependency;

        public Builder difDependency(DifDependencyDetails difDependency) {
            this.difDependency = difDependency;
            this.__explicitlySet__.add("difDependency");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("connectionProperties")
        private AidpCatalogConnectionProperties connectionProperties;

        public Builder connectionProperties(AidpCatalogConnectionProperties connectionProperties) {
            this.connectionProperties = connectionProperties;
            this.__explicitlySet__.add("connectionProperties");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AidpCatalogConnectionDetail build() {
            AidpCatalogConnectionDetail model =
                    new AidpCatalogConnectionDetail(this.difDependency, this.connectionProperties);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AidpCatalogConnectionDetail model) {
            if (model.wasPropertyExplicitlySet("difDependency")) {
                this.difDependency(model.getDifDependency());
            }
            if (model.wasPropertyExplicitlySet("connectionProperties")) {
                this.connectionProperties(model.getConnectionProperties());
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

    @com.fasterxml.jackson.annotation.JsonProperty("difDependency")
    private final DifDependencyDetails difDependency;

    public DifDependencyDetails getDifDependency() {
        return difDependency;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("connectionProperties")
    private final AidpCatalogConnectionProperties connectionProperties;

    public AidpCatalogConnectionProperties getConnectionProperties() {
        return connectionProperties;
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
        sb.append("AidpCatalogConnectionDetail(");
        sb.append("super=").append(super.toString());
        sb.append("difDependency=").append(String.valueOf(this.difDependency));
        sb.append(", connectionProperties=").append(String.valueOf(this.connectionProperties));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AidpCatalogConnectionDetail)) {
            return false;
        }

        AidpCatalogConnectionDetail other = (AidpCatalogConnectionDetail) o;
        return java.util.Objects.equals(this.difDependency, other.difDependency)
                && java.util.Objects.equals(this.connectionProperties, other.connectionProperties)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.difDependency == null ? 43 : this.difDependency.hashCode());
        result =
                (result * PRIME)
                        + (this.connectionProperties == null
                                ? 43
                                : this.connectionProperties.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
