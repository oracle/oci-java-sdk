/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * Autoscaling capacity and policies for the read replicas scaling target. <br>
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
        builder = ReadReplicasAutoscalingTarget.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "scalingTarget")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ReadReplicasAutoscalingTarget extends AutoscalingTarget {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {

        @com.fasterxml.jackson.annotation.JsonProperty("capacity")
        private ReadReplicasAutoscalingTargetCapacity capacity;

        public Builder capacity(ReadReplicasAutoscalingTargetCapacity capacity) {
            this.capacity = capacity;
            this.__explicitlySet__.add("capacity");
            return this;
        }
        /**
         * Threshold and scheduled policies for this target. The target supports at most eight
         * policies: up to one threshold policy for each supported metric (currently CPU_UTILIZATION
         * and DATABASE_CONNECTIONS), and up to six scheduled policies. On update, this list
         * replaces the existing policies. An empty list removes all policies for the target and
         * causes no scaling actions.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("policies")
        private java.util.List<AutoscalingPolicyDetails> policies;

        /**
         * Threshold and scheduled policies for this target. The target supports at most eight
         * policies: up to one threshold policy for each supported metric (currently CPU_UTILIZATION
         * and DATABASE_CONNECTIONS), and up to six scheduled policies. On update, this list
         * replaces the existing policies. An empty list removes all policies for the target and
         * causes no scaling actions.
         *
         * @param policies the value to set
         * @return this builder
         */
        public Builder policies(java.util.List<AutoscalingPolicyDetails> policies) {
            this.policies = policies;
            this.__explicitlySet__.add("policies");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ReadReplicasAutoscalingTarget build() {
            ReadReplicasAutoscalingTarget model =
                    new ReadReplicasAutoscalingTarget(this.capacity, this.policies);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ReadReplicasAutoscalingTarget model) {
            if (model.wasPropertyExplicitlySet("capacity")) {
                this.capacity(model.getCapacity());
            }
            if (model.wasPropertyExplicitlySet("policies")) {
                this.policies(model.getPolicies());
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
    public ReadReplicasAutoscalingTarget(
            ReadReplicasAutoscalingTargetCapacity capacity,
            java.util.List<AutoscalingPolicyDetails> policies) {
        super();
        this.capacity = capacity;
        this.policies = policies;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("capacity")
    private final ReadReplicasAutoscalingTargetCapacity capacity;

    public ReadReplicasAutoscalingTargetCapacity getCapacity() {
        return capacity;
    }

    /**
     * Threshold and scheduled policies for this target. The target supports at most eight policies:
     * up to one threshold policy for each supported metric (currently CPU_UTILIZATION and
     * DATABASE_CONNECTIONS), and up to six scheduled policies. On update, this list replaces the
     * existing policies. An empty list removes all policies for the target and causes no scaling
     * actions.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("policies")
    private final java.util.List<AutoscalingPolicyDetails> policies;

    /**
     * Threshold and scheduled policies for this target. The target supports at most eight policies:
     * up to one threshold policy for each supported metric (currently CPU_UTILIZATION and
     * DATABASE_CONNECTIONS), and up to six scheduled policies. On update, this list replaces the
     * existing policies. An empty list removes all policies for the target and causes no scaling
     * actions.
     *
     * @return the value
     */
    public java.util.List<AutoscalingPolicyDetails> getPolicies() {
        return policies;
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
        sb.append("ReadReplicasAutoscalingTarget(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", capacity=").append(String.valueOf(this.capacity));
        sb.append(", policies=").append(String.valueOf(this.policies));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReadReplicasAutoscalingTarget)) {
            return false;
        }

        ReadReplicasAutoscalingTarget other = (ReadReplicasAutoscalingTarget) o;
        return java.util.Objects.equals(this.capacity, other.capacity)
                && java.util.Objects.equals(this.policies, other.policies)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.capacity == null ? 43 : this.capacity.hashCode());
        result = (result * PRIME) + (this.policies == null ? 43 : this.policies.hashCode());
        return result;
    }
}
