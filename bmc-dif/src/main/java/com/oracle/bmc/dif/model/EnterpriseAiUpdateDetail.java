/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details to update an existing Enterprise AI hosted application instance. <br>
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
        builder = EnterpriseAiUpdateDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class EnterpriseAiUpdateDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "application",
        "project",
        "privateEndpoint",
        "vectorStore"
    })
    public EnterpriseAiUpdateDetail(
            String instanceId,
            EnterpriseAiApplicationUpdateDetail application,
            EnterpriseAiProjectUpdateDetail project,
            EnterpriseAiPrivateEndpointUpdateDetail privateEndpoint,
            EnterpriseAiVectorStoreUpdateDetail vectorStore) {
        super();
        this.instanceId = instanceId;
        this.application = application;
        this.project = project;
        this.privateEndpoint = privateEndpoint;
        this.vectorStore = vectorStore;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Instance id of the existing Enterprise AI application instance to be updated. */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Instance id of the existing Enterprise AI application instance to be updated.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("application")
        private EnterpriseAiApplicationUpdateDetail application;

        public Builder application(EnterpriseAiApplicationUpdateDetail application) {
            this.application = application;
            this.__explicitlySet__.add("application");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("project")
        private EnterpriseAiProjectUpdateDetail project;

        public Builder project(EnterpriseAiProjectUpdateDetail project) {
            this.project = project;
            this.__explicitlySet__.add("project");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("privateEndpoint")
        private EnterpriseAiPrivateEndpointUpdateDetail privateEndpoint;

        public Builder privateEndpoint(EnterpriseAiPrivateEndpointUpdateDetail privateEndpoint) {
            this.privateEndpoint = privateEndpoint;
            this.__explicitlySet__.add("privateEndpoint");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("vectorStore")
        private EnterpriseAiVectorStoreUpdateDetail vectorStore;

        public Builder vectorStore(EnterpriseAiVectorStoreUpdateDetail vectorStore) {
            this.vectorStore = vectorStore;
            this.__explicitlySet__.add("vectorStore");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public EnterpriseAiUpdateDetail build() {
            EnterpriseAiUpdateDetail model =
                    new EnterpriseAiUpdateDetail(
                            this.instanceId,
                            this.application,
                            this.project,
                            this.privateEndpoint,
                            this.vectorStore);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(EnterpriseAiUpdateDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("application")) {
                this.application(model.getApplication());
            }
            if (model.wasPropertyExplicitlySet("project")) {
                this.project(model.getProject());
            }
            if (model.wasPropertyExplicitlySet("privateEndpoint")) {
                this.privateEndpoint(model.getPrivateEndpoint());
            }
            if (model.wasPropertyExplicitlySet("vectorStore")) {
                this.vectorStore(model.getVectorStore());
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

    /** Instance id of the existing Enterprise AI application instance to be updated. */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Instance id of the existing Enterprise AI application instance to be updated.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("application")
    private final EnterpriseAiApplicationUpdateDetail application;

    public EnterpriseAiApplicationUpdateDetail getApplication() {
        return application;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("project")
    private final EnterpriseAiProjectUpdateDetail project;

    public EnterpriseAiProjectUpdateDetail getProject() {
        return project;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("privateEndpoint")
    private final EnterpriseAiPrivateEndpointUpdateDetail privateEndpoint;

    public EnterpriseAiPrivateEndpointUpdateDetail getPrivateEndpoint() {
        return privateEndpoint;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("vectorStore")
    private final EnterpriseAiVectorStoreUpdateDetail vectorStore;

    public EnterpriseAiVectorStoreUpdateDetail getVectorStore() {
        return vectorStore;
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
        sb.append("EnterpriseAiUpdateDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", application=").append(String.valueOf(this.application));
        sb.append(", project=").append(String.valueOf(this.project));
        sb.append(", privateEndpoint=").append(String.valueOf(this.privateEndpoint));
        sb.append(", vectorStore=").append(String.valueOf(this.vectorStore));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EnterpriseAiUpdateDetail)) {
            return false;
        }

        EnterpriseAiUpdateDetail other = (EnterpriseAiUpdateDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.application, other.application)
                && java.util.Objects.equals(this.project, other.project)
                && java.util.Objects.equals(this.privateEndpoint, other.privateEndpoint)
                && java.util.Objects.equals(this.vectorStore, other.vectorStore)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result = (result * PRIME) + (this.application == null ? 43 : this.application.hashCode());
        result = (result * PRIME) + (this.project == null ? 43 : this.project.hashCode());
        result =
                (result * PRIME)
                        + (this.privateEndpoint == null ? 43 : this.privateEndpoint.hashCode());
        result = (result * PRIME) + (this.vectorStore == null ? 43 : this.vectorStore.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
