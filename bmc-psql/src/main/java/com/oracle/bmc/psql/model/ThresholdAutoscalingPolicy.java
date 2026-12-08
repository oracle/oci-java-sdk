/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * An autoscaling policy that evaluates one predefined read replica metric. The service permits at
 * most one threshold policy for each predefined metric. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20220915")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ThresholdAutoscalingPolicy.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "policyType")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ThresholdAutoscalingPolicy extends AutoscalingPolicyDetails {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("isEnabled")
        private Boolean isEnabled;

        public Builder isEnabled(Boolean isEnabled) {
            this.isEnabled = isEnabled;
            this.__explicitlySet__.add("isEnabled");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("metric")
        private AutoscalingMetric metric;

        public Builder metric(AutoscalingMetric metric) {
            this.metric = metric;
            this.__explicitlySet__.add("metric");
            return this;
        }
        /**
         * Direction-specific threshold rules for this policy. Exactly one SCALE_OUT rule is
         * required and one SCALE_IN rule is optional. Duplicate directions are not allowed. When
         * both rules are present, the SCALE_IN threshold must be strictly less than the SCALE_OUT
         * threshold. Scheduled policies do not use rules.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("rules")
        private java.util.List<AutoscalingThresholdRule> rules;

        /**
         * Direction-specific threshold rules for this policy. Exactly one SCALE_OUT rule is
         * required and one SCALE_IN rule is optional. Duplicate directions are not allowed. When
         * both rules are present, the SCALE_IN threshold must be strictly less than the SCALE_OUT
         * threshold. Scheduled policies do not use rules.
         *
         * @param rules the value to set
         * @return this builder
         */
        public Builder rules(java.util.List<AutoscalingThresholdRule> rules) {
            this.rules = rules;
            this.__explicitlySet__.add("rules");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ThresholdAutoscalingPolicy build() {
            ThresholdAutoscalingPolicy model =
                    new ThresholdAutoscalingPolicy(
                            this.displayName, this.isEnabled, this.metric, this.rules);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ThresholdAutoscalingPolicy model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("isEnabled")) {
                this.isEnabled(model.getIsEnabled());
            }
            if (model.wasPropertyExplicitlySet("metric")) {
                this.metric(model.getMetric());
            }
            if (model.wasPropertyExplicitlySet("rules")) {
                this.rules(model.getRules());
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

    @Deprecated
    public ThresholdAutoscalingPolicy(
            String displayName,
            Boolean isEnabled,
            AutoscalingMetric metric,
            java.util.List<AutoscalingThresholdRule> rules) {
        super(displayName, isEnabled);
        this.metric = metric;
        this.rules = rules;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("metric")
    private final AutoscalingMetric metric;

    public AutoscalingMetric getMetric() {
        return metric;
    }

    /**
     * Direction-specific threshold rules for this policy. Exactly one SCALE_OUT rule is required
     * and one SCALE_IN rule is optional. Duplicate directions are not allowed. When both rules are
     * present, the SCALE_IN threshold must be strictly less than the SCALE_OUT threshold. Scheduled
     * policies do not use rules.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("rules")
    private final java.util.List<AutoscalingThresholdRule> rules;

    /**
     * Direction-specific threshold rules for this policy. Exactly one SCALE_OUT rule is required
     * and one SCALE_IN rule is optional. Duplicate directions are not allowed. When both rules are
     * present, the SCALE_IN threshold must be strictly less than the SCALE_OUT threshold. Scheduled
     * policies do not use rules.
     *
     * @return the value
     */
    public java.util.List<AutoscalingThresholdRule> getRules() {
        return rules;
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
        sb.append("ThresholdAutoscalingPolicy(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", metric=").append(String.valueOf(this.metric));
        sb.append(", rules=").append(String.valueOf(this.rules));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ThresholdAutoscalingPolicy)) {
            return false;
        }

        ThresholdAutoscalingPolicy other = (ThresholdAutoscalingPolicy) o;
        return java.util.Objects.equals(this.metric, other.metric)
                && java.util.Objects.equals(this.rules, other.rules)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.metric == null ? 43 : this.metric.hashCode());
        result = (result * PRIME) + (this.rules == null ? 43 : this.rules.hashCode());
        return result;
    }
}
