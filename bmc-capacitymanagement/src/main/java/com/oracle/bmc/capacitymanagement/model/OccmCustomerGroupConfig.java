/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Customer group configuration for the specified item. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = OccmCustomerGroupConfig.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmCustomerGroupConfig
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"item", "itemProperties"})
    public OccmCustomerGroupConfig(String item, java.util.Map<String, String> itemProperties) {
        super();
        this.item = item;
        this.itemProperties = itemProperties;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The top-level key in the stored customer group configuration, such as key1 or key2. */
        @com.fasterxml.jackson.annotation.JsonProperty("item")
        private String item;

        /**
         * The top-level key in the stored customer group configuration, such as key1 or key2.
         *
         * @param item the value to set
         * @return this builder
         */
        public Builder item(String item) {
            this.item = item;
            this.__explicitlySet__.add("item");
            return this;
        }
        /**
         * The complete property object associated with this item in the stored configuration.
         * Property names and nested JSON structures depend on the item. Each value is a string and
         * may contain serialized JSON that clients parse separately. An empty map indicates that no
         * item properties are configured.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("itemProperties")
        private java.util.Map<String, String> itemProperties;

        /**
         * The complete property object associated with this item in the stored configuration.
         * Property names and nested JSON structures depend on the item. Each value is a string and
         * may contain serialized JSON that clients parse separately. An empty map indicates that no
         * item properties are configured.
         *
         * @param itemProperties the value to set
         * @return this builder
         */
        public Builder itemProperties(java.util.Map<String, String> itemProperties) {
            this.itemProperties = itemProperties;
            this.__explicitlySet__.add("itemProperties");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OccmCustomerGroupConfig build() {
            OccmCustomerGroupConfig model =
                    new OccmCustomerGroupConfig(this.item, this.itemProperties);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmCustomerGroupConfig model) {
            if (model.wasPropertyExplicitlySet("item")) {
                this.item(model.getItem());
            }
            if (model.wasPropertyExplicitlySet("itemProperties")) {
                this.itemProperties(model.getItemProperties());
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

    /** The top-level key in the stored customer group configuration, such as key1 or key2. */
    @com.fasterxml.jackson.annotation.JsonProperty("item")
    private final String item;

    /**
     * The top-level key in the stored customer group configuration, such as key1 or key2.
     *
     * @return the value
     */
    public String getItem() {
        return item;
    }

    /**
     * The complete property object associated with this item in the stored configuration. Property
     * names and nested JSON structures depend on the item. Each value is a string and may contain
     * serialized JSON that clients parse separately. An empty map indicates that no item properties
     * are configured.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("itemProperties")
    private final java.util.Map<String, String> itemProperties;

    /**
     * The complete property object associated with this item in the stored configuration. Property
     * names and nested JSON structures depend on the item. Each value is a string and may contain
     * serialized JSON that clients parse separately. An empty map indicates that no item properties
     * are configured.
     *
     * @return the value
     */
    public java.util.Map<String, String> getItemProperties() {
        return itemProperties;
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
        sb.append("OccmCustomerGroupConfig(");
        sb.append("super=").append(super.toString());
        sb.append("item=").append(String.valueOf(this.item));
        sb.append(", itemProperties=").append(String.valueOf(this.itemProperties));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmCustomerGroupConfig)) {
            return false;
        }

        OccmCustomerGroupConfig other = (OccmCustomerGroupConfig) o;
        return java.util.Objects.equals(this.item, other.item)
                && java.util.Objects.equals(this.itemProperties, other.itemProperties)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.item == null ? 43 : this.item.hashCode());
        result =
                (result * PRIME)
                        + (this.itemProperties == null ? 43 : this.itemProperties.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
