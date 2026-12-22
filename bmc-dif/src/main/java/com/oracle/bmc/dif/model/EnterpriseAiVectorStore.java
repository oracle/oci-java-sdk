/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Vector store configuration for Enterprise AI projects. <br>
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
        builder = EnterpriseAiVectorStore.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiVectorStore
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "dataSourceType",
        "queryingConnectionId",
        "enrichmentConnectionId",
        "refreshSchedule",
        "schemas"
    })
    public EnterpriseAiVectorStore(
            DataSourceType dataSourceType,
            String queryingConnectionId,
            String enrichmentConnectionId,
            String refreshSchedule,
            java.util.List<String> schemas) {
        super();
        this.dataSourceType = dataSourceType;
        this.queryingConnectionId = queryingConnectionId;
        this.enrichmentConnectionId = enrichmentConnectionId;
        this.refreshSchedule = refreshSchedule;
        this.schemas = schemas;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Defines the data source that the semantic model connects to. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataSourceType")
        private DataSourceType dataSourceType;

        /**
         * Defines the data source that the semantic model connects to.
         *
         * @param dataSourceType the value to set
         * @return this builder
         */
        public Builder dataSourceType(DataSourceType dataSourceType) {
            this.dataSourceType = dataSourceType;
            this.__explicitlySet__.add("dataSourceType");
            return this;
        }
        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("queryingConnectionId")
        private String queryingConnectionId;

        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         *
         * @param queryingConnectionId the value to set
         * @return this builder
         */
        public Builder queryingConnectionId(String queryingConnectionId) {
            this.queryingConnectionId = queryingConnectionId;
            this.__explicitlySet__.add("queryingConnectionId");
            return this;
        }
        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("enrichmentConnectionId")
        private String enrichmentConnectionId;

        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         *
         * @param enrichmentConnectionId the value to set
         * @return this builder
         */
        public Builder enrichmentConnectionId(String enrichmentConnectionId) {
            this.enrichmentConnectionId = enrichmentConnectionId;
            this.__explicitlySet__.add("enrichmentConnectionId");
            return this;
        }
        /**
         * Optional when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("refreshSchedule")
        private String refreshSchedule;

        /**
         * Optional when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         *
         * @param refreshSchedule the value to set
         * @return this builder
         */
        public Builder refreshSchedule(String refreshSchedule) {
            this.refreshSchedule = refreshSchedule;
            this.__explicitlySet__.add("refreshSchedule");
            return this;
        }
        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("schemas")
        private java.util.List<String> schemas;

        /**
         * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is
         * UNSTRUCTURED.
         *
         * @param schemas the value to set
         * @return this builder
         */
        public Builder schemas(java.util.List<String> schemas) {
            this.schemas = schemas;
            this.__explicitlySet__.add("schemas");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiVectorStore build() {
            EnterpriseAiVectorStore model =
                    new EnterpriseAiVectorStore(
                            this.dataSourceType,
                            this.queryingConnectionId,
                            this.enrichmentConnectionId,
                            this.refreshSchedule,
                            this.schemas);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiVectorStore model) {
            if (model.wasPropertyExplicitlySet("dataSourceType")) {
                this.dataSourceType(model.getDataSourceType());
            }
            if (model.wasPropertyExplicitlySet("queryingConnectionId")) {
                this.queryingConnectionId(model.getQueryingConnectionId());
            }
            if (model.wasPropertyExplicitlySet("enrichmentConnectionId")) {
                this.enrichmentConnectionId(model.getEnrichmentConnectionId());
            }
            if (model.wasPropertyExplicitlySet("refreshSchedule")) {
                this.refreshSchedule(model.getRefreshSchedule());
            }
            if (model.wasPropertyExplicitlySet("schemas")) {
                this.schemas(model.getSchemas());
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

    /** Defines the data source that the semantic model connects to. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataSourceType")
    private final DataSourceType dataSourceType;

    /**
     * Defines the data source that the semantic model connects to.
     *
     * @return the value
     */
    public DataSourceType getDataSourceType() {
        return dataSourceType;
    }

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("queryingConnectionId")
    private final String queryingConnectionId;

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     *
     * @return the value
     */
    public String getQueryingConnectionId() {
        return queryingConnectionId;
    }

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("enrichmentConnectionId")
    private final String enrichmentConnectionId;

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     *
     * @return the value
     */
    public String getEnrichmentConnectionId() {
        return enrichmentConnectionId;
    }

    /**
     * Optional when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("refreshSchedule")
    private final String refreshSchedule;

    /**
     * Optional when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     *
     * @return the value
     */
    public String getRefreshSchedule() {
        return refreshSchedule;
    }

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("schemas")
    private final java.util.List<String> schemas;

    /**
     * Required when dataSourceType is STRUCTURED. Not allowed when dataSourceType is UNSTRUCTURED.
     *
     * @return the value
     */
    public java.util.List<String> getSchemas() {
        return schemas;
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
        sb.append("EnterpriseAiVectorStore(");
        sb.append("super=").append(super.toString());
        sb.append("dataSourceType=").append(String.valueOf(this.dataSourceType));
        sb.append(", queryingConnectionId=").append(String.valueOf(this.queryingConnectionId));
        sb.append(", enrichmentConnectionId=").append(String.valueOf(this.enrichmentConnectionId));
        sb.append(", refreshSchedule=").append(String.valueOf(this.refreshSchedule));
        sb.append(", schemas=").append(String.valueOf(this.schemas));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiVectorStore)) {
            return false;
        }

        EnterpriseAiVectorStore other = (EnterpriseAiVectorStore) o;
        return java.util.Objects.equals(this.dataSourceType, other.dataSourceType)
                && java.util.Objects.equals(this.queryingConnectionId, other.queryingConnectionId)
                && java.util.Objects.equals(
                        this.enrichmentConnectionId, other.enrichmentConnectionId)
                && java.util.Objects.equals(this.refreshSchedule, other.refreshSchedule)
                && java.util.Objects.equals(this.schemas, other.schemas)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.dataSourceType == null ? 43 : this.dataSourceType.hashCode());
        result =
                (result * PRIME)
                        + (this.queryingConnectionId == null
                                ? 43
                                : this.queryingConnectionId.hashCode());
        result =
                (result * PRIME)
                        + (this.enrichmentConnectionId == null
                                ? 43
                                : this.enrichmentConnectionId.hashCode());
        result =
                (result * PRIME)
                        + (this.refreshSchedule == null ? 43 : this.refreshSchedule.hashCode());
        result = (result * PRIME) + (this.schemas == null ? 43 : this.schemas.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
