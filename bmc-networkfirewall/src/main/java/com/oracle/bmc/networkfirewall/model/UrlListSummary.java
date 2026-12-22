/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.networkfirewall.model;

/**
 * URL List Summary in the network firewall policy <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20230501")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = UrlListSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UrlListSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "type",
        "name",
        "totalUrls",
        "parentResourceId",
        "description"
    })
    public UrlListSummary(
            UrlListType type,
            String name,
            Integer totalUrls,
            String parentResourceId,
            String description) {
        super();
        this.type = type;
        this.name = name;
        this.totalUrls = totalUrls;
        this.parentResourceId = parentResourceId;
        this.description = description;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Identifies a customer-managed URL list (CUSTOM) or a read-only predefined URL category
         * (PREDEFINED).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("type")
        private UrlListType type;

        /**
         * Identifies a customer-managed URL list (CUSTOM) or a read-only predefined URL category
         * (PREDEFINED).
         *
         * @param type the value to set
         * @return this builder
         */
        public Builder type(UrlListType type) {
            this.type = type;
            this.__explicitlySet__.add("type");
            return this;
        }
        /**
         * Name of the custom URL list (2 to 28 characters) or, only when urlListType is PREDEFINED,
         * the predefined category (2 to 128 characters).
         */
        @com.fasterxml.jackson.annotation.JsonProperty("name")
        private String name;

        /**
         * Name of the custom URL list (2 to 28 characters) or, only when urlListType is PREDEFINED,
         * the predefined category (2 to 128 characters).
         *
         * @param name the value to set
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            this.__explicitlySet__.add("name");
            return this;
        }
        /**
         * Total count of URLs in the custom URL list. Always returned for CUSTOM, including when
         * urlListType is omitted. Omitted only for PREDEFINED catalog entries, whose URL pattern
         * counts are not exposed.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("totalUrls")
        private Integer totalUrls;

        /**
         * Total count of URLs in the custom URL list. Always returned for CUSTOM, including when
         * urlListType is omitted. Omitted only for PREDEFINED catalog entries, whose URL pattern
         * counts are not exposed.
         *
         * @param totalUrls the value to set
         * @return this builder
         */
        public Builder totalUrls(Integer totalUrls) {
            this.totalUrls = totalUrls;
            this.__explicitlySet__.add("totalUrls");
            return this;
        }
        /** OCID of the Network Firewall Policy used to list this entry. */
        @com.fasterxml.jackson.annotation.JsonProperty("parentResourceId")
        private String parentResourceId;

        /**
         * OCID of the Network Firewall Policy used to list this entry.
         *
         * @param parentResourceId the value to set
         * @return this builder
         */
        public Builder parentResourceId(String parentResourceId) {
            this.parentResourceId = parentResourceId;
            this.__explicitlySet__.add("parentResourceId");
            return this;
        }
        /** The description of the Url list. This field can be used to add additional info. */
        @com.fasterxml.jackson.annotation.JsonProperty("description")
        private String description;

        /**
         * The description of the Url list. This field can be used to add additional info.
         *
         * @param description the value to set
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            this.__explicitlySet__.add("description");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UrlListSummary build() {
            UrlListSummary model =
                    new UrlListSummary(
                            this.type,
                            this.name,
                            this.totalUrls,
                            this.parentResourceId,
                            this.description);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UrlListSummary model) {
            if (model.wasPropertyExplicitlySet("type")) {
                this.type(model.getType());
            }
            if (model.wasPropertyExplicitlySet("name")) {
                this.name(model.getName());
            }
            if (model.wasPropertyExplicitlySet("totalUrls")) {
                this.totalUrls(model.getTotalUrls());
            }
            if (model.wasPropertyExplicitlySet("parentResourceId")) {
                this.parentResourceId(model.getParentResourceId());
            }
            if (model.wasPropertyExplicitlySet("description")) {
                this.description(model.getDescription());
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
     * Identifies a customer-managed URL list (CUSTOM) or a read-only predefined URL category
     * (PREDEFINED).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final UrlListType type;

    /**
     * Identifies a customer-managed URL list (CUSTOM) or a read-only predefined URL category
     * (PREDEFINED).
     *
     * @return the value
     */
    public UrlListType getType() {
        return type;
    }

    /**
     * Name of the custom URL list (2 to 28 characters) or, only when urlListType is PREDEFINED, the
     * predefined category (2 to 128 characters).
     */
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

    /**
     * Name of the custom URL list (2 to 28 characters) or, only when urlListType is PREDEFINED, the
     * predefined category (2 to 128 characters).
     *
     * @return the value
     */
    public String getName() {
        return name;
    }

    /**
     * Total count of URLs in the custom URL list. Always returned for CUSTOM, including when
     * urlListType is omitted. Omitted only for PREDEFINED catalog entries, whose URL pattern counts
     * are not exposed.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("totalUrls")
    private final Integer totalUrls;

    /**
     * Total count of URLs in the custom URL list. Always returned for CUSTOM, including when
     * urlListType is omitted. Omitted only for PREDEFINED catalog entries, whose URL pattern counts
     * are not exposed.
     *
     * @return the value
     */
    public Integer getTotalUrls() {
        return totalUrls;
    }

    /** OCID of the Network Firewall Policy used to list this entry. */
    @com.fasterxml.jackson.annotation.JsonProperty("parentResourceId")
    private final String parentResourceId;

    /**
     * OCID of the Network Firewall Policy used to list this entry.
     *
     * @return the value
     */
    public String getParentResourceId() {
        return parentResourceId;
    }

    /** The description of the Url list. This field can be used to add additional info. */
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

    /**
     * The description of the Url list. This field can be used to add additional info.
     *
     * @return the value
     */
    public String getDescription() {
        return description;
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
        sb.append("UrlListSummary(");
        sb.append("super=").append(super.toString());
        sb.append("type=").append(String.valueOf(this.type));
        sb.append(", name=").append(String.valueOf(this.name));
        sb.append(", totalUrls=").append(String.valueOf(this.totalUrls));
        sb.append(", parentResourceId=").append(String.valueOf(this.parentResourceId));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UrlListSummary)) {
            return false;
        }

        UrlListSummary other = (UrlListSummary) o;
        return java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.totalUrls, other.totalUrls)
                && java.util.Objects.equals(this.parentResourceId, other.parentResourceId)
                && java.util.Objects.equals(this.description, other.description)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.totalUrls == null ? 43 : this.totalUrls.hashCode());
        result =
                (result * PRIME)
                        + (this.parentResourceId == null ? 43 : this.parentResourceId.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
