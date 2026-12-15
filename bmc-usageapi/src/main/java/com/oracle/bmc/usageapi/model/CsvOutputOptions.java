/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.usageapi.model;

/**
 * Optional settings that apply when outputFileFormat is CSV. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20200107")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(builder = CsvOutputOptions.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class CsvOutputOptions
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"shouldSplitFiles", "rowCount"})
    public CsvOutputOptions(Boolean shouldSplitFiles, Integer rowCount) {
        super();
        this.shouldSplitFiles = shouldSplitFiles;
        this.rowCount = rowCount;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** Whether the CSV output is split into multiple files. */
        @com.fasterxml.jackson.annotation.JsonProperty("shouldSplitFiles")
        private Boolean shouldSplitFiles;

        /**
         * Whether the CSV output is split into multiple files.
         *
         * @param shouldSplitFiles the value to set
         * @return this builder
         */
        public Builder shouldSplitFiles(Boolean shouldSplitFiles) {
            this.shouldSplitFiles = shouldSplitFiles;
            this.__explicitlySet__.add("shouldSplitFiles");
            return this;
        }
        /** Maximum data rows per CSV file. Required when shouldSplitFiles is true. */
        @com.fasterxml.jackson.annotation.JsonProperty("rowCount")
        private Integer rowCount;

        /**
         * Maximum data rows per CSV file. Required when shouldSplitFiles is true.
         *
         * @param rowCount the value to set
         * @return this builder
         */
        public Builder rowCount(Integer rowCount) {
            this.rowCount = rowCount;
            this.__explicitlySet__.add("rowCount");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public CsvOutputOptions build() {
            CsvOutputOptions model = new CsvOutputOptions(this.shouldSplitFiles, this.rowCount);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(CsvOutputOptions model) {
            if (model.wasPropertyExplicitlySet("shouldSplitFiles")) {
                this.shouldSplitFiles(model.getShouldSplitFiles());
            }
            if (model.wasPropertyExplicitlySet("rowCount")) {
                this.rowCount(model.getRowCount());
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

    /** Whether the CSV output is split into multiple files. */
    @com.fasterxml.jackson.annotation.JsonProperty("shouldSplitFiles")
    private final Boolean shouldSplitFiles;

    /**
     * Whether the CSV output is split into multiple files.
     *
     * @return the value
     */
    public Boolean getShouldSplitFiles() {
        return shouldSplitFiles;
    }

    /** Maximum data rows per CSV file. Required when shouldSplitFiles is true. */
    @com.fasterxml.jackson.annotation.JsonProperty("rowCount")
    private final Integer rowCount;

    /**
     * Maximum data rows per CSV file. Required when shouldSplitFiles is true.
     *
     * @return the value
     */
    public Integer getRowCount() {
        return rowCount;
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
        sb.append("CsvOutputOptions(");
        sb.append("super=").append(super.toString());
        sb.append("shouldSplitFiles=").append(String.valueOf(this.shouldSplitFiles));
        sb.append(", rowCount=").append(String.valueOf(this.rowCount));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CsvOutputOptions)) {
            return false;
        }

        CsvOutputOptions other = (CsvOutputOptions) o;
        return java.util.Objects.equals(this.shouldSplitFiles, other.shouldSplitFiles)
                && java.util.Objects.equals(this.rowCount, other.rowCount)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result =
                (result * PRIME)
                        + (this.shouldSplitFiles == null ? 43 : this.shouldSplitFiles.hashCode());
        result = (result * PRIME) + (this.rowCount == null ? 43 : this.rowCount.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
