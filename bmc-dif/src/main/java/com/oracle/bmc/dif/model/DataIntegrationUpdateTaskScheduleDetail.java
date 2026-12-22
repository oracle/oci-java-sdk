/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Update details for a task schedule in an imported DataIntegration application. <br>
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
        builder = DataIntegrationUpdateTaskScheduleDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataIntegrationUpdateTaskScheduleDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"identifier", "taskScheduleIdentifier", "params"})
    public DataIntegrationUpdateTaskScheduleDetail(
            String identifier,
            String taskScheduleIdentifier,
            java.util.List<DataIntegrationUpdateTaskScheduleParamDetail> params) {
        super();
        this.identifier = identifier;
        this.taskScheduleIdentifier = taskScheduleIdentifier;
        this.params = params;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** DataIntegration application identifier. */
        @com.fasterxml.jackson.annotation.JsonProperty("identifier")
        private String identifier;

        /**
         * DataIntegration application identifier.
         *
         * @param identifier the value to set
         * @return this builder
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            this.__explicitlySet__.add("identifier");
            return this;
        }
        /** DataIntegration task schedule identifier. */
        @com.fasterxml.jackson.annotation.JsonProperty("taskScheduleIdentifier")
        private String taskScheduleIdentifier;

        /**
         * DataIntegration task schedule identifier.
         *
         * @param taskScheduleIdentifier the value to set
         * @return this builder
         */
        public Builder taskScheduleIdentifier(String taskScheduleIdentifier) {
            this.taskScheduleIdentifier = taskScheduleIdentifier;
            this.__explicitlySet__.add("taskScheduleIdentifier");
            return this;
        }
        /** Parameters to update in the DataIntegration task schedule. */
        @com.fasterxml.jackson.annotation.JsonProperty("params")
        private java.util.List<DataIntegrationUpdateTaskScheduleParamDetail> params;

        /**
         * Parameters to update in the DataIntegration task schedule.
         *
         * @param params the value to set
         * @return this builder
         */
        public Builder params(java.util.List<DataIntegrationUpdateTaskScheduleParamDetail> params) {
            this.params = params;
            this.__explicitlySet__.add("params");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataIntegrationUpdateTaskScheduleDetail build() {
            DataIntegrationUpdateTaskScheduleDetail model =
                    new DataIntegrationUpdateTaskScheduleDetail(
                            this.identifier, this.taskScheduleIdentifier, this.params);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataIntegrationUpdateTaskScheduleDetail model) {
            if (model.wasPropertyExplicitlySet("identifier")) {
                this.identifier(model.getIdentifier());
            }
            if (model.wasPropertyExplicitlySet("taskScheduleIdentifier")) {
                this.taskScheduleIdentifier(model.getTaskScheduleIdentifier());
            }
            if (model.wasPropertyExplicitlySet("params")) {
                this.params(model.getParams());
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

    /** DataIntegration application identifier. */
    @com.fasterxml.jackson.annotation.JsonProperty("identifier")
    private final String identifier;

    /**
     * DataIntegration application identifier.
     *
     * @return the value
     */
    public String getIdentifier() {
        return identifier;
    }

    /** DataIntegration task schedule identifier. */
    @com.fasterxml.jackson.annotation.JsonProperty("taskScheduleIdentifier")
    private final String taskScheduleIdentifier;

    /**
     * DataIntegration task schedule identifier.
     *
     * @return the value
     */
    public String getTaskScheduleIdentifier() {
        return taskScheduleIdentifier;
    }

    /** Parameters to update in the DataIntegration task schedule. */
    @com.fasterxml.jackson.annotation.JsonProperty("params")
    private final java.util.List<DataIntegrationUpdateTaskScheduleParamDetail> params;

    /**
     * Parameters to update in the DataIntegration task schedule.
     *
     * @return the value
     */
    public java.util.List<DataIntegrationUpdateTaskScheduleParamDetail> getParams() {
        return params;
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
        sb.append("DataIntegrationUpdateTaskScheduleDetail(");
        sb.append("super=").append(super.toString());
        sb.append("identifier=").append(String.valueOf(this.identifier));
        sb.append(", taskScheduleIdentifier=").append(String.valueOf(this.taskScheduleIdentifier));
        sb.append(", params=").append(String.valueOf(this.params));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataIntegrationUpdateTaskScheduleDetail)) {
            return false;
        }

        DataIntegrationUpdateTaskScheduleDetail other = (DataIntegrationUpdateTaskScheduleDetail) o;
        return java.util.Objects.equals(this.identifier, other.identifier)
                && java.util.Objects.equals(
                        this.taskScheduleIdentifier, other.taskScheduleIdentifier)
                && java.util.Objects.equals(this.params, other.params)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.identifier == null ? 43 : this.identifier.hashCode());
        result =
                (result * PRIME)
                        + (this.taskScheduleIdentifier == null
                                ? 43
                                : this.taskScheduleIdentifier.hashCode());
        result = (result * PRIME) + (this.params == null ? 43 : this.params.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
