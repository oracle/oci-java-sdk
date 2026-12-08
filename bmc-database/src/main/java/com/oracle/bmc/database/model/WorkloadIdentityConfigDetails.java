/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.database.model;

/**
 * The Workload Identity Configuration details to enable on the DB layer. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20160918")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = WorkloadIdentityConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class WorkloadIdentityConfigDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"providerConfigs"})
    public WorkloadIdentityConfigDetails(
            java.util.List<WorkloadIdentityProviderConfigBase> providerConfigs) {
        super();
        this.providerConfigs = providerConfigs;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Zero or more cloud provider workload identity configurations for this PDB. */
        @com.fasterxml.jackson.annotation.JsonProperty("providerConfigs")
        private java.util.List<WorkloadIdentityProviderConfigBase> providerConfigs;

        /**
         * Zero or more cloud provider workload identity configurations for this PDB.
         *
         * @param providerConfigs the value to set
         * @return this builder
         */
        public Builder providerConfigs(
                java.util.List<WorkloadIdentityProviderConfigBase> providerConfigs) {
            this.providerConfigs = providerConfigs;
            this.__explicitlySet__.add("providerConfigs");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public WorkloadIdentityConfigDetails build() {
            WorkloadIdentityConfigDetails model =
                    new WorkloadIdentityConfigDetails(this.providerConfigs);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(WorkloadIdentityConfigDetails model) {
            if (model.wasPropertyExplicitlySet("providerConfigs")) {
                this.providerConfigs(model.getProviderConfigs());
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

    /** Zero or more cloud provider workload identity configurations for this PDB. */
    @com.fasterxml.jackson.annotation.JsonProperty("providerConfigs")
    private final java.util.List<WorkloadIdentityProviderConfigBase> providerConfigs;

    /**
     * Zero or more cloud provider workload identity configurations for this PDB.
     *
     * @return the value
     */
    public java.util.List<WorkloadIdentityProviderConfigBase> getProviderConfigs() {
        return providerConfigs;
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
        sb.append("WorkloadIdentityConfigDetails(");
        sb.append("super=").append(super.toString());
        sb.append("providerConfigs=").append(String.valueOf(this.providerConfigs));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof WorkloadIdentityConfigDetails)) {
            return false;
        }

        WorkloadIdentityConfigDetails other = (WorkloadIdentityConfigDetails) o;
        return java.util.Objects.equals(this.providerConfigs, other.providerConfigs)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.providerConfigs == null ? 43 : this.providerConfigs.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
