/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.fleetsoftwareupdate.model;

/**
 * Customer-facing release version catalog entry. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20220528")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ReleaseVersionSummary.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ReleaseVersionSummary
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "releaseVersionKey",
        "displayName",
        "majorFamily",
        "status",
        "isLatest"
    })
    public ReleaseVersionSummary(
            String releaseVersionKey,
            String displayName,
            String majorFamily,
            ReleaseVersionStatus status,
            Boolean isLatest) {
        super();
        this.releaseVersionKey = releaseVersionKey;
        this.displayName = displayName;
        this.majorFamily = majorFamily;
        this.status = status;
        this.isLatest = isLatest;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Release version key */
        @com.fasterxml.jackson.annotation.JsonProperty("releaseVersionKey")
        private String releaseVersionKey;

        /**
         * Release version key
         *
         * @param releaseVersionKey the value to set
         * @return this builder
         */
        public Builder releaseVersionKey(String releaseVersionKey) {
            this.releaseVersionKey = releaseVersionKey;
            this.__explicitlySet__.add("releaseVersionKey");
            return this;
        }
        /** Display name for the release version. */
        @com.fasterxml.jackson.annotation.JsonProperty("displayName")
        private String displayName;

        /**
         * Display name for the release version.
         *
         * @param displayName the value to set
         * @return this builder
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            this.__explicitlySet__.add("displayName");
            return this;
        }
        /** Major version family grouping (for example, EXA_OL_8). */
        @com.fasterxml.jackson.annotation.JsonProperty("majorFamily")
        private String majorFamily;

        /**
         * Major version family grouping (for example, EXA_OL_8).
         *
         * @param majorFamily the value to set
         * @return this builder
         */
        public Builder majorFamily(String majorFamily) {
            this.majorFamily = majorFamily;
            this.__explicitlySet__.add("majorFamily");
            return this;
        }
        /** Status of the release version. */
        @com.fasterxml.jackson.annotation.JsonProperty("status")
        private ReleaseVersionStatus status;

        /**
         * Status of the release version.
         *
         * @param status the value to set
         * @return this builder
         */
        public Builder status(ReleaseVersionStatus status) {
            this.status = status;
            this.__explicitlySet__.add("status");
            return this;
        }
        /** Whether this entry is the latest supported release version for the category. */
        @com.fasterxml.jackson.annotation.JsonProperty("isLatest")
        private Boolean isLatest;

        /**
         * Whether this entry is the latest supported release version for the category.
         *
         * @param isLatest the value to set
         * @return this builder
         */
        public Builder isLatest(Boolean isLatest) {
            this.isLatest = isLatest;
            this.__explicitlySet__.add("isLatest");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ReleaseVersionSummary build() {
            ReleaseVersionSummary model =
                    new ReleaseVersionSummary(
                            this.releaseVersionKey,
                            this.displayName,
                            this.majorFamily,
                            this.status,
                            this.isLatest);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ReleaseVersionSummary model) {
            if (model.wasPropertyExplicitlySet("releaseVersionKey")) {
                this.releaseVersionKey(model.getReleaseVersionKey());
            }
            if (model.wasPropertyExplicitlySet("displayName")) {
                this.displayName(model.getDisplayName());
            }
            if (model.wasPropertyExplicitlySet("majorFamily")) {
                this.majorFamily(model.getMajorFamily());
            }
            if (model.wasPropertyExplicitlySet("status")) {
                this.status(model.getStatus());
            }
            if (model.wasPropertyExplicitlySet("isLatest")) {
                this.isLatest(model.getIsLatest());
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

    /** Release version key */
    @com.fasterxml.jackson.annotation.JsonProperty("releaseVersionKey")
    private final String releaseVersionKey;

    /**
     * Release version key
     *
     * @return the value
     */
    public String getReleaseVersionKey() {
        return releaseVersionKey;
    }

    /** Display name for the release version. */
    @com.fasterxml.jackson.annotation.JsonProperty("displayName")
    private final String displayName;

    /**
     * Display name for the release version.
     *
     * @return the value
     */
    public String getDisplayName() {
        return displayName;
    }

    /** Major version family grouping (for example, EXA_OL_8). */
    @com.fasterxml.jackson.annotation.JsonProperty("majorFamily")
    private final String majorFamily;

    /**
     * Major version family grouping (for example, EXA_OL_8).
     *
     * @return the value
     */
    public String getMajorFamily() {
        return majorFamily;
    }

    /** Status of the release version. */
    @com.fasterxml.jackson.annotation.JsonProperty("status")
    private final ReleaseVersionStatus status;

    /**
     * Status of the release version.
     *
     * @return the value
     */
    public ReleaseVersionStatus getStatus() {
        return status;
    }

    /** Whether this entry is the latest supported release version for the category. */
    @com.fasterxml.jackson.annotation.JsonProperty("isLatest")
    private final Boolean isLatest;

    /**
     * Whether this entry is the latest supported release version for the category.
     *
     * @return the value
     */
    public Boolean getIsLatest() {
        return isLatest;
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
        sb.append("ReleaseVersionSummary(");
        sb.append("super=").append(super.toString());
        sb.append("releaseVersionKey=").append(String.valueOf(this.releaseVersionKey));
        sb.append(", displayName=").append(String.valueOf(this.displayName));
        sb.append(", majorFamily=").append(String.valueOf(this.majorFamily));
        sb.append(", status=").append(String.valueOf(this.status));
        sb.append(", isLatest=").append(String.valueOf(this.isLatest));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ReleaseVersionSummary)) {
            return false;
        }

        ReleaseVersionSummary other = (ReleaseVersionSummary) o;
        return java.util.Objects.equals(this.releaseVersionKey, other.releaseVersionKey)
                && java.util.Objects.equals(this.displayName, other.displayName)
                && java.util.Objects.equals(this.majorFamily, other.majorFamily)
                && java.util.Objects.equals(this.status, other.status)
                && java.util.Objects.equals(this.isLatest, other.isLatest)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.releaseVersionKey == null ? 43 : this.releaseVersionKey.hashCode());
        result = (result * PRIME) + (this.displayName == null ? 43 : this.displayName.hashCode());
        result = (result * PRIME) + (this.majorFamily == null ? 43 : this.majorFamily.hashCode());
        result = (result * PRIME) + (this.status == null ? 43 : this.status.hashCode());
        result = (result * PRIME) + (this.isLatest == null ? 43 : this.isLatest.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
