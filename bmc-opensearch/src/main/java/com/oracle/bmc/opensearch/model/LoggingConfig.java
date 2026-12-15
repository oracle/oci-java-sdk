/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.opensearch.model;

/**
 * Specifies logging configuration for the given cluster or pipeline <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20180828")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = LoggingConfig.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class LoggingConfig extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"openSearchLoggingConfig"})
    public LoggingConfig(java.util.List<OpenSearchLoggingConfig> openSearchLoggingConfig) {
        super();
        this.openSearchLoggingConfig = openSearchLoggingConfig;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Specifies configured sink clusters for logs */
        @com.fasterxml.jackson.annotation.JsonProperty("openSearchLoggingConfig")
        private java.util.List<OpenSearchLoggingConfig> openSearchLoggingConfig;

        /**
         * Specifies configured sink clusters for logs
         *
         * @param openSearchLoggingConfig the value to set
         * @return this builder
         */
        public Builder openSearchLoggingConfig(
                java.util.List<OpenSearchLoggingConfig> openSearchLoggingConfig) {
            this.openSearchLoggingConfig = openSearchLoggingConfig;
            this.__explicitlySet__.add("openSearchLoggingConfig");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public LoggingConfig build() {
            LoggingConfig model = new LoggingConfig(this.openSearchLoggingConfig);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(LoggingConfig model) {
            if (model.wasPropertyExplicitlySet("openSearchLoggingConfig")) {
                this.openSearchLoggingConfig(model.getOpenSearchLoggingConfig());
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

    /** Specifies configured sink clusters for logs */
    @com.fasterxml.jackson.annotation.JsonProperty("openSearchLoggingConfig")
    private final java.util.List<OpenSearchLoggingConfig> openSearchLoggingConfig;

    /**
     * Specifies configured sink clusters for logs
     *
     * @return the value
     */
    public java.util.List<OpenSearchLoggingConfig> getOpenSearchLoggingConfig() {
        return openSearchLoggingConfig;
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
        sb.append("LoggingConfig(");
        sb.append("super=").append(super.toString());
        sb.append("openSearchLoggingConfig=").append(String.valueOf(this.openSearchLoggingConfig));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LoggingConfig)) {
            return false;
        }

        LoggingConfig other = (LoggingConfig) o;
        return java.util.Objects.equals(this.openSearchLoggingConfig, other.openSearchLoggingConfig)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.openSearchLoggingConfig == null
                                ? 43
                                : this.openSearchLoggingConfig.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
