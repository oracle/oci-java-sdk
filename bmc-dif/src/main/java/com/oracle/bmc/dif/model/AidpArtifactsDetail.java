/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details required to upload artifacts and configure AIDP resources. <br>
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
        builder = AidpArtifactsDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AidpArtifactsDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "manifestObjectStoragePath",
        "workspaces",
        "catalogs"
    })
    public AidpArtifactsDetail(
            String instanceId,
            String manifestObjectStoragePath,
            java.util.List<AidpWorkspaceDetail> workspaces,
            java.util.List<AidpCatalogDetail> catalogs) {
        super();
        this.instanceId = instanceId;
        this.manifestObjectStoragePath = manifestObjectStoragePath;
        this.workspaces = workspaces;
        this.catalogs = catalogs;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Instance id of the AI Data Platform Workbench instance. Should match the instance id
         * given during stack creation.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Instance id of the AI Data Platform Workbench instance. Should match the instance id
         * given during stack creation.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /**
         * Path to the manifest file in object storage. Format is {@code
         * oci://<bucket_name>@<namespace>/<manifest file path>/<name>.json}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("manifestObjectStoragePath")
        private String manifestObjectStoragePath;

        /**
         * Path to the manifest file in object storage. Format is {@code
         * oci://<bucket_name>@<namespace>/<manifest file path>/<name>.json}.
         *
         * @param manifestObjectStoragePath the value to set
         * @return this builder
         */
        public Builder manifestObjectStoragePath(String manifestObjectStoragePath) {
            this.manifestObjectStoragePath = manifestObjectStoragePath;
            this.__explicitlySet__.add("manifestObjectStoragePath");
            return this;
        }
        /**
         * List of workspaces to be created or updated. This field is required when {@code catalog}
         * is not provided.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("workspaces")
        private java.util.List<AidpWorkspaceDetail> workspaces;

        /**
         * List of workspaces to be created or updated. This field is required when {@code catalog}
         * is not provided.
         *
         * @param workspaces the value to set
         * @return this builder
         */
        public Builder workspaces(java.util.List<AidpWorkspaceDetail> workspaces) {
            this.workspaces = workspaces;
            this.__explicitlySet__.add("workspaces");
            return this;
        }
        /**
         * List of catalogs to configure. This field is required when {@code workspaces} is not
         * provided.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("catalogs")
        private java.util.List<AidpCatalogDetail> catalogs;

        /**
         * List of catalogs to configure. This field is required when {@code workspaces} is not
         * provided.
         *
         * @param catalogs the value to set
         * @return this builder
         */
        public Builder catalogs(java.util.List<AidpCatalogDetail> catalogs) {
            this.catalogs = catalogs;
            this.__explicitlySet__.add("catalogs");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AidpArtifactsDetail build() {
            AidpArtifactsDetail model =
                    new AidpArtifactsDetail(
                            this.instanceId,
                            this.manifestObjectStoragePath,
                            this.workspaces,
                            this.catalogs);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AidpArtifactsDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("manifestObjectStoragePath")) {
                this.manifestObjectStoragePath(model.getManifestObjectStoragePath());
            }
            if (model.wasPropertyExplicitlySet("workspaces")) {
                this.workspaces(model.getWorkspaces());
            }
            if (model.wasPropertyExplicitlySet("catalogs")) {
                this.catalogs(model.getCatalogs());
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
     * Instance id of the AI Data Platform Workbench instance. Should match the instance id given
     * during stack creation.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Instance id of the AI Data Platform Workbench instance. Should match the instance id given
     * during stack creation.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /**
     * Path to the manifest file in object storage. Format is {@code
     * oci://<bucket_name>@<namespace>/<manifest file path>/<name>.json}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("manifestObjectStoragePath")
    private final String manifestObjectStoragePath;

    /**
     * Path to the manifest file in object storage. Format is {@code
     * oci://<bucket_name>@<namespace>/<manifest file path>/<name>.json}.
     *
     * @return the value
     */
    public String getManifestObjectStoragePath() {
        return manifestObjectStoragePath;
    }

    /**
     * List of workspaces to be created or updated. This field is required when {@code catalog} is
     * not provided.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("workspaces")
    private final java.util.List<AidpWorkspaceDetail> workspaces;

    /**
     * List of workspaces to be created or updated. This field is required when {@code catalog} is
     * not provided.
     *
     * @return the value
     */
    public java.util.List<AidpWorkspaceDetail> getWorkspaces() {
        return workspaces;
    }

    /**
     * List of catalogs to configure. This field is required when {@code workspaces} is not
     * provided.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("catalogs")
    private final java.util.List<AidpCatalogDetail> catalogs;

    /**
     * List of catalogs to configure. This field is required when {@code workspaces} is not
     * provided.
     *
     * @return the value
     */
    public java.util.List<AidpCatalogDetail> getCatalogs() {
        return catalogs;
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
        sb.append("AidpArtifactsDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", manifestObjectStoragePath=")
                .append(String.valueOf(this.manifestObjectStoragePath));
        sb.append(", workspaces=").append(String.valueOf(this.workspaces));
        sb.append(", catalogs=").append(String.valueOf(this.catalogs));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AidpArtifactsDetail)) {
            return false;
        }

        AidpArtifactsDetail other = (AidpArtifactsDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(
                        this.manifestObjectStoragePath, other.manifestObjectStoragePath)
                && java.util.Objects.equals(this.workspaces, other.workspaces)
                && java.util.Objects.equals(this.catalogs, other.catalogs)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.manifestObjectStoragePath == null
                                ? 43
                                : this.manifestObjectStoragePath.hashCode());
        result = (result * PRIME) + (this.workspaces == null ? 43 : this.workspaces.hashCode());
        result = (result * PRIME) + (this.catalogs == null ? 43 : this.catalogs.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
