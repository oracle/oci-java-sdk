/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * A quantity-only instruction for one existing demand signal item. Customers do not select
 * schedules, PORs, pools, locations or dates. <br>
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
        builder = RequestOccmCapacityMoveDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class RequestOccmCapacityMoveDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"requestedQuantity"})
    public RequestOccmCapacityMoveDetails(Long requestedQuantity) {
        super();
        this.requestedQuantity = requestedQuantity;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The exact positive quantity to move. Requests exceeding eligible capacity are rejected in
         * full rather than reduced.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("requestedQuantity")
        private Long requestedQuantity;

        /**
         * The exact positive quantity to move. Requests exceeding eligible capacity are rejected in
         * full rather than reduced.
         *
         * @param requestedQuantity the value to set
         * @return this builder
         */
        public Builder requestedQuantity(Long requestedQuantity) {
            this.requestedQuantity = requestedQuantity;
            this.__explicitlySet__.add("requestedQuantity");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public RequestOccmCapacityMoveDetails build() {
            RequestOccmCapacityMoveDetails model =
                    new RequestOccmCapacityMoveDetails(this.requestedQuantity);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(RequestOccmCapacityMoveDetails model) {
            if (model.wasPropertyExplicitlySet("requestedQuantity")) {
                this.requestedQuantity(model.getRequestedQuantity());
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
     * The exact positive quantity to move. Requests exceeding eligible capacity are rejected in
     * full rather than reduced.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("requestedQuantity")
    private final Long requestedQuantity;

    /**
     * The exact positive quantity to move. Requests exceeding eligible capacity are rejected in
     * full rather than reduced.
     *
     * @return the value
     */
    public Long getRequestedQuantity() {
        return requestedQuantity;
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
        sb.append("RequestOccmCapacityMoveDetails(");
        sb.append("super=").append(super.toString());
        sb.append("requestedQuantity=").append(String.valueOf(this.requestedQuantity));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RequestOccmCapacityMoveDetails)) {
            return false;
        }

        RequestOccmCapacityMoveDetails other = (RequestOccmCapacityMoveDetails) o;
        return java.util.Objects.equals(this.requestedQuantity, other.requestedQuantity)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.requestedQuantity == null ? 43 : this.requestedQuantity.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
