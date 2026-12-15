/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * The fulfillment summary for one exact demand signal delivery version. <br>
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
        builder = OccmDemandSignalDeliveryFulfillmentSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmDemandSignalDeliveryFulfillmentSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "compartmentId",
        "demandSignalId",
        "demandSignalItemId",
        "demandSignalDeliveryId",
        "ociCommittedQuantity",
        "requestableQuantity",
        "status",
        "pendingSupplyQuantity",
        "suppliedQuantity",
        "remainingQuantity",
        "delayedQuantity",
        "overdueQuantity",
        "systemTags"
    })
    public OccmDemandSignalDeliveryFulfillmentSummary(
            String compartmentId,
            String demandSignalId,
            String demandSignalItemId,
            String demandSignalDeliveryId,
            Long ociCommittedQuantity,
            Long requestableQuantity,
            OccmDemandSignalFulfillmentStatus status,
            Long pendingSupplyQuantity,
            Long suppliedQuantity,
            Long remainingQuantity,
            Long delayedQuantity,
            Long overdueQuantity,
            java.util.Map<String, java.util.Map<String, Object>> systemTags) {
        super();
        this.compartmentId = compartmentId;
        this.demandSignalId = demandSignalId;
        this.demandSignalItemId = demandSignalItemId;
        this.demandSignalDeliveryId = demandSignalDeliveryId;
        this.ociCommittedQuantity = ociCommittedQuantity;
        this.requestableQuantity = requestableQuantity;
        this.status = status;
        this.pendingSupplyQuantity = pendingSupplyQuantity;
        this.suppliedQuantity = suppliedQuantity;
        this.remainingQuantity = remainingQuantity;
        this.delayedQuantity = delayedQuantity;
        this.overdueQuantity = overdueQuantity;
        this.systemTags = systemTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The compartment OCID resolved from the selected resource's saved ownership. */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The compartment OCID resolved from the selected resource's saved ownership.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /** The OCID of the demand signal owning the selected resource. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
        private String demandSignalId;

        /**
         * The OCID of the demand signal owning the selected resource.
         *
         * @param demandSignalId the value to set
         * @return this builder
         */
        public Builder demandSignalId(String demandSignalId) {
            this.demandSignalId = demandSignalId;
            this.__explicitlySet__.add("demandSignalId");
            return this;
        }
        /** The OCID of the exact parent demand signal item version. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
        private String demandSignalItemId;

        /**
         * The OCID of the exact parent demand signal item version.
         *
         * @param demandSignalItemId the value to set
         * @return this builder
         */
        public Builder demandSignalItemId(String demandSignalItemId) {
            this.demandSignalItemId = demandSignalItemId;
            this.__explicitlySet__.add("demandSignalItemId");
            return this;
        }
        /** The OCID of the exact demand signal delivery version selected by this summary. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
        private String demandSignalDeliveryId;

        /**
         * The OCID of the exact demand signal delivery version selected by this summary.
         *
         * @param demandSignalDeliveryId the value to set
         * @return this builder
         */
        public Builder demandSignalDeliveryId(String demandSignalDeliveryId) {
            this.demandSignalDeliveryId = demandSignalDeliveryId;
            this.__explicitlySet__.add("demandSignalDeliveryId");
            return this;
        }
        /**
         * OCI committed quantity for the selected scope. For an item, sum acceptedQuantity across
         * its exact version's schedules whose stored business state is ACCEPTED or DELIVERED. Do
         * not include internal SUBMITTED or IN_REVIEW schedules merely because their public state
         * projects as ACCEPTED. For a delivery, its acceptedQuantity contributes only while its
         * stored business state is ACCEPTED or DELIVERED; otherwise its committed contribution is
         * zero. This is not the original demand quantity.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("ociCommittedQuantity")
        private Long ociCommittedQuantity;

        /**
         * OCI committed quantity for the selected scope. For an item, sum acceptedQuantity across
         * its exact version's schedules whose stored business state is ACCEPTED or DELIVERED. Do
         * not include internal SUBMITTED or IN_REVIEW schedules merely because their public state
         * projects as ACCEPTED. For a delivery, its acceptedQuantity contributes only while its
         * stored business state is ACCEPTED or DELIVERED; otherwise its committed contribution is
         * zero. This is not the original demand quantity.
         *
         * @param ociCommittedQuantity the value to set
         * @return this builder
         */
        public Builder ociCommittedQuantity(Long ociCommittedQuantity) {
            this.ociCommittedQuantity = ociCommittedQuantity;
            this.__explicitlySet__.add("ociCommittedQuantity");
            return this;
        }
        /**
         * Eligible holding quantity available for a new item-level movement request after
         * accounting for saved protected claims and eligibility cutoffs without double counting. An
         * item's value includes claims awaiting CCMS attribution and is not a sum of only the known
         * delivery values. A delivery's value is informational and does not permit a schedule-level
         * customer action. Return null when unresolved item claims or unavailable facts prevent the
         * exact delivery quantity from being known. Eligibility is revalidated atomically when an
         * item movement instruction is submitted.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("requestableQuantity")
        private Long requestableQuantity;

        /**
         * Eligible holding quantity available for a new item-level movement request after
         * accounting for saved protected claims and eligibility cutoffs without double counting. An
         * item's value includes claims awaiting CCMS attribution and is not a sum of only the known
         * delivery values. A delivery's value is informational and does not permit a schedule-level
         * customer action. Return null when unresolved item claims or unavailable facts prevent the
         * exact delivery quantity from being known. Eligibility is revalidated atomically when an
         * item movement instruction is submitted.
         *
         * @param requestableQuantity the value to set
         * @return this builder
         */
        public Builder requestableQuantity(Long requestableQuantity) {
            this.requestableQuantity = requestableQuantity;
            this.__explicitlySet__.add("requestableQuantity");
            return this;
        }
        /**
         * Overall production fulfillment status at the selected scope. NOT_COMMITTED means
         * committed quantity is zero. NOT_SUPPLIED means committed quantity is positive and
         * supplied quantity is zero. PARTIALLY_SUPPLIED means supplied quantity is positive but
         * below committed quantity. SUPPLIED means a positive committed quantity has been fully
         * supplied. Return null when required input quantities are unknown; never interpret unknown
         * supply as zero. Pending instructions and historical lateness do not independently change
         * this status.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("status")
        private OccmDemandSignalFulfillmentStatus status;

        /**
         * Overall production fulfillment status at the selected scope. NOT_COMMITTED means
         * committed quantity is zero. NOT_SUPPLIED means committed quantity is positive and
         * supplied quantity is zero. PARTIALLY_SUPPLIED means supplied quantity is positive but
         * below committed quantity. SUPPLIED means a positive committed quantity has been fully
         * supplied. Return null when required input quantities are unknown; never interpret unknown
         * supply as zero. Pending instructions and historical lateness do not independently change
         * this status.
         *
         * @param status the value to set
         * @return this builder
         */
        public Builder status(OccmDemandSignalFulfillmentStatus status) {
            this.status = status;
            this.__explicitlySet__.add("status");
            return this;
        }
        /**
         * Outstanding unsupplied quantity covered by customer or automatic movement, including
         * expired holding awaiting automatic movement even before an instruction is recorded. Count
         * expired holding already covered by an outstanding instruction only once. Item totals
         * include instructions awaiting CCMS acceptance; partially supplied instructions contribute
         * only their outstanding quantity. Delivery totals require CCMS attribution. Return null
         * when missing facts or unresolved attribution prevent an exact total; do not present a
         * partial attributed total as complete. Attribution transfers existing protection and must
         * not add or release the same quantity a second time.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("pendingSupplyQuantity")
        private Long pendingSupplyQuantity;

        /**
         * Outstanding unsupplied quantity covered by customer or automatic movement, including
         * expired holding awaiting automatic movement even before an instruction is recorded. Count
         * expired holding already covered by an outstanding instruction only once. Item totals
         * include instructions awaiting CCMS acceptance; partially supplied instructions contribute
         * only their outstanding quantity. Delivery totals require CCMS attribution. Return null
         * when missing facts or unresolved attribution prevent an exact total; do not present a
         * partial attributed total as complete. Attribution transfers existing protection and must
         * not add or release the same quantity a second time.
         *
         * @param pendingSupplyQuantity the value to set
         * @return this builder
         */
        public Builder pendingSupplyQuantity(Long pendingSupplyQuantity) {
            this.pendingSupplyQuantity = pendingSupplyQuantity;
            this.__explicitlySet__.add("pendingSupplyQuantity");
            return this;
        }
        /**
         * Quantity confirmed supplied to production for the selected scope. Count each confirmed
         * supply once and only after the complete associated resource set has been stored and
         * validated. Item totals cover the exact item version; delivery totals include only supply
         * attributed to that schedule. Return null when confirmed supply is unavailable; a legacy
         * DELIVERED label alone does not establish this quantity.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("suppliedQuantity")
        private Long suppliedQuantity;

        /**
         * Quantity confirmed supplied to production for the selected scope. Count each confirmed
         * supply once and only after the complete associated resource set has been stored and
         * validated. Item totals cover the exact item version; delivery totals include only supply
         * attributed to that schedule. Return null when confirmed supply is unavailable; a legacy
         * DELIVERED label alone does not establish this quantity.
         *
         * @param suppliedQuantity the value to set
         * @return this builder
         */
        public Builder suppliedQuantity(Long suppliedQuantity) {
            this.suppliedQuantity = suppliedQuantity;
            this.__explicitlySet__.add("suppliedQuantity");
            return this;
        }
        /**
         * ociCommittedQuantity minus suppliedQuantity for the selected scope. Return null when
         * suppliedQuantity is unknown. Includes pending supply and capacity not currently
         * requestable, so it need not equal pendingSupplyQuantity plus requestableQuantity. Never
         * clamp an inconsistent negative result to zero.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("remainingQuantity")
        private Long remainingQuantity;

        /**
         * ociCommittedQuantity minus suppliedQuantity for the selected scope. Return null when
         * suppliedQuantity is unknown. Includes pending supply and capacity not currently
         * requestable, so it need not equal pendingSupplyQuantity plus requestableQuantity. Never
         * clamp an inconsistent negative result to zero.
         *
         * @param remainingQuantity the value to set
         * @return this builder
         */
        public Builder remainingQuantity(Long remainingQuantity) {
            this.remainingQuantity = remainingQuantity;
            this.__explicitlySet__.add("remainingQuantity");
            return this;
        }
        /**
         * Quantity actually made available in holding after the corresponding delivery's current
         * OCI committed date (timeDelivered). Use the latest persisted date, including revisions;
         * rescheduling can change whether an existing arrival is delayed. Compare each distinct
         * arrival quantity with its own delivery commitment before aggregating; availability
         * exactly at the committed time is on time. An item sums this quantity across its
         * deliveries. Capacity that has not arrived is not included. Later production supply does
         * not remove an arrival from this calculation, so this value may overlap suppliedQuantity
         * or exceed remainingQuantity. Return null when the arrival or current commitment facts
         * needed for an exact total are unavailable.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("delayedQuantity")
        private Long delayedQuantity;

        /**
         * Quantity actually made available in holding after the corresponding delivery's current
         * OCI committed date (timeDelivered). Use the latest persisted date, including revisions;
         * rescheduling can change whether an existing arrival is delayed. Compare each distinct
         * arrival quantity with its own delivery commitment before aggregating; availability
         * exactly at the committed time is on time. An item sums this quantity across its
         * deliveries. Capacity that has not arrived is not included. Later production supply does
         * not remove an arrival from this calculation, so this value may overlap suppliedQuantity
         * or exceed remainingQuantity. Return null when the arrival or current commitment facts
         * needed for an exact total are unavailable.
         *
         * @param delayedQuantity the value to set
         * @return this builder
         */
        public Builder delayedQuantity(Long delayedQuantity) {
            this.delayedQuantity = delayedQuantity;
            this.__explicitlySet__.add("delayedQuantity");
            return this;
        }
        /**
         * OCI committed quantity whose current delivery commitment date (timeDelivered) has passed
         * and which has not yet been made available in holding. Use the latest persisted date,
         * including revisions; rescheduling into the future can reduce or clear this quantity.
         * Calculate per delivery and sum for an item. Use cumulative distinct holding arrivals, not
         * current holding balance: capacity already supplied to production must not become overdue
         * again merely because it left holding. Unlike delayedQuantity, this measures capacity
         * still awaiting holding availability. Return null when the required attribution, arrival
         * history or current commitment date is unknown.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("overdueQuantity")
        private Long overdueQuantity;

        /**
         * OCI committed quantity whose current delivery commitment date (timeDelivered) has passed
         * and which has not yet been made available in holding. Use the latest persisted date,
         * including revisions; rescheduling into the future can reduce or clear this quantity.
         * Calculate per delivery and sum for an item. Use cumulative distinct holding arrivals, not
         * current holding balance: capacity already supplied to production must not become overdue
         * again merely because it left holding. Unlike delayedQuantity, this measures capacity
         * still awaiting holding availability. Return null when the required attribution, arrival
         * history or current commitment date is unknown.
         *
         * @param overdueQuantity the value to set
         * @return this builder
         */
        public Builder overdueQuantity(Long overdueQuantity) {
            this.overdueQuantity = overdueQuantity;
            this.__explicitlySet__.add("overdueQuantity");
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

        public OccmDemandSignalDeliveryFulfillmentSummary build() {
            OccmDemandSignalDeliveryFulfillmentSummary model =
                    new OccmDemandSignalDeliveryFulfillmentSummary(
                            this.compartmentId,
                            this.demandSignalId,
                            this.demandSignalItemId,
                            this.demandSignalDeliveryId,
                            this.ociCommittedQuantity,
                            this.requestableQuantity,
                            this.status,
                            this.pendingSupplyQuantity,
                            this.suppliedQuantity,
                            this.remainingQuantity,
                            this.delayedQuantity,
                            this.overdueQuantity,
                            this.systemTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmDemandSignalDeliveryFulfillmentSummary model) {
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
            if (model.wasPropertyExplicitlySet("ociCommittedQuantity")) {
                this.ociCommittedQuantity(model.getOciCommittedQuantity());
            }
            if (model.wasPropertyExplicitlySet("requestableQuantity")) {
                this.requestableQuantity(model.getRequestableQuantity());
            }
            if (model.wasPropertyExplicitlySet("status")) {
                this.status(model.getStatus());
            }
            if (model.wasPropertyExplicitlySet("pendingSupplyQuantity")) {
                this.pendingSupplyQuantity(model.getPendingSupplyQuantity());
            }
            if (model.wasPropertyExplicitlySet("suppliedQuantity")) {
                this.suppliedQuantity(model.getSuppliedQuantity());
            }
            if (model.wasPropertyExplicitlySet("remainingQuantity")) {
                this.remainingQuantity(model.getRemainingQuantity());
            }
            if (model.wasPropertyExplicitlySet("delayedQuantity")) {
                this.delayedQuantity(model.getDelayedQuantity());
            }
            if (model.wasPropertyExplicitlySet("overdueQuantity")) {
                this.overdueQuantity(model.getOverdueQuantity());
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

    /** The compartment OCID resolved from the selected resource's saved ownership. */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The compartment OCID resolved from the selected resource's saved ownership.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** The OCID of the demand signal owning the selected resource. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
    private final String demandSignalId;

    /**
     * The OCID of the demand signal owning the selected resource.
     *
     * @return the value
     */
    public String getDemandSignalId() {
        return demandSignalId;
    }

    /** The OCID of the exact parent demand signal item version. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
    private final String demandSignalItemId;

    /**
     * The OCID of the exact parent demand signal item version.
     *
     * @return the value
     */
    public String getDemandSignalItemId() {
        return demandSignalItemId;
    }

    /** The OCID of the exact demand signal delivery version selected by this summary. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalDeliveryId")
    private final String demandSignalDeliveryId;

    /**
     * The OCID of the exact demand signal delivery version selected by this summary.
     *
     * @return the value
     */
    public String getDemandSignalDeliveryId() {
        return demandSignalDeliveryId;
    }

    /**
     * OCI committed quantity for the selected scope. For an item, sum acceptedQuantity across its
     * exact version's schedules whose stored business state is ACCEPTED or DELIVERED. Do not
     * include internal SUBMITTED or IN_REVIEW schedules merely because their public state projects
     * as ACCEPTED. For a delivery, its acceptedQuantity contributes only while its stored business
     * state is ACCEPTED or DELIVERED; otherwise its committed contribution is zero. This is not the
     * original demand quantity.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("ociCommittedQuantity")
    private final Long ociCommittedQuantity;

    /**
     * OCI committed quantity for the selected scope. For an item, sum acceptedQuantity across its
     * exact version's schedules whose stored business state is ACCEPTED or DELIVERED. Do not
     * include internal SUBMITTED or IN_REVIEW schedules merely because their public state projects
     * as ACCEPTED. For a delivery, its acceptedQuantity contributes only while its stored business
     * state is ACCEPTED or DELIVERED; otherwise its committed contribution is zero. This is not the
     * original demand quantity.
     *
     * @return the value
     */
    public Long getOciCommittedQuantity() {
        return ociCommittedQuantity;
    }

    /**
     * Eligible holding quantity available for a new item-level movement request after accounting
     * for saved protected claims and eligibility cutoffs without double counting. An item's value
     * includes claims awaiting CCMS attribution and is not a sum of only the known delivery values.
     * A delivery's value is informational and does not permit a schedule-level customer action.
     * Return null when unresolved item claims or unavailable facts prevent the exact delivery
     * quantity from being known. Eligibility is revalidated atomically when an item movement
     * instruction is submitted.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("requestableQuantity")
    private final Long requestableQuantity;

    /**
     * Eligible holding quantity available for a new item-level movement request after accounting
     * for saved protected claims and eligibility cutoffs without double counting. An item's value
     * includes claims awaiting CCMS attribution and is not a sum of only the known delivery values.
     * A delivery's value is informational and does not permit a schedule-level customer action.
     * Return null when unresolved item claims or unavailable facts prevent the exact delivery
     * quantity from being known. Eligibility is revalidated atomically when an item movement
     * instruction is submitted.
     *
     * @return the value
     */
    public Long getRequestableQuantity() {
        return requestableQuantity;
    }

    /**
     * Overall production fulfillment status at the selected scope. NOT_COMMITTED means committed
     * quantity is zero. NOT_SUPPLIED means committed quantity is positive and supplied quantity is
     * zero. PARTIALLY_SUPPLIED means supplied quantity is positive but below committed quantity.
     * SUPPLIED means a positive committed quantity has been fully supplied. Return null when
     * required input quantities are unknown; never interpret unknown supply as zero. Pending
     * instructions and historical lateness do not independently change this status.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("status")
    private final OccmDemandSignalFulfillmentStatus status;

    /**
     * Overall production fulfillment status at the selected scope. NOT_COMMITTED means committed
     * quantity is zero. NOT_SUPPLIED means committed quantity is positive and supplied quantity is
     * zero. PARTIALLY_SUPPLIED means supplied quantity is positive but below committed quantity.
     * SUPPLIED means a positive committed quantity has been fully supplied. Return null when
     * required input quantities are unknown; never interpret unknown supply as zero. Pending
     * instructions and historical lateness do not independently change this status.
     *
     * @return the value
     */
    public OccmDemandSignalFulfillmentStatus getStatus() {
        return status;
    }

    /**
     * Outstanding unsupplied quantity covered by customer or automatic movement, including expired
     * holding awaiting automatic movement even before an instruction is recorded. Count expired
     * holding already covered by an outstanding instruction only once. Item totals include
     * instructions awaiting CCMS acceptance; partially supplied instructions contribute only their
     * outstanding quantity. Delivery totals require CCMS attribution. Return null when missing
     * facts or unresolved attribution prevent an exact total; do not present a partial attributed
     * total as complete. Attribution transfers existing protection and must not add or release the
     * same quantity a second time.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("pendingSupplyQuantity")
    private final Long pendingSupplyQuantity;

    /**
     * Outstanding unsupplied quantity covered by customer or automatic movement, including expired
     * holding awaiting automatic movement even before an instruction is recorded. Count expired
     * holding already covered by an outstanding instruction only once. Item totals include
     * instructions awaiting CCMS acceptance; partially supplied instructions contribute only their
     * outstanding quantity. Delivery totals require CCMS attribution. Return null when missing
     * facts or unresolved attribution prevent an exact total; do not present a partial attributed
     * total as complete. Attribution transfers existing protection and must not add or release the
     * same quantity a second time.
     *
     * @return the value
     */
    public Long getPendingSupplyQuantity() {
        return pendingSupplyQuantity;
    }

    /**
     * Quantity confirmed supplied to production for the selected scope. Count each confirmed supply
     * once and only after the complete associated resource set has been stored and validated. Item
     * totals cover the exact item version; delivery totals include only supply attributed to that
     * schedule. Return null when confirmed supply is unavailable; a legacy DELIVERED label alone
     * does not establish this quantity.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("suppliedQuantity")
    private final Long suppliedQuantity;

    /**
     * Quantity confirmed supplied to production for the selected scope. Count each confirmed supply
     * once and only after the complete associated resource set has been stored and validated. Item
     * totals cover the exact item version; delivery totals include only supply attributed to that
     * schedule. Return null when confirmed supply is unavailable; a legacy DELIVERED label alone
     * does not establish this quantity.
     *
     * @return the value
     */
    public Long getSuppliedQuantity() {
        return suppliedQuantity;
    }

    /**
     * ociCommittedQuantity minus suppliedQuantity for the selected scope. Return null when
     * suppliedQuantity is unknown. Includes pending supply and capacity not currently requestable,
     * so it need not equal pendingSupplyQuantity plus requestableQuantity. Never clamp an
     * inconsistent negative result to zero.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("remainingQuantity")
    private final Long remainingQuantity;

    /**
     * ociCommittedQuantity minus suppliedQuantity for the selected scope. Return null when
     * suppliedQuantity is unknown. Includes pending supply and capacity not currently requestable,
     * so it need not equal pendingSupplyQuantity plus requestableQuantity. Never clamp an
     * inconsistent negative result to zero.
     *
     * @return the value
     */
    public Long getRemainingQuantity() {
        return remainingQuantity;
    }

    /**
     * Quantity actually made available in holding after the corresponding delivery's current OCI
     * committed date (timeDelivered). Use the latest persisted date, including revisions;
     * rescheduling can change whether an existing arrival is delayed. Compare each distinct arrival
     * quantity with its own delivery commitment before aggregating; availability exactly at the
     * committed time is on time. An item sums this quantity across its deliveries. Capacity that
     * has not arrived is not included. Later production supply does not remove an arrival from this
     * calculation, so this value may overlap suppliedQuantity or exceed remainingQuantity. Return
     * null when the arrival or current commitment facts needed for an exact total are unavailable.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("delayedQuantity")
    private final Long delayedQuantity;

    /**
     * Quantity actually made available in holding after the corresponding delivery's current OCI
     * committed date (timeDelivered). Use the latest persisted date, including revisions;
     * rescheduling can change whether an existing arrival is delayed. Compare each distinct arrival
     * quantity with its own delivery commitment before aggregating; availability exactly at the
     * committed time is on time. An item sums this quantity across its deliveries. Capacity that
     * has not arrived is not included. Later production supply does not remove an arrival from this
     * calculation, so this value may overlap suppliedQuantity or exceed remainingQuantity. Return
     * null when the arrival or current commitment facts needed for an exact total are unavailable.
     *
     * @return the value
     */
    public Long getDelayedQuantity() {
        return delayedQuantity;
    }

    /**
     * OCI committed quantity whose current delivery commitment date (timeDelivered) has passed and
     * which has not yet been made available in holding. Use the latest persisted date, including
     * revisions; rescheduling into the future can reduce or clear this quantity. Calculate per
     * delivery and sum for an item. Use cumulative distinct holding arrivals, not current holding
     * balance: capacity already supplied to production must not become overdue again merely because
     * it left holding. Unlike delayedQuantity, this measures capacity still awaiting holding
     * availability. Return null when the required attribution, arrival history or current
     * commitment date is unknown.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("overdueQuantity")
    private final Long overdueQuantity;

    /**
     * OCI committed quantity whose current delivery commitment date (timeDelivered) has passed and
     * which has not yet been made available in holding. Use the latest persisted date, including
     * revisions; rescheduling into the future can reduce or clear this quantity. Calculate per
     * delivery and sum for an item. Use cumulative distinct holding arrivals, not current holding
     * balance: capacity already supplied to production must not become overdue again merely because
     * it left holding. Unlike delayedQuantity, this measures capacity still awaiting holding
     * availability. Return null when the required attribution, arrival history or current
     * commitment date is unknown.
     *
     * @return the value
     */
    public Long getOverdueQuantity() {
        return overdueQuantity;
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
        sb.append("OccmDemandSignalDeliveryFulfillmentSummary(");
        sb.append("super=").append(super.toString());
        sb.append("compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", demandSignalId=").append(String.valueOf(this.demandSignalId));
        sb.append(", demandSignalItemId=").append(String.valueOf(this.demandSignalItemId));
        sb.append(", demandSignalDeliveryId=").append(String.valueOf(this.demandSignalDeliveryId));
        sb.append(", ociCommittedQuantity=").append(String.valueOf(this.ociCommittedQuantity));
        sb.append(", requestableQuantity=").append(String.valueOf(this.requestableQuantity));
        sb.append(", status=").append(String.valueOf(this.status));
        sb.append(", pendingSupplyQuantity=").append(String.valueOf(this.pendingSupplyQuantity));
        sb.append(", suppliedQuantity=").append(String.valueOf(this.suppliedQuantity));
        sb.append(", remainingQuantity=").append(String.valueOf(this.remainingQuantity));
        sb.append(", delayedQuantity=").append(String.valueOf(this.delayedQuantity));
        sb.append(", overdueQuantity=").append(String.valueOf(this.overdueQuantity));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmDemandSignalDeliveryFulfillmentSummary)) {
            return false;
        }

        OccmDemandSignalDeliveryFulfillmentSummary other =
                (OccmDemandSignalDeliveryFulfillmentSummary) o;
        return java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.demandSignalId, other.demandSignalId)
                && java.util.Objects.equals(this.demandSignalItemId, other.demandSignalItemId)
                && java.util.Objects.equals(
                        this.demandSignalDeliveryId, other.demandSignalDeliveryId)
                && java.util.Objects.equals(this.ociCommittedQuantity, other.ociCommittedQuantity)
                && java.util.Objects.equals(this.requestableQuantity, other.requestableQuantity)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.pendingSupplyQuantity, other.pendingSupplyQuantity)
                && java.util.Objects.equals(this.suppliedQuantity, other.suppliedQuantity)
                && java.util.Objects.equals(this.remainingQuantity, other.remainingQuantity)
                && java.util.Objects.equals(this.delayedQuantity, other.delayedQuantity)
                && java.util.Objects.equals(this.overdueQuantity, other.overdueQuantity)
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
                        + (this.ociCommittedQuantity == null
                                ? 43
                                : this.ociCommittedQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.requestableQuantity == null
                                ? 43
                                : this.requestableQuantity.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result =
                (result * PRIME)
                        + (this.pendingSupplyQuantity == null
                                ? 43
                                : this.pendingSupplyQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.suppliedQuantity == null ? 43 : this.suppliedQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.remainingQuantity == null ? 43 : this.remainingQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.delayedQuantity == null ? 43 : this.delayedQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.overdueQuantity == null ? 43 : this.overdueQuantity.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
