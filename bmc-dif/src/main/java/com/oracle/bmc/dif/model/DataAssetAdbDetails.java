/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details for the Autonomous Data Warehouse / Autonomous Transaction Processing Data Asset type.
 * <br>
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
        builder = DataAssetAdbDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataAssetAdbDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "identifier",
        "type",
        "walletId",
        "walletPasswordId",
        "defaultConnection",
        "connections",
        "difDependencies"
    })
    public DataAssetAdbDetails(
            String identifier,
            DataIntegrationDataAssetAdbType type,
            String walletId,
            String walletPasswordId,
            String defaultConnection,
            java.util.List<AdbConnectionDetails> connections,
            java.util.List<DiDifDependencyDetails> difDependencies) {
        super();
        this.identifier = identifier;
        this.type = type;
        this.walletId = walletId;
        this.walletPasswordId = walletPasswordId;
        this.defaultConnection = defaultConnection;
        this.connections = connections;
        this.difDependencies = difDependencies;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Autonomous Data Base Data Asset type identifier. Value can only contain upper case
         * letters, underscore, and numbers. It should begin with upper case letter or underscore.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("identifier")
        private String identifier;

        /**
         * Autonomous Data Base Data Asset type identifier. Value can only contain upper case
         * letters, underscore, and numbers. It should begin with upper case letter or underscore.
         *
         * @param identifier the value to set
         * @return this builder
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            this.__explicitlySet__.add("identifier");
            return this;
        }
        /** Autonomous Data Base Data Asset type. Allowed values are ADW/ATP. */
        @com.fasterxml.jackson.annotation.JsonProperty("type")
        private DataIntegrationDataAssetAdbType type;

        /**
         * Autonomous Data Base Data Asset type. Allowed values are ADW/ATP.
         *
         * @param type the value to set
         * @return this builder
         */
        public Builder type(DataIntegrationDataAssetAdbType type) {
            this.type = type;
            this.__explicitlySet__.add("type");
            return this;
        }
        /** Vault Secret Id for Autonomous Data Base wallet. */
        @com.fasterxml.jackson.annotation.JsonProperty("walletId")
        private String walletId;

        /**
         * Vault Secret Id for Autonomous Data Base wallet.
         *
         * @param walletId the value to set
         * @return this builder
         */
        public Builder walletId(String walletId) {
            this.walletId = walletId;
            this.__explicitlySet__.add("walletId");
            return this;
        }
        /** Vault Secret Id for Autonomous Data Base wallet password. */
        @com.fasterxml.jackson.annotation.JsonProperty("walletPasswordId")
        private String walletPasswordId;

        /**
         * Vault Secret Id for Autonomous Data Base wallet password.
         *
         * @param walletPasswordId the value to set
         * @return this builder
         */
        public Builder walletPasswordId(String walletPasswordId) {
            this.walletPasswordId = walletPasswordId;
            this.__explicitlySet__.add("walletPasswordId");
            return this;
        }
        /** Default connection identifier. */
        @com.fasterxml.jackson.annotation.JsonProperty("defaultConnection")
        private String defaultConnection;

        /**
         * Default connection identifier.
         *
         * @param defaultConnection the value to set
         * @return this builder
         */
        public Builder defaultConnection(String defaultConnection) {
            this.defaultConnection = defaultConnection;
            this.__explicitlySet__.add("defaultConnection");
            return this;
        }
        /** The ADB connections details. */
        @com.fasterxml.jackson.annotation.JsonProperty("connections")
        private java.util.List<AdbConnectionDetails> connections;

        /**
         * The ADB connections details.
         *
         * @param connections the value to set
         * @return this builder
         */
        public Builder connections(java.util.List<AdbConnectionDetails> connections) {
            this.connections = connections;
            this.__explicitlySet__.add("connections");
            return this;
        }
        /** List of DIF Service Dependency Details required for ADB Data Asset creation. */
        @com.fasterxml.jackson.annotation.JsonProperty("difDependencies")
        private java.util.List<DiDifDependencyDetails> difDependencies;

        /**
         * List of DIF Service Dependency Details required for ADB Data Asset creation.
         *
         * @param difDependencies the value to set
         * @return this builder
         */
        public Builder difDependencies(java.util.List<DiDifDependencyDetails> difDependencies) {
            this.difDependencies = difDependencies;
            this.__explicitlySet__.add("difDependencies");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataAssetAdbDetails build() {
            DataAssetAdbDetails model =
                    new DataAssetAdbDetails(
                            this.identifier,
                            this.type,
                            this.walletId,
                            this.walletPasswordId,
                            this.defaultConnection,
                            this.connections,
                            this.difDependencies);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataAssetAdbDetails model) {
            if (model.wasPropertyExplicitlySet("identifier")) {
                this.identifier(model.getIdentifier());
            }
            if (model.wasPropertyExplicitlySet("type")) {
                this.type(model.getType());
            }
            if (model.wasPropertyExplicitlySet("walletId")) {
                this.walletId(model.getWalletId());
            }
            if (model.wasPropertyExplicitlySet("walletPasswordId")) {
                this.walletPasswordId(model.getWalletPasswordId());
            }
            if (model.wasPropertyExplicitlySet("defaultConnection")) {
                this.defaultConnection(model.getDefaultConnection());
            }
            if (model.wasPropertyExplicitlySet("connections")) {
                this.connections(model.getConnections());
            }
            if (model.wasPropertyExplicitlySet("difDependencies")) {
                this.difDependencies(model.getDifDependencies());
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
     * Autonomous Data Base Data Asset type identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("identifier")
    private final String identifier;

    /**
     * Autonomous Data Base Data Asset type identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     *
     * @return the value
     */
    public String getIdentifier() {
        return identifier;
    }

    /** Autonomous Data Base Data Asset type. Allowed values are ADW/ATP. */
    @com.fasterxml.jackson.annotation.JsonProperty("type")
    private final DataIntegrationDataAssetAdbType type;

    /**
     * Autonomous Data Base Data Asset type. Allowed values are ADW/ATP.
     *
     * @return the value
     */
    public DataIntegrationDataAssetAdbType getType() {
        return type;
    }

    /** Vault Secret Id for Autonomous Data Base wallet. */
    @com.fasterxml.jackson.annotation.JsonProperty("walletId")
    private final String walletId;

    /**
     * Vault Secret Id for Autonomous Data Base wallet.
     *
     * @return the value
     */
    public String getWalletId() {
        return walletId;
    }

    /** Vault Secret Id for Autonomous Data Base wallet password. */
    @com.fasterxml.jackson.annotation.JsonProperty("walletPasswordId")
    private final String walletPasswordId;

    /**
     * Vault Secret Id for Autonomous Data Base wallet password.
     *
     * @return the value
     */
    public String getWalletPasswordId() {
        return walletPasswordId;
    }

    /** Default connection identifier. */
    @com.fasterxml.jackson.annotation.JsonProperty("defaultConnection")
    private final String defaultConnection;

    /**
     * Default connection identifier.
     *
     * @return the value
     */
    public String getDefaultConnection() {
        return defaultConnection;
    }

    /** The ADB connections details. */
    @com.fasterxml.jackson.annotation.JsonProperty("connections")
    private final java.util.List<AdbConnectionDetails> connections;

    /**
     * The ADB connections details.
     *
     * @return the value
     */
    public java.util.List<AdbConnectionDetails> getConnections() {
        return connections;
    }

    /** List of DIF Service Dependency Details required for ADB Data Asset creation. */
    @com.fasterxml.jackson.annotation.JsonProperty("difDependencies")
    private final java.util.List<DiDifDependencyDetails> difDependencies;

    /**
     * List of DIF Service Dependency Details required for ADB Data Asset creation.
     *
     * @return the value
     */
    public java.util.List<DiDifDependencyDetails> getDifDependencies() {
        return difDependencies;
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
        sb.append("DataAssetAdbDetails(");
        sb.append("super=").append(super.toString());
        sb.append("identifier=").append(String.valueOf(this.identifier));
        sb.append(", type=").append(String.valueOf(this.type));
        sb.append(", walletId=").append(String.valueOf(this.walletId));
        sb.append(", walletPasswordId=").append(String.valueOf(this.walletPasswordId));
        sb.append(", defaultConnection=").append(String.valueOf(this.defaultConnection));
        sb.append(", connections=").append(String.valueOf(this.connections));
        sb.append(", difDependencies=").append(String.valueOf(this.difDependencies));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataAssetAdbDetails)) {
            return false;
        }

        DataAssetAdbDetails other = (DataAssetAdbDetails) o;
        return java.util.Objects.equals(this.identifier, other.identifier)
                && java.util.Objects.equals(this.type, other.type)
                && java.util.Objects.equals(this.walletId, other.walletId)
                && java.util.Objects.equals(this.walletPasswordId, other.walletPasswordId)
                && java.util.Objects.equals(this.defaultConnection, other.defaultConnection)
                && java.util.Objects.equals(this.connections, other.connections)
                && java.util.Objects.equals(this.difDependencies, other.difDependencies)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.identifier == null ? 43 : this.identifier.hashCode());
        result = (result * PRIME) + (this.type == null ? 43 : this.type.hashCode());
        result = (result * PRIME) + (this.walletId == null ? 43 : this.walletId.hashCode());
        result =
                (result * PRIME)
                        + (this.walletPasswordId == null ? 43 : this.walletPasswordId.hashCode());
        result =
                (result * PRIME)
                        + (this.defaultConnection == null ? 43 : this.defaultConnection.hashCode());
        result = (result * PRIME) + (this.connections == null ? 43 : this.connections.hashCode());
        result =
                (result * PRIME)
                        + (this.difDependencies == null ? 43 : this.difDependencies.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
