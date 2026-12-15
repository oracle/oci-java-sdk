/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * The capacity allocation identifier and quantity associated with the confirmed delivery. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = OccmDemandSignalDeliveryResourceProperties.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmDemandSignalDeliveryResourceProperties
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"capacityAllocationId", "quantity"})
    public OccmDemandSignalDeliveryResourceProperties(String capacityAllocationId, Long quantity) {
        super();
        this.capacityAllocationId = capacityAllocationId;
        this.quantity = quantity;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The capacity allocation identifier reported in the partner execution details. */
        @com.fasterxml.jackson.annotation.JsonProperty("capacityAllocationId")
        private String capacityAllocationId;

        /**
         * The capacity allocation identifier reported in the partner execution details.
         *
         * @param capacityAllocationId the value to set
         * @return this builder
         */
        public Builder capacityAllocationId(String capacityAllocationId) {
            this.capacityAllocationId = capacityAllocationId;
            this.__explicitlySet__.add("capacityAllocationId");
            return this;
        }
        /** The delivered quantity reported as the partner execution report's top-level quantity. */
        @com.fasterxml.jackson.annotation.JsonProperty("quantity")
        private Long quantity;

        /**
         * The delivered quantity reported as the partner execution report's top-level quantity.
         *
         * @param quantity the value to set
         * @return this builder
         */
        public Builder quantity(Long quantity) {
            this.quantity = quantity;
            this.__explicitlySet__.add("quantity");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OccmDemandSignalDeliveryResourceProperties build() {
            OccmDemandSignalDeliveryResourceProperties model =
                    new OccmDemandSignalDeliveryResourceProperties(
                            this.capacityAllocationId, this.quantity);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmDemandSignalDeliveryResourceProperties model) {
            if (model.wasPropertyExplicitlySet("capacityAllocationId")) {
                this.capacityAllocationId(model.getCapacityAllocationId());
            }
            if (model.wasPropertyExplicitlySet("quantity")) {
                this.quantity(model.getQuantity());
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

    /** The capacity allocation identifier reported in the partner execution details. */
    @com.fasterxml.jackson.annotation.JsonProperty("capacityAllocationId")
    private final String capacityAllocationId;

    /**
     * The capacity allocation identifier reported in the partner execution details.
     *
     * @return the value
     */
    public String getCapacityAllocationId() {
        return capacityAllocationId;
    }

    /** The delivered quantity reported as the partner execution report's top-level quantity. */
    @com.fasterxml.jackson.annotation.JsonProperty("quantity")
    private final Long quantity;

    /**
     * The delivered quantity reported as the partner execution report's top-level quantity.
     *
     * @return the value
     */
    public Long getQuantity() {
        return quantity;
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
        sb.append("OccmDemandSignalDeliveryResourceProperties(");
        sb.append("super=").append(super.toString());
        sb.append("capacityAllocationId=").append(String.valueOf(this.capacityAllocationId));
        sb.append(", quantity=").append(String.valueOf(this.quantity));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmDemandSignalDeliveryResourceProperties)) {
            return false;
        }

        OccmDemandSignalDeliveryResourceProperties other =
                (OccmDemandSignalDeliveryResourceProperties) o;
        return java.util.Objects.equals(this.capacityAllocationId, other.capacityAllocationId)
                && java.util.Objects.equals(this.quantity, other.quantity)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.capacityAllocationId == null
                                ? 43
                                : this.capacityAllocationId.hashCode());
        result = (result * PRIME) + (this.quantity == null ? 43 : this.quantity.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
