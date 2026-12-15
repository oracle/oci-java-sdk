/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Read-only labels projected from the authorized, pinned demand and item. Named optional fields may
 * be added. <br>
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
        builder = OccmCommittedCapacityContext.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmCommittedCapacityContext
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "demandDisplayName",
        "resourceName",
        "demandSignalNamespace"
    })
    public OccmCommittedCapacityContext(
            String demandDisplayName, String resourceName, String demandSignalNamespace) {
        super();
        this.demandDisplayName = demandDisplayName;
        this.resourceName = resourceName;
        this.demandSignalNamespace = demandSignalNamespace;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The display name of the demand signal. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandDisplayName")
        private String demandDisplayName;

        /**
         * The display name of the demand signal.
         *
         * @param demandDisplayName the value to set
         * @return this builder
         */
        public Builder demandDisplayName(String demandDisplayName) {
            this.demandDisplayName = demandDisplayName;
            this.__explicitlySet__.add("demandDisplayName");
            return this;
        }
        /** The name of the requested resource. */
        @com.fasterxml.jackson.annotation.JsonProperty("resourceName")
        private String resourceName;

        /**
         * The name of the requested resource.
         *
         * @param resourceName the value to set
         * @return this builder
         */
        public Builder resourceName(String resourceName) {
            this.resourceName = resourceName;
            this.__explicitlySet__.add("resourceName");
            return this;
        }
        /** The service namespace of the demand signal item. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalNamespace")
        private String demandSignalNamespace;

        /**
         * The service namespace of the demand signal item.
         *
         * @param demandSignalNamespace the value to set
         * @return this builder
         */
        public Builder demandSignalNamespace(String demandSignalNamespace) {
            this.demandSignalNamespace = demandSignalNamespace;
            this.__explicitlySet__.add("demandSignalNamespace");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OccmCommittedCapacityContext build() {
            OccmCommittedCapacityContext model =
                    new OccmCommittedCapacityContext(
                            this.demandDisplayName, this.resourceName, this.demandSignalNamespace);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmCommittedCapacityContext model) {
            if (model.wasPropertyExplicitlySet("demandDisplayName")) {
                this.demandDisplayName(model.getDemandDisplayName());
            }
            if (model.wasPropertyExplicitlySet("resourceName")) {
                this.resourceName(model.getResourceName());
            }
            if (model.wasPropertyExplicitlySet("demandSignalNamespace")) {
                this.demandSignalNamespace(model.getDemandSignalNamespace());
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

    /** The display name of the demand signal. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandDisplayName")
    private final String demandDisplayName;

    /**
     * The display name of the demand signal.
     *
     * @return the value
     */
    public String getDemandDisplayName() {
        return demandDisplayName;
    }

    /** The name of the requested resource. */
    @com.fasterxml.jackson.annotation.JsonProperty("resourceName")
    private final String resourceName;

    /**
     * The name of the requested resource.
     *
     * @return the value
     */
    public String getResourceName() {
        return resourceName;
    }

    /** The service namespace of the demand signal item. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalNamespace")
    private final String demandSignalNamespace;

    /**
     * The service namespace of the demand signal item.
     *
     * @return the value
     */
    public String getDemandSignalNamespace() {
        return demandSignalNamespace;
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
        sb.append("OccmCommittedCapacityContext(");
        sb.append("super=").append(super.toString());
        sb.append("demandDisplayName=").append(String.valueOf(this.demandDisplayName));
        sb.append(", resourceName=").append(String.valueOf(this.resourceName));
        sb.append(", demandSignalNamespace=").append(String.valueOf(this.demandSignalNamespace));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmCommittedCapacityContext)) {
            return false;
        }

        OccmCommittedCapacityContext other = (OccmCommittedCapacityContext) o;
        return java.util.Objects.equals(this.demandDisplayName, other.demandDisplayName)
                && java.util.Objects.equals(this.resourceName, other.resourceName)
                && java.util.Objects.equals(this.demandSignalNamespace, other.demandSignalNamespace)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.demandDisplayName == null ? 43 : this.demandDisplayName.hashCode());
        result = (result * PRIME) + (this.resourceName == null ? 43 : this.resourceName.hashCode());
        result =
                (result * PRIME)
                        + (this.demandSignalNamespace == null
                                ? 43
                                : this.demandSignalNamespace.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
