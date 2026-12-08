/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.loadbalancer.model;

/**
 * The ICMP ping response configuration for a load balancer. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = IcmpConfig.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class IcmpConfig extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"icmpResponseBasedOn", "icmpBackendSetNames"})
    public IcmpConfig(
            IcmpResponseBasedOn icmpResponseBasedOn, java.util.List<String> icmpBackendSetNames) {
        super();
        this.icmpResponseBasedOn = icmpResponseBasedOn;
        this.icmpBackendSetNames = icmpBackendSetNames;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The source used to determine whether the load balancer responds to ICMP echo (ping)
         * requests.
         *
         * <p>{@code VIP} - VIP refers to the load balancer's IP address. No ICMP backend set is
         * configured, so the load balancer uses the VIP's default reachability behavior. * {@code
         * BACKEND_SET} - The backend set in {@code icmpBackendSetNames} controls whether the load
         * balancer responds to ICMP echo requests.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("icmpResponseBasedOn")
        private IcmpResponseBasedOn icmpResponseBasedOn;

        /**
         * The source used to determine whether the load balancer responds to ICMP echo (ping)
         * requests.
         *
         * <p>{@code VIP} - VIP refers to the load balancer's IP address. No ICMP backend set is
         * configured, so the load balancer uses the VIP's default reachability behavior. * {@code
         * BACKEND_SET} - The backend set in {@code icmpBackendSetNames} controls whether the load
         * balancer responds to ICMP echo requests.
         *
         * @param icmpResponseBasedOn the value to set
         * @return this builder
         */
        public Builder icmpResponseBasedOn(IcmpResponseBasedOn icmpResponseBasedOn) {
            this.icmpResponseBasedOn = icmpResponseBasedOn;
            this.__explicitlySet__.add("icmpResponseBasedOn");
            return this;
        }
        /**
         * The list of backend set names that control whether the load balancer responds to ICMP
         * echo (ping) requests. Ping requests are commonly used to verify that a network endpoint
         * is reachable.
         *
         * <p>Each backend set specified in this field controls whether the load balancer responds
         * to ping requests.
         *
         * <p>This field is present only when {@code icmpResponseBasedOn} is {@code BACKEND_SET}.
         * When {@code icmpResponseBasedOn} is {@code VIP}, this field is omitted.
         *
         * <p>Example: {@code ["example_backend_set"]}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("icmpBackendSetNames")
        private java.util.List<String> icmpBackendSetNames;

        /**
         * The list of backend set names that control whether the load balancer responds to ICMP
         * echo (ping) requests. Ping requests are commonly used to verify that a network endpoint
         * is reachable.
         *
         * <p>Each backend set specified in this field controls whether the load balancer responds
         * to ping requests.
         *
         * <p>This field is present only when {@code icmpResponseBasedOn} is {@code BACKEND_SET}.
         * When {@code icmpResponseBasedOn} is {@code VIP}, this field is omitted.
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

        public IcmpConfig build() {
            IcmpConfig model = new IcmpConfig(this.icmpResponseBasedOn, this.icmpBackendSetNames);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(IcmpConfig model) {
            if (model.wasPropertyExplicitlySet("icmpResponseBasedOn")) {
                this.icmpResponseBasedOn(model.getIcmpResponseBasedOn());
            }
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
     * The source used to determine whether the load balancer responds to ICMP echo (ping) requests.
     *
     * <p>{@code VIP} - VIP refers to the load balancer's IP address. No ICMP backend set is
     * configured, so the load balancer uses the VIP's default reachability behavior. * {@code
     * BACKEND_SET} - The backend set in {@code icmpBackendSetNames} controls whether the load
     * balancer responds to ICMP echo requests.
     */
    public enum IcmpResponseBasedOn implements com.oracle.bmc.http.internal.BmcEnum {
        Vip("VIP"),
        BackendSet("BACKEND_SET"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(IcmpResponseBasedOn.class);

        private final String value;
        private static java.util.Map<String, IcmpResponseBasedOn> map;

        static {
            map = new java.util.HashMap<>();
            for (IcmpResponseBasedOn v : IcmpResponseBasedOn.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        IcmpResponseBasedOn(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static IcmpResponseBasedOn create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'IcmpResponseBasedOn', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * The source used to determine whether the load balancer responds to ICMP echo (ping) requests.
     *
     * <p>{@code VIP} - VIP refers to the load balancer's IP address. No ICMP backend set is
     * configured, so the load balancer uses the VIP's default reachability behavior. * {@code
     * BACKEND_SET} - The backend set in {@code icmpBackendSetNames} controls whether the load
     * balancer responds to ICMP echo requests.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("icmpResponseBasedOn")
    private final IcmpResponseBasedOn icmpResponseBasedOn;

    /**
     * The source used to determine whether the load balancer responds to ICMP echo (ping) requests.
     *
     * <p>{@code VIP} - VIP refers to the load balancer's IP address. No ICMP backend set is
     * configured, so the load balancer uses the VIP's default reachability behavior. * {@code
     * BACKEND_SET} - The backend set in {@code icmpBackendSetNames} controls whether the load
     * balancer responds to ICMP echo requests.
     *
     * @return the value
     */
    public IcmpResponseBasedOn getIcmpResponseBasedOn() {
        return icmpResponseBasedOn;
    }

    /**
     * The list of backend set names that control whether the load balancer responds to ICMP echo
     * (ping) requests. Ping requests are commonly used to verify that a network endpoint is
     * reachable.
     *
     * <p>Each backend set specified in this field controls whether the load balancer responds to
     * ping requests.
     *
     * <p>This field is present only when {@code icmpResponseBasedOn} is {@code BACKEND_SET}. When
     * {@code icmpResponseBasedOn} is {@code VIP}, this field is omitted.
     *
     * <p>Example: {@code ["example_backend_set"]}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("icmpBackendSetNames")
    private final java.util.List<String> icmpBackendSetNames;

    /**
     * The list of backend set names that control whether the load balancer responds to ICMP echo
     * (ping) requests. Ping requests are commonly used to verify that a network endpoint is
     * reachable.
     *
     * <p>Each backend set specified in this field controls whether the load balancer responds to
     * ping requests.
     *
     * <p>This field is present only when {@code icmpResponseBasedOn} is {@code BACKEND_SET}. When
     * {@code icmpResponseBasedOn} is {@code VIP}, this field is omitted.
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
        sb.append("IcmpConfig(");
        sb.append("super=").append(super.toString());
        sb.append("icmpResponseBasedOn=").append(String.valueOf(this.icmpResponseBasedOn));
        sb.append(", icmpBackendSetNames=").append(String.valueOf(this.icmpBackendSetNames));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IcmpConfig)) {
            return false;
        }

        IcmpConfig other = (IcmpConfig) o;
        return java.util.Objects.equals(this.icmpResponseBasedOn, other.icmpResponseBasedOn)
                && java.util.Objects.equals(this.icmpBackendSetNames, other.icmpBackendSetNames)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.icmpResponseBasedOn == null
                                ? 43
                                : this.icmpResponseBasedOn.hashCode());
        result =
                (result * PRIME)
                        + (this.icmpBackendSetNames == null
                                ? 43
                                : this.icmpBackendSetNames.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
