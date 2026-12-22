/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Parameter update details for a DataIntegration task schedule. <br>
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
        builder = DataIntegrationUpdateTaskScheduleParamDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DataIntegrationUpdateTaskScheduleParamDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"paramName", "paramValue", "difDependency"})
    public DataIntegrationUpdateTaskScheduleParamDetail(
            String paramName, String paramValue, DifDependencyDetails difDependency) {
        super();
        this.paramName = paramName;
        this.paramValue = paramValue;
        this.difDependency = difDependency;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Parameter name. P_APPLICATIONID is reserved for a DataFlow application OCID. */
        @com.fasterxml.jackson.annotation.JsonProperty("paramName")
        private String paramName;

        /**
         * Parameter name. P_APPLICATIONID is reserved for a DataFlow application OCID.
         *
         * @param paramName the value to set
         * @return this builder
         */
        public Builder paramName(String paramName) {
            this.paramName = paramName;
            this.__explicitlySet__.add("paramName");
            return this;
        }
        /**
         * Parameter value. Required when difDependency is not provided. Omit it when difDependency
         * is provided.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("paramValue")
        private String paramValue;

        /**
         * Parameter value. Required when difDependency is not provided. Omit it when difDependency
         * is provided.
         *
         * @param paramValue the value to set
         * @return this builder
         */
        public Builder paramValue(String paramValue) {
            this.paramValue = paramValue;
            this.__explicitlySet__.add("paramValue");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("difDependency")
        private DifDependencyDetails difDependency;

        public Builder difDependency(DifDependencyDetails difDependency) {
            this.difDependency = difDependency;
            this.__explicitlySet__.add("difDependency");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DataIntegrationUpdateTaskScheduleParamDetail build() {
            DataIntegrationUpdateTaskScheduleParamDetail model =
                    new DataIntegrationUpdateTaskScheduleParamDetail(
                            this.paramName, this.paramValue, this.difDependency);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DataIntegrationUpdateTaskScheduleParamDetail model) {
            if (model.wasPropertyExplicitlySet("paramName")) {
                this.paramName(model.getParamName());
            }
            if (model.wasPropertyExplicitlySet("paramValue")) {
                this.paramValue(model.getParamValue());
            }
            if (model.wasPropertyExplicitlySet("difDependency")) {
                this.difDependency(model.getDifDependency());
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

    /** Parameter name. P_APPLICATIONID is reserved for a DataFlow application OCID. */
    @com.fasterxml.jackson.annotation.JsonProperty("paramName")
    private final String paramName;

    /**
     * Parameter name. P_APPLICATIONID is reserved for a DataFlow application OCID.
     *
     * @return the value
     */
    public String getParamName() {
        return paramName;
    }

    /**
     * Parameter value. Required when difDependency is not provided. Omit it when difDependency is
     * provided.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("paramValue")
    private final String paramValue;

    /**
     * Parameter value. Required when difDependency is not provided. Omit it when difDependency is
     * provided.
     *
     * @return the value
     */
    public String getParamValue() {
        return paramValue;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("difDependency")
    private final DifDependencyDetails difDependency;

    public DifDependencyDetails getDifDependency() {
        return difDependency;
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
        sb.append("DataIntegrationUpdateTaskScheduleParamDetail(");
        sb.append("super=").append(super.toString());
        sb.append("paramName=").append(String.valueOf(this.paramName));
        sb.append(", paramValue=").append(String.valueOf(this.paramValue));
        sb.append(", difDependency=").append(String.valueOf(this.difDependency));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DataIntegrationUpdateTaskScheduleParamDetail)) {
            return false;
        }

        DataIntegrationUpdateTaskScheduleParamDetail other =
                (DataIntegrationUpdateTaskScheduleParamDetail) o;
        return java.util.Objects.equals(this.paramName, other.paramName)
                && java.util.Objects.equals(this.paramValue, other.paramValue)
                && java.util.Objects.equals(this.difDependency, other.difDependency)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.paramName == null ? 43 : this.paramName.hashCode());
        result = (result * PRIME) + (this.paramValue == null ? 43 : this.paramValue.hashCode());
        result =
                (result * PRIME)
                        + (this.difDependency == null ? 43 : this.difDependency.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
