/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Catalog configuration to create or update an AIDP catalog. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = AidpCatalogDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AidpCatalogDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "catalogName",
        "catalogType",
        "sourceType",
        "action",
        "connectionDetails"
    })
    public AidpCatalogDetail(
            String catalogName,
            AidpCatalogType catalogType,
            AidpCatalogSourceType sourceType,
            WorkflowAction action,
            AidpCatalogConnectionDetail connectionDetails) {
        super();
        this.catalogName = catalogName;
        this.catalogType = catalogType;
        this.sourceType = sourceType;
        this.action = action;
        this.connectionDetails = connectionDetails;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Name of the catalog. Only catalogs created as part of the stack can be updated. */
        @com.fasterxml.jackson.annotation.JsonProperty("catalogName")
        private String catalogName;

        /**
         * Name of the catalog. Only catalogs created as part of the stack can be updated.
         *
         * @param catalogName the value to set
         * @return this builder
         */
        public Builder catalogName(String catalogName) {
            this.catalogName = catalogName;
            this.__explicitlySet__.add("catalogName");
            return this;
        }
        /** Catalog type. Defaults to {@code EXTERNAL}. */
        @com.fasterxml.jackson.annotation.JsonProperty("catalogType")
        private AidpCatalogType catalogType;

        /**
         * Catalog type. Defaults to {@code EXTERNAL}.
         *
         * @param catalogType the value to set
         * @return this builder
         */
        public Builder catalogType(AidpCatalogType catalogType) {
            this.catalogType = catalogType;
            this.__explicitlySet__.add("catalogType");
            return this;
        }
        /** Catalog source type. Defaults to {@code ALH}. */
        @com.fasterxml.jackson.annotation.JsonProperty("sourceType")
        private AidpCatalogSourceType sourceType;

        /**
         * Catalog source type. Defaults to {@code ALH}.
         *
         * @param sourceType the value to set
         * @return this builder
         */
        public Builder sourceType(AidpCatalogSourceType sourceType) {
            this.sourceType = sourceType;
            this.__explicitlySet__.add("sourceType");
            return this;
        }
        /** Catalog action. */
        @com.fasterxml.jackson.annotation.JsonProperty("action")
        private WorkflowAction action;

        /**
         * Catalog action.
         *
         * @param action the value to set
         * @return this builder
         */
        public Builder action(WorkflowAction action) {
            this.action = action;
            this.__explicitlySet__.add("action");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("connectionDetails")
        private AidpCatalogConnectionDetail connectionDetails;

        public Builder connectionDetails(AidpCatalogConnectionDetail connectionDetails) {
            this.connectionDetails = connectionDetails;
            this.__explicitlySet__.add("connectionDetails");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AidpCatalogDetail build() {
            AidpCatalogDetail model =
                    new AidpCatalogDetail(
                            this.catalogName,
                            this.catalogType,
                            this.sourceType,
                            this.action,
                            this.connectionDetails);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AidpCatalogDetail model) {
            if (model.wasPropertyExplicitlySet("catalogName")) {
                this.catalogName(model.getCatalogName());
            }
            if (model.wasPropertyExplicitlySet("catalogType")) {
                this.catalogType(model.getCatalogType());
            }
            if (model.wasPropertyExplicitlySet("sourceType")) {
                this.sourceType(model.getSourceType());
            }
            if (model.wasPropertyExplicitlySet("action")) {
                this.action(model.getAction());
            }
            if (model.wasPropertyExplicitlySet("connectionDetails")) {
                this.connectionDetails(model.getConnectionDetails());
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

    /** Name of the catalog. Only catalogs created as part of the stack can be updated. */
    @com.fasterxml.jackson.annotation.JsonProperty("catalogName")
    private final String catalogName;

    /**
     * Name of the catalog. Only catalogs created as part of the stack can be updated.
     *
     * @return the value
     */
    public String getCatalogName() {
        return catalogName;
    }

    /** Catalog type. Defaults to {@code EXTERNAL}. */
    @com.fasterxml.jackson.annotation.JsonProperty("catalogType")
    private final AidpCatalogType catalogType;

    /**
     * Catalog type. Defaults to {@code EXTERNAL}.
     *
     * @return the value
     */
    public AidpCatalogType getCatalogType() {
        return catalogType;
    }

    /** Catalog source type. Defaults to {@code ALH}. */
    @com.fasterxml.jackson.annotation.JsonProperty("sourceType")
    private final AidpCatalogSourceType sourceType;

    /**
     * Catalog source type. Defaults to {@code ALH}.
     *
     * @return the value
     */
    public AidpCatalogSourceType getSourceType() {
        return sourceType;
    }

    /** Catalog action. */
    @com.fasterxml.jackson.annotation.JsonProperty("action")
    private final WorkflowAction action;

    /**
     * Catalog action.
     *
     * @return the value
     */
    public WorkflowAction getAction() {
        return action;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("connectionDetails")
    private final AidpCatalogConnectionDetail connectionDetails;

    public AidpCatalogConnectionDetail getConnectionDetails() {
        return connectionDetails;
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
        sb.append("AidpCatalogDetail(");
        sb.append("super=").append(super.toString());
        sb.append("catalogName=").append(String.valueOf(this.catalogName));
        sb.append(", catalogType=").append(String.valueOf(this.catalogType));
        sb.append(", sourceType=").append(String.valueOf(this.sourceType));
        sb.append(", action=").append(String.valueOf(this.action));
        sb.append(", connectionDetails=").append(String.valueOf(this.connectionDetails));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AidpCatalogDetail)) {
            return false;
        }

        AidpCatalogDetail other = (AidpCatalogDetail) o;
        return java.util.Objects.equals(this.catalogName, other.catalogName)
                && java.util.Objects.equals(this.catalogType, other.catalogType)
                && java.util.Objects.equals(this.sourceType, other.sourceType)
                && java.util.Objects.equals(this.action, other.action)
                && java.util.Objects.equals(this.connectionDetails, other.connectionDetails)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.catalogName == null ? 43 : this.catalogName.hashCode());
        result = (result * PRIME) + (this.catalogType == null ? 43 : this.catalogType.hashCode());
        result = (result * PRIME) + (this.sourceType == null ? 43 : this.sourceType.hashCode());
        result = (result * PRIME) + (this.action == null ? 43 : this.action.hashCode());
        result =
                (result * PRIME)
                        + (this.connectionDetails == null ? 43 : this.connectionDetails.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
