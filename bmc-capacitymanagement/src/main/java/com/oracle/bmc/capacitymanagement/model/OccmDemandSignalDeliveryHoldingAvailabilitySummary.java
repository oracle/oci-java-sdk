/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * Physical capacity currently in one HOLDING allocation entry. Include the entry while
 * holdingQuantity is positive, even after timeExpires; remove it when its effective holding
 * quantity becomes zero or movement is final. Each distinct partner allocation, including a split
 * allocation, has a separate entry even when dates match. Partner allocation identifiers and
 * snapshot versions remain internal. Newer authoritative snapshots update the same entry and
 * retries do not add entries. Pending and requestable balances are provided by fulfillment;
 * customers submit movement against an item. Return unknown optional facts as JSON null. Never
 * substitute record creation, receipt or snapshot version time for physical availability. <br>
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
        builder = OccmDemandSignalDeliveryHoldingAvailabilitySummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmDemandSignalDeliveryHoldingAvailabilitySummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "compartmentId",
        "demandSignalDeliveryId",
        "demandSignalId",
        "demandSignalItemId",
        "holdingQuantity",
        "sourceLocation",
        "timeOciCommitted",
        "timeAvailable",
        "expiryIntervalInDays",
        "timeExpires",
        "timeUpdated",
        "context",
        "systemTags"
    })
    public OccmDemandSignalDeliveryHoldingAvailabilitySummary(
            String compartmentId,
            String demandSignalDeliveryId,
            String demandSignalId,
            String demandSignalItemId,
            Long holdingQuantity,
            OccmCommittedCapacityLocation sourceLocation,
            java.util.Date timeOciCommitted,
            java.util.Date timeAvailable,
            Long expiryIntervalInDays,
            java.util.Date timeExpires,
            java.util.Date timeUpdated,
            OccmCommittedCapacityContext context,
            java.util.Map<String, java.util.Map<String, Object>> systemTags) {
        super();
        this.compartmentId = compartmentId;
        this.demandSignalDeliveryId = demandSignalDeliveryId;
        this.demandSignalId = demandSignalId;
        this.demandSignalItemId = demandSignalItemId;
        this.holdingQuantity = holdingQuantity;
        this.sourceLocation = sourceLocation;
        this.timeOciCommitted = timeOciCommitted;
        this.timeAvailable = timeAvailable;
        this.expiryIntervalInDays = expiryIntervalInDays;
        this.timeExpires = timeExpires;
        this.timeUpdated = timeUpdated;
        this.context = context;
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
        /** The demand signal delivery OCID associated with the reported holding entry. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
        private String demandSignalDeliveryId;

        /**
         * The demand signal delivery OCID associated with the reported holding entry.
         *
         * @param demandSignalDeliveryId the value to set
         * @return this builder
         */
        public Builder demandSignalDeliveryId(String demandSignalDeliveryId) {
            this.demandSignalDeliveryId = demandSignalDeliveryId;
            this.__explicitlySet__.add("demandSignalDeliveryId");
            return this;
        }
        /** The exact demand signal OCID. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
        private String demandSignalId;

        /**
         * The exact demand signal OCID.
         *
         * @param demandSignalId the value to set
         * @return this builder
         */
        public Builder demandSignalId(String demandSignalId) {
            this.demandSignalId = demandSignalId;
            this.__explicitlySet__.add("demandSignalId");
            return this;
        }
        /** The exact demand signal item OCID. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
        private String demandSignalItemId;

        /**
         * The exact demand signal item OCID.
         *
         * @param demandSignalItemId the value to set
         * @return this builder
         */
        public Builder demandSignalItemId(String demandSignalItemId) {
            this.demandSignalItemId = demandSignalItemId;
            this.__explicitlySet__.add("demandSignalItemId");
            return this;
        }
        /**
         * Effective physical quantity in this entry, including capacity covered by pending movement
         * requests. When a split creates an accepted child, deduct that child's whole portion from
         * the original's latest reported balance while movement is pending. The accepted child has
         * a separate holding entry. After its final update reports the original's reduced balance,
         * stop deducting the completed child and exclude its entry. Never subtract the same portion
         * twice or write inferred balances on read. Saving a movement request alone does not reduce
         * holding. The fulfillment requestableQuantity determines how much more the customer can
         * request; this entry's quantity is not an action limit.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("holdingQuantity")
        private Long holdingQuantity;

        /**
         * Effective physical quantity in this entry, including capacity covered by pending movement
         * requests. When a split creates an accepted child, deduct that child's whole portion from
         * the original's latest reported balance while movement is pending. The accepted child has
         * a separate holding entry. After its final update reports the original's reduced balance,
         * stop deducting the completed child and exclude its entry. Never subtract the same portion
         * twice or write inferred balances on read. Saving a movement request alone does not reduce
         * holding. The fulfillment requestableQuantity determines how much more the customer can
         * request; this entry's quantity is not an action limit.
         *
         * @param holdingQuantity the value to set
         * @return this builder
         */
        public Builder holdingQuantity(Long holdingQuantity) {
            this.holdingQuantity = holdingQuantity;
            this.__explicitlySet__.add("holdingQuantity");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("sourceLocation")
        private OccmCommittedCapacityLocation sourceLocation;

        public Builder sourceLocation(OccmCommittedCapacityLocation sourceLocation) {
            this.sourceLocation = sourceLocation;
            this.__explicitlySet__.add("sourceLocation");
            return this;
        }
        /**
         * The latest saved timeDelivered of the associated Kiev delivery, rendered in UTC. Return
         * null when missing or invalid. A saved date-only value is interpreted at UTC midnight.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeOciCommitted")
        private java.util.Date timeOciCommitted;

        /**
         * The latest saved timeDelivered of the associated Kiev delivery, rendered in UTC. Return
         * null when missing or invalid. A saved date-only value is interpreted at UTC midnight.
         *
         * @param timeOciCommitted the value to set
         * @return this builder
         */
        public Builder timeOciCommitted(java.util.Date timeOciCommitted) {
            this.timeOciCommitted = timeOciCommitted;
            this.__explicitlySet__.add("timeOciCommitted");
            return this;
        }
        /**
         * PARTNER_ALLOCATION_CREATION_TIME, the authoritative date and time capacity first became
         * physically available in this holding entry, in RFC 3339 format. Quantity reductions,
         * newer snapshots and retries do not reset this time. Preserve actual arrival history for
         * any later additions. This field is always present and non-null. Missing saved physical
         * availability is an internal data error; the API returns 500 rather than substituting
         * another timestamp. Do not infer it from SDS record creation, receipt time or partner
         * snapshot version.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeAvailable")
        private java.util.Date timeAvailable;

        /**
         * PARTNER_ALLOCATION_CREATION_TIME, the authoritative date and time capacity first became
         * physically available in this holding entry, in RFC 3339 format. Quantity reductions,
         * newer snapshots and retries do not reset this time. Preserve actual arrival history for
         * any later additions. This field is always present and non-null. Missing saved physical
         * availability is an internal data error; the API returns 500 rather than substituting
         * another timestamp. Do not infer it from SDS record creation, receipt time or partner
         * snapshot version.
         *
         * @param timeAvailable the value to set
         * @return this builder
         */
        public Builder timeAvailable(java.util.Date timeAvailable) {
            this.timeAvailable = timeAvailable;
            this.__explicitlySet__.add("timeAvailable");
            return this;
        }
        /**
         * Complete elapsed UTC days between max(timeOciCommitted, timeAvailable) and the stored
         * timeExpires. Discard partial days. Return null when an input is unknown or expiry
         * precedes the later input. This field does not recalculate or change the stored expiry.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("expiryIntervalInDays")
        private Long expiryIntervalInDays;

        /**
         * Complete elapsed UTC days between max(timeOciCommitted, timeAvailable) and the stored
         * timeExpires. Discard partial days. Return null when an input is unknown or expiry
         * precedes the later input. This field does not recalculate or change the stored expiry.
         *
         * @param expiryIntervalInDays the value to set
         * @return this builder
         */
        public Builder expiryIntervalInDays(Long expiryIntervalInDays) {
            this.expiryIntervalInDays = expiryIntervalInDays;
            this.__explicitlySet__.add("expiryIntervalInDays");
            return this;
        }
        /**
         * The stored OCCM_PARTNER_ALLOCATION.TIME_EXPIRES, returned directly in UTC without
         * recomputing a deadline. Expired entries remain visible while holdingQuantity is positive.
         * Return null when the stored expiry is unknown.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeExpires")
        private java.util.Date timeExpires;

        /**
         * The stored OCCM_PARTNER_ALLOCATION.TIME_EXPIRES, returned directly in UTC without
         * recomputing a deadline. Expired entries remain visible while holdingQuantity is positive.
         * Return null when the stored expiry is unknown.
         *
         * @param timeExpires the value to set
         * @return this builder
         */
        public Builder timeExpires(java.util.Date timeExpires) {
            this.timeExpires = timeExpires;
            this.__explicitlySet__.add("timeExpires");
            return this;
        }
        /**
         * The reported PARTNER_ALLOCATION_UPDATE_TIME, separate from database audit UPDATED_AT.
         * Return null when unknown. Equivalent reads do not modify this value.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
        private java.util.Date timeUpdated;

        /**
         * The reported PARTNER_ALLOCATION_UPDATE_TIME, separate from database audit UPDATED_AT.
         * Return null when unknown. Equivalent reads do not modify this value.
         *
         * @param timeUpdated the value to set
         * @return this builder
         */
        public Builder timeUpdated(java.util.Date timeUpdated) {
            this.timeUpdated = timeUpdated;
            this.__explicitlySet__.add("timeUpdated");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("context")
        private OccmCommittedCapacityContext context;

        public Builder context(OccmCommittedCapacityContext context) {
            this.context = context;
            this.__explicitlySet__.add("context");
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

        public OccmDemandSignalDeliveryHoldingAvailabilitySummary build() {
            OccmDemandSignalDeliveryHoldingAvailabilitySummary model =
                    new OccmDemandSignalDeliveryHoldingAvailabilitySummary(
                            this.compartmentId,
                            this.demandSignalDeliveryId,
                            this.demandSignalId,
                            this.demandSignalItemId,
                            this.holdingQuantity,
                            this.sourceLocation,
                            this.timeOciCommitted,
                            this.timeAvailable,
                            this.expiryIntervalInDays,
                            this.timeExpires,
                            this.timeUpdated,
                            this.context,
                            this.systemTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmDemandSignalDeliveryHoldingAvailabilitySummary model) {
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalDeliveryId")) {
                this.demandSignalDeliveryId(model.getDemandSignalDeliveryId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalId")) {
                this.demandSignalId(model.getDemandSignalId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalItemId")) {
                this.demandSignalItemId(model.getDemandSignalItemId());
            }
            if (model.wasPropertyExplicitlySet("holdingQuantity")) {
                this.holdingQuantity(model.getHoldingQuantity());
            }
            if (model.wasPropertyExplicitlySet("sourceLocation")) {
                this.sourceLocation(model.getSourceLocation());
            }
            if (model.wasPropertyExplicitlySet("timeOciCommitted")) {
                this.timeOciCommitted(model.getTimeOciCommitted());
            }
            if (model.wasPropertyExplicitlySet("timeAvailable")) {
                this.timeAvailable(model.getTimeAvailable());
            }
            if (model.wasPropertyExplicitlySet("expiryIntervalInDays")) {
                this.expiryIntervalInDays(model.getExpiryIntervalInDays());
            }
            if (model.wasPropertyExplicitlySet("timeExpires")) {
                this.timeExpires(model.getTimeExpires());
            }
            if (model.wasPropertyExplicitlySet("timeUpdated")) {
                this.timeUpdated(model.getTimeUpdated());
            }
            if (model.wasPropertyExplicitlySet("context")) {
                this.context(model.getContext());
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

    /** The demand signal delivery OCID associated with the reported holding entry. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
    private final String demandSignalDeliveryId;

    /**
     * The demand signal delivery OCID associated with the reported holding entry.
     *
     * @return the value
     */
    public String getDemandSignalDeliveryId() {
        return demandSignalDeliveryId;
    }

    /** The exact demand signal OCID. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
    private final String demandSignalId;

    /**
     * The exact demand signal OCID.
     *
     * @return the value
     */
    public String getDemandSignalId() {
        return demandSignalId;
    }

    /** The exact demand signal item OCID. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
    private final String demandSignalItemId;

    /**
     * The exact demand signal item OCID.
     *
     * @return the value
     */
    public String getDemandSignalItemId() {
        return demandSignalItemId;
    }

    /**
     * Effective physical quantity in this entry, including capacity covered by pending movement
     * requests. When a split creates an accepted child, deduct that child's whole portion from the
     * original's latest reported balance while movement is pending. The accepted child has a
     * separate holding entry. After its final update reports the original's reduced balance, stop
     * deducting the completed child and exclude its entry. Never subtract the same portion twice or
     * write inferred balances on read. Saving a movement request alone does not reduce holding. The
     * fulfillment requestableQuantity determines how much more the customer can request; this
     * entry's quantity is not an action limit.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("holdingQuantity")
    private final Long holdingQuantity;

    /**
     * Effective physical quantity in this entry, including capacity covered by pending movement
     * requests. When a split creates an accepted child, deduct that child's whole portion from the
     * original's latest reported balance while movement is pending. The accepted child has a
     * separate holding entry. After its final update reports the original's reduced balance, stop
     * deducting the completed child and exclude its entry. Never subtract the same portion twice or
     * write inferred balances on read. Saving a movement request alone does not reduce holding. The
     * fulfillment requestableQuantity determines how much more the customer can request; this
     * entry's quantity is not an action limit.
     *
     * @return the value
     */
    public Long getHoldingQuantity() {
        return holdingQuantity;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("sourceLocation")
    private final OccmCommittedCapacityLocation sourceLocation;

    public OccmCommittedCapacityLocation getSourceLocation() {
        return sourceLocation;
    }

    /**
     * The latest saved timeDelivered of the associated Kiev delivery, rendered in UTC. Return null
     * when missing or invalid. A saved date-only value is interpreted at UTC midnight.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeOciCommitted")
    private final java.util.Date timeOciCommitted;

    /**
     * The latest saved timeDelivered of the associated Kiev delivery, rendered in UTC. Return null
     * when missing or invalid. A saved date-only value is interpreted at UTC midnight.
     *
     * @return the value
     */
    public java.util.Date getTimeOciCommitted() {
        return timeOciCommitted;
    }

    /**
     * PARTNER_ALLOCATION_CREATION_TIME, the authoritative date and time capacity first became
     * physically available in this holding entry, in RFC 3339 format. Quantity reductions, newer
     * snapshots and retries do not reset this time. Preserve actual arrival history for any later
     * additions. This field is always present and non-null. Missing saved physical availability is
     * an internal data error; the API returns 500 rather than substituting another timestamp. Do
     * not infer it from SDS record creation, receipt time or partner snapshot version.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeAvailable")
    private final java.util.Date timeAvailable;

    /**
     * PARTNER_ALLOCATION_CREATION_TIME, the authoritative date and time capacity first became
     * physically available in this holding entry, in RFC 3339 format. Quantity reductions, newer
     * snapshots and retries do not reset this time. Preserve actual arrival history for any later
     * additions. This field is always present and non-null. Missing saved physical availability is
     * an internal data error; the API returns 500 rather than substituting another timestamp. Do
     * not infer it from SDS record creation, receipt time or partner snapshot version.
     *
     * @return the value
     */
    public java.util.Date getTimeAvailable() {
        return timeAvailable;
    }

    /**
     * Complete elapsed UTC days between max(timeOciCommitted, timeAvailable) and the stored
     * timeExpires. Discard partial days. Return null when an input is unknown or expiry precedes
     * the later input. This field does not recalculate or change the stored expiry.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("expiryIntervalInDays")
    private final Long expiryIntervalInDays;

    /**
     * Complete elapsed UTC days between max(timeOciCommitted, timeAvailable) and the stored
     * timeExpires. Discard partial days. Return null when an input is unknown or expiry precedes
     * the later input. This field does not recalculate or change the stored expiry.
     *
     * @return the value
     */
    public Long getExpiryIntervalInDays() {
        return expiryIntervalInDays;
    }

    /**
     * The stored OCCM_PARTNER_ALLOCATION.TIME_EXPIRES, returned directly in UTC without recomputing
     * a deadline. Expired entries remain visible while holdingQuantity is positive. Return null
     * when the stored expiry is unknown.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeExpires")
    private final java.util.Date timeExpires;

    /**
     * The stored OCCM_PARTNER_ALLOCATION.TIME_EXPIRES, returned directly in UTC without recomputing
     * a deadline. Expired entries remain visible while holdingQuantity is positive. Return null
     * when the stored expiry is unknown.
     *
     * @return the value
     */
    public java.util.Date getTimeExpires() {
        return timeExpires;
    }

    /**
     * The reported PARTNER_ALLOCATION_UPDATE_TIME, separate from database audit UPDATED_AT. Return
     * null when unknown. Equivalent reads do not modify this value.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

    /**
     * The reported PARTNER_ALLOCATION_UPDATE_TIME, separate from database audit UPDATED_AT. Return
     * null when unknown. Equivalent reads do not modify this value.
     *
     * @return the value
     */
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("context")
    private final OccmCommittedCapacityContext context;

    public OccmCommittedCapacityContext getContext() {
        return context;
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
        sb.append("OccmDemandSignalDeliveryHoldingAvailabilitySummary(");
        sb.append("super=").append(super.toString());
        sb.append("compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", demandSignalDeliveryId=").append(String.valueOf(this.demandSignalDeliveryId));
        sb.append(", demandSignalId=").append(String.valueOf(this.demandSignalId));
        sb.append(", demandSignalItemId=").append(String.valueOf(this.demandSignalItemId));
        sb.append(", holdingQuantity=").append(String.valueOf(this.holdingQuantity));
        sb.append(", sourceLocation=").append(String.valueOf(this.sourceLocation));
        sb.append(", timeOciCommitted=").append(String.valueOf(this.timeOciCommitted));
        sb.append(", timeAvailable=").append(String.valueOf(this.timeAvailable));
        sb.append(", expiryIntervalInDays=").append(String.valueOf(this.expiryIntervalInDays));
        sb.append(", timeExpires=").append(String.valueOf(this.timeExpires));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(", context=").append(String.valueOf(this.context));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmDemandSignalDeliveryHoldingAvailabilitySummary)) {
            return false;
        }

        OccmDemandSignalDeliveryHoldingAvailabilitySummary other =
                (OccmDemandSignalDeliveryHoldingAvailabilitySummary) o;
        return java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(
                        this.demandSignalDeliveryId, other.demandSignalDeliveryId)
                && java.util.Objects.equals(this.demandSignalId, other.demandSignalId)
                && java.util.Objects.equals(this.demandSignalItemId, other.demandSignalItemId)
                && java.util.Objects.equals(this.holdingQuantity, other.holdingQuantity)
                && java.util.Objects.equals(this.sourceLocation, other.sourceLocation)
                && java.util.Objects.equals(this.timeOciCommitted, other.timeOciCommitted)
                && java.util.Objects.equals(this.timeAvailable, other.timeAvailable)
                && java.util.Objects.equals(this.expiryIntervalInDays, other.expiryIntervalInDays)
                && java.util.Objects.equals(this.timeExpires, other.timeExpires)
                && java.util.Objects.equals(this.timeUpdated, other.timeUpdated)
                && java.util.Objects.equals(this.context, other.context)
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
                        + (this.demandSignalDeliveryId == null
                                ? 43
                                : this.demandSignalDeliveryId.hashCode());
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
                        + (this.holdingQuantity == null ? 43 : this.holdingQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.sourceLocation == null ? 43 : this.sourceLocation.hashCode());
        result =
                (result * PRIME)
                        + (this.timeOciCommitted == null ? 43 : this.timeOciCommitted.hashCode());
        result =
                (result * PRIME)
                        + (this.timeAvailable == null ? 43 : this.timeAvailable.hashCode());
        result =
                (result * PRIME)
                        + (this.expiryIntervalInDays == null
                                ? 43
                                : this.expiryIntervalInDays.hashCode());
        result = (result * PRIME) + (this.timeExpires == null ? 43 : this.timeExpires.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        result = (result * PRIME) + (this.context == null ? 43 : this.context.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
