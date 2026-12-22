/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * OCI Cache service details to update. <br>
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
        builder = CacheServiceUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CacheServiceUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"clusters", "users"})
    public CacheServiceUpdateDetail(
            java.util.List<CacheClusterUpdateDetail> clusters,
            java.util.List<CacheUserUpdateDetail> users) {
        super();
        this.clusters = clusters;
        this.users = users;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** OCI Cache Cluster updates. */
        @com.fasterxml.jackson.annotation.JsonProperty("clusters")
        private java.util.List<CacheClusterUpdateDetail> clusters;

        /**
         * OCI Cache Cluster updates.
         *
         * @param clusters the value to set
         * @return this builder
         */
        public Builder clusters(java.util.List<CacheClusterUpdateDetail> clusters) {
            this.clusters = clusters;
            this.__explicitlySet__.add("clusters");
            return this;
        }
        /** OCI Cache user updates or new user definitions. */
        @com.fasterxml.jackson.annotation.JsonProperty("users")
        private java.util.List<CacheUserUpdateDetail> users;

        /**
         * OCI Cache user updates or new user definitions.
         *
         * @param users the value to set
         * @return this builder
         */
        public Builder users(java.util.List<CacheUserUpdateDetail> users) {
            this.users = users;
            this.__explicitlySet__.add("users");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public CacheServiceUpdateDetail build() {
            CacheServiceUpdateDetail model =
                    new CacheServiceUpdateDetail(this.clusters, this.users);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CacheServiceUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("clusters")) {
                this.clusters(model.getClusters());
            }
            if (model.wasPropertyExplicitlySet("users")) {
                this.users(model.getUsers());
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

    /** OCI Cache Cluster updates. */
    @com.fasterxml.jackson.annotation.JsonProperty("clusters")
    private final java.util.List<CacheClusterUpdateDetail> clusters;

    /**
     * OCI Cache Cluster updates.
     *
     * @return the value
     */
    public java.util.List<CacheClusterUpdateDetail> getClusters() {
        return clusters;
    }

    /** OCI Cache user updates or new user definitions. */
    @com.fasterxml.jackson.annotation.JsonProperty("users")
    private final java.util.List<CacheUserUpdateDetail> users;

    /**
     * OCI Cache user updates or new user definitions.
     *
     * @return the value
     */
    public java.util.List<CacheUserUpdateDetail> getUsers() {
        return users;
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
        sb.append("CacheServiceUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("clusters=").append(String.valueOf(this.clusters));
        sb.append(", users=").append(String.valueOf(this.users));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CacheServiceUpdateDetail)) {
            return false;
        }

        CacheServiceUpdateDetail other = (CacheServiceUpdateDetail) o;
        return java.util.Objects.equals(this.clusters, other.clusters)
                && java.util.Objects.equals(this.users, other.users)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.clusters == null ? 43 : this.clusters.hashCode());
        result = (result * PRIME) + (this.users == null ? 43 : this.users.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
