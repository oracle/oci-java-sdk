/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Stack-scoped OCI Cache user definition. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = CacheUserDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CacheUserDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"instanceId", "authenticationMode", "aclString", "status"})
    public CacheUserDetail(
            String instanceId,
            CacheUserAuthenticationMode authenticationMode,
            String aclString,
            CacheUserStatus status) {
        super();
        this.instanceId = instanceId;
        this.authenticationMode = authenticationMode;
        this.aclString = aclString;
        this.status = status;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Identifier for the Cache user. It is used by Cluster difDependencies and can contain up
         * to 255 characters.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Identifier for the Cache user. It is used by Cluster difDependencies and can contain up
         * to 255 characters.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("authenticationMode")
        private CacheUserAuthenticationMode authenticationMode;

        public Builder authenticationMode(CacheUserAuthenticationMode authenticationMode) {
            this.authenticationMode = authenticationMode;
            this.__explicitlySet__.add("authenticationMode");
            return this;
        }
        /** Redis ACL rules applied to the Cache user. */
        @com.fasterxml.jackson.annotation.JsonProperty("aclString")
        private String aclString;

        /**
         * Redis ACL rules applied to the Cache user.
         *
         * @param aclString the value to set
         * @return this builder
         */
        public Builder aclString(String aclString) {
            this.aclString = aclString;
            this.__explicitlySet__.add("aclString");
            return this;
        }
        /** OCI Cache user status. */
        @com.fasterxml.jackson.annotation.JsonProperty("status")
        private CacheUserStatus status;

        /**
         * OCI Cache user status.
         *
         * @param status the value to set
         * @return this builder
         */
        public Builder status(CacheUserStatus status) {
            this.status = status;
            this.__explicitlySet__.add("status");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public CacheUserDetail build() {
            CacheUserDetail model =
                    new CacheUserDetail(
                            this.instanceId, this.authenticationMode, this.aclString, this.status);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CacheUserDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("authenticationMode")) {
                this.authenticationMode(model.getAuthenticationMode());
            }
            if (model.wasPropertyExplicitlySet("aclString")) {
                this.aclString(model.getAclString());
            }
            if (model.wasPropertyExplicitlySet("status")) {
                this.status(model.getStatus());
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
     * Identifier for the Cache user. It is used by Cluster difDependencies and can contain up to
     * 255 characters.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Identifier for the Cache user. It is used by Cluster difDependencies and can contain up to
     * 255 characters.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("authenticationMode")
    private final CacheUserAuthenticationMode authenticationMode;

    public CacheUserAuthenticationMode getAuthenticationMode() {
        return authenticationMode;
    }

    /** Redis ACL rules applied to the Cache user. */
    @com.fasterxml.jackson.annotation.JsonProperty("aclString")
    private final String aclString;

    /**
     * Redis ACL rules applied to the Cache user.
     *
     * @return the value
     */
    public String getAclString() {
        return aclString;
    }

    /** OCI Cache user status. */
    @com.fasterxml.jackson.annotation.JsonProperty("status")
    private final CacheUserStatus status;

    /**
     * OCI Cache user status.
     *
     * @return the value
     */
    public CacheUserStatus getStatus() {
        return status;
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
        sb.append("CacheUserDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", authenticationMode=").append(String.valueOf(this.authenticationMode));
        sb.append(", aclString=").append(String.valueOf(this.aclString));
        sb.append(", status=").append(String.valueOf(this.status));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CacheUserDetail)) {
            return false;
        }

        CacheUserDetail other = (CacheUserDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.authenticationMode, other.authenticationMode)
                && java.util.Objects.equals(this.aclString, other.aclString)
                && java.util.Objects.equals(this.status, other.status)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.authenticationMode == null
                                ? 43
                                : this.authenticationMode.hashCode());
        result = (result * PRIME) + (this.aclString == null ? 43 : this.aclString.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
