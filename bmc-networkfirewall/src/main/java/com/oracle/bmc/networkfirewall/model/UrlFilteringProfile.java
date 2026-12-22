/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.networkfirewall.model;

/**
 * URL filtering profile for the Network Firewall Policy. <br>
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
        builder = UrlFilteringProfile.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UrlFilteringProfile
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "name",
        "actions",
        "isLogContainerPageOnly",
        "logHttpHeaders",
        "safeSearchEnabled",
        "parentResourceId",
        "description"
    })
    public UrlFilteringProfile(
            String name,
            java.util.List<UrlCategoryAction> actions,
            Boolean isLogContainerPageOnly,
            java.util.List<HttpHeader> logHttpHeaders,
            Boolean safeSearchEnabled,
            String parentResourceId,
            String description) {
        super();
        this.name = name;
        this.actions = actions;
        this.isLogContainerPageOnly = isLogContainerPageOnly;
        this.logHttpHeaders = logHttpHeaders;
        this.safeSearchEnabled = safeSearchEnabled;
        this.parentResourceId = parentResourceId;
        this.description = description;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Unique name identifier for the URL filtering profile within the Network Firewall Policy.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("name")
        private String name;

        /**
         * Unique name identifier for the URL filtering profile within the Network Firewall Policy.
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
         * URL category actions configured in this profile. A profile can contain at most 25
         * distinct URL_LIST entries and entries for all supported predefined URL categories.
         * Duplicate {@code (type, name)} pairs are rejected. When URL_LIST and PRE_DEFINED_CATEGORY
         * entries match the same URL, the URL_LIST entry takes precedence.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("actions")
        private java.util.List<UrlCategoryAction> actions;

        /**
         * URL category actions configured in this profile. A profile can contain at most 25
         * distinct URL_LIST entries and entries for all supported predefined URL categories.
         * Duplicate {@code (type, name)} pairs are rejected. When URL_LIST and PRE_DEFINED_CATEGORY
         * entries match the same URL, the URL_LIST entry takes precedence.
         *
         * @param actions the value to set
         * @return this builder
         */
        public Builder actions(java.util.List<UrlCategoryAction> actions) {
            this.actions = actions;
            this.__explicitlySet__.add("actions");
            return this;
        }
        /** Indicates whether to log only the container page. */
        @com.fasterxml.jackson.annotation.JsonProperty("isLogContainerPageOnly")
        private Boolean isLogContainerPageOnly;

        /**
         * Indicates whether to log only the container page.
         *
         * @param isLogContainerPageOnly the value to set
         * @return this builder
         */
        public Builder isLogContainerPageOnly(Boolean isLogContainerPageOnly) {
            this.isLogContainerPageOnly = isLogContainerPageOnly;
            this.__explicitlySet__.add("isLogContainerPageOnly");
            return this;
        }
        /**
         * HTTP request headers to log. When supplied, specify one or more unique supported headers.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("logHttpHeaders")
        private java.util.List<HttpHeader> logHttpHeaders;

        /**
         * HTTP request headers to log. When supplied, specify one or more unique supported headers.
         *
         * @param logHttpHeaders the value to set
         * @return this builder
         */
        public Builder logHttpHeaders(java.util.List<HttpHeader> logHttpHeaders) {
            this.logHttpHeaders = logHttpHeaders;
            this.__explicitlySet__.add("logHttpHeaders");
            return this;
        }
        /**
         * Many search engines have a safe search setting that filters out adult images and videos
         * in search query return traffic. When you select the setting to Enable Safe Search
         * Enforcement, the firewall blocks search results if the end user is not using the
         * strictest safe search settings in the search query. The firewall can enforce safe search
         * for the following search providers: Google, Yahoo, Bing, Yandex, and YouTube. This is a
         * best-effort setting and is not guaranteed by the search providers to work with every
         * website.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("safeSearchEnabled")
        private Boolean safeSearchEnabled;

        /**
         * Many search engines have a safe search setting that filters out adult images and videos
         * in search query return traffic. When you select the setting to Enable Safe Search
         * Enforcement, the firewall blocks search results if the end user is not using the
         * strictest safe search settings in the search query. The firewall can enforce safe search
         * for the following search providers: Google, Yahoo, Bing, Yandex, and YouTube. This is a
         * best-effort setting and is not guaranteed by the search providers to work with every
         * website.
         *
         * @param safeSearchEnabled the value to set
         * @return this builder
         */
        public Builder safeSearchEnabled(Boolean safeSearchEnabled) {
            this.safeSearchEnabled = safeSearchEnabled;
            this.__explicitlySet__.add("safeSearchEnabled");
            return this;
        }
        /** OCID of the Network Firewall Policy this URL filtering profile belongs to. */
        @com.fasterxml.jackson.annotation.JsonProperty("parentResourceId")
        private String parentResourceId;

        /**
         * OCID of the Network Firewall Policy this URL filtering profile belongs to.
         *
         * @param parentResourceId the value to set
         * @return this builder
         */
        public Builder parentResourceId(String parentResourceId) {
            this.parentResourceId = parentResourceId;
            this.__explicitlySet__.add("parentResourceId");
            return this;
        }
        /**
         * The description of the URL filtering profile. This field can be used to add additional
         * information.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("description")
        private String description;

        /**
         * The description of the URL filtering profile. This field can be used to add additional
         * information.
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

        public UrlFilteringProfile build() {
            UrlFilteringProfile model =
                    new UrlFilteringProfile(
                            this.name,
                            this.actions,
                            this.isLogContainerPageOnly,
                            this.logHttpHeaders,
                            this.safeSearchEnabled,
                            this.parentResourceId,
                            this.description);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UrlFilteringProfile model) {
            if (model.wasPropertyExplicitlySet("name")) {
                this.name(model.getName());
            }
            if (model.wasPropertyExplicitlySet("actions")) {
                this.actions(model.getActions());
            }
            if (model.wasPropertyExplicitlySet("isLogContainerPageOnly")) {
                this.isLogContainerPageOnly(model.getIsLogContainerPageOnly());
            }
            if (model.wasPropertyExplicitlySet("logHttpHeaders")) {
                this.logHttpHeaders(model.getLogHttpHeaders());
            }
            if (model.wasPropertyExplicitlySet("safeSearchEnabled")) {
                this.safeSearchEnabled(model.getSafeSearchEnabled());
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

    /** Unique name identifier for the URL filtering profile within the Network Firewall Policy. */
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

    /**
     * Unique name identifier for the URL filtering profile within the Network Firewall Policy.
     *
     * @return the value
     */
    public String getName() {
        return name;
    }

    /**
     * URL category actions configured in this profile. A profile can contain at most 25 distinct
     * URL_LIST entries and entries for all supported predefined URL categories. Duplicate {@code
     * (type, name)} pairs are rejected. When URL_LIST and PRE_DEFINED_CATEGORY entries match the
     * same URL, the URL_LIST entry takes precedence.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("actions")
    private final java.util.List<UrlCategoryAction> actions;

    /**
     * URL category actions configured in this profile. A profile can contain at most 25 distinct
     * URL_LIST entries and entries for all supported predefined URL categories. Duplicate {@code
     * (type, name)} pairs are rejected. When URL_LIST and PRE_DEFINED_CATEGORY entries match the
     * same URL, the URL_LIST entry takes precedence.
     *
     * @return the value
     */
    public java.util.List<UrlCategoryAction> getActions() {
        return actions;
    }

    /** Indicates whether to log only the container page. */
    @com.fasterxml.jackson.annotation.JsonProperty("isLogContainerPageOnly")
    private final Boolean isLogContainerPageOnly;

    /**
     * Indicates whether to log only the container page.
     *
     * @return the value
     */
    public Boolean getIsLogContainerPageOnly() {
        return isLogContainerPageOnly;
    }

    /** HTTP request headers to log. When supplied, specify one or more unique supported headers. */
    @com.fasterxml.jackson.annotation.JsonProperty("logHttpHeaders")
    private final java.util.List<HttpHeader> logHttpHeaders;

    /**
     * HTTP request headers to log. When supplied, specify one or more unique supported headers.
     *
     * @return the value
     */
    public java.util.List<HttpHeader> getLogHttpHeaders() {
        return logHttpHeaders;
    }

    /**
     * Many search engines have a safe search setting that filters out adult images and videos in
     * search query return traffic. When you select the setting to Enable Safe Search Enforcement,
     * the firewall blocks search results if the end user is not using the strictest safe search
     * settings in the search query. The firewall can enforce safe search for the following search
     * providers: Google, Yahoo, Bing, Yandex, and YouTube. This is a best-effort setting and is not
     * guaranteed by the search providers to work with every website.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("safeSearchEnabled")
    private final Boolean safeSearchEnabled;

    /**
     * Many search engines have a safe search setting that filters out adult images and videos in
     * search query return traffic. When you select the setting to Enable Safe Search Enforcement,
     * the firewall blocks search results if the end user is not using the strictest safe search
     * settings in the search query. The firewall can enforce safe search for the following search
     * providers: Google, Yahoo, Bing, Yandex, and YouTube. This is a best-effort setting and is not
     * guaranteed by the search providers to work with every website.
     *
     * @return the value
     */
    public Boolean getSafeSearchEnabled() {
        return safeSearchEnabled;
    }

    /** OCID of the Network Firewall Policy this URL filtering profile belongs to. */
    @com.fasterxml.jackson.annotation.JsonProperty("parentResourceId")
    private final String parentResourceId;

    /**
     * OCID of the Network Firewall Policy this URL filtering profile belongs to.
     *
     * @return the value
     */
    public String getParentResourceId() {
        return parentResourceId;
    }

    /**
     * The description of the URL filtering profile. This field can be used to add additional
     * information.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

    /**
     * The description of the URL filtering profile. This field can be used to add additional
     * information.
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
        sb.append("UrlFilteringProfile(");
        sb.append("super=").append(super.toString());
        sb.append("name=").append(String.valueOf(this.name));
        sb.append(", actions=").append(String.valueOf(this.actions));
        sb.append(", isLogContainerPageOnly=").append(String.valueOf(this.isLogContainerPageOnly));
        sb.append(", logHttpHeaders=").append(String.valueOf(this.logHttpHeaders));
        sb.append(", safeSearchEnabled=").append(String.valueOf(this.safeSearchEnabled));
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
        if (!(o instanceof UrlFilteringProfile)) {
            return false;
        }

        UrlFilteringProfile other = (UrlFilteringProfile) o;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.actions, other.actions)
                && java.util.Objects.equals(
                        this.isLogContainerPageOnly, other.isLogContainerPageOnly)
                && java.util.Objects.equals(this.logHttpHeaders, other.logHttpHeaders)
                && java.util.Objects.equals(this.safeSearchEnabled, other.safeSearchEnabled)
                && java.util.Objects.equals(this.parentResourceId, other.parentResourceId)
                && java.util.Objects.equals(this.description, other.description)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.actions == null ? 43 : this.actions.hashCode());
        result =
                (result * PRIME)
                        + (this.isLogContainerPageOnly == null
                                ? 43
                                : this.isLogContainerPageOnly.hashCode());
        result =
                (result * PRIME)
                        + (this.logHttpHeaders == null ? 43 : this.logHttpHeaders.hashCode());
        result =
                (result * PRIME)
                        + (this.safeSearchEnabled == null ? 43 : this.safeSearchEnabled.hashCode());
        result =
                (result * PRIME)
                        + (this.parentResourceId == null ? 43 : this.parentResourceId.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
