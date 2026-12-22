/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Configuration settings to update for short-term memory optimization. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"condenserConfigModelId"})
    public EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail(
            String condenserConfigModelId) {
        super();
        this.condenserConfigModelId = condenserConfigModelId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Identifier for the condenser model. */
        @com.fasterxml.jackson.annotation.JsonProperty("condenserConfigModelId")
        private String condenserConfigModelId;

        /**
         * Identifier for the condenser model.
         *
         * @param condenserConfigModelId the value to set
         * @return this builder
         */
        public Builder condenserConfigModelId(String condenserConfigModelId) {
            this.condenserConfigModelId = condenserConfigModelId;
            this.__explicitlySet__.add("condenserConfigModelId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail build() {
            EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail model =
                    new EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail(
                            this.condenserConfigModelId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("condenserConfigModelId")) {
                this.condenserConfigModelId(model.getCondenserConfigModelId());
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

    /** Identifier for the condenser model. */
    @com.fasterxml.jackson.annotation.JsonProperty("condenserConfigModelId")
    private final String condenserConfigModelId;

    /**
     * Identifier for the condenser model.
     *
     * @return the value
     */
    public String getCondenserConfigModelId() {
        return condenserConfigModelId;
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
        sb.append("EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("condenserConfigModelId=").append(String.valueOf(this.condenserConfigModelId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail)) {
            return false;
        }

        EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail other =
                (EnterpriseAiShortTermMemoryOptimizationConfigUpdateDetail) o;
        return java.util.Objects.equals(this.condenserConfigModelId, other.condenserConfigModelId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.condenserConfigModelId == null
                                ? 43
                                : this.condenserConfigModelId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
