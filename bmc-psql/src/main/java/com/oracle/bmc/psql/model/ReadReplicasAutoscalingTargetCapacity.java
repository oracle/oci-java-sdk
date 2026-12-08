/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.psql.model;

/**
 * Minimum and maximum read replica capacity for an autoscaling target. All read replicas, including
 * customer-created replicas, count toward these bounds. The minimum count must not exceed the
 * maximum count. <br>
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
        builder = ReadReplicasAutoscalingTargetCapacity.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ReadReplicasAutoscalingTargetCapacity
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"minimumCount", "maximumCount"})
    public ReadReplicasAutoscalingTargetCapacity(Integer minimumCount, Integer maximumCount) {
        super();
        this.minimumCount = minimumCount;
        this.maximumCount = maximumCount;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The minimum number of read replicas allowed for this target. */
        @com.fasterxml.jackson.annotation.JsonProperty("minimumCount")
        private Integer minimumCount;

        /**
         * The minimum number of read replicas allowed for this target.
         *
         * @param minimumCount the value to set
         * @return this builder
         */
        public Builder minimumCount(Integer minimumCount) {
            this.minimumCount = minimumCount;
            this.__explicitlySet__.add("minimumCount");
            return this;
        }
        /**
         * The maximum read replica capacity used for future autoscaling actions. A database system
         * may already have more read replicas than this value; in that case, autoscaling does not
         * add replicas while the current count is at or above the maximum. Scale-in removes only
         * autoscaling-created replicas and never removes customer-created replicas.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("maximumCount")
        private Integer maximumCount;

        /**
         * The maximum read replica capacity used for future autoscaling actions. A database system
         * may already have more read replicas than this value; in that case, autoscaling does not
         * add replicas while the current count is at or above the maximum. Scale-in removes only
         * autoscaling-created replicas and never removes customer-created replicas.
         *
         * @param maximumCount the value to set
         * @return this builder
         */
        public Builder maximumCount(Integer maximumCount) {
            this.maximumCount = maximumCount;
            this.__explicitlySet__.add("maximumCount");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ReadReplicasAutoscalingTargetCapacity build() {
            ReadReplicasAutoscalingTargetCapacity model =
                    new ReadReplicasAutoscalingTargetCapacity(this.minimumCount, this.maximumCount);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ReadReplicasAutoscalingTargetCapacity model) {
            if (model.wasPropertyExplicitlySet("minimumCount")) {
                this.minimumCount(model.getMinimumCount());
            }
            if (model.wasPropertyExplicitlySet("maximumCount")) {
                this.maximumCount(model.getMaximumCount());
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

    /** The minimum number of read replicas allowed for this target. */
    @com.fasterxml.jackson.annotation.JsonProperty("minimumCount")
    private final Integer minimumCount;

    /**
     * The minimum number of read replicas allowed for this target.
     *
     * @return the value
     */
    public Integer getMinimumCount() {
        return minimumCount;
    }

    /**
     * The maximum read replica capacity used for future autoscaling actions. A database system may
     * already have more read replicas than this value; in that case, autoscaling does not add
     * replicas while the current count is at or above the maximum. Scale-in removes only
     * autoscaling-created replicas and never removes customer-created replicas.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("maximumCount")
    private final Integer maximumCount;

    /**
     * The maximum read replica capacity used for future autoscaling actions. A database system may
     * already have more read replicas than this value; in that case, autoscaling does not add
     * replicas while the current count is at or above the maximum. Scale-in removes only
     * autoscaling-created replicas and never removes customer-created replicas.
     *
     * @return the value
     */
    public Integer getMaximumCount() {
        return maximumCount;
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
        sb.append("ReadReplicasAutoscalingTargetCapacity(");
        sb.append("super=").append(super.toString());
        sb.append("minimumCount=").append(String.valueOf(this.minimumCount));
        sb.append(", maximumCount=").append(String.valueOf(this.maximumCount));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReadReplicasAutoscalingTargetCapacity)) {
            return false;
        }

        ReadReplicasAutoscalingTargetCapacity other = (ReadReplicasAutoscalingTargetCapacity) o;
        return java.util.Objects.equals(this.minimumCount, other.minimumCount)
                && java.util.Objects.equals(this.maximumCount, other.maximumCount)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.minimumCount == null ? 43 : this.minimumCount.hashCode());
        result = (result * PRIME) + (this.maximumCount == null ? 43 : this.maximumCount.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
