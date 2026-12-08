/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/**
 * Summary of trail deviations for a target database audit trail. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20181201")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = TrailDeviationSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class TrailDeviationSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"targetDatabaseId", "targetAuditTrailId", "deviationItems"})
    public TrailDeviationSummary(
            String targetDatabaseId,
            String targetAuditTrailId,
            java.util.List<TrailDeviationItem> deviationItems) {
        super();
        this.targetDatabaseId = targetDatabaseId;
        this.targetAuditTrailId = targetAuditTrailId;
        this.deviationItems = deviationItems;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The OCID of the target database. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetDatabaseId")
        private String targetDatabaseId;

        /**
         * The OCID of the target database.
         *
         * @param targetDatabaseId the value to set
         * @return this builder
         */
        public Builder targetDatabaseId(String targetDatabaseId) {
            this.targetDatabaseId = targetDatabaseId;
            this.__explicitlySet__.add("targetDatabaseId");
            return this;
        }
        /** The OCID of the target database audit trail. */
        @com.fasterxml.jackson.annotation.JsonProperty("targetAuditTrailId")
        private String targetAuditTrailId;

        /**
         * The OCID of the target database audit trail.
         *
         * @param targetAuditTrailId the value to set
         * @return this builder
         */
        public Builder targetAuditTrailId(String targetAuditTrailId) {
            this.targetAuditTrailId = targetAuditTrailId;
            this.__explicitlySet__.add("targetAuditTrailId");
            return this;
        }
        /** The list of deviations detected for the target database audit trail. */
        @com.fasterxml.jackson.annotation.JsonProperty("deviationItems")
        private java.util.List<TrailDeviationItem> deviationItems;

        /**
         * The list of deviations detected for the target database audit trail.
         *
         * @param deviationItems the value to set
         * @return this builder
         */
        public Builder deviationItems(java.util.List<TrailDeviationItem> deviationItems) {
            this.deviationItems = deviationItems;
            this.__explicitlySet__.add("deviationItems");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public TrailDeviationSummary build() {
            TrailDeviationSummary model =
                    new TrailDeviationSummary(
                            this.targetDatabaseId, this.targetAuditTrailId, this.deviationItems);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(TrailDeviationSummary model) {
            if (model.wasPropertyExplicitlySet("targetDatabaseId")) {
                this.targetDatabaseId(model.getTargetDatabaseId());
            }
            if (model.wasPropertyExplicitlySet("targetAuditTrailId")) {
                this.targetAuditTrailId(model.getTargetAuditTrailId());
            }
            if (model.wasPropertyExplicitlySet("deviationItems")) {
                this.deviationItems(model.getDeviationItems());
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

    /** The OCID of the target database. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetDatabaseId")
    private final String targetDatabaseId;

    /**
     * The OCID of the target database.
     *
     * @return the value
     */
    public String getTargetDatabaseId() {
        return targetDatabaseId;
    }

    /** The OCID of the target database audit trail. */
    @com.fasterxml.jackson.annotation.JsonProperty("targetAuditTrailId")
    private final String targetAuditTrailId;

    /**
     * The OCID of the target database audit trail.
     *
     * @return the value
     */
    public String getTargetAuditTrailId() {
        return targetAuditTrailId;
    }

    /** The list of deviations detected for the target database audit trail. */
    @com.fasterxml.jackson.annotation.JsonProperty("deviationItems")
    private final java.util.List<TrailDeviationItem> deviationItems;

    /**
     * The list of deviations detected for the target database audit trail.
     *
     * @return the value
     */
    public java.util.List<TrailDeviationItem> getDeviationItems() {
        return deviationItems;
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
        sb.append("TrailDeviationSummary(");
        sb.append("super=").append(super.toString());
        sb.append("targetDatabaseId=").append(String.valueOf(this.targetDatabaseId));
        sb.append(", targetAuditTrailId=").append(String.valueOf(this.targetAuditTrailId));
        sb.append(", deviationItems=").append(String.valueOf(this.deviationItems));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TrailDeviationSummary)) {
            return false;
        }

        TrailDeviationSummary other = (TrailDeviationSummary) o;
        return java.util.Objects.equals(this.targetDatabaseId, other.targetDatabaseId)
                && java.util.Objects.equals(this.targetAuditTrailId, other.targetAuditTrailId)
                && java.util.Objects.equals(this.deviationItems, other.deviationItems)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.targetDatabaseId == null ? 43 : this.targetDatabaseId.hashCode());
        result =
                (result * PRIME)
                        + (this.targetAuditTrailId == null
                                ? 43
                                : this.targetAuditTrailId.hashCode());
        result =
                (result * PRIME)
                        + (this.deviationItems == null ? 43 : this.deviationItems.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
