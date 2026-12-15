/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/**
 * The details of a label in a fleet. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = Label.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class Label extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "fleetId",
        "labelKey",
        "displayName",
        "description",
        "ruleSets",
        "assignedApplicationCount",
        "assignedDeployedApplicationCount",
        "timeCreated",
        "timeLastModified"
    })
    public Label(
            String fleetId,
            String labelKey,
            String displayName,
            String description,
            java.util.List<LabelRuleSet> ruleSets,
            Integer assignedApplicationCount,
            Integer assignedDeployedApplicationCount,
            java.util.Date timeCreated,
            java.util.Date timeLastModified) {
        super();
        this.fleetId = fleetId;
        this.labelKey = labelKey;
        this.displayName = displayName;
        this.description = description;
        this.ruleSets = ruleSets;
        this.assignedApplicationCount = assignedApplicationCount;
        this.assignedDeployedApplicationCount = assignedDeployedApplicationCount;
        this.timeCreated = timeCreated;
        this.timeLastModified = timeLastModified;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) of the
         * fleet that contains the label.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("fleetId")
        private String fleetId;

        /**
         * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) of the
         * fleet that contains the label.
         *
         * @param fleetId the value to set
         * @return this builder
         */
        public Builder fleetId(String fleetId) {
            this.fleetId = fleetId;
            this.__explicitlySet__.add("fleetId");
            return this;
        }
        /** The UUID unique identifier of the label. */
        @com.fasterxml.jackson.annotation.JsonProperty("labelKey")
        private String labelKey;

        /**
         * The UUID unique identifier of the label.
         *
         * @param labelKey the value to set
         * @return this builder
         */
        public Builder labelKey(String labelKey) {
            this.labelKey = labelKey;
            this.__explicitlySet__.add("labelKey");
            return this;
        }
        /**
         * The name of the label. The name must be unique within the fleet and must not contain a
         * comma.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * The name of the label. The name must be unique within the fleet and must not contain a
         * comma.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /** The description of the label. */
        @com.fasterxml.jackson.annotation.JsonProperty("description")
        private String description;

        /**
         * The description of the label.
         *
         * @param description the value to set
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            this.__explicitlySet__.add("description");
            return this;
        }
        /** The label matching rule sets. If null, this label is manually assigned. */
        @com.fasterxml.jackson.annotation.JsonProperty("ruleSets")
        private java.util.List<LabelRuleSet> ruleSets;

        /**
         * The label matching rule sets. If null, this label is manually assigned.
         *
         * @param ruleSets the value to set
         * @return this builder
         */
        public Builder ruleSets(java.util.List<LabelRuleSet> ruleSets) {
            this.ruleSets = ruleSets;
            this.__explicitlySet__.add("ruleSets");
            return this;
        }
        /** The count of applications assigned to the label. */
        @com.fasterxml.jackson.annotation.JsonProperty("assignedApplicationCount")
        private Integer assignedApplicationCount;

        /**
         * The count of applications assigned to the label.
         *
         * @param assignedApplicationCount the value to set
         * @return this builder
         */
        public Builder assignedApplicationCount(Integer assignedApplicationCount) {
            this.assignedApplicationCount = assignedApplicationCount;
            this.__explicitlySet__.add("assignedApplicationCount");
            return this;
        }
        /** The count of deployed applications assigned to the label. */
        @com.fasterxml.jackson.annotation.JsonProperty("assignedDeployedApplicationCount")
        private Integer assignedDeployedApplicationCount;

        /**
         * The count of deployed applications assigned to the label.
         *
         * @param assignedDeployedApplicationCount the value to set
         * @return this builder
         */
        public Builder assignedDeployedApplicationCount(Integer assignedDeployedApplicationCount) {
            this.assignedDeployedApplicationCount = assignedDeployedApplicationCount;
            this.__explicitlySet__.add("assignedDeployedApplicationCount");
            return this;
        }
        /** The creation date and time of the label (formatted according to RFC3339). */
        @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
        private java.util.Date timeCreated;

        /**
         * The creation date and time of the label (formatted according to RFC3339).
         *
         * @param timeCreated the value to set
         * @return this builder
         */
        public Builder timeCreated(java.util.Date timeCreated) {
            this.timeCreated = timeCreated;
            this.__explicitlySet__.add("timeCreated");
            return this;
        }
        /** The date and time the label was last modified (formatted according to RFC3339). */
        @com.fasterxml.jackson.annotation.JsonProperty("timeLastModified")
        private java.util.Date timeLastModified;

        /**
         * The date and time the label was last modified (formatted according to RFC3339).
         *
         * @param timeLastModified the value to set
         * @return this builder
         */
        public Builder timeLastModified(java.util.Date timeLastModified) {
            this.timeLastModified = timeLastModified;
            this.__explicitlySet__.add("timeLastModified");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public Label build() {
            Label model =
                    new Label(
                            this.fleetId,
                            this.labelKey,
                            this.displayName,
                            this.description,
                            this.ruleSets,
                            this.assignedApplicationCount,
                            this.assignedDeployedApplicationCount,
                            this.timeCreated,
                            this.timeLastModified);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(Label model) {
            if (model.wasPropertyExplicitlySet("fleetId")) {
                this.fleetId(model.getFleetId());
            }
            if (model.wasPropertyExplicitlySet("labelKey")) {
                this.labelKey(model.getLabelKey());
            }
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("description")) {
                this.description(model.getDescription());
            }
            if (model.wasPropertyExplicitlySet("ruleSets")) {
                this.ruleSets(model.getRuleSets());
            }
            if (model.wasPropertyExplicitlySet("assignedApplicationCount")) {
                this.assignedApplicationCount(model.getAssignedApplicationCount());
            }
            if (model.wasPropertyExplicitlySet("assignedDeployedApplicationCount")) {
                this.assignedDeployedApplicationCount(model.getAssignedDeployedApplicationCount());
            }
            if (model.wasPropertyExplicitlySet("timeCreated")) {
                this.timeCreated(model.getTimeCreated());
            }
            if (model.wasPropertyExplicitlySet("timeLastModified")) {
                this.timeLastModified(model.getTimeLastModified());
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
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) of the
     * fleet that contains the label.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("fleetId")
    private final String fleetId;

    /**
     * The [OCID](https://docs.oracle.com/iaas/Content/General/Concepts/identifiers.htm) of the
     * fleet that contains the label.
     *
     * @return the value
     */
    public String getFleetId() {
        return fleetId;
    }

    /** The UUID unique identifier of the label. */
    @com.fasterxml.jackson.annotation.JsonProperty("labelKey")
    private final String labelKey;

    /**
     * The UUID unique identifier of the label.
     *
     * @return the value
     */
    public String getLabelKey() {
        return labelKey;
    }

    /**
     * The name of the label. The name must be unique within the fleet and must not contain a comma.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * The name of the label. The name must be unique within the fleet and must not contain a comma.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /** The description of the label. */
    @com.fasterxml.jackson.annotation.JsonProperty("description")
    private final String description;

    /**
     * The description of the label.
     *
     * @return the value
     */
    public String getDescription() {
        return description;
    }

    /** The label matching rule sets. If null, this label is manually assigned. */
    @com.fasterxml.jackson.annotation.JsonProperty("ruleSets")
    private final java.util.List<LabelRuleSet> ruleSets;

    /**
     * The label matching rule sets. If null, this label is manually assigned.
     *
     * @return the value
     */
    public java.util.List<LabelRuleSet> getRuleSets() {
        return ruleSets;
    }

    /** The count of applications assigned to the label. */
    @com.fasterxml.jackson.annotation.JsonProperty("assignedApplicationCount")
    private final Integer assignedApplicationCount;

    /**
     * The count of applications assigned to the label.
     *
     * @return the value
     */
    public Integer getAssignedApplicationCount() {
        return assignedApplicationCount;
    }

    /** The count of deployed applications assigned to the label. */
    @com.fasterxml.jackson.annotation.JsonProperty("assignedDeployedApplicationCount")
    private final Integer assignedDeployedApplicationCount;

    /**
     * The count of deployed applications assigned to the label.
     *
     * @return the value
     */
    public Integer getAssignedDeployedApplicationCount() {
        return assignedDeployedApplicationCount;
    }

    /** The creation date and time of the label (formatted according to RFC3339). */
    @com.fasterxml.jackson.annotation.JsonProperty("timeCreated")
    private final java.util.Date timeCreated;

    /**
     * The creation date and time of the label (formatted according to RFC3339).
     *
     * @return the value
     */
    public java.util.Date getTimeCreated() {
        return timeCreated;
    }

    /** The date and time the label was last modified (formatted according to RFC3339). */
    @com.fasterxml.jackson.annotation.JsonProperty("timeLastModified")
    private final java.util.Date timeLastModified;

    /**
     * The date and time the label was last modified (formatted according to RFC3339).
     *
     * @return the value
     */
    public java.util.Date getTimeLastModified() {
        return timeLastModified;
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
        sb.append("Label(");
        sb.append("super=").append(super.toString());
        sb.append("fleetId=").append(String.valueOf(this.fleetId));
        sb.append(", labelKey=").append(String.valueOf(this.labelKey));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", ruleSets=").append(String.valueOf(this.ruleSets));
        sb.append(", assignedApplicationCount=")
                .append(String.valueOf(this.assignedApplicationCount));
        sb.append(", assignedDeployedApplicationCount=")
                .append(String.valueOf(this.assignedDeployedApplicationCount));
        sb.append(", timeCreated=").append(String.valueOf(this.timeCreated));
        sb.append(", timeLastModified=").append(String.valueOf(this.timeLastModified));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Label)) {
            return false;
        }

        Label other = (Label) o;
        return java.util.Objects.equals(this.fleetId, other.fleetId)
                && java.util.Objects.equals(this.labelKey, other.labelKey)
                && java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.ruleSets, other.ruleSets)
                && java.util.Objects.equals(
                        this.assignedApplicationCount, other.assignedApplicationCount)
                && java.util.Objects.equals(
                        this.assignedDeployedApplicationCount,
                        other.assignedDeployedApplicationCount)
                && java.util.Objects.equals(this.timeCreated, other.timeCreated)
                && java.util.Objects.equals(this.timeLastModified, other.timeLastModified)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.fleetId == null ? 43 : this.fleetId.hashCode());
        result = (result * PRIME) + (this.labelKey == null ? 43 : this.labelKey.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.ruleSets == null ? 43 : this.ruleSets.hashCode());
        result =
                (result * PRIME)
                        + (this.assignedApplicationCount == null
                                ? 43
                                : this.assignedApplicationCount.hashCode());
        result =
                (result * PRIME)
                        + (this.assignedDeployedApplicationCount == null
                                ? 43
                                : this.assignedDeployedApplicationCount.hashCode());
        result = (result * PRIME) + (this.timeCreated == null ? 43 : this.timeCreated.hashCode());
        result =
                (result * PRIME)
                        + (this.timeLastModified == null ? 43 : this.timeLastModified.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
