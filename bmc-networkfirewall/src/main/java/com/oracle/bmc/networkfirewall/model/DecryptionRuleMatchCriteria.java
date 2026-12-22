/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.networkfirewall.model;

/**
 * Match criteria used in Decryption Rule used on the firewall policy rules. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = DecryptionRuleMatchCriteria.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DecryptionRuleMatchCriteria
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "sourceAddress",
        "destinationAddress",
        "services",
        "url",
        "predefinedUrlCategory"
    })
    public DecryptionRuleMatchCriteria(
            java.util.List<String> sourceAddress,
            java.util.List<String> destinationAddress,
            java.util.List<String> services,
            java.util.List<String> url,
            java.util.List<String> predefinedUrlCategory) {
        super();
        this.sourceAddress = sourceAddress;
        this.destinationAddress = destinationAddress;
        this.services = services;
        this.url = url;
        this.predefinedUrlCategory = predefinedUrlCategory;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** An array of address list names to be evaluated against the traffic source address. */
        @com.fasterxml.jackson.annotation.JsonProperty("sourceAddress")
        private java.util.List<String> sourceAddress;

        /**
         * An array of address list names to be evaluated against the traffic source address.
         *
         * @param sourceAddress the value to set
         * @return this builder
         */
        public Builder sourceAddress(java.util.List<String> sourceAddress) {
            this.sourceAddress = sourceAddress;
            this.__explicitlySet__.add("sourceAddress");
            return this;
        }
        /**
         * An array of address list names to be evaluated against the traffic destination address.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("destinationAddress")
        private java.util.List<String> destinationAddress;

        /**
         * An array of address list names to be evaluated against the traffic destination address.
         *
         * @param destinationAddress the value to set
         * @return this builder
         */
        public Builder destinationAddress(java.util.List<String> destinationAddress) {
            this.destinationAddress = destinationAddress;
            this.__explicitlySet__.add("destinationAddress");
            return this;
        }
        /**
         * An array of Service List names in the same Network Firewall Policy to be evaluated
         * against the traffic protocol and protocol-specific parameters.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("services")
        private java.util.List<String> services;

        /**
         * An array of Service List names in the same Network Firewall Policy to be evaluated
         * against the traffic protocol and protocol-specific parameters.
         *
         * @param services the value to set
         * @return this builder
         */
        public Builder services(java.util.List<String> services) {
            this.services = services;
            this.__explicitlySet__.add("services");
            return this;
        }
        /**
         * An array of custom URL List names in the same Network Firewall Policy to be evaluated
         * against the request URL. Predefined URL Lists are not supported and must be rejected
         * during validation.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("url")
        private java.util.List<String> url;

        /**
         * An array of custom URL List names in the same Network Firewall Policy to be evaluated
         * against the request URL. Predefined URL Lists are not supported and must be rejected
         * during validation.
         *
         * @param url the value to set
         * @return this builder
         */
        public Builder url(java.util.List<String> url) {
            this.url = url;
            this.__explicitlySet__.add("url");
            return this;
        }
        /** An array of predefined URL category names to be evaluated against the request URL. */
        @com.fasterxml.jackson.annotation.JsonProperty("predefinedUrlCategory")
        private java.util.List<String> predefinedUrlCategory;

        /**
         * An array of predefined URL category names to be evaluated against the request URL.
         *
         * @param predefinedUrlCategory the value to set
         * @return this builder
         */
        public Builder predefinedUrlCategory(java.util.List<String> predefinedUrlCategory) {
            this.predefinedUrlCategory = predefinedUrlCategory;
            this.__explicitlySet__.add("predefinedUrlCategory");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DecryptionRuleMatchCriteria build() {
            DecryptionRuleMatchCriteria model =
                    new DecryptionRuleMatchCriteria(
                            this.sourceAddress,
                            this.destinationAddress,
                            this.services,
                            this.url,
                            this.predefinedUrlCategory);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DecryptionRuleMatchCriteria model) {
            if (model.wasPropertyExplicitlySet("sourceAddress")) {
                this.sourceAddress(model.getSourceAddress());
            }
            if (model.wasPropertyExplicitlySet("destinationAddress")) {
                this.destinationAddress(model.getDestinationAddress());
            }
            if (model.wasPropertyExplicitlySet("services")) {
                this.services(model.getServices());
            }
            if (model.wasPropertyExplicitlySet("url")) {
                this.url(model.getUrl());
            }
            if (model.wasPropertyExplicitlySet("predefinedUrlCategory")) {
                this.predefinedUrlCategory(model.getPredefinedUrlCategory());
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

    /** An array of address list names to be evaluated against the traffic source address. */
    @com.fasterxml.jackson.annotation.JsonProperty("sourceAddress")
    private final java.util.List<String> sourceAddress;

    /**
     * An array of address list names to be evaluated against the traffic source address.
     *
     * @return the value
     */
    public java.util.List<String> getSourceAddress() {
        return sourceAddress;
    }

    /** An array of address list names to be evaluated against the traffic destination address. */
    @com.fasterxml.jackson.annotation.JsonProperty("destinationAddress")
    private final java.util.List<String> destinationAddress;

    /**
     * An array of address list names to be evaluated against the traffic destination address.
     *
     * @return the value
     */
    public java.util.List<String> getDestinationAddress() {
        return destinationAddress;
    }

    /**
     * An array of Service List names in the same Network Firewall Policy to be evaluated against
     * the traffic protocol and protocol-specific parameters.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("services")
    private final java.util.List<String> services;

    /**
     * An array of Service List names in the same Network Firewall Policy to be evaluated against
     * the traffic protocol and protocol-specific parameters.
     *
     * @return the value
     */
    public java.util.List<String> getServices() {
        return services;
    }

    /**
     * An array of custom URL List names in the same Network Firewall Policy to be evaluated against
     * the request URL. Predefined URL Lists are not supported and must be rejected during
     * validation.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("url")
    private final java.util.List<String> url;

    /**
     * An array of custom URL List names in the same Network Firewall Policy to be evaluated against
     * the request URL. Predefined URL Lists are not supported and must be rejected during
     * validation.
     *
     * @return the value
     */
    public java.util.List<String> getUrl() {
        return url;
    }

    /** An array of predefined URL category names to be evaluated against the request URL. */
    @com.fasterxml.jackson.annotation.JsonProperty("predefinedUrlCategory")
    private final java.util.List<String> predefinedUrlCategory;

    /**
     * An array of predefined URL category names to be evaluated against the request URL.
     *
     * @return the value
     */
    public java.util.List<String> getPredefinedUrlCategory() {
        return predefinedUrlCategory;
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
        sb.append("DecryptionRuleMatchCriteria(");
        sb.append("super=").append(super.toString());
        sb.append("sourceAddress=").append(String.valueOf(this.sourceAddress));
        sb.append(", destinationAddress=").append(String.valueOf(this.destinationAddress));
        sb.append(", services=").append(String.valueOf(this.services));
        sb.append(", url=").append(String.valueOf(this.url));
        sb.append(", predefinedUrlCategory=").append(String.valueOf(this.predefinedUrlCategory));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DecryptionRuleMatchCriteria)) {
            return false;
        }

        DecryptionRuleMatchCriteria other = (DecryptionRuleMatchCriteria) o;
        return java.util.Objects.equals(this.sourceAddress, other.sourceAddress)
                && java.util.Objects.equals(this.destinationAddress, other.destinationAddress)
                && java.util.Objects.equals(this.services, other.services)
                && java.util.Objects.equals(this.url, other.url)
                && java.util.Objects.equals(this.predefinedUrlCategory, other.predefinedUrlCategory)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.sourceAddress == null ? 43 : this.sourceAddress.hashCode());
        result =
                (result * PRIME)
                        + (this.destinationAddress == null
                                ? 43
                                : this.destinationAddress.hashCode());
        result = (result * PRIME) + (this.services == null ? 43 : this.services.hashCode());
        result = (result * PRIME) + (this.url == null ? 43 : this.url.hashCode());
        result =
                (result * PRIME)
                        + (this.predefinedUrlCategory == null
                                ? 43
                                : this.predefinedUrlCategory.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
