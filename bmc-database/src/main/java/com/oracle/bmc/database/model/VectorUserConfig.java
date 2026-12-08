/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.database.model;

/**
 * Details for the Autonomous AI Vector Database user. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20160918")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = VectorUserConfig.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class VectorUserConfig
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    public VectorUserConfig(
            String username, String password, String secretId, Integer secretVersionNumber) {
        super();
        this.username = username;
        this.password = password != null ? password.toCharArray() : null;
        this.secretId = secretId;
        this.secretVersionNumber = secretVersionNumber;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    @Deprecated
    @java.beans.ConstructorProperties({"username", "password", "secretId", "secretVersionNumber"})
    public VectorUserConfig(
            String username, char[] password, String secretId, Integer secretVersionNumber) {
        super();
        this.username = username;
        this.password = password;
        this.secretId = secretId;
        this.secretVersionNumber = secretVersionNumber;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Required when using the Autonomous AI Vector Database workload type. For all other
         * workload types, it is an error to provide this field.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("username")
        private String username;

        /**
         * Required when using the Autonomous AI Vector Database workload type. For all other
         * workload types, it is an error to provide this field.
         *
         * @param username the value to set
         * @return this builder
         */
        public Builder username(String username) {
            this.username = username;
            this.__explicitlySet__.add("username");
            return this;
        }
        /**
         * The password must be between 12 and 30 characters long, and must contain at least 1
         * uppercase, 1 lowercase, and 1 numeric character. It cannot contain the double quote
         * symbol (") or the username "admin", regardless of casing. It must be different from the
         * last four passwords and it must not be a password used within the last 24 hours.
         *
         * <p>This cannot be used in conjunction with with OCI vault secrets (secretId). When using
         * the Autonomous AI Vector Database workload type, it is required to provide either this
         * field or vectorSecretId. For all other workload types, it is an error to provide this
         * field.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("password")
        private char[] password;

        /**
         * The password must be between 12 and 30 characters long, and must contain at least 1
         * uppercase, 1 lowercase, and 1 numeric character. It cannot contain the double quote
         * symbol (") or the username "admin", regardless of casing. It must be different from the
         * last four passwords and it must not be a password used within the last 24 hours.
         *
         * <p>This cannot be used in conjunction with with OCI vault secrets (secretId). When using
         * the Autonomous AI Vector Database workload type, it is required to provide either this
         * field or vectorSecretId. For all other workload types, it is an error to provide this
         * field.
         *
         * @param password the value to set
         * @return this builder
         */
        public Builder password(char[] password) {
            this.password = password;
            this.__explicitlySet__.add("password");
            return this;
        }

        public Builder password(String password) {
            this.password = password != null ? password.toCharArray() : null;
            this.__explicitlySet__.add("password");
            return this;
        }
        /**
         * The OCI vault secret [/Content/General/Concepts/identifiers.htm]OCID. This cannot be used
         * in conjunction with password. When using the Autonomous AI Vector Database workload type,
         * it is required to provide either this field or vectorPassword. For all other workload
         * types, it is an error to provide this field.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("secretId")
        private String secretId;

        /**
         * The OCI vault secret [/Content/General/Concepts/identifiers.htm]OCID. This cannot be used
         * in conjunction with password. When using the Autonomous AI Vector Database workload type,
         * it is required to provide either this field or vectorPassword. For all other workload
         * types, it is an error to provide this field.
         *
         * @param secretId the value to set
         * @return this builder
         */
        public Builder secretId(String secretId) {
            this.secretId = secretId;
            this.__explicitlySet__.add("secretId");
            return this;
        }
        /**
         * The version of the vault secret. If no version is specified, the latest version will be
         * used. Used in conjunction with vectorSecretId
         */
        @com.fasterxml.jackson.annotation.JsonProperty("secretVersionNumber")
        private Integer secretVersionNumber;

        /**
         * The version of the vault secret. If no version is specified, the latest version will be
         * used. Used in conjunction with vectorSecretId
         *
         * @param secretVersionNumber the value to set
         * @return this builder
         */
        public Builder secretVersionNumber(Integer secretVersionNumber) {
            this.secretVersionNumber = secretVersionNumber;
            this.__explicitlySet__.add("secretVersionNumber");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public VectorUserConfig build() {
            VectorUserConfig model =
                    new VectorUserConfig(
                            this.username, this.password, this.secretId, this.secretVersionNumber);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(VectorUserConfig model) {
            if (model.wasPropertyExplicitlySet("username")) {
                this.username(model.getUsername());
            }
            if (model.wasPropertyExplicitlySet("password")) {
                this.password(model.getPassword());
            }
            if (model.wasPropertyExplicitlySet("secretId")) {
                this.secretId(model.getSecretId());
            }
            if (model.wasPropertyExplicitlySet("secretVersionNumber")) {
                this.secretVersionNumber(model.getSecretVersionNumber());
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
     * Required when using the Autonomous AI Vector Database workload type. For all other workload
     * types, it is an error to provide this field.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("username")
    private final String username;

    /**
     * Required when using the Autonomous AI Vector Database workload type. For all other workload
     * types, it is an error to provide this field.
     *
     * @return the value
     */
    public String getUsername() {
        return username;
    }

    /**
     * The password must be between 12 and 30 characters long, and must contain at least 1
     * uppercase, 1 lowercase, and 1 numeric character. It cannot contain the double quote symbol
     * (") or the username "admin", regardless of casing. It must be different from the last four
     * passwords and it must not be a password used within the last 24 hours.
     *
     * <p>This cannot be used in conjunction with with OCI vault secrets (secretId). When using the
     * Autonomous AI Vector Database workload type, it is required to provide either this field or
     * vectorSecretId. For all other workload types, it is an error to provide this field.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("password")
    private final char[] password;

    /**
     * The password must be between 12 and 30 characters long, and must contain at least 1
     * uppercase, 1 lowercase, and 1 numeric character. It cannot contain the double quote symbol
     * (&quot;) or the username &quot;admin&quot;, regardless of casing. It must be different from
     * the last four passwords and it must not be a password used within the last 24 hours.
     * &lt;p&gt; This cannot be used in conjunction with with OCI vault secrets (secretId). When
     * using the Autonomous AI Vector Database workload type, it is required to provide either this
     * field or vectorSecretId. For all other workload types, it is an error to provide this field.
     *
     * @return the value
     * @deprecated Use getPassword__AsCharArray() instead.
     */
    @Deprecated
    @com.fasterxml.jackson.annotation.JsonIgnore
    public String getPassword() {
        return password != null ? new String(password) : null;
    }

    /**
     * The password must be between 12 and 30 characters long, and must contain at least 1
     * uppercase, 1 lowercase, and 1 numeric character. It cannot contain the double quote symbol
     * (") or the username "admin", regardless of casing. It must be different from the last four
     * passwords and it must not be a password used within the last 24 hours.
     *
     * <p>This cannot be used in conjunction with with OCI vault secrets (secretId). When using the
     * Autonomous AI Vector Database workload type, it is required to provide either this field or
     * vectorSecretId. For all other workload types, it is an error to provide this field.
     *
     * @return the value
     */
    @com.fasterxml.jackson.annotation.JsonProperty("password")
    public char[] getPassword__AsCharArray() {
        return password;
    }

    /**
     * The OCI vault secret [/Content/General/Concepts/identifiers.htm]OCID. This cannot be used in
     * conjunction with password. When using the Autonomous AI Vector Database workload type, it is
     * required to provide either this field or vectorPassword. For all other workload types, it is
     * an error to provide this field.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("secretId")
    private final String secretId;

    /**
     * The OCI vault secret [/Content/General/Concepts/identifiers.htm]OCID. This cannot be used in
     * conjunction with password. When using the Autonomous AI Vector Database workload type, it is
     * required to provide either this field or vectorPassword. For all other workload types, it is
     * an error to provide this field.
     *
     * @return the value
     */
    public String getSecretId() {
        return secretId;
    }

    /**
     * The version of the vault secret. If no version is specified, the latest version will be used.
     * Used in conjunction with vectorSecretId
     */
    @com.fasterxml.jackson.annotation.JsonProperty("secretVersionNumber")
    private final Integer secretVersionNumber;

    /**
     * The version of the vault secret. If no version is specified, the latest version will be used.
     * Used in conjunction with vectorSecretId
     *
     * @return the value
     */
    public Integer getSecretVersionNumber() {
        return secretVersionNumber;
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
        sb.append("VectorUserConfig(");
        sb.append("super=").append(super.toString());
        sb.append("username=").append(String.valueOf(this.username));
        sb.append(", password=").append("<redacted>");
        sb.append(", secretId=").append(String.valueOf(this.secretId));
        sb.append(", secretVersionNumber=").append(String.valueOf(this.secretVersionNumber));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VectorUserConfig)) {
            return false;
        }

        VectorUserConfig other = (VectorUserConfig) o;
        return java.util.Objects.equals(this.username, other.username)
                && java.util.Objects.equals(this.password, other.password)
                && java.util.Objects.equals(this.secretId, other.secretId)
                && java.util.Objects.equals(this.secretVersionNumber, other.secretVersionNumber)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.username == null ? 43 : this.username.hashCode());
        result = (result * PRIME) + (this.password == null ? 43 : this.password.hashCode());
        result = (result * PRIME) + (this.secretId == null ? 43 : this.secretId.hashCode());
        result =
                (result * PRIME)
                        + (this.secretVersionNumber == null
                                ? 43
                                : this.secretVersionNumber.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
