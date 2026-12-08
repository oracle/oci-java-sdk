/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * A point-in-time scheduled autoscaling action. The target capacity remains the active scheduled
 * baseline until another valid scheduled action or policy update changes it. <br>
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
        builder = ScheduledAutoscalingPolicy.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "policyType")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ScheduledAutoscalingPolicy extends AutoscalingPolicyDetails {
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
        /**
         * The read replica count applied when this policy fires. The value must be within the
         * target's configured minimumCount and maximumCount, inclusive.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("targetCapacity")
        private Integer targetCapacity;

        /**
         * The read replica count applied when this policy fires. The value must be within the
         * target's configured minimumCount and maximumCount, inclusive.
         *
         * @param targetCapacity the value to set
         * @return this builder
         */
        public Builder targetCapacity(Integer targetCapacity) {
            this.targetCapacity = targetCapacity;
            this.__explicitlySet__.add("targetCapacity");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("executionSchedule")
        private AutoscalingExecutionSchedule executionSchedule;

        public Builder executionSchedule(AutoscalingExecutionSchedule executionSchedule) {
            this.executionSchedule = executionSchedule;
            this.__explicitlySet__.add("executionSchedule");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ScheduledAutoscalingPolicy build() {
            ScheduledAutoscalingPolicy model =
                    new ScheduledAutoscalingPolicy(
                            this.displayName,
                            this.isEnabled,
                            this.targetCapacity,
                            this.executionSchedule);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ScheduledAutoscalingPolicy model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("isEnabled")) {
                this.isEnabled(model.getIsEnabled());
            }
            if (model.wasPropertyExplicitlySet("targetCapacity")) {
                this.targetCapacity(model.getTargetCapacity());
            }
            if (model.wasPropertyExplicitlySet("executionSchedule")) {
                this.executionSchedule(model.getExecutionSchedule());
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
    public ScheduledAutoscalingPolicy(
            String displayName,
            Boolean isEnabled,
            Integer targetCapacity,
            AutoscalingExecutionSchedule executionSchedule) {
        super(displayName, isEnabled);
        this.targetCapacity = targetCapacity;
        this.executionSchedule = executionSchedule;
    }

    /**
     * The read replica count applied when this policy fires. The value must be within the target's
     * configured minimumCount and maximumCount, inclusive.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("targetCapacity")
    private final Integer targetCapacity;

    /**
     * The read replica count applied when this policy fires. The value must be within the target's
     * configured minimumCount and maximumCount, inclusive.
     *
     * @return the value
     */
    public Integer getTargetCapacity() {
        return targetCapacity;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("executionSchedule")
    private final AutoscalingExecutionSchedule executionSchedule;

    public AutoscalingExecutionSchedule getExecutionSchedule() {
        return executionSchedule;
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
        sb.append("ScheduledAutoscalingPolicy(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", targetCapacity=").append(String.valueOf(this.targetCapacity));
        sb.append(", executionSchedule=").append(String.valueOf(this.executionSchedule));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ScheduledAutoscalingPolicy)) {
            return false;
        }

        ScheduledAutoscalingPolicy other = (ScheduledAutoscalingPolicy) o;
        return java.util.Objects.equals(this.targetCapacity, other.targetCapacity)
                && java.util.Objects.equals(this.executionSchedule, other.executionSchedule)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.targetCapacity == null ? 43 : this.targetCapacity.hashCode());
        result =
                (result * PRIME)
                        + (this.executionSchedule == null ? 43 : this.executionSchedule.hashCode());
        return result;
    }
}
