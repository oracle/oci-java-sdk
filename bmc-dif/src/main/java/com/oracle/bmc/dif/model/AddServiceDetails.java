/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * The configuration details for adding new services to the existing Stack. <br>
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
        builder = AddServiceDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AddServiceDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "stackTemplates",
        "services",
        "adb",
        "ggcs",
        "dataflow",
        "objectstorage",
        "genai",
        "aidataplatform",
        "omk",
        "oke",
        "managedkafka",
        "dataintegration",
        "enterpriseai",
        "opensearch",
        "postgresql",
        "cache"
    })
    public AddServiceDetails(
            java.util.List<StackTemplate> stackTemplates,
            java.util.List<Service> services,
            java.util.List<AdbDetail> adb,
            java.util.List<GgcsDetail> ggcs,
            java.util.List<DataflowDetail> dataflow,
            java.util.List<ObjectStorageDetail> objectstorage,
            java.util.List<GenAiDetail> genai,
            java.util.List<AiDataPlatformDetail> aidataplatform,
            java.util.List<OmkDetail> omk,
            java.util.List<OkeDetail> oke,
            java.util.List<ManagedKafkaDetail> managedkafka,
            java.util.List<DataIntegrationDetail> dataintegration,
            java.util.List<EnterpriseAiDetail> enterpriseai,
            java.util.List<OpenSearchDetail> opensearch,
            java.util.List<PostgreSqlDbSystemDetail> postgresql,
            java.util.List<CacheServiceDetail> cache) {
        super();
        this.stackTemplates = stackTemplates;
        this.services = services;
        this.adb = adb;
        this.ggcs = ggcs;
        this.dataflow = dataflow;
        this.objectstorage = objectstorage;
        this.genai = genai;
        this.aidataplatform = aidataplatform;
        this.omk = omk;
        this.oke = oke;
        this.managedkafka = managedkafka;
        this.dataintegration = dataintegration;
        this.enterpriseai = enterpriseai;
        this.opensearch = opensearch;
        this.postgresql = postgresql;
        this.cache = cache;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** List of templates to be added for the stack. */
        @com.fasterxml.jackson.annotation.JsonProperty("stackTemplates")
        private java.util.List<StackTemplate> stackTemplates;

        /**
         * List of templates to be added for the stack.
         *
         * @param stackTemplates the value to set
         * @return this builder
         */
        public Builder stackTemplates(java.util.List<StackTemplate> stackTemplates) {
            this.stackTemplates = stackTemplates;
            this.__explicitlySet__.add("stackTemplates");
            return this;
        }
        /** List of services to be added for the stack. */
        @com.fasterxml.jackson.annotation.JsonProperty("services")
        private java.util.List<Service> services;

        /**
         * List of services to be added for the stack.
         *
         * @param services the value to set
         * @return this builder
         */
        public Builder services(java.util.List<Service> services) {
            this.services = services;
            this.__explicitlySet__.add("services");
            return this;
        }
        /** ADB details if adb is included in the services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("adb")
        private java.util.List<AdbDetail> adb;

        /**
         * ADB details if adb is included in the services to be added.
         *
         * @param adb the value to set
         * @return this builder
         */
        public Builder adb(java.util.List<AdbDetail> adb) {
            this.adb = adb;
            this.__explicitlySet__.add("adb");
            return this;
        }
        /** GGCS details if ggcs is included in the services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("ggcs")
        private java.util.List<GgcsDetail> ggcs;

        /**
         * GGCS details if ggcs is included in the services to be added.
         *
         * @param ggcs the value to set
         * @return this builder
         */
        public Builder ggcs(java.util.List<GgcsDetail> ggcs) {
            this.ggcs = ggcs;
            this.__explicitlySet__.add("ggcs");
            return this;
        }
        /** DATAFLOW details if dataflow is included in the services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataflow")
        private java.util.List<DataflowDetail> dataflow;

        /**
         * DATAFLOW details if dataflow is included in the services to be added.
         *
         * @param dataflow the value to set
         * @return this builder
         */
        public Builder dataflow(java.util.List<DataflowDetail> dataflow) {
            this.dataflow = dataflow;
            this.__explicitlySet__.add("dataflow");
            return this;
        }
        /** Object Storage Details if object storage is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("objectstorage")
        private java.util.List<ObjectStorageDetail> objectstorage;

        /**
         * Object Storage Details if object storage is included in services to be added.
         *
         * @param objectstorage the value to set
         * @return this builder
         */
        public Builder objectstorage(java.util.List<ObjectStorageDetail> objectstorage) {
            this.objectstorage = objectstorage;
            this.__explicitlySet__.add("objectstorage");
            return this;
        }
        /** GenAI Details if genai is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("genai")
        private java.util.List<GenAiDetail> genai;

        /**
         * GenAI Details if genai is included in services to be added.
         *
         * @param genai the value to set
         * @return this builder
         */
        public Builder genai(java.util.List<GenAiDetail> genai) {
            this.genai = genai;
            this.__explicitlySet__.add("genai");
            return this;
        }
        /** AI Data Platform Details if aidataplatform is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("aidataplatform")
        private java.util.List<AiDataPlatformDetail> aidataplatform;

        /**
         * AI Data Platform Details if aidataplatform is included in services to be added.
         *
         * @param aidataplatform the value to set
         * @return this builder
         */
        public Builder aidataplatform(java.util.List<AiDataPlatformDetail> aidataplatform) {
            this.aidataplatform = aidataplatform;
            this.__explicitlySet__.add("aidataplatform");
            return this;
        }
        /** OMK Details if omk is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("omk")
        private java.util.List<OmkDetail> omk;

        /**
         * OMK Details if omk is included in services to be added.
         *
         * @param omk the value to set
         * @return this builder
         */
        public Builder omk(java.util.List<OmkDetail> omk) {
            this.omk = omk;
            this.__explicitlySet__.add("omk");
            return this;
        }
        /** OKE Details if oke is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("oke")
        private java.util.List<OkeDetail> oke;

        /**
         * OKE Details if oke is included in services to be added.
         *
         * @param oke the value to set
         * @return this builder
         */
        public Builder oke(java.util.List<OkeDetail> oke) {
            this.oke = oke;
            this.__explicitlySet__.add("oke");
            return this;
        }
        /**
         * Managed Kafka cluster details if managedkafka is included in the services to be added.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("managedkafka")
        private java.util.List<ManagedKafkaDetail> managedkafka;

        /**
         * Managed Kafka cluster details if managedkafka is included in the services to be added.
         *
         * @param managedkafka the value to set
         * @return this builder
         */
        public Builder managedkafka(java.util.List<ManagedKafkaDetail> managedkafka) {
            this.managedkafka = managedkafka;
            this.__explicitlySet__.add("managedkafka");
            return this;
        }
        /** Data Integration Details if Data Integration is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("dataintegration")
        private java.util.List<DataIntegrationDetail> dataintegration;

        /**
         * Data Integration Details if Data Integration is included in services to be added.
         *
         * @param dataintegration the value to set
         * @return this builder
         */
        public Builder dataintegration(java.util.List<DataIntegrationDetail> dataintegration) {
            this.dataintegration = dataintegration;
            this.__explicitlySet__.add("dataintegration");
            return this;
        }
        /** Enterprise AI details if enterpriseai is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("enterpriseai")
        private java.util.List<EnterpriseAiDetail> enterpriseai;

        /**
         * Enterprise AI details if enterpriseai is included in services to be added.
         *
         * @param enterpriseai the value to set
         * @return this builder
         */
        public Builder enterpriseai(java.util.List<EnterpriseAiDetail> enterpriseai) {
            this.enterpriseai = enterpriseai;
            this.__explicitlySet__.add("enterpriseai");
            return this;
        }
        /** OpenSearch details if opensearch is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("opensearch")
        private java.util.List<OpenSearchDetail> opensearch;

        /**
         * OpenSearch details if opensearch is included in services to be added.
         *
         * @param opensearch the value to set
         * @return this builder
         */
        public Builder opensearch(java.util.List<OpenSearchDetail> opensearch) {
            this.opensearch = opensearch;
            this.__explicitlySet__.add("opensearch");
            return this;
        }
        /** PostgreSql DB System details if postgresql is included in the services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("postgresql")
        private java.util.List<PostgreSqlDbSystemDetail> postgresql;

        /**
         * PostgreSql DB System details if postgresql is included in the services to be added.
         *
         * @param postgresql the value to set
         * @return this builder
         */
        public Builder postgresql(java.util.List<PostgreSqlDbSystemDetail> postgresql) {
            this.postgresql = postgresql;
            this.__explicitlySet__.add("postgresql");
            return this;
        }
        /** OCI Cache details if CACHE is included in services to be added. */
        @com.fasterxml.jackson.annotation.JsonProperty("cache")
        private java.util.List<CacheServiceDetail> cache;

        /**
         * OCI Cache details if CACHE is included in services to be added.
         *
         * @param cache the value to set
         * @return this builder
         */
        public Builder cache(java.util.List<CacheServiceDetail> cache) {
            this.cache = cache;
            this.__explicitlySet__.add("cache");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AddServiceDetails build() {
            AddServiceDetails model =
                    new AddServiceDetails(
                            this.stackTemplates,
                            this.services,
                            this.adb,
                            this.ggcs,
                            this.dataflow,
                            this.objectstorage,
                            this.genai,
                            this.aidataplatform,
                            this.omk,
                            this.oke,
                            this.managedkafka,
                            this.dataintegration,
                            this.enterpriseai,
                            this.opensearch,
                            this.postgresql,
                            this.cache);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AddServiceDetails model) {
            if (model.wasPropertyExplicitlySet("stackTemplates")) {
                this.stackTemplates(model.getStackTemplates());
            }
            if (model.wasPropertyExplicitlySet("services")) {
                this.services(model.getServices());
            }
            if (model.wasPropertyExplicitlySet("adb")) {
                this.adb(model.getAdb());
            }
            if (model.wasPropertyExplicitlySet("ggcs")) {
                this.ggcs(model.getGgcs());
            }
            if (model.wasPropertyExplicitlySet("dataflow")) {
                this.dataflow(model.getDataflow());
            }
            if (model.wasPropertyExplicitlySet("objectstorage")) {
                this.objectstorage(model.getObjectstorage());
            }
            if (model.wasPropertyExplicitlySet("genai")) {
                this.genai(model.getGenai());
            }
            if (model.wasPropertyExplicitlySet("aidataplatform")) {
                this.aidataplatform(model.getAidataplatform());
            }
            if (model.wasPropertyExplicitlySet("omk")) {
                this.omk(model.getOmk());
            }
            if (model.wasPropertyExplicitlySet("oke")) {
                this.oke(model.getOke());
            }
            if (model.wasPropertyExplicitlySet("managedkafka")) {
                this.managedkafka(model.getManagedkafka());
            }
            if (model.wasPropertyExplicitlySet("dataintegration")) {
                this.dataintegration(model.getDataintegration());
            }
            if (model.wasPropertyExplicitlySet("enterpriseai")) {
                this.enterpriseai(model.getEnterpriseai());
            }
            if (model.wasPropertyExplicitlySet("opensearch")) {
                this.opensearch(model.getOpensearch());
            }
            if (model.wasPropertyExplicitlySet("postgresql")) {
                this.postgresql(model.getPostgresql());
            }
            if (model.wasPropertyExplicitlySet("cache")) {
                this.cache(model.getCache());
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

    /** List of templates to be added for the stack. */
    @com.fasterxml.jackson.annotation.JsonProperty("stackTemplates")
    private final java.util.List<StackTemplate> stackTemplates;

    /**
     * List of templates to be added for the stack.
     *
     * @return the value
     */
    public java.util.List<StackTemplate> getStackTemplates() {
        return stackTemplates;
    }

    /** List of services to be added for the stack. */
    @com.fasterxml.jackson.annotation.JsonProperty("services")
    private final java.util.List<Service> services;

    /**
     * List of services to be added for the stack.
     *
     * @return the value
     */
    public java.util.List<Service> getServices() {
        return services;
    }

    /** ADB details if adb is included in the services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("adb")
    private final java.util.List<AdbDetail> adb;

    /**
     * ADB details if adb is included in the services to be added.
     *
     * @return the value
     */
    public java.util.List<AdbDetail> getAdb() {
        return adb;
    }

    /** GGCS details if ggcs is included in the services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("ggcs")
    private final java.util.List<GgcsDetail> ggcs;

    /**
     * GGCS details if ggcs is included in the services to be added.
     *
     * @return the value
     */
    public java.util.List<GgcsDetail> getGgcs() {
        return ggcs;
    }

    /** DATAFLOW details if dataflow is included in the services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataflow")
    private final java.util.List<DataflowDetail> dataflow;

    /**
     * DATAFLOW details if dataflow is included in the services to be added.
     *
     * @return the value
     */
    public java.util.List<DataflowDetail> getDataflow() {
        return dataflow;
    }

    /** Object Storage Details if object storage is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("objectstorage")
    private final java.util.List<ObjectStorageDetail> objectstorage;

    /**
     * Object Storage Details if object storage is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<ObjectStorageDetail> getObjectstorage() {
        return objectstorage;
    }

    /** GenAI Details if genai is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("genai")
    private final java.util.List<GenAiDetail> genai;

    /**
     * GenAI Details if genai is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<GenAiDetail> getGenai() {
        return genai;
    }

    /** AI Data Platform Details if aidataplatform is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("aidataplatform")
    private final java.util.List<AiDataPlatformDetail> aidataplatform;

    /**
     * AI Data Platform Details if aidataplatform is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<AiDataPlatformDetail> getAidataplatform() {
        return aidataplatform;
    }

    /** OMK Details if omk is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("omk")
    private final java.util.List<OmkDetail> omk;

    /**
     * OMK Details if omk is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<OmkDetail> getOmk() {
        return omk;
    }

    /** OKE Details if oke is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("oke")
    private final java.util.List<OkeDetail> oke;

    /**
     * OKE Details if oke is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<OkeDetail> getOke() {
        return oke;
    }

    /** Managed Kafka cluster details if managedkafka is included in the services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("managedkafka")
    private final java.util.List<ManagedKafkaDetail> managedkafka;

    /**
     * Managed Kafka cluster details if managedkafka is included in the services to be added.
     *
     * @return the value
     */
    public java.util.List<ManagedKafkaDetail> getManagedkafka() {
        return managedkafka;
    }

    /** Data Integration Details if Data Integration is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("dataintegration")
    private final java.util.List<DataIntegrationDetail> dataintegration;

    /**
     * Data Integration Details if Data Integration is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<DataIntegrationDetail> getDataintegration() {
        return dataintegration;
    }

    /** Enterprise AI details if enterpriseai is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("enterpriseai")
    private final java.util.List<EnterpriseAiDetail> enterpriseai;

    /**
     * Enterprise AI details if enterpriseai is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<EnterpriseAiDetail> getEnterpriseai() {
        return enterpriseai;
    }

    /** OpenSearch details if opensearch is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("opensearch")
    private final java.util.List<OpenSearchDetail> opensearch;

    /**
     * OpenSearch details if opensearch is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<OpenSearchDetail> getOpensearch() {
        return opensearch;
    }

    /** PostgreSql DB System details if postgresql is included in the services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("postgresql")
    private final java.util.List<PostgreSqlDbSystemDetail> postgresql;

    /**
     * PostgreSql DB System details if postgresql is included in the services to be added.
     *
     * @return the value
     */
    public java.util.List<PostgreSqlDbSystemDetail> getPostgresql() {
        return postgresql;
    }

    /** OCI Cache details if CACHE is included in services to be added. */
    @com.fasterxml.jackson.annotation.JsonProperty("cache")
    private final java.util.List<CacheServiceDetail> cache;

    /**
     * OCI Cache details if CACHE is included in services to be added.
     *
     * @return the value
     */
    public java.util.List<CacheServiceDetail> getCache() {
        return cache;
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
        sb.append("AddServiceDetails(");
        sb.append("super=").append(super.toString());
        sb.append("stackTemplates=").append(String.valueOf(this.stackTemplates));
        sb.append(", services=").append(String.valueOf(this.services));
        sb.append(", adb=").append(String.valueOf(this.adb));
        sb.append(", ggcs=").append(String.valueOf(this.ggcs));
        sb.append(", dataflow=").append(String.valueOf(this.dataflow));
        sb.append(", objectstorage=").append(String.valueOf(this.objectstorage));
        sb.append(", genai=").append(String.valueOf(this.genai));
        sb.append(", aidataplatform=").append(String.valueOf(this.aidataplatform));
        sb.append(", omk=").append(String.valueOf(this.omk));
        sb.append(", oke=").append(String.valueOf(this.oke));
        sb.append(", managedkafka=").append(String.valueOf(this.managedkafka));
        sb.append(", dataintegration=").append(String.valueOf(this.dataintegration));
        sb.append(", enterpriseai=").append(String.valueOf(this.enterpriseai));
        sb.append(", opensearch=").append(String.valueOf(this.opensearch));
        sb.append(", postgresql=").append(String.valueOf(this.postgresql));
        sb.append(", cache=").append(String.valueOf(this.cache));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AddServiceDetails)) {
            return false;
        }

        AddServiceDetails other = (AddServiceDetails) o;
        return java.util.Objects.equals(this.stackTemplates, other.stackTemplates)
                && java.util.Objects.equals(this.services, other.services)
                && java.util.Objects.equals(this.adb, other.adb)
                && java.util.Objects.equals(this.ggcs, other.ggcs)
                && java.util.Objects.equals(this.dataflow, other.dataflow)
                && java.util.Objects.equals(this.objectstorage, other.objectstorage)
                && java.util.Objects.equals(this.genai, other.genai)
                && java.util.Objects.equals(this.aidataplatform, other.aidataplatform)
                && java.util.Objects.equals(this.omk, other.omk)
                && java.util.Objects.equals(this.oke, other.oke)
                && java.util.Objects.equals(this.managedkafka, other.managedkafka)
                && java.util.Objects.equals(this.dataintegration, other.dataintegration)
                && java.util.Objects.equals(this.enterpriseai, other.enterpriseai)
                && java.util.Objects.equals(this.opensearch, other.opensearch)
                && java.util.Objects.equals(this.postgresql, other.postgresql)
                && java.util.Objects.equals(this.cache, other.cache)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.stackTemplates == null ? 43 : this.stackTemplates.hashCode());
        result = (result * PRIME) + (this.services == null ? 43 : this.services.hashCode());
        result = (result * PRIME) + (this.adb == null ? 43 : this.adb.hashCode());
        result = (result * PRIME) + (this.ggcs == null ? 43 : this.ggcs.hashCode());
        result = (result * PRIME) + (this.dataflow == null ? 43 : this.dataflow.hashCode());
        result =
                (result * PRIME)
                        + (this.objectstorage == null ? 43 : this.objectstorage.hashCode());
        result = (result * PRIME) + (this.genai == null ? 43 : this.genai.hashCode());
        result =
                (result * PRIME)
                        + (this.aidataplatform == null ? 43 : this.aidataplatform.hashCode());
        result = (result * PRIME) + (this.omk == null ? 43 : this.omk.hashCode());
        result = (result * PRIME) + (this.oke == null ? 43 : this.oke.hashCode());
        result = (result * PRIME) + (this.managedkafka == null ? 43 : this.managedkafka.hashCode());
        result =
                (result * PRIME)
                        + (this.dataintegration == null ? 43 : this.dataintegration.hashCode());
        result = (result * PRIME) + (this.enterpriseai == null ? 43 : this.enterpriseai.hashCode());
        result = (result * PRIME) + (this.opensearch == null ? 43 : this.opensearch.hashCode());
        result = (result * PRIME) + (this.postgresql == null ? 43 : this.postgresql.hashCode());
        result = (result * PRIME) + (this.cache == null ? 43 : this.cache.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
