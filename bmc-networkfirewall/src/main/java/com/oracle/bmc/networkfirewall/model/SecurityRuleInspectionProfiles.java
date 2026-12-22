/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.networkfirewall.model;

/**
 * Inspection profiles to apply after a Security Rule matches traffic. Inspection profiles are
 * supported only when the rule {@code action} is ALLOW, or when the rule {@code action} is INSPECT
 * and {@code inspection} is INTRUSION_DETECTION or INTRUSION_PREVENTION. The service rejects
 * inspection profiles for DROP, REJECT, or incompatible inspection settings. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20230501")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = SecurityRuleInspectionProfiles.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class SecurityRuleInspectionProfiles
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"urlFilteringProfileName"})
    public SecurityRuleInspectionProfiles(String urlFilteringProfileName) {
        super();
        this.urlFilteringProfileName = urlFilteringProfileName;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Name of a URL filtering profile in the same Network Firewall Policy. */
        @com.fasterxml.jackson.annotation.JsonProperty("urlFilteringProfileName")
        private String urlFilteringProfileName;

        /**
         * Name of a URL filtering profile in the same Network Firewall Policy.
         *
         * @param urlFilteringProfileName the value to set
         * @return this builder
         */
        public Builder urlFilteringProfileName(String urlFilteringProfileName) {
            this.urlFilteringProfileName = urlFilteringProfileName;
            this.__explicitlySet__.add("urlFilteringProfileName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public SecurityRuleInspectionProfiles build() {
            SecurityRuleInspectionProfiles model =
                    new SecurityRuleInspectionProfiles(this.urlFilteringProfileName);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(SecurityRuleInspectionProfiles model) {
            if (model.wasPropertyExplicitlySet("urlFilteringProfileName")) {
                this.urlFilteringProfileName(model.getUrlFilteringProfileName());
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

    /** Name of a URL filtering profile in the same Network Firewall Policy. */
    @com.fasterxml.jackson.annotation.JsonProperty("urlFilteringProfileName")
    private final String urlFilteringProfileName;

    /**
     * Name of a URL filtering profile in the same Network Firewall Policy.
     *
     * @return the value
     */
    public String getUrlFilteringProfileName() {
        return urlFilteringProfileName;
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
        sb.append("SecurityRuleInspectionProfiles(");
        sb.append("super=").append(super.toString());
        sb.append("urlFilteringProfileName=").append(String.valueOf(this.urlFilteringProfileName));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SecurityRuleInspectionProfiles)) {
            return false;
        }

        SecurityRuleInspectionProfiles other = (SecurityRuleInspectionProfiles) o;
        return java.util.Objects.equals(this.urlFilteringProfileName, other.urlFilteringProfileName)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.urlFilteringProfileName == null
                                ? 43
                                : this.urlFilteringProfileName.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
