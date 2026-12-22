/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datascience.model;

/**
 * An entry which includes the user's OCID and their full public key in openssh format. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20190101")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = SshUser.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class SshUser extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"pubKey"})
    public SshUser(String pubKey) {
        super();
        this.pubKey = pubKey;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The full public key associated with the user. Must be a full public key in OpenSSH format
         */
        @com.fasterxml.jackson.annotation.JsonProperty("pubKey")
        private String pubKey;

        /**
         * The full public key associated with the user. Must be a full public key in OpenSSH format
         *
         * @param pubKey the value to set
         * @return this builder
         */
        public Builder pubKey(String pubKey) {
            this.pubKey = pubKey;
            this.__explicitlySet__.add("pubKey");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public SshUser build() {
            SshUser model = new SshUser(this.pubKey);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(SshUser model) {
            if (model.wasPropertyExplicitlySet("pubKey")) {
                this.pubKey(model.getPubKey());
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

    /** The full public key associated with the user. Must be a full public key in OpenSSH format */
    @com.fasterxml.jackson.annotation.JsonProperty("pubKey")
    private final String pubKey;

    /**
     * The full public key associated with the user. Must be a full public key in OpenSSH format
     *
     * @return the value
     */
    public String getPubKey() {
        return pubKey;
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
        sb.append("SshUser(");
        sb.append("super=").append(super.toString());
        sb.append("pubKey=").append(String.valueOf(this.pubKey));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SshUser)) {
            return false;
        }

        SshUser other = (SshUser) o;
        return java.util.Objects.equals(this.pubKey, other.pubKey) && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.pubKey == null ? 43 : this.pubKey.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
