/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details for the Object Storage Data Asset type. <br>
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
        builder = DataAssetObjectStorageDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataAssetObjectStorageDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"identifier", "connectionIdentifier"})
    public DataAssetObjectStorageDetails(String identifier, String connectionIdentifier) {
        super();
        this.identifier = identifier;
        this.connectionIdentifier = connectionIdentifier;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The Object Storage Data Asset type identifier. Value can only contain upper case letters,
         * underscore, and numbers. It should begin with upper case letter or underscore.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("identifier")
        private String identifier;

        /**
         * The Object Storage Data Asset type identifier. Value can only contain upper case letters,
         * underscore, and numbers. It should begin with upper case letter or underscore.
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
         * The Object Storage Connection identifier. Value can only contain upper case letters,
         * underscore, and numbers. It should begin with upper case letter or underscore.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("connectionIdentifier")
        private String connectionIdentifier;

        /**
         * The Object Storage Connection identifier. Value can only contain upper case letters,
         * underscore, and numbers. It should begin with upper case letter or underscore.
         *
         * @param connectionIdentifier the value to set
         * @return this builder
         */
        public Builder connectionIdentifier(String connectionIdentifier) {
            this.connectionIdentifier = connectionIdentifier;
            this.__explicitlySet__.add("connectionIdentifier");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataAssetObjectStorageDetails build() {
            DataAssetObjectStorageDetails model =
                    new DataAssetObjectStorageDetails(this.identifier, this.connectionIdentifier);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataAssetObjectStorageDetails model) {
            if (model.wasPropertyExplicitlySet("identifier")) {
                this.identifier(model.getIdentifier());
            }
            if (model.wasPropertyExplicitlySet("connectionIdentifier")) {
                this.connectionIdentifier(model.getConnectionIdentifier());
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
     * The Object Storage Data Asset type identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("identifier")
    private final String identifier;

    /**
     * The Object Storage Data Asset type identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     *
     * @return the value
     */
    public String getIdentifier() {
        return identifier;
    }

    /**
     * The Object Storage Connection identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("connectionIdentifier")
    private final String connectionIdentifier;

    /**
     * The Object Storage Connection identifier. Value can only contain upper case letters,
     * underscore, and numbers. It should begin with upper case letter or underscore.
     *
     * @return the value
     */
    public String getConnectionIdentifier() {
        return connectionIdentifier;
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
        sb.append("DataAssetObjectStorageDetails(");
        sb.append("super=").append(super.toString());
        sb.append("identifier=").append(String.valueOf(this.identifier));
        sb.append(", connectionIdentifier=").append(String.valueOf(this.connectionIdentifier));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataAssetObjectStorageDetails)) {
            return false;
        }

        DataAssetObjectStorageDetails other = (DataAssetObjectStorageDetails) o;
        return java.util.Objects.equals(this.identifier, other.identifier)
                && java.util.Objects.equals(this.connectionIdentifier, other.connectionIdentifier)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.identifier == null ? 43 : this.identifier.hashCode());
        result =
                (result * PRIME)
                        + (this.connectionIdentifier == null
                                ? 43
                                : this.connectionIdentifier.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
