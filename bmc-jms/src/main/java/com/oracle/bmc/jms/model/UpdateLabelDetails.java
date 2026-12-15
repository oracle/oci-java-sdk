/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/**
 * The details for updating a label. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = UpdateLabelDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class UpdateLabelDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"displayName", "description", "ruleSets"})
    public UpdateLabelDetails(
            String displayName, String description, java.util.List<LabelRuleSet> ruleSets) {
        super();
        this.displayName = displayName;
        this.description = description;
        this.ruleSets = ruleSets;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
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
        /**
         * The label matching rule sets. If null, this label is manually assigned. If the existing
         * label already has rule sets, they cannot be removed. If the existing label is manually
         * assigned, rule sets cannot be added.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("ruleSets")
        private java.util.List<LabelRuleSet> ruleSets;

        /**
         * The label matching rule sets. If null, this label is manually assigned. If the existing
         * label already has rule sets, they cannot be removed. If the existing label is manually
         * assigned, rule sets cannot be added.
         *
         * @param ruleSets the value to set
         * @return this builder
         */
        public Builder ruleSets(java.util.List<LabelRuleSet> ruleSets) {
            this.ruleSets = ruleSets;
            this.__explicitlySet__.add("ruleSets");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public UpdateLabelDetails build() {
            UpdateLabelDetails model =
                    new UpdateLabelDetails(this.displayName, this.description, this.ruleSets);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(UpdateLabelDetails model) {
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("description")) {
                this.description(model.getDescription());
            }
            if (model.wasPropertyExplicitlySet("ruleSets")) {
                this.ruleSets(model.getRuleSets());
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

    /**
     * The label matching rule sets. If null, this label is manually assigned. If the existing label
     * already has rule sets, they cannot be removed. If the existing label is manually assigned,
     * rule sets cannot be added.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("ruleSets")
    private final java.util.List<LabelRuleSet> ruleSets;

    /**
     * The label matching rule sets. If null, this label is manually assigned. If the existing label
     * already has rule sets, they cannot be removed. If the existing label is manually assigned,
     * rule sets cannot be added.
     *
     * @return the value
     */
    public java.util.List<LabelRuleSet> getRuleSets() {
        return ruleSets;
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
        sb.append("UpdateLabelDetails(");
        sb.append("super=").append(super.toString());
        sb.append("displayName=").append(String.valueOf(this.displayName));
        sb.append(", description=").append(String.valueOf(this.description));
        sb.append(", ruleSets=").append(String.valueOf(this.ruleSets));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UpdateLabelDetails)) {
            return false;
        }

        UpdateLabelDetails other = (UpdateLabelDetails) o;
        return java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.description, other.description)
                && java.util.Objects.equals(this.ruleSets, other.ruleSets)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.description == null ? 43 : this.description.hashCode());
        result = (result * PRIME) + (this.ruleSets == null ? 43 : this.ruleSets.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
