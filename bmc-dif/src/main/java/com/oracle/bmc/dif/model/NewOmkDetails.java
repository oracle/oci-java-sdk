/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details used to create a new OMK cluster namespace. When this object is provided,
 * clusterNamespaceId, clusterId, and namespaceName are not required. <br>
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
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = NewOmkDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class NewOmkDetails extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "clusterNamespaceProfileVersionId",
        "namespaceAnnotations",
        "namespaceLabels"
    })
    public NewOmkDetails(
            String clusterNamespaceProfileVersionId,
            java.util.List<OmkNamespaceKeyValue> namespaceAnnotations,
            java.util.List<OmkNamespaceKeyValue> namespaceLabels) {
        super();
        this.clusterNamespaceProfileVersionId = clusterNamespaceProfileVersionId;
        this.namespaceAnnotations = namespaceAnnotations;
        this.namespaceLabels = namespaceLabels;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * OCID of the cluster namespace profile version to use for creating the OMK cluster
         * namespace.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("clusterNamespaceProfileVersionId")
        private String clusterNamespaceProfileVersionId;

        /**
         * OCID of the cluster namespace profile version to use for creating the OMK cluster
         * namespace.
         *
         * @param clusterNamespaceProfileVersionId the value to set
         * @return this builder
         */
        public Builder clusterNamespaceProfileVersionId(String clusterNamespaceProfileVersionId) {
            this.clusterNamespaceProfileVersionId = clusterNamespaceProfileVersionId;
            this.__explicitlySet__.add("clusterNamespaceProfileVersionId");
            return this;
        }
        /**
         * Namespace annotations to apply when creating the OMK cluster namespace. Annotation keys
         * must be unique.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("namespaceAnnotations")
        private java.util.List<OmkNamespaceKeyValue> namespaceAnnotations;

        /**
         * Namespace annotations to apply when creating the OMK cluster namespace. Annotation keys
         * must be unique.
         *
         * @param namespaceAnnotations the value to set
         * @return this builder
         */
        public Builder namespaceAnnotations(
                java.util.List<OmkNamespaceKeyValue> namespaceAnnotations) {
            this.namespaceAnnotations = namespaceAnnotations;
            this.__explicitlySet__.add("namespaceAnnotations");
            return this;
        }
        /**
         * Namespace labels to apply when creating the OMK cluster namespace. Label keys must be
         * unique.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("namespaceLabels")
        private java.util.List<OmkNamespaceKeyValue> namespaceLabels;

        /**
         * Namespace labels to apply when creating the OMK cluster namespace. Label keys must be
         * unique.
         *
         * @param namespaceLabels the value to set
         * @return this builder
         */
        public Builder namespaceLabels(java.util.List<OmkNamespaceKeyValue> namespaceLabels) {
            this.namespaceLabels = namespaceLabels;
            this.__explicitlySet__.add("namespaceLabels");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public NewOmkDetails build() {
            NewOmkDetails model =
                    new NewOmkDetails(
                            this.clusterNamespaceProfileVersionId,
                            this.namespaceAnnotations,
                            this.namespaceLabels);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NewOmkDetails model) {
            if (model.wasPropertyExplicitlySet("clusterNamespaceProfileVersionId")) {
                this.clusterNamespaceProfileVersionId(model.getClusterNamespaceProfileVersionId());
            }
            if (model.wasPropertyExplicitlySet("namespaceAnnotations")) {
                this.namespaceAnnotations(model.getNamespaceAnnotations());
            }
            if (model.wasPropertyExplicitlySet("namespaceLabels")) {
                this.namespaceLabels(model.getNamespaceLabels());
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
     * OCID of the cluster namespace profile version to use for creating the OMK cluster namespace.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("clusterNamespaceProfileVersionId")
    private final String clusterNamespaceProfileVersionId;

    /**
     * OCID of the cluster namespace profile version to use for creating the OMK cluster namespace.
     *
     * @return the value
     */
    public String getClusterNamespaceProfileVersionId() {
        return clusterNamespaceProfileVersionId;
    }

    /**
     * Namespace annotations to apply when creating the OMK cluster namespace. Annotation keys must
     * be unique.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("namespaceAnnotations")
    private final java.util.List<OmkNamespaceKeyValue> namespaceAnnotations;

    /**
     * Namespace annotations to apply when creating the OMK cluster namespace. Annotation keys must
     * be unique.
     *
     * @return the value
     */
    public java.util.List<OmkNamespaceKeyValue> getNamespaceAnnotations() {
        return namespaceAnnotations;
    }

    /**
     * Namespace labels to apply when creating the OMK cluster namespace. Label keys must be unique.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("namespaceLabels")
    private final java.util.List<OmkNamespaceKeyValue> namespaceLabels;

    /**
     * Namespace labels to apply when creating the OMK cluster namespace. Label keys must be unique.
     *
     * @return the value
     */
    public java.util.List<OmkNamespaceKeyValue> getNamespaceLabels() {
        return namespaceLabels;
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
        sb.append("NewOmkDetails(");
        sb.append("super=").append(super.toString());
        sb.append("clusterNamespaceProfileVersionId=")
                .append(String.valueOf(this.clusterNamespaceProfileVersionId));
        sb.append(", namespaceAnnotations=").append(String.valueOf(this.namespaceAnnotations));
        sb.append(", namespaceLabels=").append(String.valueOf(this.namespaceLabels));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NewOmkDetails)) {
            return false;
        }

        NewOmkDetails other = (NewOmkDetails) o;
        return java.util.Objects.equals(
                        this.clusterNamespaceProfileVersionId,
                        other.clusterNamespaceProfileVersionId)
                && java.util.Objects.equals(this.namespaceAnnotations, other.namespaceAnnotations)
                && java.util.Objects.equals(this.namespaceLabels, other.namespaceLabels)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.clusterNamespaceProfileVersionId == null
                                ? 43
                                : this.clusterNamespaceProfileVersionId.hashCode());
        result =
                (result * PRIME)
                        + (this.namespaceAnnotations == null
                                ? 43
                                : this.namespaceAnnotations.hashCode());
        result =
                (result * PRIME)
                        + (this.namespaceLabels == null ? 43 : this.namespaceLabels.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
