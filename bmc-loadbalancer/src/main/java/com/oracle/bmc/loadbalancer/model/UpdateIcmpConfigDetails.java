/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.loadbalancer.model;

/**
 * Configuration details for updating the backend set that controls whether the load balancer
 * responds to ICMP echo (ping) requests. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20170115")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = UpdateIcmpConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UpdateIcmpConfigDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"icmpBackendSetNames"})
    public UpdateIcmpConfigDetails(java.util.List<String> icmpBackendSetNames) {
        super();
        this.icmpBackendSetNames = icmpBackendSetNames;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The list of backend set names that control whether the load balancer responds to ICMP
         * echo (ping) requests. Ping requests are commonly used to verify that a network endpoint
         * is reachable. The current API supports specifying at most one backend set name.
         *
         * <p>A non-empty list configures or replaces the backend set used to control ping response
         * behavior. The backend set must exist on the load balancer and be reachable through the
         * effective data path of at least one listener. The effective data path includes a
         * listener's default backend set, path route set, or routing policy.
         *
         * <p>If this field is omitted or null, the existing ICMP backend set configuration is
         * preserved. Specify an empty list ({@code []}) to clear the configuration. After the
         * configuration is cleared, the load balancer uses its default ping response behavior.
         *
         * <p>Clearing the configuration does not require backend set existence or listener
         * reachability validation.
         *
         * <p>After the configuration is accepted, the Load Balancer service evaluates backend
         * health at runtime to determine whether to respond to ping requests.
         *
         * <p>Example: {@code ["example_backend_set"]}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("icmpBackendSetNames")
        private java.util.List<String> icmpBackendSetNames;

        /**
         * The list of backend set names that control whether the load balancer responds to ICMP
         * echo (ping) requests. Ping requests are commonly used to verify that a network endpoint
         * is reachable. The current API supports specifying at most one backend set name.
         *
         * <p>A non-empty list configures or replaces the backend set used to control ping response
         * behavior. The backend set must exist on the load balancer and be reachable through the
         * effective data path of at least one listener. The effective data path includes a
         * listener's default backend set, path route set, or routing policy.
         *
         * <p>If this field is omitted or null, the existing ICMP backend set configuration is
         * preserved. Specify an empty list ({@code []}) to clear the configuration. After the
         * configuration is cleared, the load balancer uses its default ping response behavior.
         *
         * <p>Clearing the configuration does not require backend set existence or listener
         * reachability validation.
         *
         * <p>After the configuration is accepted, the Load Balancer service evaluates backend
         * health at runtime to determine whether to respond to ping requests.
         *
         * <p>Example: {@code ["example_backend_set"]}
         *
         * @param icmpBackendSetNames the value to set
         * @return this builder
         */
        public Builder icmpBackendSetNames(java.util.List<String> icmpBackendSetNames) {
            this.icmpBackendSetNames = icmpBackendSetNames;
            this.__explicitlySet__.add("icmpBackendSetNames");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UpdateIcmpConfigDetails build() {
            UpdateIcmpConfigDetails model = new UpdateIcmpConfigDetails(this.icmpBackendSetNames);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateIcmpConfigDetails model) {
            if (model.wasPropertyExplicitlySet("icmpBackendSetNames")) {
                this.icmpBackendSetNames(model.getIcmpBackendSetNames());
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
     * The list of backend set names that control whether the load balancer responds to ICMP echo
     * (ping) requests. Ping requests are commonly used to verify that a network endpoint is
     * reachable. The current API supports specifying at most one backend set name.
     *
     * <p>A non-empty list configures or replaces the backend set used to control ping response
     * behavior. The backend set must exist on the load balancer and be reachable through the
     * effective data path of at least one listener. The effective data path includes a listener's
     * default backend set, path route set, or routing policy.
     *
     * <p>If this field is omitted or null, the existing ICMP backend set configuration is
     * preserved. Specify an empty list ({@code []}) to clear the configuration. After the
     * configuration is cleared, the load balancer uses its default ping response behavior.
     *
     * <p>Clearing the configuration does not require backend set existence or listener reachability
     * validation.
     *
     * <p>After the configuration is accepted, the Load Balancer service evaluates backend health at
     * runtime to determine whether to respond to ping requests.
     *
     * <p>Example: {@code ["example_backend_set"]}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("icmpBackendSetNames")
    private final java.util.List<String> icmpBackendSetNames;

    /**
     * The list of backend set names that control whether the load balancer responds to ICMP echo
     * (ping) requests. Ping requests are commonly used to verify that a network endpoint is
     * reachable. The current API supports specifying at most one backend set name.
     *
     * <p>A non-empty list configures or replaces the backend set used to control ping response
     * behavior. The backend set must exist on the load balancer and be reachable through the
     * effective data path of at least one listener. The effective data path includes a listener's
     * default backend set, path route set, or routing policy.
     *
     * <p>If this field is omitted or null, the existing ICMP backend set configuration is
     * preserved. Specify an empty list ({@code []}) to clear the configuration. After the
     * configuration is cleared, the load balancer uses its default ping response behavior.
     *
     * <p>Clearing the configuration does not require backend set existence or listener reachability
     * validation.
     *
     * <p>After the configuration is accepted, the Load Balancer service evaluates backend health at
     * runtime to determine whether to respond to ping requests.
     *
     * <p>Example: {@code ["example_backend_set"]}
     *
     * @return the value
     */
    public java.util.List<String> getIcmpBackendSetNames() {
        return icmpBackendSetNames;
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
        sb.append("UpdateIcmpConfigDetails(");
        sb.append("super=").append(super.toString());
        sb.append("icmpBackendSetNames=").append(String.valueOf(this.icmpBackendSetNames));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateIcmpConfigDetails)) {
            return false;
        }

        UpdateIcmpConfigDetails other = (UpdateIcmpConfigDetails) o;
        return java.util.Objects.equals(this.icmpBackendSetNames, other.icmpBackendSetNames)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.icmpBackendSetNames == null
                                ? 43
                                : this.icmpBackendSetNames.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
