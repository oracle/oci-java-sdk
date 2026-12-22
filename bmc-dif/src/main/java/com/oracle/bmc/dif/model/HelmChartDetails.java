/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Helm chart release details for an OKE create or delete operation. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = HelmChartDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class HelmChartDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"releaseName", "imageUrl"})
    public HelmChartDetails(String releaseName, String imageUrl) {
        super();
        this.releaseName = releaseName;
        this.imageUrl = imageUrl;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Helm release name. This value must be unique within the containing helmChartDetails list
         * and is used to match componentValueOverrides.componentName.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("releaseName")
        private String releaseName;

        /**
         * Helm release name. This value must be unique within the containing helmChartDetails list
         * and is used to match componentValueOverrides.componentName.
         *
         * @param releaseName the value to set
         * @return this builder
         */
        public Builder releaseName(String releaseName) {
            this.releaseName = releaseName;
            this.__explicitlySet__.add("releaseName");
            return this;
        }
        /**
         * Version-pinned Oracle Cloud Infrastructure Registry Helm chart reference. This field is
         * required when the containing OKE artifact action is CREATE. The URI scheme prefix is
         * optional. The reference must include an explicit version tag, for example
         * oci://phx.ocir.io/namespace/repository/chart:2026.06.0-develop-49.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("imageUrl")
        private String imageUrl;

        /**
         * Version-pinned Oracle Cloud Infrastructure Registry Helm chart reference. This field is
         * required when the containing OKE artifact action is CREATE. The URI scheme prefix is
         * optional. The reference must include an explicit version tag, for example
         * oci://phx.ocir.io/namespace/repository/chart:2026.06.0-develop-49.
         *
         * @param imageUrl the value to set
         * @return this builder
         */
        public Builder imageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            this.__explicitlySet__.add("imageUrl");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public HelmChartDetails build() {
            HelmChartDetails model = new HelmChartDetails(this.releaseName, this.imageUrl);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(HelmChartDetails model) {
            if (model.wasPropertyExplicitlySet("releaseName")) {
                this.releaseName(model.getReleaseName());
            }
            if (model.wasPropertyExplicitlySet("imageUrl")) {
                this.imageUrl(model.getImageUrl());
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
     * Helm release name. This value must be unique within the containing helmChartDetails list and
     * is used to match componentValueOverrides.componentName.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("releaseName")
    private final String releaseName;

    /**
     * Helm release name. This value must be unique within the containing helmChartDetails list and
     * is used to match componentValueOverrides.componentName.
     *
     * @return the value
     */
    public String getReleaseName() {
        return releaseName;
    }

    /**
     * Version-pinned Oracle Cloud Infrastructure Registry Helm chart reference. This field is
     * required when the containing OKE artifact action is CREATE. The URI scheme prefix is
     * optional. The reference must include an explicit version tag, for example
     * oci://phx.ocir.io/namespace/repository/chart:2026.06.0-develop-49.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("imageUrl")
    private final String imageUrl;

    /**
     * Version-pinned Oracle Cloud Infrastructure Registry Helm chart reference. This field is
     * required when the containing OKE artifact action is CREATE. The URI scheme prefix is
     * optional. The reference must include an explicit version tag, for example
     * oci://phx.ocir.io/namespace/repository/chart:2026.06.0-develop-49.
     *
     * @return the value
     */
    public String getImageUrl() {
        return imageUrl;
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
        sb.append("HelmChartDetails(");
        sb.append("super=").append(super.toString());
        sb.append("releaseName=").append(String.valueOf(this.releaseName));
        sb.append(", imageUrl=").append(String.valueOf(this.imageUrl));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HelmChartDetails)) {
            return false;
        }

        HelmChartDetails other = (HelmChartDetails) o;
        return java.util.Objects.equals(this.releaseName, other.releaseName)
                && java.util.Objects.equals(this.imageUrl, other.imageUrl)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.releaseName == null ? 43 : this.releaseName.hashCode());
        result = (result * PRIME) + (this.imageUrl == null ? 43 : this.imageUrl.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
