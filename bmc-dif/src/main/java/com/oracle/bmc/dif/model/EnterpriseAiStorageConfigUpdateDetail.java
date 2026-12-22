/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * The service-managed storage values to update. <br>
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
        builder = EnterpriseAiStorageConfigUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiStorageConfigUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"environmentVariableKey", "storageId"})
    public EnterpriseAiStorageConfigUpdateDetail(String environmentVariableKey, String storageId) {
        super();
        this.environmentVariableKey = environmentVariableKey;
        this.storageId = storageId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** The key of environment variable to store the database connection. */
        @com.fasterxml.jackson.annotation.JsonProperty("environmentVariableKey")
        private String environmentVariableKey;

        /**
         * The key of environment variable to store the database connection.
         *
         * @param environmentVariableKey the value to set
         * @return this builder
         */
        public Builder environmentVariableKey(String environmentVariableKey) {
            this.environmentVariableKey = environmentVariableKey;
            this.__explicitlySet__.add("environmentVariableKey");
            return this;
        }
        /** The OCID of ApplicationStorage. */
        @com.fasterxml.jackson.annotation.JsonProperty("storageId")
        private String storageId;

        /**
         * The OCID of ApplicationStorage.
         *
         * @param storageId the value to set
         * @return this builder
         */
        public Builder storageId(String storageId) {
            this.storageId = storageId;
            this.__explicitlySet__.add("storageId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiStorageConfigUpdateDetail build() {
            EnterpriseAiStorageConfigUpdateDetail model =
                    new EnterpriseAiStorageConfigUpdateDetail(
                            this.environmentVariableKey, this.storageId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiStorageConfigUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("environmentVariableKey")) {
                this.environmentVariableKey(model.getEnvironmentVariableKey());
            }
            if (model.wasPropertyExplicitlySet("storageId")) {
                this.storageId(model.getStorageId());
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

    /** The key of environment variable to store the database connection. */
    @com.fasterxml.jackson.annotation.JsonProperty("environmentVariableKey")
    private final String environmentVariableKey;

    /**
     * The key of environment variable to store the database connection.
     *
     * @return the value
     */
    public String getEnvironmentVariableKey() {
        return environmentVariableKey;
    }

    /** The OCID of ApplicationStorage. */
    @com.fasterxml.jackson.annotation.JsonProperty("storageId")
    private final String storageId;

    /**
     * The OCID of ApplicationStorage.
     *
     * @return the value
     */
    public String getStorageId() {
        return storageId;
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
        sb.append("EnterpriseAiStorageConfigUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("environmentVariableKey=").append(String.valueOf(this.environmentVariableKey));
        sb.append(", storageId=").append(String.valueOf(this.storageId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiStorageConfigUpdateDetail)) {
            return false;
        }

        EnterpriseAiStorageConfigUpdateDetail other = (EnterpriseAiStorageConfigUpdateDetail) o;
        return java.util.Objects.equals(this.environmentVariableKey, other.environmentVariableKey)
                && java.util.Objects.equals(this.storageId, other.storageId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.environmentVariableKey == null
                                ? 43
                                : this.environmentVariableKey.hashCode());
        result = (result * PRIME) + (this.storageId == null ? 43 : this.storageId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
