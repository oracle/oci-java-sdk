/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Represent the data sources that you want to use in Data Integration data flows, tasks, and
 * pipelines. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = DataAssetDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataAssetDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"adb", "objectstorage"})
    public DataAssetDetails(
            java.util.List<DataAssetAdbDetails> adb,
            java.util.List<DataAssetObjectStorageDetails> objectstorage) {
        super();
        this.adb = adb;
        this.objectstorage = objectstorage;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Autonomous Data Base Data Asset type list. */
        @com.fasterxml.jackson.annotation.JsonProperty("adb")
        private java.util.List<DataAssetAdbDetails> adb;

        /**
         * Autonomous Data Base Data Asset type list.
         *
         * @param adb the value to set
         * @return this builder
         */
        public Builder adb(java.util.List<DataAssetAdbDetails> adb) {
            this.adb = adb;
            this.__explicitlySet__.add("adb");
            return this;
        }
        /** Object Storage Data Asset type list. */
        @com.fasterxml.jackson.annotation.JsonProperty("objectstorage")
        private java.util.List<DataAssetObjectStorageDetails> objectstorage;

        /**
         * Object Storage Data Asset type list.
         *
         * @param objectstorage the value to set
         * @return this builder
         */
        public Builder objectstorage(java.util.List<DataAssetObjectStorageDetails> objectstorage) {
            this.objectstorage = objectstorage;
            this.__explicitlySet__.add("objectstorage");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataAssetDetails build() {
            DataAssetDetails model = new DataAssetDetails(this.adb, this.objectstorage);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataAssetDetails model) {
            if (model.wasPropertyExplicitlySet("adb")) {
                this.adb(model.getAdb());
            }
            if (model.wasPropertyExplicitlySet("objectstorage")) {
                this.objectstorage(model.getObjectstorage());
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

    /** Autonomous Data Base Data Asset type list. */
    @com.fasterxml.jackson.annotation.JsonProperty("adb")
    private final java.util.List<DataAssetAdbDetails> adb;

    /**
     * Autonomous Data Base Data Asset type list.
     *
     * @return the value
     */
    public java.util.List<DataAssetAdbDetails> getAdb() {
        return adb;
    }

    /** Object Storage Data Asset type list. */
    @com.fasterxml.jackson.annotation.JsonProperty("objectstorage")
    private final java.util.List<DataAssetObjectStorageDetails> objectstorage;

    /**
     * Object Storage Data Asset type list.
     *
     * @return the value
     */
    public java.util.List<DataAssetObjectStorageDetails> getObjectstorage() {
        return objectstorage;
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
        sb.append("DataAssetDetails(");
        sb.append("super=").append(super.toString());
        sb.append("adb=").append(String.valueOf(this.adb));
        sb.append(", objectstorage=").append(String.valueOf(this.objectstorage));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataAssetDetails)) {
            return false;
        }

        DataAssetDetails other = (DataAssetDetails) o;
        return java.util.Objects.equals(this.adb, other.adb)
                && java.util.Objects.equals(this.objectstorage, other.objectstorage)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.adb == null ? 43 : this.adb.hashCode());
        result =
                (result * PRIME)
                        + (this.objectstorage == null ? 43 : this.objectstorage.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
