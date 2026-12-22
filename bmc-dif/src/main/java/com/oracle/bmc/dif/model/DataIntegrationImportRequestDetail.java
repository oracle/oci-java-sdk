/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * DataIntegration object configuration for import. <br>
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
        builder = DataIntegrationImportRequestDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataIntegrationImportRequestDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "identifier",
        "objectType",
        "bucketName",
        "fileName",
        "importConflictResolution",
        "areDataAssetReferencesIncluded",
        "backupBucketId"
    })
    public DataIntegrationImportRequestDetail(
            String identifier,
            DataIntegrationObjectType objectType,
            String bucketName,
            String fileName,
            DataIntegrationImportConflictResolutionDetail importConflictResolution,
            Boolean areDataAssetReferencesIncluded,
            String backupBucketId) {
        super();
        this.identifier = identifier;
        this.objectType = objectType;
        this.bucketName = bucketName;
        this.fileName = fileName;
        this.importConflictResolution = importConflictResolution;
        this.areDataAssetReferencesIncluded = areDataAssetReferencesIncluded;
        this.backupBucketId = backupBucketId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Unique identifier of the DataIntegration object to be imported. */
        @com.fasterxml.jackson.annotation.JsonProperty("identifier")
        private String identifier;

        /**
         * Unique identifier of the DataIntegration object to be imported.
         *
         * @param identifier the value to set
         * @return this builder
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            this.__explicitlySet__.add("identifier");
            return this;
        }
        /**
         * Type of DataIntegration object to import. Allowed values are "APPLICATION" or "PROJECT".
         */
        @com.fasterxml.jackson.annotation.JsonProperty("objectType")
        private DataIntegrationObjectType objectType;

        /**
         * Type of DataIntegration object to import. Allowed values are "APPLICATION" or "PROJECT".
         *
         * @param objectType the value to set
         * @return this builder
         */
        public Builder objectType(DataIntegrationObjectType objectType) {
            this.objectType = objectType;
            this.__explicitlySet__.add("objectType");
            return this;
        }
        /** Name of the Object Storage bucket where the object will be imported from. */
        @com.fasterxml.jackson.annotation.JsonProperty("bucketName")
        private String bucketName;

        /**
         * Name of the Object Storage bucket where the object will be imported from.
         *
         * @param bucketName the value to set
         * @return this builder
         */
        public Builder bucketName(String bucketName) {
            this.bucketName = bucketName;
            this.__explicitlySet__.add("bucketName");
            return this;
        }
        /** Name of the zip file to be imported. */
        @com.fasterxml.jackson.annotation.JsonProperty("fileName")
        private String fileName;

        /**
         * Name of the zip file to be imported.
         *
         * @param fileName the value to set
         * @return this builder
         */
        public Builder fileName(String fileName) {
            this.fileName = fileName;
            this.__explicitlySet__.add("fileName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("importConflictResolution")
        private DataIntegrationImportConflictResolutionDetail importConflictResolution;

        public Builder importConflictResolution(
                DataIntegrationImportConflictResolutionDetail importConflictResolution) {
            this.importConflictResolution = importConflictResolution;
            this.__explicitlySet__.add("importConflictResolution");
            return this;
        }
        /**
         * Boolean value to control if the data asset references should be included during import.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("areDataAssetReferencesIncluded")
        private Boolean areDataAssetReferencesIncluded;

        /**
         * Boolean value to control if the data asset references should be included during import.
         *
         * @param areDataAssetReferencesIncluded the value to set
         * @return this builder
         */
        public Builder areDataAssetReferencesIncluded(Boolean areDataAssetReferencesIncluded) {
            this.areDataAssetReferencesIncluded = areDataAssetReferencesIncluded;
            this.__explicitlySet__.add("areDataAssetReferencesIncluded");
            return this;
        }
        /**
         * Name of the Object Storage bucket where backup of the DataIntegration object can be
         * saved.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("backupBucketId")
        private String backupBucketId;

        /**
         * Name of the Object Storage bucket where backup of the DataIntegration object can be
         * saved.
         *
         * @param backupBucketId the value to set
         * @return this builder
         */
        public Builder backupBucketId(String backupBucketId) {
            this.backupBucketId = backupBucketId;
            this.__explicitlySet__.add("backupBucketId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataIntegrationImportRequestDetail build() {
            DataIntegrationImportRequestDetail model =
                    new DataIntegrationImportRequestDetail(
                            this.identifier,
                            this.objectType,
                            this.bucketName,
                            this.fileName,
                            this.importConflictResolution,
                            this.areDataAssetReferencesIncluded,
                            this.backupBucketId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataIntegrationImportRequestDetail model) {
            if (model.wasPropertyExplicitlySet("identifier")) {
                this.identifier(model.getIdentifier());
            }
            if (model.wasPropertyExplicitlySet("objectType")) {
                this.objectType(model.getObjectType());
            }
            if (model.wasPropertyExplicitlySet("bucketName")) {
                this.bucketName(model.getBucketName());
            }
            if (model.wasPropertyExplicitlySet("fileName")) {
                this.fileName(model.getFileName());
            }
            if (model.wasPropertyExplicitlySet("importConflictResolution")) {
                this.importConflictResolution(model.getImportConflictResolution());
            }
            if (model.wasPropertyExplicitlySet("areDataAssetReferencesIncluded")) {
                this.areDataAssetReferencesIncluded(model.getAreDataAssetReferencesIncluded());
            }
            if (model.wasPropertyExplicitlySet("backupBucketId")) {
                this.backupBucketId(model.getBackupBucketId());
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

    /** Unique identifier of the DataIntegration object to be imported. */
    @com.fasterxml.jackson.annotation.JsonProperty("identifier")
    private final String identifier;

    /**
     * Unique identifier of the DataIntegration object to be imported.
     *
     * @return the value
     */
    public String getIdentifier() {
        return identifier;
    }

    /** Type of DataIntegration object to import. Allowed values are "APPLICATION" or "PROJECT". */
    @com.fasterxml.jackson.annotation.JsonProperty("objectType")
    private final DataIntegrationObjectType objectType;

    /**
     * Type of DataIntegration object to import. Allowed values are "APPLICATION" or "PROJECT".
     *
     * @return the value
     */
    public DataIntegrationObjectType getObjectType() {
        return objectType;
    }

    /** Name of the Object Storage bucket where the object will be imported from. */
    @com.fasterxml.jackson.annotation.JsonProperty("bucketName")
    private final String bucketName;

    /**
     * Name of the Object Storage bucket where the object will be imported from.
     *
     * @return the value
     */
    public String getBucketName() {
        return bucketName;
    }

    /** Name of the zip file to be imported. */
    @com.fasterxml.jackson.annotation.JsonProperty("fileName")
    private final String fileName;

    /**
     * Name of the zip file to be imported.
     *
     * @return the value
     */
    public String getFileName() {
        return fileName;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("importConflictResolution")
    private final DataIntegrationImportConflictResolutionDetail importConflictResolution;

    public DataIntegrationImportConflictResolutionDetail getImportConflictResolution() {
        return importConflictResolution;
    }

    /** Boolean value to control if the data asset references should be included during import. */
    @com.fasterxml.jackson.annotation.JsonProperty("areDataAssetReferencesIncluded")
    private final Boolean areDataAssetReferencesIncluded;

    /**
     * Boolean value to control if the data asset references should be included during import.
     *
     * @return the value
     */
    public Boolean getAreDataAssetReferencesIncluded() {
        return areDataAssetReferencesIncluded;
    }

    /**
     * Name of the Object Storage bucket where backup of the DataIntegration object can be saved.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("backupBucketId")
    private final String backupBucketId;

    /**
     * Name of the Object Storage bucket where backup of the DataIntegration object can be saved.
     *
     * @return the value
     */
    public String getBackupBucketId() {
        return backupBucketId;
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
        sb.append("DataIntegrationImportRequestDetail(");
        sb.append("super=").append(super.toString());
        sb.append("identifier=").append(String.valueOf(this.identifier));
        sb.append(", objectType=").append(String.valueOf(this.objectType));
        sb.append(", bucketName=").append(String.valueOf(this.bucketName));
        sb.append(", fileName=").append(String.valueOf(this.fileName));
        sb.append(", importConflictResolution=")
                .append(String.valueOf(this.importConflictResolution));
        sb.append(", areDataAssetReferencesIncluded=")
                .append(String.valueOf(this.areDataAssetReferencesIncluded));
        sb.append(", backupBucketId=").append(String.valueOf(this.backupBucketId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataIntegrationImportRequestDetail)) {
            return false;
        }

        DataIntegrationImportRequestDetail other = (DataIntegrationImportRequestDetail) o;
        return java.util.Objects.equals(this.identifier, other.identifier)
                && java.util.Objects.equals(this.objectType, other.objectType)
                && java.util.Objects.equals(this.bucketName, other.bucketName)
                && java.util.Objects.equals(this.fileName, other.fileName)
                && java.util.Objects.equals(
                        this.importConflictResolution, other.importConflictResolution)
                && java.util.Objects.equals(
                        this.areDataAssetReferencesIncluded, other.areDataAssetReferencesIncluded)
                && java.util.Objects.equals(this.backupBucketId, other.backupBucketId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.identifier == null ? 43 : this.identifier.hashCode());
        result = (result * PRIME) + (this.objectType == null ? 43 : this.objectType.hashCode());
        result = (result * PRIME) + (this.bucketName == null ? 43 : this.bucketName.hashCode());
        result = (result * PRIME) + (this.fileName == null ? 43 : this.fileName.hashCode());
        result =
                (result * PRIME)
                        + (this.importConflictResolution == null
                                ? 43
                                : this.importConflictResolution.hashCode());
        result =
                (result * PRIME)
                        + (this.areDataAssetReferencesIncluded == null
                                ? 43
                                : this.areDataAssetReferencesIncluded.hashCode());
        result =
                (result * PRIME)
                        + (this.backupBucketId == null ? 43 : this.backupBucketId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
