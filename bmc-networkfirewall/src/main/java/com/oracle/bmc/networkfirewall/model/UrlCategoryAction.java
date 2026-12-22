/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.networkfirewall.model;

/**
 * Action configured for a URL category in a URL filtering profile. <br>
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
        builder = UrlCategoryAction.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UrlCategoryAction
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"name", "type", "action"})
    public UrlCategoryAction(String name, UrlCategoryType type, UrlFilteringActionType action) {
        super();
        this.name = name;
        this.type = type;
        this.action = action;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Name of the URL list or predefined URL category to match. When {@code type} is URL_LIST,
         * this references a URL list in the same Network Firewall Policy. When {@code type} is
         * PRE_DEFINED_CATEGORY, this references a category returned by {@code ListUrlLists} with
         * {@code urlListType} set to {@code PREDEFINED}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("name")
        private String name;

        /**
         * Name of the URL list or predefined URL category to match. When {@code type} is URL_LIST,
         * this references a URL list in the same Network Firewall Policy. When {@code type} is
         * PRE_DEFINED_CATEGORY, this references a category returned by {@code ListUrlLists} with
         * {@code urlListType} set to {@code PREDEFINED}.
         *
         * @param name the value to set
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            this.__explicitlySet__.add("name");
            return this;
        }
        /** Type of URL category referenced by the action. */
        @com.fasterxml.jackson.annotation.JsonProperty("type")
        private UrlCategoryType type;

        /**
         * Type of URL category referenced by the action.
         *
         * @param type the value to set
         * @return this builder
         */
        public Builder type(UrlCategoryType type) {
            this.type = type;
            this.__explicitlySet__.add("type");
            return this;
        }
        /** Action to take for matching traffic. */
        @com.fasterxml.jackson.annotation.JsonProperty("action")
        private UrlFilteringActionType action;

        /**
         * Action to take for matching traffic.
         *
         * @param action the value to set
         * @return this builder
         */
        public Builder action(UrlFilteringActionType action) {
            this.action = action;
            this.__explicitlySet__.add("action");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UrlCategoryAction build() {
            UrlCategoryAction model = new UrlCategoryAction(this.name, this.type, this.action);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UrlCategoryAction model) {
            if (model.wasPropertyExplicitlySet("name")) {
                this.name(model.getName());
            }
            if (model.wasPropertyExplicitlySet("type")) {
                this.type(model.getType());
            }
            if (model.wasPropertyExplicitlySet("action")) {
                this.action(model.getAction());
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
     * Name of the URL list or predefined URL category to match. When {@code type} is URL_LIST, this
     * references a URL list in the same Network Firewall Policy. When {@code type} is
     * PRE_DEFINED_CATEGORY, this references a category returned by {@code ListUrlLists} with {@code
     * urlListType} set to {@code PREDEFINED}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("name")
    private final String name;

    /**
     * Name of the URL list or predefined URL category to match. When {@code type} is URL_LIST, this
     * references a URL list in the same Network Firewall Policy. When {@code type} is
     * PRE_DEFINED_CATEGORY, this references a category returned by {@code ListUrlLists} with {@code
     * urlListType} set to {@code PREDEFINED}.
     *
     * @return the value
     */
    public String getName() {
        return name;
    }

    /** Type of URL category referenced by the action. */
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final UrlCategoryType type;

    /**
     * Type of URL category referenced by the action.
     *
     * @return the value
     */
    public UrlCategoryType getType() {
        return type;
    }

    /** Action to take for matching traffic. */
    @com.fasterxml.jackson.annotation.JsonProperty("action")
    private final UrlFilteringActionType action;

    /**
     * Action to take for matching traffic.
     *
     * @return the value
     */
    public UrlFilteringActionType getAction() {
        return action;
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
        sb.append("UrlCategoryAction(");
        sb.append("super=").append(super.toString());
        sb.append("name=").append(String.valueOf(this.name));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(", action=").append(String.valueOf(this.action));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UrlCategoryAction)) {
            return false;
        }

        UrlCategoryAction other = (UrlCategoryAction) o;
        return java.util.Objects.equals(this.name, other.name)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.action, other.action)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.name == null ? 43 : this.name.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + (this.action == null ? 43 : this.action.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
