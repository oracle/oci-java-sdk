/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * A direction-specific threshold rule. SCALE_OUT rules must use GTE and SCALE_IN rules must use
 * LTE. The service validates threshold values against the configured metric. <br>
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
        builder = AutoscalingThresholdRule.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AutoscalingThresholdRule
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "direction",
        "operator",
        "threshold",
        "adjustmentCount",
        "evaluationWindowInSeconds",
        "coolDownInSeconds"
    })
    public AutoscalingThresholdRule(
            Direction direction,
            Operator operator,
            Double threshold,
            Integer adjustmentCount,
            Integer evaluationWindowInSeconds,
            Integer coolDownInSeconds) {
        super();
        this.direction = direction;
        this.operator = operator;
        this.threshold = threshold;
        this.adjustmentCount = adjustmentCount;
        this.evaluationWindowInSeconds = evaluationWindowInSeconds;
        this.coolDownInSeconds = coolDownInSeconds;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The direction in which read replica capacity changes when this rule fires. */
        @com.fasterxml.jackson.annotation.JsonProperty("direction")
        private Direction direction;

        /**
         * The direction in which read replica capacity changes when this rule fires.
         *
         * @param direction the value to set
         * @return this builder
         */
        public Builder direction(Direction direction) {
            this.direction = direction;
            this.__explicitlySet__.add("direction");
            return this;
        }
        /** The comparison applied between the metric value and threshold. */
        @com.fasterxml.jackson.annotation.JsonProperty("operator")
        private Operator operator;

        /**
         * The comparison applied between the metric value and threshold.
         *
         * @param operator the value to set
         * @return this builder
         */
        public Builder operator(Operator operator) {
            this.operator = operator;
            this.__explicitlySet__.add("operator");
            return this;
        }
        /** The metric value at which this rule becomes eligible to fire. */
        @com.fasterxml.jackson.annotation.JsonProperty("threshold")
        private Double threshold;

        /**
         * The metric value at which this rule becomes eligible to fire.
         *
         * @param threshold the value to set
         * @return this builder
         */
        public Builder threshold(Double threshold) {
            this.threshold = threshold;
            this.__explicitlySet__.add("threshold");
            return this;
        }
        /** The number of read replicas to add or remove when this rule fires. */
        @com.fasterxml.jackson.annotation.JsonProperty("adjustmentCount")
        private Integer adjustmentCount;

        /**
         * The number of read replicas to add or remove when this rule fires.
         *
         * @param adjustmentCount the value to set
         * @return this builder
         */
        public Builder adjustmentCount(Integer adjustmentCount) {
            this.adjustmentCount = adjustmentCount;
            this.__explicitlySet__.add("adjustmentCount");
            return this;
        }
        /**
         * The duration for which the threshold condition must remain true before the rule is
         * eligible to fire. This duration maps to the OCI Monitoring alarm pending duration.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("evaluationWindowInSeconds")
        private Integer evaluationWindowInSeconds;

        /**
         * The duration for which the threshold condition must remain true before the rule is
         * eligible to fire. This duration maps to the OCI Monitoring alarm pending duration.
         *
         * @param evaluationWindowInSeconds the value to set
         * @return this builder
         */
        public Builder evaluationWindowInSeconds(Integer evaluationWindowInSeconds) {
            this.evaluationWindowInSeconds = evaluationWindowInSeconds;
            this.__explicitlySet__.add("evaluationWindowInSeconds");
            return this;
        }
        /**
         * The direction-specific interval after a successful scaling workflow during which this
         * rule cannot trigger another action. Cooldown in one direction does not block the other
         * direction, and scheduled policies do not use cooldown.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("coolDownInSeconds")
        private Integer coolDownInSeconds;

        /**
         * The direction-specific interval after a successful scaling workflow during which this
         * rule cannot trigger another action. Cooldown in one direction does not block the other
         * direction, and scheduled policies do not use cooldown.
         *
         * @param coolDownInSeconds the value to set
         * @return this builder
         */
        public Builder coolDownInSeconds(Integer coolDownInSeconds) {
            this.coolDownInSeconds = coolDownInSeconds;
            this.__explicitlySet__.add("coolDownInSeconds");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AutoscalingThresholdRule build() {
            AutoscalingThresholdRule model =
                    new AutoscalingThresholdRule(
                            this.direction,
                            this.operator,
                            this.threshold,
                            this.adjustmentCount,
                            this.evaluationWindowInSeconds,
                            this.coolDownInSeconds);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AutoscalingThresholdRule model) {
            if (model.wasPropertyExplicitlySet("direction")) {
                this.direction(model.getDirection());
            }
            if (model.wasPropertyExplicitlySet("operator")) {
                this.operator(model.getOperator());
            }
            if (model.wasPropertyExplicitlySet("threshold")) {
                this.threshold(model.getThreshold());
            }
            if (model.wasPropertyExplicitlySet("adjustmentCount")) {
                this.adjustmentCount(model.getAdjustmentCount());
            }
            if (model.wasPropertyExplicitlySet("evaluationWindowInSeconds")) {
                this.evaluationWindowInSeconds(model.getEvaluationWindowInSeconds());
            }
            if (model.wasPropertyExplicitlySet("coolDownInSeconds")) {
                this.coolDownInSeconds(model.getCoolDownInSeconds());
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

    /** The direction in which read replica capacity changes when this rule fires. */
    public enum Direction implements com.oracle.bmc.http.internal.BmcEnum {
        ScaleOut("SCALE_OUT"),
        ScaleIn("SCALE_IN"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(Direction.class);

        private final String value;
        private static java.util.Map<String, Direction> map;

        static {
            map = new java.util.HashMap<>();
            for (Direction v : Direction.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        Direction(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static Direction create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'Direction', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /** The direction in which read replica capacity changes when this rule fires. */
    @com.fasterxml.jackson.annotation.JsonProperty("direction")
    private final Direction direction;

    /**
     * The direction in which read replica capacity changes when this rule fires.
     *
     * @return the value
     */
    public Direction getDirection() {
        return direction;
    }

    /** The comparison applied between the metric value and threshold. */
    public enum Operator implements com.oracle.bmc.http.internal.BmcEnum {
        Gte("GTE"),
        Lte("LTE"),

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
    /** The comparison applied between the metric value and threshold. */
    @com.fasterxml.jackson.annotation.JsonProperty("operator")
    private final Operator operator;

    /**
     * The comparison applied between the metric value and threshold.
     *
     * @return the value
     */
    public Operator getOperator() {
        return operator;
    }

    /** The metric value at which this rule becomes eligible to fire. */
    @com.fasterxml.jackson.annotation.JsonProperty("threshold")
    private final Double threshold;

    /**
     * The metric value at which this rule becomes eligible to fire.
     *
     * @return the value
     */
    public Double getThreshold() {
        return threshold;
    }

    /** The number of read replicas to add or remove when this rule fires. */
    @com.fasterxml.jackson.annotation.JsonProperty("adjustmentCount")
    private final Integer adjustmentCount;

    /**
     * The number of read replicas to add or remove when this rule fires.
     *
     * @return the value
     */
    public Integer getAdjustmentCount() {
        return adjustmentCount;
    }

    /**
     * The duration for which the threshold condition must remain true before the rule is eligible
     * to fire. This duration maps to the OCI Monitoring alarm pending duration.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("evaluationWindowInSeconds")
    private final Integer evaluationWindowInSeconds;

    /**
     * The duration for which the threshold condition must remain true before the rule is eligible
     * to fire. This duration maps to the OCI Monitoring alarm pending duration.
     *
     * @return the value
     */
    public Integer getEvaluationWindowInSeconds() {
        return evaluationWindowInSeconds;
    }

    /**
     * The direction-specific interval after a successful scaling workflow during which this rule
     * cannot trigger another action. Cooldown in one direction does not block the other direction,
     * and scheduled policies do not use cooldown.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("coolDownInSeconds")
    private final Integer coolDownInSeconds;

    /**
     * The direction-specific interval after a successful scaling workflow during which this rule
     * cannot trigger another action. Cooldown in one direction does not block the other direction,
     * and scheduled policies do not use cooldown.
     *
     * @return the value
     */
    public Integer getCoolDownInSeconds() {
        return coolDownInSeconds;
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
        sb.append("AutoscalingThresholdRule(");
        sb.append("super=").append(super.toString());
        sb.append("direction=").append(String.valueOf(this.direction));
        sb.append(", operator=").append(String.valueOf(this.operator));
        sb.append(", threshold=").append(String.valueOf(this.threshold));
        sb.append(", adjustmentCount=").append(String.valueOf(this.adjustmentCount));
        sb.append(", evaluationWindowInSeconds=")
                .append(String.valueOf(this.evaluationWindowInSeconds));
        sb.append(", coolDownInSeconds=").append(String.valueOf(this.coolDownInSeconds));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AutoscalingThresholdRule)) {
            return false;
        }

        AutoscalingThresholdRule other = (AutoscalingThresholdRule) o;
        return java.util.Objects.equals(this.direction, other.direction)
                && java.util.Objects.equals(this.operator, other.operator)
                && java.util.Objects.equals(this.threshold, other.threshold)
                && java.util.Objects.equals(this.adjustmentCount, other.adjustmentCount)
                && java.util.Objects.equals(
                        this.evaluationWindowInSeconds, other.evaluationWindowInSeconds)
                && java.util.Objects.equals(this.coolDownInSeconds, other.coolDownInSeconds)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.direction == null ? 43 : this.direction.hashCode());
        result = (result * PRIME) + (this.operator == null ? 43 : this.operator.hashCode());
        result = (result * PRIME) + (this.threshold == null ? 43 : this.threshold.hashCode());
        result =
                (result * PRIME)
                        + (this.adjustmentCount == null ? 43 : this.adjustmentCount.hashCode());
        result =
                (result * PRIME)
                        + (this.evaluationWindowInSeconds == null
                                ? 43
                                : this.evaluationWindowInSeconds.hashCode());
        result =
                (result * PRIME)
                        + (this.coolDownInSeconds == null ? 43 : this.coolDownInSeconds.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
