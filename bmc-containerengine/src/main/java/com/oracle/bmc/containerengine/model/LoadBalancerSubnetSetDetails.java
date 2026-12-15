/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.containerengine.model;

/**
 * A visibility-specific ordered subnet selection for Kubernetes Service load balancers. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20180222")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = LoadBalancerSubnetSetDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class LoadBalancerSubnetSetDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"visibility", "subnetIds"})
    public LoadBalancerSubnetSetDetails(Visibility visibility, java.util.List<String> subnetIds) {
        super();
        this.visibility = visibility;
        this.subnetIds = subnetIds;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The frontend visibility for Services that use this subnet selection. */
        @com.fasterxml.jackson.annotation.JsonProperty("visibility")
        private Visibility visibility;

        /**
         * The frontend visibility for Services that use this subnet selection.
         *
         * @param visibility the value to set
         * @return this builder
         */
        public Builder visibility(Visibility visibility) {
            this.visibility = visibility;
            this.__explicitlySet__.add("visibility");
            return this;
        }
        /**
         * The OCIDs of the selected subnets in order. Provide one regional subnet or two AD-local
         * subnets. Network Load Balancers use the first subnet.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("subnetIds")
        private java.util.List<String> subnetIds;

        /**
         * The OCIDs of the selected subnets in order. Provide one regional subnet or two AD-local
         * subnets. Network Load Balancers use the first subnet.
         *
         * @param subnetIds the value to set
         * @return this builder
         */
        public Builder subnetIds(java.util.List<String> subnetIds) {
            this.subnetIds = subnetIds;
            this.__explicitlySet__.add("subnetIds");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public LoadBalancerSubnetSetDetails build() {
            LoadBalancerSubnetSetDetails model =
                    new LoadBalancerSubnetSetDetails(this.visibility, this.subnetIds);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(LoadBalancerSubnetSetDetails model) {
            if (model.wasPropertyExplicitlySet("visibility")) {
                this.visibility(model.getVisibility());
            }
            if (model.wasPropertyExplicitlySet("subnetIds")) {
                this.subnetIds(model.getSubnetIds());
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

    /** The frontend visibility for Services that use this subnet selection. */
    public enum Visibility implements com.oracle.bmc.http.internal.BmcEnum {
        Public("PUBLIC"),
        Private("PRIVATE"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(Visibility.class);

        private final String value;
        private static java.util.Map<String, Visibility> map;

        static {
            map = new java.util.HashMap<>();
            for (Visibility v : Visibility.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        Visibility(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Visibility create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'Visibility', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** The frontend visibility for Services that use this subnet selection. */
    @com.fasterxml.jackson.annotation.JsonProperty("visibility")
    private final Visibility visibility;

    /**
     * The frontend visibility for Services that use this subnet selection.
     *
     * @return the value
     */
    public Visibility getVisibility() {
        return visibility;
    }

    /**
     * The OCIDs of the selected subnets in order. Provide one regional subnet or two AD-local
     * subnets. Network Load Balancers use the first subnet.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("subnetIds")
    private final java.util.List<String> subnetIds;

    /**
     * The OCIDs of the selected subnets in order. Provide one regional subnet or two AD-local
     * subnets. Network Load Balancers use the first subnet.
     *
     * @return the value
     */
    public java.util.List<String> getSubnetIds() {
        return subnetIds;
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
        sb.append("LoadBalancerSubnetSetDetails(");
        sb.append("super=").append(super.toString());
        sb.append("visibility=").append(String.valueOf(this.visibility));
        sb.append(", subnetIds=").append(String.valueOf(this.subnetIds));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LoadBalancerSubnetSetDetails)) {
            return false;
        }

        LoadBalancerSubnetSetDetails other = (LoadBalancerSubnetSetDetails) o;
        return java.util.Objects.equals(this.visibility, other.visibility)
                && java.util.Objects.equals(this.subnetIds, other.subnetIds)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.visibility == null ? 43 : this.visibility.hashCode());
        result = (result * PRIME) + (this.subnetIds == null ? 43 : this.subnetIds.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
