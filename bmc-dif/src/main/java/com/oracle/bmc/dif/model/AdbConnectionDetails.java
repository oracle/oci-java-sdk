/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * The ADB connections details <br>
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
        builder = AdbConnectionDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class AdbConnectionDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "connectionIdentifier",
        "username",
        "passwordId",
        "tnsAlias"
    })
    public AdbConnectionDetails(
            String connectionIdentifier, String username, String passwordId, String tnsAlias) {
        super();
        this.connectionIdentifier = connectionIdentifier;
        this.username = username;
        this.passwordId = passwordId;
        this.tnsAlias = tnsAlias;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The ADB Connection Identifier. Value can only contain upper case letters, underscore, and
         * numbers. It should begin with upper case letter or underscore.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("connectionIdentifier")
        private String connectionIdentifier;

        /**
         * The ADB Connection Identifier. Value can only contain upper case letters, underscore, and
         * numbers. It should begin with upper case letter or underscore.
         *
         * @param connectionIdentifier the value to set
         * @return this builder
         */
        public Builder connectionIdentifier(String connectionIdentifier) {
            this.connectionIdentifier = connectionIdentifier;
            this.__explicitlySet__.add("connectionIdentifier");
            return this;
        }
        /** The user name for the connection. */
        @com.fasterxml.jackson.annotation.JsonProperty("username")
        private String username;

        /**
         * The user name for the connection.
         *
         * @param username the value to set
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
            this.__explicitlySet__.add("username");
            return this;
        }
        /** The OCI vault secret OCID for the username password. */
        @com.fasterxml.jackson.annotation.JsonProperty("passwordId")
        private String passwordId;

        /**
         * The OCI vault secret OCID for the username password.
         *
         * @param passwordId the value to set
         * @return this builder
         */
        public Builder passwordId(String passwordId) {
            this.passwordId = passwordId;
            this.__explicitlySet__.add("passwordId");
            return this;
        }
        /** The ADB instance service name. */
        @com.fasterxml.jackson.annotation.JsonProperty("tnsAlias")
        private String tnsAlias;

        /**
         * The ADB instance service name.
         *
         * @param tnsAlias the value to set
         * @return this builder
         */
        public Builder tnsAlias(String tnsAlias) {
            this.tnsAlias = tnsAlias;
            this.__explicitlySet__.add("tnsAlias");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public AdbConnectionDetails build() {
            AdbConnectionDetails model =
                    new AdbConnectionDetails(
                            this.connectionIdentifier,
                            this.username,
                            this.passwordId,
                            this.tnsAlias);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(AdbConnectionDetails model) {
            if (model.wasPropertyExplicitlySet("connectionIdentifier")) {
                this.connectionIdentifier(model.getConnectionIdentifier());
            }
            if (model.wasPropertyExplicitlySet("username")) {
                this.username(model.getUsername());
            }
            if (model.wasPropertyExplicitlySet("passwordId")) {
                this.passwordId(model.getPasswordId());
            }
            if (model.wasPropertyExplicitlySet("tnsAlias")) {
                this.tnsAlias(model.getTnsAlias());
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
     * The ADB Connection Identifier. Value can only contain upper case letters, underscore, and
     * numbers. It should begin with upper case letter or underscore.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("connectionIdentifier")
    private final String connectionIdentifier;

    /**
     * The ADB Connection Identifier. Value can only contain upper case letters, underscore, and
     * numbers. It should begin with upper case letter or underscore.
     *
     * @return the value
     */
    public String getConnectionIdentifier() {
        return connectionIdentifier;
    }

    /** The user name for the connection. */
    @com.fasterxml.jackson.annotation.JsonProperty("username")
    private final String username;

    /**
     * The user name for the connection.
     *
     * @return the value
     */
    public String getUsername() {
        return username;
    }

    /** The OCI vault secret OCID for the username password. */
    @com.fasterxml.jackson.annotation.JsonProperty("passwordId")
    private final String passwordId;

    /**
     * The OCI vault secret OCID for the username password.
     *
     * @return the value
     */
    public String getPasswordId() {
        return passwordId;
    }

    /** The ADB instance service name. */
    @com.fasterxml.jackson.annotation.JsonProperty("tnsAlias")
    private final String tnsAlias;

    /**
     * The ADB instance service name.
     *
     * @return the value
     */
    public String getTnsAlias() {
        return tnsAlias;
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
        sb.append("AdbConnectionDetails(");
        sb.append("super=").append(super.toString());
        sb.append("connectionIdentifier=").append(String.valueOf(this.connectionIdentifier));
        sb.append(", username=").append(String.valueOf(this.username));
        sb.append(", passwordId=").append(String.valueOf(this.passwordId));
        sb.append(", tnsAlias=").append(String.valueOf(this.tnsAlias));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AdbConnectionDetails)) {
            return false;
        }

        AdbConnectionDetails other = (AdbConnectionDetails) o;
        return java.util.Objects.equals(this.connectionIdentifier, other.connectionIdentifier)
                && java.util.Objects.equals(this.username, other.username)
                && java.util.Objects.equals(this.passwordId, other.passwordId)
                && java.util.Objects.equals(this.tnsAlias, other.tnsAlias)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.connectionIdentifier == null
                                ? 43
                                : this.connectionIdentifier.hashCode());
        result = (result * PRIME) + (this.username == null ? 43 : this.username.hashCode());
        result = (result * PRIME) + (this.passwordId == null ? 43 : this.passwordId.hashCode());
        result = (result * PRIME) + (this.tnsAlias == null ? 43 : this.tnsAlias.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
