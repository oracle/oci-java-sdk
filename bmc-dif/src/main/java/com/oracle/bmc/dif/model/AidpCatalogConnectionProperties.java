/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Connection properties for the AIDP catalog. For {@code UPDATE}, at least one of {@code
 * dbConnectionProfile} or {@code dbPasswordSecretId} must be provided. <br>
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
        builder = AidpCatalogConnectionProperties.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AidpCatalogConnectionProperties
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "dbConnectionProfile",
        "dbUserName",
        "dbPasswordSecretId",
        "privateWorkspaceName"
    })
    public AidpCatalogConnectionProperties(
            AidpDbConnectionProfile dbConnectionProfile,
            String dbUserName,
            String dbPasswordSecretId,
            String privateWorkspaceName) {
        super();
        this.dbConnectionProfile = dbConnectionProfile;
        this.dbUserName = dbUserName;
        this.dbPasswordSecretId = dbPasswordSecretId;
        this.privateWorkspaceName = privateWorkspaceName;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Service connection profile. Required for {@code CREATE} and optional for {@code UPDATE}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("dbConnectionProfile")
        private AidpDbConnectionProfile dbConnectionProfile;

        /**
         * Service connection profile. Required for {@code CREATE} and optional for {@code UPDATE}.
         *
         * @param dbConnectionProfile the value to set
         * @return this builder
         */
        public Builder dbConnectionProfile(AidpDbConnectionProfile dbConnectionProfile) {
            this.dbConnectionProfile = dbConnectionProfile;
            this.__explicitlySet__.add("dbConnectionProfile");
            return this;
        }
        /** Database username. Required for {@code CREATE} and not allowed for {@code UPDATE}. */
        @com.fasterxml.jackson.annotation.JsonProperty("dbUserName")
        private String dbUserName;

        /**
         * Database username. Required for {@code CREATE} and not allowed for {@code UPDATE}.
         *
         * @param dbUserName the value to set
         * @return this builder
         */
        public Builder dbUserName(String dbUserName) {
            this.dbUserName = dbUserName;
            this.__explicitlySet__.add("dbUserName");
            return this;
        }
        /**
         * Vault secret OCID for the database password. Required for {@code CREATE} and optional for
         * {@code UPDATE}.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("dbPasswordSecretId")
        private String dbPasswordSecretId;

        /**
         * Vault secret OCID for the database password. Required for {@code CREATE} and optional for
         * {@code UPDATE}.
         *
         * @param dbPasswordSecretId the value to set
         * @return this builder
         */
        public Builder dbPasswordSecretId(String dbPasswordSecretId) {
            this.dbPasswordSecretId = dbPasswordSecretId;
            this.__explicitlySet__.add("dbPasswordSecretId");
            return this;
        }
        /**
         * Workspace name used to acquire private access. Optional and required only when private
         * access is required.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("privateWorkspaceName")
        private String privateWorkspaceName;

        /**
         * Workspace name used to acquire private access. Optional and required only when private
         * access is required.
         *
         * @param privateWorkspaceName the value to set
         * @return this builder
         */
        public Builder privateWorkspaceName(String privateWorkspaceName) {
            this.privateWorkspaceName = privateWorkspaceName;
            this.__explicitlySet__.add("privateWorkspaceName");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AidpCatalogConnectionProperties build() {
            AidpCatalogConnectionProperties model =
                    new AidpCatalogConnectionProperties(
                            this.dbConnectionProfile,
                            this.dbUserName,
                            this.dbPasswordSecretId,
                            this.privateWorkspaceName);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AidpCatalogConnectionProperties model) {
            if (model.wasPropertyExplicitlySet("dbConnectionProfile")) {
                this.dbConnectionProfile(model.getDbConnectionProfile());
            }
            if (model.wasPropertyExplicitlySet("dbUserName")) {
                this.dbUserName(model.getDbUserName());
            }
            if (model.wasPropertyExplicitlySet("dbPasswordSecretId")) {
                this.dbPasswordSecretId(model.getDbPasswordSecretId());
            }
            if (model.wasPropertyExplicitlySet("privateWorkspaceName")) {
                this.privateWorkspaceName(model.getPrivateWorkspaceName());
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

    /** Service connection profile. Required for {@code CREATE} and optional for {@code UPDATE}. */
    @com.fasterxml.jackson.annotation.JsonProperty("dbConnectionProfile")
    private final AidpDbConnectionProfile dbConnectionProfile;

    /**
     * Service connection profile. Required for {@code CREATE} and optional for {@code UPDATE}.
     *
     * @return the value
     */
    public AidpDbConnectionProfile getDbConnectionProfile() {
        return dbConnectionProfile;
    }

    /** Database username. Required for {@code CREATE} and not allowed for {@code UPDATE}. */
    @com.fasterxml.jackson.annotation.JsonProperty("dbUserName")
    private final String dbUserName;

    /**
     * Database username. Required for {@code CREATE} and not allowed for {@code UPDATE}.
     *
     * @return the value
     */
    public String getDbUserName() {
        return dbUserName;
    }

    /**
     * Vault secret OCID for the database password. Required for {@code CREATE} and optional for
     * {@code UPDATE}.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("dbPasswordSecretId")
    private final String dbPasswordSecretId;

    /**
     * Vault secret OCID for the database password. Required for {@code CREATE} and optional for
     * {@code UPDATE}.
     *
     * @return the value
     */
    public String getDbPasswordSecretId() {
        return dbPasswordSecretId;
    }

    /**
     * Workspace name used to acquire private access. Optional and required only when private access
     * is required.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("privateWorkspaceName")
    private final String privateWorkspaceName;

    /**
     * Workspace name used to acquire private access. Optional and required only when private access
     * is required.
     *
     * @return the value
     */
    public String getPrivateWorkspaceName() {
        return privateWorkspaceName;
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
        sb.append("AidpCatalogConnectionProperties(");
        sb.append("super=").append(super.toString());
        sb.append("dbConnectionProfile=").append(String.valueOf(this.dbConnectionProfile));
        sb.append(", dbUserName=").append(String.valueOf(this.dbUserName));
        sb.append(", dbPasswordSecretId=").append(String.valueOf(this.dbPasswordSecretId));
        sb.append(", privateWorkspaceName=").append(String.valueOf(this.privateWorkspaceName));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AidpCatalogConnectionProperties)) {
            return false;
        }

        AidpCatalogConnectionProperties other = (AidpCatalogConnectionProperties) o;
        return java.util.Objects.equals(this.dbConnectionProfile, other.dbConnectionProfile)
                && java.util.Objects.equals(this.dbUserName, other.dbUserName)
                && java.util.Objects.equals(this.dbPasswordSecretId, other.dbPasswordSecretId)
                && java.util.Objects.equals(this.privateWorkspaceName, other.privateWorkspaceName)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.dbConnectionProfile == null
                                ? 43
                                : this.dbConnectionProfile.hashCode());
        result = (result * PRIME) + (this.dbUserName == null ? 43 : this.dbUserName.hashCode());
        result =
                (result * PRIME)
                        + (this.dbPasswordSecretId == null
                                ? 43
                                : this.dbPasswordSecretId.hashCode());
        result =
                (result * PRIME)
                        + (this.privateWorkspaceName == null
                                ? 43
                                : this.privateWorkspaceName.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
