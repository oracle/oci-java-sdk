/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Confirmed historical delivered capacity with saved ownership and event correlation. Retries do
 * not duplicate records. This is historical supply, not current inventory. Return every top-level
 * property, using JSON null for unknown optional facts. The supply timestamp is always present and
 * non-null. Resource properties contain only the capacity allocation identifier and delivered
 * quantity. Entries require an authoritative capacity allocation identifier and a positive
 * delivered quantity. <br>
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
        builder = OccmDemandSignalDeliveryResourceSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmDemandSignalDeliveryResourceSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "compartmentId",
        "demandSignalId",
        "demandSignalItemId",
        "demandSignalDeliveryId",
        "capacityMoveRequestId",
        "region",
        "availabilityDomain",
        "resourceProperties",
        "timeSupplied",
        "systemTags"
    })
    public OccmDemandSignalDeliveryResourceSummary(
            String compartmentId,
            String demandSignalId,
            String demandSignalItemId,
            String demandSignalDeliveryId,
            String capacityMoveRequestId,
            String region,
            String availabilityDomain,
            OccmDemandSignalDeliveryResourceProperties resourceProperties,
            java.util.Date timeSupplied,
            java.util.Map<String, java.util.Map<String, Object>> systemTags) {
        super();
        this.compartmentId = compartmentId;
        this.demandSignalId = demandSignalId;
        this.demandSignalItemId = demandSignalItemId;
        this.demandSignalDeliveryId = demandSignalDeliveryId;
        this.capacityMoveRequestId = capacityMoveRequestId;
        this.region = region;
        this.availabilityDomain = availabilityDomain;
        this.resourceProperties = resourceProperties;
        this.timeSupplied = timeSupplied;
        this.systemTags = systemTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The owning customer compartment OCID. */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The owning customer compartment OCID.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /** The exact demand signal OCID fulfilled by this resource. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
        private String demandSignalId;

        /**
         * The exact demand signal OCID fulfilled by this resource.
         *
         * @param demandSignalId the value to set
         * @return this builder
         */
        public Builder demandSignalId(String demandSignalId) {
            this.demandSignalId = demandSignalId;
            this.__explicitlySet__.add("demandSignalId");
            return this;
        }
        /** The exact demand signal item OCID fulfilled by this resource. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
        private String demandSignalItemId;

        /**
         * The exact demand signal item OCID fulfilled by this resource.
         *
         * @param demandSignalItemId the value to set
         * @return this builder
         */
        public Builder demandSignalItemId(String demandSignalItemId) {
            this.demandSignalItemId = demandSignalItemId;
            this.__explicitlySet__.add("demandSignalItemId");
            return this;
        }
        /** The demand signal delivery OCID attributed by the confirmed supply. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
        private String demandSignalDeliveryId;

        /**
         * The demand signal delivery OCID attributed by the confirmed supply.
         *
         * @param demandSignalDeliveryId the value to set
         * @return this builder
         */
        public Builder demandSignalDeliveryId(String demandSignalDeliveryId) {
            this.demandSignalDeliveryId = demandSignalDeliveryId;
            this.__explicitlySet__.add("demandSignalDeliveryId");
            return this;
        }
        /** The associated saved movement instruction, when one exists. */
        @com.fasterxml.jackson.annotation.JsonProperty("capacityMoveRequestId")
        private String capacityMoveRequestId;

        /**
         * The associated saved movement instruction, when one exists.
         *
         * @param capacityMoveRequestId the value to set
         * @return this builder
         */
        public Builder capacityMoveRequestId(String capacityMoveRequestId) {
            this.capacityMoveRequestId = capacityMoveRequestId;
            this.__explicitlySet__.add("capacityMoveRequestId");
            return this;
        }
        /** The authoritative region where the resource became available to the customer. */
        @com.fasterxml.jackson.annotation.JsonProperty("region")
        private String region;

        /**
         * The authoritative region where the resource became available to the customer.
         *
         * @param region the value to set
         * @return this builder
         */
        public Builder region(String region) {
            this.region = region;
            this.__explicitlySet__.add("region");
            return this;
        }
        /**
         * The customer-visible availability domain where the supplied resource is available, when
         * applicable.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("availabilityDomain")
        private String availabilityDomain;

        /**
         * The customer-visible availability domain where the supplied resource is available, when
         * applicable.
         *
         * @param availabilityDomain the value to set
         * @return this builder
         */
        public Builder availabilityDomain(String availabilityDomain) {
            this.availabilityDomain = availabilityDomain;
            this.__explicitlySet__.add("availabilityDomain");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("resourceProperties")
        private OccmDemandSignalDeliveryResourceProperties resourceProperties;

        public Builder resourceProperties(
                OccmDemandSignalDeliveryResourceProperties resourceProperties) {
            this.resourceProperties = resourceProperties;
            this.__explicitlySet__.add("resourceProperties");
            return this;
        }
        /**
         * The authoritative date and time the resource became available for use by the customer, in
         * RFC 3339 UTC format. Read DELIVERY_HANDOVER_TIME, which is actual resource availability.
         * Never substitute notification or record receipt time. Missing saved supply time is an
         * internal data error; the API returns 500 rather than substituting another timestamp.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeSupplied")
        private java.util.Date timeSupplied;

        /**
         * The authoritative date and time the resource became available for use by the customer, in
         * RFC 3339 UTC format. Read DELIVERY_HANDOVER_TIME, which is actual resource availability.
         * Never substitute notification or record receipt time. Missing saved supply time is an
         * internal data error; the API returns 500 rather than substituting another timestamp.
         *
         * @param timeSupplied the value to set
         * @return this builder
         */
        public Builder timeSupplied(java.util.Date timeSupplied) {
            this.timeSupplied = timeSupplied;
            this.__explicitlySet__.add("timeSupplied");
            return this;
        }
        /**
         * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
         * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
         */
        @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
        private java.util.Map<String, java.util.Map<String, Object>> systemTags;

        /**
         * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
         * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
         *
         * @param systemTags the value to set
         * @return this builder
         */
        public Builder systemTags(java.util.Map<String, java.util.Map<String, Object>> systemTags) {
            this.systemTags = systemTags;
            this.__explicitlySet__.add("systemTags");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OccmDemandSignalDeliveryResourceSummary build() {
            OccmDemandSignalDeliveryResourceSummary model =
                    new OccmDemandSignalDeliveryResourceSummary(
                            this.compartmentId,
                            this.demandSignalId,
                            this.demandSignalItemId,
                            this.demandSignalDeliveryId,
                            this.capacityMoveRequestId,
                            this.region,
                            this.availabilityDomain,
                            this.resourceProperties,
                            this.timeSupplied,
                            this.systemTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmDemandSignalDeliveryResourceSummary model) {
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalId")) {
                this.demandSignalId(model.getDemandSignalId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalItemId")) {
                this.demandSignalItemId(model.getDemandSignalItemId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalDeliveryId")) {
                this.demandSignalDeliveryId(model.getDemandSignalDeliveryId());
            }
            if (model.wasPropertyExplicitlySet("capacityMoveRequestId")) {
                this.capacityMoveRequestId(model.getCapacityMoveRequestId());
            }
            if (model.wasPropertyExplicitlySet("region")) {
                this.region(model.getRegion());
            }
            if (model.wasPropertyExplicitlySet("availabilityDomain")) {
                this.availabilityDomain(model.getAvailabilityDomain());
            }
            if (model.wasPropertyExplicitlySet("resourceProperties")) {
                this.resourceProperties(model.getResourceProperties());
            }
            if (model.wasPropertyExplicitlySet("timeSupplied")) {
                this.timeSupplied(model.getTimeSupplied());
            }
            if (model.wasPropertyExplicitlySet("systemTags")) {
                this.systemTags(model.getSystemTags());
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

    /** The owning customer compartment OCID. */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The owning customer compartment OCID.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** The exact demand signal OCID fulfilled by this resource. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
    private final String demandSignalId;

    /**
     * The exact demand signal OCID fulfilled by this resource.
     *
     * @return the value
     */
    public String getDemandSignalId() {
        return demandSignalId;
    }

    /** The exact demand signal item OCID fulfilled by this resource. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
    private final String demandSignalItemId;

    /**
     * The exact demand signal item OCID fulfilled by this resource.
     *
     * @return the value
     */
    public String getDemandSignalItemId() {
        return demandSignalItemId;
    }

    /** The demand signal delivery OCID attributed by the confirmed supply. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
    private final String demandSignalDeliveryId;

    /**
     * The demand signal delivery OCID attributed by the confirmed supply.
     *
     * @return the value
     */
    public String getDemandSignalDeliveryId() {
        return demandSignalDeliveryId;
    }

    /** The associated saved movement instruction, when one exists. */
    @com.fasterxml.jackson.annotation.JsonProperty("capacityMoveRequestId")
    private final String capacityMoveRequestId;

    /**
     * The associated saved movement instruction, when one exists.
     *
     * @return the value
     */
    public String getCapacityMoveRequestId() {
        return capacityMoveRequestId;
    }

    /** The authoritative region where the resource became available to the customer. */
    @com.fasterxml.jackson.annotation.JsonProperty("region")
    private final String region;

    /**
     * The authoritative region where the resource became available to the customer.
     *
     * @return the value
     */
    public String getRegion() {
        return region;
    }

    /**
     * The customer-visible availability domain where the supplied resource is available, when
     * applicable.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("availabilityDomain")
    private final String availabilityDomain;

    /**
     * The customer-visible availability domain where the supplied resource is available, when
     * applicable.
     *
     * @return the value
     */
    public String getAvailabilityDomain() {
        return availabilityDomain;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("resourceProperties")
    private final OccmDemandSignalDeliveryResourceProperties resourceProperties;

    public OccmDemandSignalDeliveryResourceProperties getResourceProperties() {
        return resourceProperties;
    }

    /**
     * The authoritative date and time the resource became available for use by the customer, in RFC
     * 3339 UTC format. Read DELIVERY_HANDOVER_TIME, which is actual resource availability. Never
     * substitute notification or record receipt time. Missing saved supply time is an internal data
     * error; the API returns 500 rather than substituting another timestamp.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeSupplied")
    private final java.util.Date timeSupplied;

    /**
     * The authoritative date and time the resource became available for use by the customer, in RFC
     * 3339 UTC format. Read DELIVERY_HANDOVER_TIME, which is actual resource availability. Never
     * substitute notification or record receipt time. Missing saved supply time is an internal data
     * error; the API returns 500 rather than substituting another timestamp.
     *
     * @return the value
     */
    public java.util.Date getTimeSupplied() {
        return timeSupplied;
    }

    /**
     * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
     */
    @com.fasterxml.jackson.annotation.JsonProperty("systemTags")
    private final java.util.Map<String, java.util.Map<String, Object>> systemTags;

    /**
     * System tags for this resource. Each key is predefined and scoped to a namespace. Example:
     * {@code {"orcl-cloud": {"free-tier-retained": "true"}}}
     *
     * @return the value
     */
    public java.util.Map<String, java.util.Map<String, Object>> getSystemTags() {
        return systemTags;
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
        sb.append("OccmDemandSignalDeliveryResourceSummary(");
        sb.append("super=").append(super.toString());
        sb.append("compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", demandSignalId=").append(String.valueOf(this.demandSignalId));
        sb.append(", demandSignalItemId=").append(String.valueOf(this.demandSignalItemId));
        sb.append(", demandSignalDeliveryId=").append(String.valueOf(this.demandSignalDeliveryId));
        sb.append(", capacityMoveRequestId=").append(String.valueOf(this.capacityMoveRequestId));
        sb.append(", region=").append(String.valueOf(this.region));
        sb.append(", availabilityDomain=").append(String.valueOf(this.availabilityDomain));
        sb.append(", resourceProperties=").append(String.valueOf(this.resourceProperties));
        sb.append(", timeSupplied=").append(String.valueOf(this.timeSupplied));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmDemandSignalDeliveryResourceSummary)) {
            return false;
        }

        OccmDemandSignalDeliveryResourceSummary other = (OccmDemandSignalDeliveryResourceSummary) o;
        return java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.demandSignalId, other.demandSignalId)
                && java.util.Objects.equals(this.demandSignalItemId, other.demandSignalItemId)
                && java.util.Objects.equals(
                        this.demandSignalDeliveryId, other.demandSignalDeliveryId)
                && java.util.Objects.equals(this.capacityMoveRequestId, other.capacityMoveRequestId)
                && java.util.Objects.equals(this.region, other.region)
                && java.util.Objects.equals(this.availabilityDomain, other.availabilityDomain)
                && java.util.Objects.equals(this.resourceProperties, other.resourceProperties)
                && java.util.Objects.equals(this.timeSupplied, other.timeSupplied)
                && java.util.Objects.equals(this.systemTags, other.systemTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.compartmentId == null ? 43 : this.compartmentId.hashCode());
        result =
                (result * PRIME)
                        + (this.demandSignalId == null ? 43 : this.demandSignalId.hashCode());
        result =
                (result * PRIME)
                        + (this.demandSignalItemId == null
                                ? 43
                                : this.demandSignalItemId.hashCode());
        result =
                (result * PRIME)
                        + (this.demandSignalDeliveryId == null
                                ? 43
                                : this.demandSignalDeliveryId.hashCode());
        result =
                (result * PRIME)
                        + (this.capacityMoveRequestId == null
                                ? 43
                                : this.capacityMoveRequestId.hashCode());
        result = (result * PRIME) + (this.region == null ? 43 : this.region.hashCode());
        result =
                (result * PRIME)
                        + (this.availabilityDomain == null
                                ? 43
                                : this.availabilityDomain.hashCode());
        result =
                (result * PRIME)
                        + (this.resourceProperties == null
                                ? 43
                                : this.resourceProperties.hashCode());
        result = (result * PRIME) + (this.timeSupplied == null ? 43 : this.timeSupplied.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
