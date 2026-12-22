/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details of a Helm release deployed to the OKE cluster. <br>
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
        builder = HelmReleaseDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class HelmReleaseDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"releaseName", "helmChartVersion"})
    public HelmReleaseDetails(String releaseName, String helmChartVersion) {
        super();
        this.releaseName = releaseName;
        this.helmChartVersion = helmChartVersion;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Name of the Helm release. */
        @com.fasterxml.jackson.annotation.JsonProperty("releaseName")
        private String releaseName;

        /**
         * Name of the Helm release.
         *
         * @param releaseName the value to set
         * @return this builder
         */
        public Builder releaseName(String releaseName) {
            this.releaseName = releaseName;
            this.__explicitlySet__.add("releaseName");
            return this;
        }
        /** Version of the deployed Helm chart. */
        @com.fasterxml.jackson.annotation.JsonProperty("helmChartVersion")
        private String helmChartVersion;

        /**
         * Version of the deployed Helm chart.
         *
         * @param helmChartVersion the value to set
         * @return this builder
         */
        public Builder helmChartVersion(String helmChartVersion) {
            this.helmChartVersion = helmChartVersion;
            this.__explicitlySet__.add("helmChartVersion");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public HelmReleaseDetails build() {
            HelmReleaseDetails model =
                    new HelmReleaseDetails(this.releaseName, this.helmChartVersion);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(HelmReleaseDetails model) {
            if (model.wasPropertyExplicitlySet("releaseName")) {
                this.releaseName(model.getReleaseName());
            }
            if (model.wasPropertyExplicitlySet("helmChartVersion")) {
                this.helmChartVersion(model.getHelmChartVersion());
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

    /** Name of the Helm release. */
    @com.fasterxml.jackson.annotation.JsonProperty("releaseName")
    private final String releaseName;

    /**
     * Name of the Helm release.
     *
     * @return the value
     */
    public String getReleaseName() {
        return releaseName;
    }

    /** Version of the deployed Helm chart. */
    @com.fasterxml.jackson.annotation.JsonProperty("helmChartVersion")
    private final String helmChartVersion;

    /**
     * Version of the deployed Helm chart.
     *
     * @return the value
     */
    public String getHelmChartVersion() {
        return helmChartVersion;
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
        sb.append("HelmReleaseDetails(");
        sb.append("super=").append(super.toString());
        sb.append("releaseName=").append(String.valueOf(this.releaseName));
        sb.append(", helmChartVersion=").append(String.valueOf(this.helmChartVersion));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HelmReleaseDetails)) {
            return false;
        }

        HelmReleaseDetails other = (HelmReleaseDetails) o;
        return java.util.Objects.equals(this.releaseName, other.releaseName)
                && java.util.Objects.equals(this.helmChartVersion, other.helmChartVersion)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.releaseName == null ? 43 : this.releaseName.hashCode());
        result =
                (result * PRIME)
                        + (this.helmChartVersion == null ? 43 : this.helmChartVersion.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
