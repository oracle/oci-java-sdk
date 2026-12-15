/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.opensearch.model;

/**
 * Specifies customer logging status and configuration for the given resource <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20180828")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = CustomerLoggingDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CustomerLoggingDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "customerLoggingStatus",
        "sinkClusterId",
        "logRetentionDays"
    })
    public CustomerLoggingDetails(
            CustomerLoggingStatus customerLoggingStatus,
            String sinkClusterId,
            Integer logRetentionDays) {
        super();
        this.customerLoggingStatus = customerLoggingStatus;
        this.sinkClusterId = sinkClusterId;
        this.logRetentionDays = logRetentionDays;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The current status of customer logging for the given resource */
        @com.fasterxml.jackson.annotation.JsonProperty("customerLoggingStatus")
        private CustomerLoggingStatus customerLoggingStatus;

        /**
         * The current status of customer logging for the given resource
         *
         * @param customerLoggingStatus the value to set
         * @return this builder
         */
        public Builder customerLoggingStatus(CustomerLoggingStatus customerLoggingStatus) {
            this.customerLoggingStatus = customerLoggingStatus;
            this.__explicitlySet__.add("customerLoggingStatus");
            return this;
        }
        /** The ocid of the sink cluster */
        @com.fasterxml.jackson.annotation.JsonProperty("sinkClusterId")
        private String sinkClusterId;

        /**
         * The ocid of the sink cluster
         *
         * @param sinkClusterId the value to set
         * @return this builder
         */
        public Builder sinkClusterId(String sinkClusterId) {
            this.sinkClusterId = sinkClusterId;
            this.__explicitlySet__.add("sinkClusterId");
            return this;
        }
        /** the age of an index after which the index will get deleted by ISM policy */
        @com.fasterxml.jackson.annotation.JsonProperty("logRetentionDays")
        private Integer logRetentionDays;

        /**
         * the age of an index after which the index will get deleted by ISM policy
         *
         * @param logRetentionDays the value to set
         * @return this builder
         */
        public Builder logRetentionDays(Integer logRetentionDays) {
            this.logRetentionDays = logRetentionDays;
            this.__explicitlySet__.add("logRetentionDays");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public CustomerLoggingDetails build() {
            CustomerLoggingDetails model =
                    new CustomerLoggingDetails(
                            this.customerLoggingStatus, this.sinkClusterId, this.logRetentionDays);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CustomerLoggingDetails model) {
            if (model.wasPropertyExplicitlySet("customerLoggingStatus")) {
                this.customerLoggingStatus(model.getCustomerLoggingStatus());
            }
            if (model.wasPropertyExplicitlySet("sinkClusterId")) {
                this.sinkClusterId(model.getSinkClusterId());
            }
            if (model.wasPropertyExplicitlySet("logRetentionDays")) {
                this.logRetentionDays(model.getLogRetentionDays());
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

    /** The current status of customer logging for the given resource */
    @com.fasterxml.jackson.annotation.JsonProperty("customerLoggingStatus")
    private final CustomerLoggingStatus customerLoggingStatus;

    /**
     * The current status of customer logging for the given resource
     *
     * @return the value
     */
    public CustomerLoggingStatus getCustomerLoggingStatus() {
        return customerLoggingStatus;
    }

    /** The ocid of the sink cluster */
    @com.fasterxml.jackson.annotation.JsonProperty("sinkClusterId")
    private final String sinkClusterId;

    /**
     * The ocid of the sink cluster
     *
     * @return the value
     */
    public String getSinkClusterId() {
        return sinkClusterId;
    }

    /** the age of an index after which the index will get deleted by ISM policy */
    @com.fasterxml.jackson.annotation.JsonProperty("logRetentionDays")
    private final Integer logRetentionDays;

    /**
     * the age of an index after which the index will get deleted by ISM policy
     *
     * @return the value
     */
    public Integer getLogRetentionDays() {
        return logRetentionDays;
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
        sb.append("CustomerLoggingDetails(");
        sb.append("super=").append(super.toString());
        sb.append("customerLoggingStatus=").append(String.valueOf(this.customerLoggingStatus));
        sb.append(", sinkClusterId=").append(String.valueOf(this.sinkClusterId));
        sb.append(", logRetentionDays=").append(String.valueOf(this.logRetentionDays));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CustomerLoggingDetails)) {
            return false;
        }

        CustomerLoggingDetails other = (CustomerLoggingDetails) o;
        return java.util.Objects.equals(this.customerLoggingStatus, other.customerLoggingStatus)
                && java.util.Objects.equals(this.sinkClusterId, other.sinkClusterId)
                && java.util.Objects.equals(this.logRetentionDays, other.logRetentionDays)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.customerLoggingStatus == null
                                ? 43
                                : this.customerLoggingStatus.hashCode());
        result =
                (result * PRIME)
                        + (this.sinkClusterId == null ? 43 : this.sinkClusterId.hashCode());
        result =
                (result * PRIME)
                        + (this.logRetentionDays == null ? 43 : this.logRetentionDays.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
