/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/**
 * A single rule used to match applications to a label. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = LabelRule.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class LabelRule extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"attribute", "operator", "value"})
    public LabelRule(Attribute attribute, Operator operator, String value) {
        super();
        this.attribute = attribute;
        this.operator = operator;
        this.value = value;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The application attribute used by the rule. */
        @com.fasterxml.jackson.annotation.JsonProperty("attribute")
        private Attribute attribute;

        /**
         * The application attribute used by the rule.
         *
         * @param attribute the value to set
         * @return this builder
         */
        public Builder attribute(Attribute attribute) {
            this.attribute = attribute;
            this.__explicitlySet__.add("attribute");
            return this;
        }
        /**
         * The operator used by the rule. {@code GLOB} supports the following wildcards: * {@code *}
         * matches one or more characters. * {@code ?} matches exactly one character.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("operator")
        private Operator operator;

        /**
         * The operator used by the rule. {@code GLOB} supports the following wildcards: * {@code *}
         * matches one or more characters. * {@code ?} matches exactly one character.
         *
         * @param operator the value to set
         * @return this builder
         */
        public Builder operator(Operator operator) {
            this.operator = operator;
            this.__explicitlySet__.add("operator");
            return this;
        }
        /** The value compared by the rule. */
        @com.fasterxml.jackson.annotation.JsonProperty("value")
        private String value;

        /**
         * The value compared by the rule.
         *
         * @param value the value to set
         * @return this builder
         */
        public Builder value(String value) {
            this.value = value;
            this.__explicitlySet__.add("value");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public LabelRule build() {
            LabelRule model = new LabelRule(this.attribute, this.operator, this.value);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(LabelRule model) {
            if (model.wasPropertyExplicitlySet("attribute")) {
                this.attribute(model.getAttribute());
            }
            if (model.wasPropertyExplicitlySet("operator")) {
                this.operator(model.getOperator());
            }
            if (model.wasPropertyExplicitlySet("value")) {
                this.value(model.getValue());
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

    /** The application attribute used by the rule. */
    public enum Attribute implements com.oracle.bmc.http.internal.BmcEnum {
        Name("NAME"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(Attribute.class);

        private final String value;
        private static java.util.Map<String, Attribute> map;

        static {
            map = new java.util.HashMap<>();
            for (Attribute v : Attribute.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        Attribute(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Attribute create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'Attribute', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** The application attribute used by the rule. */
    @com.fasterxml.jackson.annotation.JsonProperty("attribute")
    private final Attribute attribute;

    /**
     * The application attribute used by the rule.
     *
     * @return the value
     */
    public Attribute getAttribute() {
        return attribute;
    }

    /**
     * The operator used by the rule. {@code GLOB} supports the following wildcards: * {@code *}
     * matches one or more characters. * {@code ?} matches exactly one character.
     */
    public enum Operator implements com.oracle.bmc.http.internal.BmcEnum {
        Equals("EQUALS"),
        StartsWith("STARTS_WITH"),
        Contains("CONTAINS"),
        Glob("GLOB"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(Operator.class);

        private final String value;
        private static java.util.Map<String, Operator> map;

        static {
            map = new java.util.HashMap<>();
            for (Operator v : Operator.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        Operator(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Operator create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'Operator', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * The operator used by the rule. {@code GLOB} supports the following wildcards: * {@code *}
     * matches one or more characters. * {@code ?} matches exactly one character.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("operator")
    private final Operator operator;

    /**
     * The operator used by the rule. {@code GLOB} supports the following wildcards: * {@code *}
     * matches one or more characters. * {@code ?} matches exactly one character.
     *
     * @return the value
     */
    public Operator getOperator() {
        return operator;
    }

    /** The value compared by the rule. */
    @com.fasterxml.jackson.annotation.JsonProperty("value")
    private final String value;

    /**
     * The value compared by the rule.
     *
     * @return the value
     */
    public String getValue() {
        return value;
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
        sb.append("LabelRule(");
        sb.append("super=").append(super.toString());
        sb.append("attribute=").append(String.valueOf(this.attribute));
        sb.append(", operator=").append(String.valueOf(this.operator));
        sb.append(", value=").append(String.valueOf(this.value));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LabelRule)) {
            return false;
        }

        LabelRule other = (LabelRule) o;
        return java.util.Objects.equals(this.attribute, other.attribute)
                && java.util.Objects.equals(this.operator, other.operator)
                && java.util.Objects.equals(this.value, other.value)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.attribute == null ? 43 : this.attribute.hashCode());
        result = (result * PRIME) + (this.operator == null ? 43 : this.operator.hashCode());
        result = (result * PRIME) + (this.value == null ? 43 : this.value.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
