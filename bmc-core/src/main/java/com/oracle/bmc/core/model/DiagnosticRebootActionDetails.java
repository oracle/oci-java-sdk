/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.core.model;

/**
 * Parameters for the {@code diagnosticReboot} {@link #instanceAction(InstanceActionRequest)
 * instanceAction}. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20160918")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = DiagnosticRebootActionDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "actionType")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class DiagnosticRebootActionDetails extends InstancePowerActionDetails {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Indicates whether the customer acknowledges that migrating the instance during a
         * Diagnostic Reboot permanently loses all data stored on the instance's local NVMe devices.
         *
         * <p>This option applies only to supported DenseIO VM shapes. If {@code false} or omitted,
         * the request is rejected; the instance is not rebooted or migrated, and its local NVMe
         * data remains unchanged. If {@code true}, the request proceeds only if the instance meets
         * all other migration requirements. The default value is {@code false}.
         *
         * <p>*Caution:** If migration begins, all data stored on the instance's local NVMe devices
         * is permanently lost. Back up any required data before requesting the action.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("isLocalNvmeDataLossAcknowledged")
        private Boolean isLocalNvmeDataLossAcknowledged;

        /**
         * Indicates whether the customer acknowledges that migrating the instance during a
         * Diagnostic Reboot permanently loses all data stored on the instance's local NVMe devices.
         *
         * <p>This option applies only to supported DenseIO VM shapes. If {@code false} or omitted,
         * the request is rejected; the instance is not rebooted or migrated, and its local NVMe
         * data remains unchanged. If {@code true}, the request proceeds only if the instance meets
         * all other migration requirements. The default value is {@code false}.
         *
         * <p>*Caution:** If migration begins, all data stored on the instance's local NVMe devices
         * is permanently lost. Back up any required data before requesting the action.
         *
         * @param isLocalNvmeDataLossAcknowledged the value to set
         * @return this builder
         */
        public Builder isLocalNvmeDataLossAcknowledged(Boolean isLocalNvmeDataLossAcknowledged) {
            this.isLocalNvmeDataLossAcknowledged = isLocalNvmeDataLossAcknowledged;
            this.__explicitlySet__.add("isLocalNvmeDataLossAcknowledged");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public DiagnosticRebootActionDetails build() {
            DiagnosticRebootActionDetails model =
                    new DiagnosticRebootActionDetails(this.isLocalNvmeDataLossAcknowledged);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(DiagnosticRebootActionDetails model) {
            if (model.wasPropertyExplicitlySet("isLocalNvmeDataLossAcknowledged")) {
                this.isLocalNvmeDataLossAcknowledged(model.getIsLocalNvmeDataLossAcknowledged());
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

    @Deprecated
    public DiagnosticRebootActionDetails(Boolean isLocalNvmeDataLossAcknowledged) {
        super();
        this.isLocalNvmeDataLossAcknowledged = isLocalNvmeDataLossAcknowledged;
    }

    /**
     * Indicates whether the customer acknowledges that migrating the instance during a Diagnostic
     * Reboot permanently loses all data stored on the instance's local NVMe devices.
     *
     * <p>This option applies only to supported DenseIO VM shapes. If {@code false} or omitted, the
     * request is rejected; the instance is not rebooted or migrated, and its local NVMe data
     * remains unchanged. If {@code true}, the request proceeds only if the instance meets all other
     * migration requirements. The default value is {@code false}.
     *
     * <p>*Caution:** If migration begins, all data stored on the instance's local NVMe devices is
     * permanently lost. Back up any required data before requesting the action.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("isLocalNvmeDataLossAcknowledged")
    private final Boolean isLocalNvmeDataLossAcknowledged;

    /**
     * Indicates whether the customer acknowledges that migrating the instance during a Diagnostic
     * Reboot permanently loses all data stored on the instance's local NVMe devices.
     *
     * <p>This option applies only to supported DenseIO VM shapes. If {@code false} or omitted, the
     * request is rejected; the instance is not rebooted or migrated, and its local NVMe data
     * remains unchanged. If {@code true}, the request proceeds only if the instance meets all other
     * migration requirements. The default value is {@code false}.
     *
     * <p>*Caution:** If migration begins, all data stored on the instance's local NVMe devices is
     * permanently lost. Back up any required data before requesting the action.
     *
     * @return the value
     */
    public Boolean getIsLocalNvmeDataLossAcknowledged() {
        return isLocalNvmeDataLossAcknowledged;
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
        sb.append("DiagnosticRebootActionDetails(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", isLocalNvmeDataLossAcknowledged=")
                .append(String.valueOf(this.isLocalNvmeDataLossAcknowledged));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof DiagnosticRebootActionDetails)) {
            return false;
        }

        DiagnosticRebootActionDetails other = (DiagnosticRebootActionDetails) o;
        return java.util.Objects.equals(
                        this.isLocalNvmeDataLossAcknowledged, other.isLocalNvmeDataLossAcknowledged)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result =
                (result * PRIME)
                        + (this.isLocalNvmeDataLossAcknowledged == null
                                ? 43
                                : this.isLocalNvmeDataLossAcknowledged.hashCode());
        return result;
    }
}
