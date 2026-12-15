/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/**
 * An item-level movement instruction and current progress. Resource history is read through
 * ListOccmDemandSignalDeliveryResources rather than an unbounded embedded resource array. The
 * instruction is fully created and immediately readable before submission returns; partner
 * acceptance and physical movement are subsequent business lifecycle transitions. <br>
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
        builder = OccmCapacityMoveRequest.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OccmCapacityMoveRequest
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "capacityMoveRequestId",
        "compartmentId",
        "demandSignalId",
        "demandSignalItemId",
        "requestReason",
        "requestedQuantity",
        "lifecycleState",
        "lifecycleDetails",
        "suppliedQuantity",
        "outstandingQuantity",
        "timeCreated",
        "timeUpdated",
        "timeCompleted",
        "systemTags"
    })
    public OccmCapacityMoveRequest(
            String capacityMoveRequestId,
            String compartmentId,
            String demandSignalId,
            String demandSignalItemId,
            RequestReason requestReason,
            Long requestedQuantity,
            LifecycleState lifecycleState,
            String lifecycleDetails,
            Long suppliedQuantity,
            Long outstandingQuantity,
            java.util.Date timeCreated,
            java.util.Date timeUpdated,
            java.util.Date timeCompleted,
            java.util.Map<String, java.util.Map<String, Object>> systemTags) {
        super();
        this.capacityMoveRequestId = capacityMoveRequestId;
        this.compartmentId = compartmentId;
        this.demandSignalId = demandSignalId;
        this.demandSignalItemId = demandSignalItemId;
        this.requestReason = requestReason;
        this.requestedQuantity = requestedQuantity;
        this.lifecycleState = lifecycleState;
        this.lifecycleDetails = lifecycleDetails;
        this.suppliedQuantity = suppliedQuantity;
        this.outstandingQuantity = outstandingQuantity;
        this.timeCreated = timeCreated;
        this.timeUpdated = timeUpdated;
        this.timeCompleted = timeCompleted;
        this.systemTags = systemTags;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The stable identifier used to track this logical movement instruction. */
        @com.fasterxml.jackson.annotation.JsonProperty("capacityMoveRequestId")
        private String capacityMoveRequestId;

        /**
         * The stable identifier used to track this logical movement instruction.
         *
         * @param capacityMoveRequestId the value to set
         * @return this builder
         */
        public Builder capacityMoveRequestId(String capacityMoveRequestId) {
            this.capacityMoveRequestId = capacityMoveRequestId;
            this.__explicitlySet__.add("capacityMoveRequestId");
            return this;
        }
        /** The compartment OCID owning the instruction. */
        @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
        private String compartmentId;

        /**
         * The compartment OCID owning the instruction.
         *
         * @param compartmentId the value to set
         * @return this builder
         */
        public Builder compartmentId(String compartmentId) {
            this.compartmentId = compartmentId;
            this.__explicitlySet__.add("compartmentId");
            return this;
        }
        /** The exact demand signal OCID pinned to the instruction. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
        private String demandSignalId;

        /**
         * The exact demand signal OCID pinned to the instruction.
         *
         * @param demandSignalId the value to set
         * @return this builder
         */
        public Builder demandSignalId(String demandSignalId) {
            this.demandSignalId = demandSignalId;
            this.__explicitlySet__.add("demandSignalId");
            return this;
        }
        /** The existing demand signal item OCID targeted by this instruction. */
        @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
        private String demandSignalItemId;

        /**
         * The existing demand signal item OCID targeted by this instruction.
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
         * The reason for registration, distinguishing customer acceptance, acceptance expiry, SCE
         * handover on behalf of the customer, and direct SCE handover.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("requestReason")
        private RequestReason requestReason;

        /**
         * The reason for registration, distinguishing customer acceptance, acceptance expiry, SCE
         * handover on behalf of the customer, and direct SCE handover.
         *
         * @param requestReason the value to set
         * @return this builder
         */
        public Builder requestReason(RequestReason requestReason) {
            this.requestReason = requestReason;
            this.__explicitlySet__.add("requestReason");
            return this;
        }
        /** The immutable positive quantity originally admitted for this instruction. */
        @com.fasterxml.jackson.annotation.JsonProperty("requestedQuantity")
        private Long requestedQuantity;

        /**
         * The immutable positive quantity originally admitted for this instruction.
         *
         * @param requestedQuantity the value to set
         * @return this builder
         */
        public Builder requestedQuantity(Long requestedQuantity) {
            this.requestedQuantity = requestedQuantity;
            this.__explicitlySet__.add("requestedQuantity");
            return this;
        }
        /**
         * ACCEPTED means durably recorded; IN_PROGRESS means execution has started. SUCCEEDED
         * requires full resource-backed supply. PARTIALLY_SUCCEEDED is final with some supplied
         * capacity and an authoritative shortfall. FAILED is a definitive rejection or final
         * zero-supply outcome. Timeouts and uncertain outcomes are not terminal failures.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
        private LifecycleState lifecycleState;

        /**
         * ACCEPTED means durably recorded; IN_PROGRESS means execution has started. SUCCEEDED
         * requires full resource-backed supply. PARTIALLY_SUCCEEDED is final with some supplied
         * capacity and an authoritative shortfall. FAILED is a definitive rejection or final
         * zero-supply outcome. Timeouts and uncertain outcomes are not terminal failures.
         *
         * @param lifecycleState the value to set
         * @return this builder
         */
        public Builder lifecycleState(LifecycleState lifecycleState) {
            this.lifecycleState = lifecycleState;
            this.__explicitlySet__.add("lifecycleState");
            return this;
        }
        /**
         * Customer-safe details of the current lifecycle state. PARTIALLY_SUCCEEDED and FAILED
         * include the authoritative shortfall or rejection reason. Partial success retains
         * suppliedQuantity and outstandingQuantity, and confirmed resources remain available
         * through the paginated delivery resource LIST. Uncertain outcomes do not establish a final
         * shortfall or authorize release of protected quantity.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
        private String lifecycleDetails;

        /**
         * Customer-safe details of the current lifecycle state. PARTIALLY_SUCCEEDED and FAILED
         * include the authoritative shortfall or rejection reason. Partial success retains
         * suppliedQuantity and outstandingQuantity, and confirmed resources remain available
         * through the paginated delivery resource LIST. Uncertain outcomes do not establish a final
         * shortfall or authorize release of protected quantity.
         *
         * @param lifecycleDetails the value to set
         * @return this builder
         */
        public Builder lifecycleDetails(String lifecycleDetails) {
            this.lifecycleDetails = lifecycleDetails;
            this.__explicitlySet__.add("lifecycleDetails");
            return this;
        }
        /**
         * The cumulative quantity of distinct, fully validated resources supplied for this request.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("suppliedQuantity")
        private Long suppliedQuantity;

        /**
         * The cumulative quantity of distinct, fully validated resources supplied for this request.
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
         * The immutable requestedQuantity minus confirmed suppliedQuantity. Retained after a
         * terminal shortfall.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("outstandingQuantity")
        private Long outstandingQuantity;

        /**
         * The immutable requestedQuantity minus confirmed suppliedQuantity. Retained after a
         * terminal shortfall.
         *
         * @param outstandingQuantity the value to set
         * @return this builder
         */
        public Builder outstandingQuantity(Long outstandingQuantity) {
            this.outstandingQuantity = outstandingQuantity;
            this.__explicitlySet__.add("outstandingQuantity");
            return this;
        }
        /** The time the request record was durably created in SDS. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
        private java.util.Date timeCreated;

        /**
         * The time the request record was durably created in SDS.
         *
         * @param timeCreated the value to set
         * @return this builder
         */
        public Builder timeCreated(java.util.Date timeCreated) {
            this.timeCreated = timeCreated;
            this.__explicitlySet__.add("timeCreated");
            return this;
        }
        /** The time the customer-visible request projection last changed. */
        @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
        private java.util.Date timeUpdated;

        /**
         * The time the customer-visible request projection last changed.
         *
         * @param timeUpdated the value to set
         * @return this builder
         */
        public Builder timeUpdated(java.util.Date timeUpdated) {
            this.timeUpdated = timeUpdated;
            this.__explicitlySet__.add("timeUpdated");
            return this;
        }
        /**
         * The authoritative actual time all requested resources were confirmed supplied. Returned
         * as null until full completion, including on final partial success or failure.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCompleted")
        private java.util.Date timeCompleted;

        /**
         * The authoritative actual time all requested resources were confirmed supplied. Returned
         * as null until full completion, including on final partial success or failure.
         *
         * @param timeCompleted the value to set
         * @return this builder
         */
        public Builder timeCompleted(java.util.Date timeCompleted) {
            this.timeCompleted = timeCompleted;
            this.__explicitlySet__.add("timeCompleted");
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

        public OccmCapacityMoveRequest build() {
            OccmCapacityMoveRequest model =
                    new OccmCapacityMoveRequest(
                            this.capacityMoveRequestId,
                            this.compartmentId,
                            this.demandSignalId,
                            this.demandSignalItemId,
                            this.requestReason,
                            this.requestedQuantity,
                            this.lifecycleState,
                            this.lifecycleDetails,
                            this.suppliedQuantity,
                            this.outstandingQuantity,
                            this.timeCreated,
                            this.timeUpdated,
                            this.timeCompleted,
                            this.systemTags);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OccmCapacityMoveRequest model) {
            if (model.wasPropertyExplicitlySet("capacityMoveRequestId")) {
                this.capacityMoveRequestId(model.getCapacityMoveRequestId());
            }
            if (model.wasPropertyExplicitlySet("compartmentId")) {
                this.compartmentId(model.getCompartmentId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalId")) {
                this.demandSignalId(model.getDemandSignalId());
            }
            if (model.wasPropertyExplicitlySet("demandSignalItemId")) {
                this.demandSignalItemId(model.getDemandSignalItemId());
            }
            if (model.wasPropertyExplicitlySet("requestReason")) {
                this.requestReason(model.getRequestReason());
            }
            if (model.wasPropertyExplicitlySet("requestedQuantity")) {
                this.requestedQuantity(model.getRequestedQuantity());
            }
            if (model.wasPropertyExplicitlySet("lifecycleState")) {
                this.lifecycleState(model.getLifecycleState());
            }
            if (model.wasPropertyExplicitlySet("lifecycleDetails")) {
                this.lifecycleDetails(model.getLifecycleDetails());
            }
            if (model.wasPropertyExplicitlySet("suppliedQuantity")) {
                this.suppliedQuantity(model.getSuppliedQuantity());
            }
            if (model.wasPropertyExplicitlySet("outstandingQuantity")) {
                this.outstandingQuantity(model.getOutstandingQuantity());
            }
            if (model.wasPropertyExplicitlySet("timeCreated")) {
                this.timeCreated(model.getTimeCreated());
            }
            if (model.wasPropertyExplicitlySet("timeUpdated")) {
                this.timeUpdated(model.getTimeUpdated());
            }
            if (model.wasPropertyExplicitlySet("timeCompleted")) {
                this.timeCompleted(model.getTimeCompleted());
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

    /** The stable identifier used to track this logical movement instruction. */
    @com.fasterxml.jackson.annotation.JsonProperty("capacityMoveRequestId")
    private final String capacityMoveRequestId;

    /**
     * The stable identifier used to track this logical movement instruction.
     *
     * @return the value
     */
    public String getCapacityMoveRequestId() {
        return capacityMoveRequestId;
    }

    /** The compartment OCID owning the instruction. */
    @com.fasterxml.jackson.annotation.JsonProperty("compartmentId")
    private final String compartmentId;

    /**
     * The compartment OCID owning the instruction.
     *
     * @return the value
     */
    public String getCompartmentId() {
        return compartmentId;
    }

    /** The exact demand signal OCID pinned to the instruction. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalId")
    private final String demandSignalId;

    /**
     * The exact demand signal OCID pinned to the instruction.
     *
     * @return the value
     */
    public String getDemandSignalId() {
        return demandSignalId;
    }

    /** The existing demand signal item OCID targeted by this instruction. */
    @com.fasterxml.jackson.annotation.JsonProperty("demandSignalItemId")
    private final String demandSignalItemId;

    /**
     * The existing demand signal item OCID targeted by this instruction.
     *
     * @return the value
     */
    public String getDemandSignalItemId() {
        return demandSignalItemId;
    }

    /**
     * The reason for registration, distinguishing customer acceptance, acceptance expiry, SCE
     * handover on behalf of the customer, and direct SCE handover.
     */
    public enum RequestReason implements com.oracle.bmc.http.internal.BmcEnum {
        CustomerAcceptance("CUSTOMER_ACCEPTANCE"),
        NoActionTimeout("NO_ACTION_TIMEOUT"),
        SceOboHandover("SCE_OBO_HANDOVER"),
        SceDirectHandover("SCE_DIRECT_HANDOVER"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(RequestReason.class);

        private final String value;
        private static java.util.Map<String, RequestReason> map;

        static {
            map = new java.util.HashMap<>();
            for (RequestReason v : RequestReason.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        RequestReason(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static RequestReason create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'RequestReason', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * The reason for registration, distinguishing customer acceptance, acceptance expiry, SCE
     * handover on behalf of the customer, and direct SCE handover.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("requestReason")
    private final RequestReason requestReason;

    /**
     * The reason for registration, distinguishing customer acceptance, acceptance expiry, SCE
     * handover on behalf of the customer, and direct SCE handover.
     *
     * @return the value
     */
    public RequestReason getRequestReason() {
        return requestReason;
    }

    /** The immutable positive quantity originally admitted for this instruction. */
    @com.fasterxml.jackson.annotation.JsonProperty("requestedQuantity")
    private final Long requestedQuantity;

    /**
     * The immutable positive quantity originally admitted for this instruction.
     *
     * @return the value
     */
    public Long getRequestedQuantity() {
        return requestedQuantity;
    }

    /**
     * ACCEPTED means durably recorded; IN_PROGRESS means execution has started. SUCCEEDED requires
     * full resource-backed supply. PARTIALLY_SUCCEEDED is final with some supplied capacity and an
     * authoritative shortfall. FAILED is a definitive rejection or final zero-supply outcome.
     * Timeouts and uncertain outcomes are not terminal failures.
     */
    public enum LifecycleState implements com.oracle.bmc.http.internal.BmcEnum {
        Accepted("ACCEPTED"),
        InProgress("IN_PROGRESS"),
        Succeeded("SUCCEEDED"),
        PartiallySucceeded("PARTIALLY_SUCCEEDED"),
        Failed("FAILED"),

        /**
         * This value is used if a service returns a value for this enum that is not recognized by
         * this version of the SDK.
         */
        UnknownEnumValue(null);

        private static final org.slf4j.Logger LOG =
                org.slf4j.LoggerFactory.getLogger(LifecycleState.class);

        private final String value;
        private static java.util.Map<String, LifecycleState> map;

        static {
            map = new java.util.HashMap<>();
            for (LifecycleState v : LifecycleState.values()) {
                if (v != UnknownEnumValue) {
                    map.put(v.getValue(), v);
                }
            }
        }

        LifecycleState(String value) {
            this.value = value;
        }

        @com.fasterxml.jackson.annotation.JsonValue
        public String getValue() {
            return value;
        }

        @com.fasterxml.jackson.annotation.JsonCreator
        public static LifecycleState create(String key) {
            if (map.containsKey(key)) {
                return map.get(key);
            }
            LOG.warn(
                    "Received unknown value '{}' for enum 'LifecycleState', returning UnknownEnumValue",
                    key);
            return UnknownEnumValue;
        }
    };
    /**
     * ACCEPTED means durably recorded; IN_PROGRESS means execution has started. SUCCEEDED requires
     * full resource-backed supply. PARTIALLY_SUCCEEDED is final with some supplied capacity and an
     * authoritative shortfall. FAILED is a definitive rejection or final zero-supply outcome.
     * Timeouts and uncertain outcomes are not terminal failures.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleState")
    private final LifecycleState lifecycleState;

    /**
     * ACCEPTED means durably recorded; IN_PROGRESS means execution has started. SUCCEEDED requires
     * full resource-backed supply. PARTIALLY_SUCCEEDED is final with some supplied capacity and an
     * authoritative shortfall. FAILED is a definitive rejection or final zero-supply outcome.
     * Timeouts and uncertain outcomes are not terminal failures.
     *
     * @return the value
     */
    public LifecycleState getLifecycleState() {
        return lifecycleState;
    }

    /**
     * Customer-safe details of the current lifecycle state. PARTIALLY_SUCCEEDED and FAILED include
     * the authoritative shortfall or rejection reason. Partial success retains suppliedQuantity and
     * outstandingQuantity, and confirmed resources remain available through the paginated delivery
     * resource LIST. Uncertain outcomes do not establish a final shortfall or authorize release of
     * protected quantity.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("lifecycleDetails")
    private final String lifecycleDetails;

    /**
     * Customer-safe details of the current lifecycle state. PARTIALLY_SUCCEEDED and FAILED include
     * the authoritative shortfall or rejection reason. Partial success retains suppliedQuantity and
     * outstandingQuantity, and confirmed resources remain available through the paginated delivery
     * resource LIST. Uncertain outcomes do not establish a final shortfall or authorize release of
     * protected quantity.
     *
     * @return the value
     */
    public String getLifecycleDetails() {
        return lifecycleDetails;
    }

    /** The cumulative quantity of distinct, fully validated resources supplied for this request. */
    @com.fasterxml.jackson.annotation.JsonProperty("suppliedQuantity")
    private final Long suppliedQuantity;

    /**
     * The cumulative quantity of distinct, fully validated resources supplied for this request.
     *
     * @return the value
     */
    public Long getSuppliedQuantity() {
        return suppliedQuantity;
    }

    /**
     * The immutable requestedQuantity minus confirmed suppliedQuantity. Retained after a terminal
     * shortfall.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("outstandingQuantity")
    private final Long outstandingQuantity;

    /**
     * The immutable requestedQuantity minus confirmed suppliedQuantity. Retained after a terminal
     * shortfall.
     *
     * @return the value
     */
    public Long getOutstandingQuantity() {
        return outstandingQuantity;
    }

    /** The time the request record was durably created in SDS. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

    /**
     * The time the request record was durably created in SDS.
     *
     * @return the value
     */
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }

    /** The time the customer-visible request projection last changed. */
    @com.fasterxml.jackson.annotation.JsonProperty("timeUpdated")
    private final java.util.Date timeUpdated;

    /**
     * The time the customer-visible request projection last changed.
     *
     * @return the value
     */
    public java.util.Date getTimeUpdated() {
        return timeUpdated;
    }

    /**
     * The authoritative actual time all requested resources were confirmed supplied. Returned as
     * null until full completion, including on final partial success or failure.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCompleted")
    private final java.util.Date timeCompleted;

    /**
     * The authoritative actual time all requested resources were confirmed supplied. Returned as
     * null until full completion, including on final partial success or failure.
     *
     * @return the value
     */
    public java.util.Date getTimeCompleted() {
        return timeCompleted;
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
        sb.append("OccmCapacityMoveRequest(");
        sb.append("super=").append(super.toString());
        sb.append("capacityMoveRequestId=").append(String.valueOf(this.capacityMoveRequestId));
        sb.append(", compartmentId=").append(String.valueOf(this.compartmentId));
        sb.append(", demandSignalId=").append(String.valueOf(this.demandSignalId));
        sb.append(", demandSignalItemId=").append(String.valueOf(this.demandSignalItemId));
        sb.append(", requestReason=").append(String.valueOf(this.requestReason));
        sb.append(", requestedQuantity=").append(String.valueOf(this.requestedQuantity));
        sb.append(", lifecycleState=").append(String.valueOf(this.lifecycleState));
        sb.append(", lifecycleDetails=").append(String.valueOf(this.lifecycleDetails));
        sb.append(", suppliedQuantity=").append(String.valueOf(this.suppliedQuantity));
        sb.append(", outstandingQuantity=").append(String.valueOf(this.outstandingQuantity));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeUpdated=").append(String.valueOf(this.timeUpdated));
        sb.append(", timeCompleted=").append(String.valueOf(this.timeCompleted));
        sb.append(", systemTags=").append(String.valueOf(this.systemTags));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OccmCapacityMoveRequest)) {
            return false;
        }

        OccmCapacityMoveRequest other = (OccmCapacityMoveRequest) o;
        return java.util.Objects.equals(this.capacityMoveRequestId, other.capacityMoveRequestId)
                && java.util.Objects.equals(this.compartmentId, other.compartmentId)
                && java.util.Objects.equals(this.demandSignalId, other.demandSignalId)
                && java.util.Objects.equals(this.demandSignalItemId, other.demandSignalItemId)
                && java.util.Objects.equals(this.requestReason, other.requestReason)
                && java.util.Objects.equals(this.requestedQuantity, other.requestedQuantity)
                && java.util.Objects.equals(this.lifecycleState, other.lifecycleState)
                && java.util.Objects.equals(this.lifecycleDetails, other.lifecycleDetails)
                && java.util.Objects.equals(this.suppliedQuantity, other.suppliedQuantity)
                && java.util.Objects.equals(this.outstandingQuantity, other.outstandingQuantity)
                && java.util.Objects.equals(this.timeCreated, other.timeCreated)
                && java.util.Objects.equals(this.timeUpdated, other.timeUpdated)
                && java.util.Objects.equals(this.timeCompleted, other.timeCompleted)
                && java.util.Objects.equals(this.systemTags, other.systemTags)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.capacityMoveRequestId == null
                                ? 43
                                : this.capacityMoveRequestId.hashCode());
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
                        + (this.requestReason == null ? 43 : this.requestReason.hashCode());
        result =
                (result * PRIME)
                        + (this.requestedQuantity == null ? 43 : this.requestedQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleState == null ? 43 : this.lifecycleState.hashCode());
        result =
                (result * PRIME)
                        + (this.lifecycleDetails == null ? 43 : this.lifecycleDetails.hashCode());
        result =
                (result * PRIME)
                        + (this.suppliedQuantity == null ? 43 : this.suppliedQuantity.hashCode());
        result =
                (result * PRIME)
                        + (this.outstandingQuantity == null
                                ? 43
                                : this.outstandingQuantity.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result = (result * PRIME) + (this.timeUpdated == null ? 43 : this.timeUpdated.hashCode());
        result =
                (result * PRIME)
                        + (this.timeCompleted == null ? 43 : this.timeCompleted.hashCode());
        result = (result * PRIME) + (this.systemTags == null ? 43 : this.systemTags.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
