/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Detail to deploy Artifacts for DataIntegration service. <br>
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
        builder = DataIntegrationArtifactsDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataIntegrationArtifactsDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "importRequest",
        "updateTaskSchedules",
        "dataAssets"
    })
    public DataIntegrationArtifactsDetail(
            String instanceId,
            java.util.List<DataIntegrationImportRequestDetail> importRequest,
            java.util.List<DataIntegrationUpdateTaskScheduleDetail> updateTaskSchedules,
            DataAssetDetails dataAssets) {
        super();
        this.instanceId = instanceId;
        this.importRequest = importRequest;
        this.updateTaskSchedules = updateTaskSchedules;
        this.dataAssets = dataAssets;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Instance id of the existing DataIntegration Instance for artifact deployment. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Instance id of the existing DataIntegration Instance for artifact deployment.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** Array of DataIntegration applications or projects for import. */
        @com.fasterxml.jackson.annotation.JsonProperty("importRequest")
        private java.util.List<DataIntegrationImportRequestDetail> importRequest;

        /**
         * Array of DataIntegration applications or projects for import.
         *
         * @param importRequest the value to set
         * @return this builder
         */
        public Builder importRequest(
                java.util.List<DataIntegrationImportRequestDetail> importRequest) {
            this.importRequest = importRequest;
            this.__explicitlySet__.add("importRequest");
            return this;
        }
        /** List of task schedule updates for imported DataIntegration applications. */
        @com.fasterxml.jackson.annotation.JsonProperty("updateTaskSchedules")
        private java.util.List<DataIntegrationUpdateTaskScheduleDetail> updateTaskSchedules;

        /**
         * List of task schedule updates for imported DataIntegration applications.
         *
         * @param updateTaskSchedules the value to set
         * @return this builder
         */
        public Builder updateTaskSchedules(
                java.util.List<DataIntegrationUpdateTaskScheduleDetail> updateTaskSchedules) {
            this.updateTaskSchedules = updateTaskSchedules;
            this.__explicitlySet__.add("updateTaskSchedules");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("dataAssets")
        private DataAssetDetails dataAssets;

        public Builder dataAssets(DataAssetDetails dataAssets) {
            this.dataAssets = dataAssets;
            this.__explicitlySet__.add("dataAssets");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataIntegrationArtifactsDetail build() {
            DataIntegrationArtifactsDetail model =
                    new DataIntegrationArtifactsDetail(
                            this.instanceId,
                            this.importRequest,
                            this.updateTaskSchedules,
                            this.dataAssets);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataIntegrationArtifactsDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("importRequest")) {
                this.importRequest(model.getImportRequest());
            }
            if (model.wasPropertyExplicitlySet("updateTaskSchedules")) {
                this.updateTaskSchedules(model.getUpdateTaskSchedules());
            }
            if (model.wasPropertyExplicitlySet("dataAssets")) {
                this.dataAssets(model.getDataAssets());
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

    /** Instance id of the existing DataIntegration Instance for artifact deployment. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Instance id of the existing DataIntegration Instance for artifact deployment.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** Array of DataIntegration applications or projects for import. */
    @com.fasterxml.jackson.annotation.JsonProperty("importRequest")
    private final java.util.List<DataIntegrationImportRequestDetail> importRequest;

    /**
     * Array of DataIntegration applications or projects for import.
     *
     * @return the value
     */
    public java.util.List<DataIntegrationImportRequestDetail> getImportRequest() {
        return importRequest;
    }

    /** List of task schedule updates for imported DataIntegration applications. */
    @com.fasterxml.jackson.annotation.JsonProperty("updateTaskSchedules")
    private final java.util.List<DataIntegrationUpdateTaskScheduleDetail> updateTaskSchedules;

    /**
     * List of task schedule updates for imported DataIntegration applications.
     *
     * @return the value
     */
    public java.util.List<DataIntegrationUpdateTaskScheduleDetail> getUpdateTaskSchedules() {
        return updateTaskSchedules;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("dataAssets")
    private final DataAssetDetails dataAssets;

    public DataAssetDetails getDataAssets() {
        return dataAssets;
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
        sb.append("DataIntegrationArtifactsDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", importRequest=").append(String.valueOf(this.importRequest));
        sb.append(", updateTaskSchedules=").append(String.valueOf(this.updateTaskSchedules));
        sb.append(", dataAssets=").append(String.valueOf(this.dataAssets));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataIntegrationArtifactsDetail)) {
            return false;
        }

        DataIntegrationArtifactsDetail other = (DataIntegrationArtifactsDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.importRequest, other.importRequest)
                && java.util.Objects.equals(this.updateTaskSchedules, other.updateTaskSchedules)
                && java.util.Objects.equals(this.dataAssets, other.dataAssets)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.importRequest == null ? 43 : this.importRequest.hashCode());
        result =
                (result * PRIME)
                        + (this.updateTaskSchedules == null
                                ? 43
                                : this.updateTaskSchedules.hashCode());
        result = (result * PRIME) + (this.dataAssets == null ? 43 : this.dataAssets.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
