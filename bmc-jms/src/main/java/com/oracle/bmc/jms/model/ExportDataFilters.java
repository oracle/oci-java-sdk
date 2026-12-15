/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/**
 * Filters applied when exporting data <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = ExportDataFilters.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ExportDataFilters
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "javaVersions",
        "javaMajorVersions",
        "javaVendors",
        "applicationNameEqualTo",
        "applicationNameContains",
        "applicationLabels",
        "securityStatuses",
        "libraryNameEqualTo",
        "libraryNameContains",
        "vulnerabilityKeyEqualTo",
        "vulnerabilityKeyContains",
        "cvssScoreGreaterThan",
        "cvssScoreLessThan"
    })
    public ExportDataFilters(
            java.util.List<String> javaVersions,
            java.util.List<String> javaMajorVersions,
            java.util.List<String> javaVendors,
            java.util.List<String> applicationNameEqualTo,
            java.util.List<String> applicationNameContains,
            java.util.List<String> applicationLabels,
            java.util.List<JreSecurityStatus> securityStatuses,
            java.util.List<String> libraryNameEqualTo,
            java.util.List<String> libraryNameContains,
            java.util.List<String> vulnerabilityKeyEqualTo,
            java.util.List<String> vulnerabilityKeyContains,
            Float cvssScoreGreaterThan,
            Float cvssScoreLessThan) {
        super();
        this.javaVersions = javaVersions;
        this.javaMajorVersions = javaMajorVersions;
        this.javaVendors = javaVendors;
        this.applicationNameEqualTo = applicationNameEqualTo;
        this.applicationNameContains = applicationNameContains;
        this.applicationLabels = applicationLabels;
        this.securityStatuses = securityStatuses;
        this.libraryNameEqualTo = libraryNameEqualTo;
        this.libraryNameContains = libraryNameContains;
        this.vulnerabilityKeyEqualTo = vulnerabilityKeyEqualTo;
        this.vulnerabilityKeyContains = vulnerabilityKeyContains;
        this.cvssScoreGreaterThan = cvssScoreGreaterThan;
        this.cvssScoreLessThan = cvssScoreLessThan;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /** List of Java versions to filter by */
        @com.fasterxml.jackson.annotation.JsonProperty("javaVersions")
        private java.util.List<String> javaVersions;

        /**
         * List of Java versions to filter by
         *
         * @param javaVersions the value to set
         * @return this builder
         */
        public Builder javaVersions(java.util.List<String> javaVersions) {
            this.javaVersions = javaVersions;
            this.__explicitlySet__.add("javaVersions");
            return this;
        }
        /** List of Java major versions to filter by */
        @com.fasterxml.jackson.annotation.JsonProperty("javaMajorVersions")
        private java.util.List<String> javaMajorVersions;

        /**
         * List of Java major versions to filter by
         *
         * @param javaMajorVersions the value to set
         * @return this builder
         */
        public Builder javaMajorVersions(java.util.List<String> javaMajorVersions) {
            this.javaMajorVersions = javaMajorVersions;
            this.__explicitlySet__.add("javaMajorVersions");
            return this;
        }
        /** List of Java vendors to filter by */
        @com.fasterxml.jackson.annotation.JsonProperty("javaVendors")
        private java.util.List<String> javaVendors;

        /**
         * List of Java vendors to filter by
         *
         * @param javaVendors the value to set
         * @return this builder
         */
        public Builder javaVendors(java.util.List<String> javaVendors) {
            this.javaVendors = javaVendors;
            this.__explicitlySet__.add("javaVendors");
            return this;
        }
        /** List of application names to filter by exact match */
        @com.fasterxml.jackson.annotation.JsonProperty("applicationNameEqualTo")
        private java.util.List<String> applicationNameEqualTo;

        /**
         * List of application names to filter by exact match
         *
         * @param applicationNameEqualTo the value to set
         * @return this builder
         */
        public Builder applicationNameEqualTo(java.util.List<String> applicationNameEqualTo) {
            this.applicationNameEqualTo = applicationNameEqualTo;
            this.__explicitlySet__.add("applicationNameEqualTo");
            return this;
        }
        /** List of application names to filter by partial match */
        @com.fasterxml.jackson.annotation.JsonProperty("applicationNameContains")
        private java.util.List<String> applicationNameContains;

        /**
         * List of application names to filter by partial match
         *
         * @param applicationNameContains the value to set
         * @return this builder
         */
        public Builder applicationNameContains(java.util.List<String> applicationNameContains) {
            this.applicationNameContains = applicationNameContains;
            this.__explicitlySet__.add("applicationNameContains");
            return this;
        }
        /** List of application labels to filter by exact match */
        @com.fasterxml.jackson.annotation.JsonProperty("applicationLabels")
        private java.util.List<String> applicationLabels;

        /**
         * List of application labels to filter by exact match
         *
         * @param applicationLabels the value to set
         * @return this builder
         */
        public Builder applicationLabels(java.util.List<String> applicationLabels) {
            this.applicationLabels = applicationLabels;
            this.__explicitlySet__.add("applicationLabels");
            return this;
        }
        /** The security statuses of the Java Runtime */
        @com.fasterxml.jackson.annotation.JsonProperty("securityStatuses")
        private java.util.List<JreSecurityStatus> securityStatuses;

        /**
         * The security statuses of the Java Runtime
         *
         * @param securityStatuses the value to set
         * @return this builder
         */
        public Builder securityStatuses(java.util.List<JreSecurityStatus> securityStatuses) {
            this.securityStatuses = securityStatuses;
            this.__explicitlySet__.add("securityStatuses");
            return this;
        }
        /** List of library names to filter by exact match */
        @com.fasterxml.jackson.annotation.JsonProperty("libraryNameEqualTo")
        private java.util.List<String> libraryNameEqualTo;

        /**
         * List of library names to filter by exact match
         *
         * @param libraryNameEqualTo the value to set
         * @return this builder
         */
        public Builder libraryNameEqualTo(java.util.List<String> libraryNameEqualTo) {
            this.libraryNameEqualTo = libraryNameEqualTo;
            this.__explicitlySet__.add("libraryNameEqualTo");
            return this;
        }
        /** List of library names to filter by partial match */
        @com.fasterxml.jackson.annotation.JsonProperty("libraryNameContains")
        private java.util.List<String> libraryNameContains;

        /**
         * List of library names to filter by partial match
         *
         * @param libraryNameContains the value to set
         * @return this builder
         */
        public Builder libraryNameContains(java.util.List<String> libraryNameContains) {
            this.libraryNameContains = libraryNameContains;
            this.__explicitlySet__.add("libraryNameContains");
            return this;
        }
        /** List of vulnerability keys to filter by exact match */
        @com.fasterxml.jackson.annotation.JsonProperty("vulnerabilityKeyEqualTo")
        private java.util.List<String> vulnerabilityKeyEqualTo;

        /**
         * List of vulnerability keys to filter by exact match
         *
         * @param vulnerabilityKeyEqualTo the value to set
         * @return this builder
         */
        public Builder vulnerabilityKeyEqualTo(java.util.List<String> vulnerabilityKeyEqualTo) {
            this.vulnerabilityKeyEqualTo = vulnerabilityKeyEqualTo;
            this.__explicitlySet__.add("vulnerabilityKeyEqualTo");
            return this;
        }
        /** List of vulnerability keys to filter by partial match */
        @com.fasterxml.jackson.annotation.JsonProperty("vulnerabilityKeyContains")
        private java.util.List<String> vulnerabilityKeyContains;

        /**
         * List of vulnerability keys to filter by partial match
         *
         * @param vulnerabilityKeyContains the value to set
         * @return this builder
         */
        public Builder vulnerabilityKeyContains(java.util.List<String> vulnerabilityKeyContains) {
            this.vulnerabilityKeyContains = vulnerabilityKeyContains;
            this.__explicitlySet__.add("vulnerabilityKeyContains");
            return this;
        }
        /**
         * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
         * vulnerability per library.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("cvssScoreGreaterThan")
        private Float cvssScoreGreaterThan;

        /**
         * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
         * vulnerability per library.
         *
         * @param cvssScoreGreaterThan the value to set
         * @return this builder
         */
        public Builder cvssScoreGreaterThan(Float cvssScoreGreaterThan) {
            this.cvssScoreGreaterThan = cvssScoreGreaterThan;
            this.__explicitlySet__.add("cvssScoreGreaterThan");
            return this;
        }
        /**
         * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
         * vulnerability per library.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("cvssScoreLessThan")
        private Float cvssScoreLessThan;

        /**
         * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
         * vulnerability per library.
         *
         * @param cvssScoreLessThan the value to set
         * @return this builder
         */
        public Builder cvssScoreLessThan(Float cvssScoreLessThan) {
            this.cvssScoreLessThan = cvssScoreLessThan;
            this.__explicitlySet__.add("cvssScoreLessThan");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ExportDataFilters build() {
            ExportDataFilters model =
                    new ExportDataFilters(
                            this.javaVersions,
                            this.javaMajorVersions,
                            this.javaVendors,
                            this.applicationNameEqualTo,
                            this.applicationNameContains,
                            this.applicationLabels,
                            this.securityStatuses,
                            this.libraryNameEqualTo,
                            this.libraryNameContains,
                            this.vulnerabilityKeyEqualTo,
                            this.vulnerabilityKeyContains,
                            this.cvssScoreGreaterThan,
                            this.cvssScoreLessThan);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ExportDataFilters model) {
            if (model.wasPropertyExplicitlySet("javaVersions")) {
                this.javaVersions(model.getJavaVersions());
            }
            if (model.wasPropertyExplicitlySet("javaMajorVersions")) {
                this.javaMajorVersions(model.getJavaMajorVersions());
            }
            if (model.wasPropertyExplicitlySet("javaVendors")) {
                this.javaVendors(model.getJavaVendors());
            }
            if (model.wasPropertyExplicitlySet("applicationNameEqualTo")) {
                this.applicationNameEqualTo(model.getApplicationNameEqualTo());
            }
            if (model.wasPropertyExplicitlySet("applicationNameContains")) {
                this.applicationNameContains(model.getApplicationNameContains());
            }
            if (model.wasPropertyExplicitlySet("applicationLabels")) {
                this.applicationLabels(model.getApplicationLabels());
            }
            if (model.wasPropertyExplicitlySet("securityStatuses")) {
                this.securityStatuses(model.getSecurityStatuses());
            }
            if (model.wasPropertyExplicitlySet("libraryNameEqualTo")) {
                this.libraryNameEqualTo(model.getLibraryNameEqualTo());
            }
            if (model.wasPropertyExplicitlySet("libraryNameContains")) {
                this.libraryNameContains(model.getLibraryNameContains());
            }
            if (model.wasPropertyExplicitlySet("vulnerabilityKeyEqualTo")) {
                this.vulnerabilityKeyEqualTo(model.getVulnerabilityKeyEqualTo());
            }
            if (model.wasPropertyExplicitlySet("vulnerabilityKeyContains")) {
                this.vulnerabilityKeyContains(model.getVulnerabilityKeyContains());
            }
            if (model.wasPropertyExplicitlySet("cvssScoreGreaterThan")) {
                this.cvssScoreGreaterThan(model.getCvssScoreGreaterThan());
            }
            if (model.wasPropertyExplicitlySet("cvssScoreLessThan")) {
                this.cvssScoreLessThan(model.getCvssScoreLessThan());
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

    /** List of Java versions to filter by */
    @com.fasterxml.jackson.annotation.JsonProperty("javaVersions")
    private final java.util.List<String> javaVersions;

    /**
     * List of Java versions to filter by
     *
     * @return the value
     */
    public java.util.List<String> getJavaVersions() {
        return javaVersions;
    }

    /** List of Java major versions to filter by */
    @com.fasterxml.jackson.annotation.JsonProperty("javaMajorVersions")
    private final java.util.List<String> javaMajorVersions;

    /**
     * List of Java major versions to filter by
     *
     * @return the value
     */
    public java.util.List<String> getJavaMajorVersions() {
        return javaMajorVersions;
    }

    /** List of Java vendors to filter by */
    @com.fasterxml.jackson.annotation.JsonProperty("javaVendors")
    private final java.util.List<String> javaVendors;

    /**
     * List of Java vendors to filter by
     *
     * @return the value
     */
    public java.util.List<String> getJavaVendors() {
        return javaVendors;
    }

    /** List of application names to filter by exact match */
    @com.fasterxml.jackson.annotation.JsonProperty("applicationNameEqualTo")
    private final java.util.List<String> applicationNameEqualTo;

    /**
     * List of application names to filter by exact match
     *
     * @return the value
     */
    public java.util.List<String> getApplicationNameEqualTo() {
        return applicationNameEqualTo;
    }

    /** List of application names to filter by partial match */
    @com.fasterxml.jackson.annotation.JsonProperty("applicationNameContains")
    private final java.util.List<String> applicationNameContains;

    /**
     * List of application names to filter by partial match
     *
     * @return the value
     */
    public java.util.List<String> getApplicationNameContains() {
        return applicationNameContains;
    }

    /** List of application labels to filter by exact match */
    @com.fasterxml.jackson.annotation.JsonProperty("applicationLabels")
    private final java.util.List<String> applicationLabels;

    /**
     * List of application labels to filter by exact match
     *
     * @return the value
     */
    public java.util.List<String> getApplicationLabels() {
        return applicationLabels;
    }

    /** The security statuses of the Java Runtime */
    @com.fasterxml.jackson.annotation.JsonProperty("securityStatuses")
    private final java.util.List<JreSecurityStatus> securityStatuses;

    /**
     * The security statuses of the Java Runtime
     *
     * @return the value
     */
    public java.util.List<JreSecurityStatus> getSecurityStatuses() {
        return securityStatuses;
    }

    /** List of library names to filter by exact match */
    @com.fasterxml.jackson.annotation.JsonProperty("libraryNameEqualTo")
    private final java.util.List<String> libraryNameEqualTo;

    /**
     * List of library names to filter by exact match
     *
     * @return the value
     */
    public java.util.List<String> getLibraryNameEqualTo() {
        return libraryNameEqualTo;
    }

    /** List of library names to filter by partial match */
    @com.fasterxml.jackson.annotation.JsonProperty("libraryNameContains")
    private final java.util.List<String> libraryNameContains;

    /**
     * List of library names to filter by partial match
     *
     * @return the value
     */
    public java.util.List<String> getLibraryNameContains() {
        return libraryNameContains;
    }

    /** List of vulnerability keys to filter by exact match */
    @com.fasterxml.jackson.annotation.JsonProperty("vulnerabilityKeyEqualTo")
    private final java.util.List<String> vulnerabilityKeyEqualTo;

    /**
     * List of vulnerability keys to filter by exact match
     *
     * @return the value
     */
    public java.util.List<String> getVulnerabilityKeyEqualTo() {
        return vulnerabilityKeyEqualTo;
    }

    /** List of vulnerability keys to filter by partial match */
    @com.fasterxml.jackson.annotation.JsonProperty("vulnerabilityKeyContains")
    private final java.util.List<String> vulnerabilityKeyContains;

    /**
     * List of vulnerability keys to filter by partial match
     *
     * @return the value
     */
    public java.util.List<String> getVulnerabilityKeyContains() {
        return vulnerabilityKeyContains;
    }

    /**
     * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
     * vulnerability per library.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("cvssScoreGreaterThan")
    private final Float cvssScoreGreaterThan;

    /**
     * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
     * vulnerability per library.
     *
     * @return the value
     */
    public Float getCvssScoreGreaterThan() {
        return cvssScoreGreaterThan;
    }

    /**
     * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
     * vulnerability per library.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("cvssScoreLessThan")
    private final Float cvssScoreLessThan;

    /**
     * Common Vulnerability Scoring System (CVSS) Score reported by the analysis for each
     * vulnerability per library.
     *
     * @return the value
     */
    public Float getCvssScoreLessThan() {
        return cvssScoreLessThan;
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
        sb.append("ExportDataFilters(");
        sb.append("super=").append(super.toString());
        sb.append("javaVersions=").append(String.valueOf(this.javaVersions));
        sb.append(", javaMajorVersions=").append(String.valueOf(this.javaMajorVersions));
        sb.append(", javaVendors=").append(String.valueOf(this.javaVendors));
        sb.append(", applicationNameEqualTo=").append(String.valueOf(this.applicationNameEqualTo));
        sb.append(", applicationNameContains=")
                .append(String.valueOf(this.applicationNameContains));
        sb.append(", applicationLabels=").append(String.valueOf(this.applicationLabels));
        sb.append(", securityStatuses=").append(String.valueOf(this.securityStatuses));
        sb.append(", libraryNameEqualTo=").append(String.valueOf(this.libraryNameEqualTo));
        sb.append(", libraryNameContains=").append(String.valueOf(this.libraryNameContains));
        sb.append(", vulnerabilityKeyEqualTo=")
                .append(String.valueOf(this.vulnerabilityKeyEqualTo));
        sb.append(", vulnerabilityKeyContains=")
                .append(String.valueOf(this.vulnerabilityKeyContains));
        sb.append(", cvssScoreGreaterThan=").append(String.valueOf(this.cvssScoreGreaterThan));
        sb.append(", cvssScoreLessThan=").append(String.valueOf(this.cvssScoreLessThan));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ExportDataFilters)) {
            return false;
        }

        ExportDataFilters other = (ExportDataFilters) o;
        return java.util.Objects.equals(this.javaVersions, other.javaVersions)
                && java.util.Objects.equals(this.javaMajorVersions, other.javaMajorVersions)
                && java.util.Objects.equals(this.javaVendors, other.javaVendors)
                && java.util.Objects.equals(
                        this.applicationNameEqualTo, other.applicationNameEqualTo)
                && java.util.Objects.equals(
                        this.applicationNameContains, other.applicationNameContains)
                && java.util.Objects.equals(this.applicationLabels, other.applicationLabels)
                && java.util.Objects.equals(this.securityStatuses, other.securityStatuses)
                && java.util.Objects.equals(this.libraryNameEqualTo, other.libraryNameEqualTo)
                && java.util.Objects.equals(this.libraryNameContains, other.libraryNameContains)
                && java.util.Objects.equals(
                        this.vulnerabilityKeyEqualTo, other.vulnerabilityKeyEqualTo)
                && java.util.Objects.equals(
                        this.vulnerabilityKeyContains, other.vulnerabilityKeyContains)
                && java.util.Objects.equals(this.cvssScoreGreaterThan, other.cvssScoreGreaterThan)
                && java.util.Objects.equals(this.cvssScoreLessThan, other.cvssScoreLessThan)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.javaVersions == null ? 43 : this.javaVersions.hashCode());
        result =
                (result * PRIME)
                        + (this.javaMajorVersions == null ? 43 : this.javaMajorVersions.hashCode());
        result = (result * PRIME) + (this.javaVendors == null ? 43 : this.javaVendors.hashCode());
        result =
                (result * PRIME)
                        + (this.applicationNameEqualTo == null
                                ? 43
                                : this.applicationNameEqualTo.hashCode());
        result =
                (result * PRIME)
                        + (this.applicationNameContains == null
                                ? 43
                                : this.applicationNameContains.hashCode());
        result =
                (result * PRIME)
                        + (this.applicationLabels == null ? 43 : this.applicationLabels.hashCode());
        result =
                (result * PRIME)
                        + (this.securityStatuses == null ? 43 : this.securityStatuses.hashCode());
        result =
                (result * PRIME)
                        + (this.libraryNameEqualTo == null
                                ? 43
                                : this.libraryNameEqualTo.hashCode());
        result =
                (result * PRIME)
                        + (this.libraryNameContains == null
                                ? 43
                                : this.libraryNameContains.hashCode());
        result =
                (result * PRIME)
                        + (this.vulnerabilityKeyEqualTo == null
                                ? 43
                                : this.vulnerabilityKeyEqualTo.hashCode());
        result =
                (result * PRIME)
                        + (this.vulnerabilityKeyContains == null
                                ? 43
                                : this.vulnerabilityKeyContains.hashCode());
        result =
                (result * PRIME)
                        + (this.cvssScoreGreaterThan == null
                                ? 43
                                : this.cvssScoreGreaterThan.hashCode());
        result =
                (result * PRIME)
                        + (this.cvssScoreLessThan == null ? 43 : this.cvssScoreLessThan.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
