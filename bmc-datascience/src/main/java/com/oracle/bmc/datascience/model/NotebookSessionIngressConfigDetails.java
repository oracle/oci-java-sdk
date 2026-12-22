/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datascience.model;

/**
 * Notebook Session Ingress configuration details. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20190101")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = NotebookSessionIngressConfigDetails.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class NotebookSessionIngressConfigDetails
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({"portMappings", "sshUsers"})
    public NotebookSessionIngressConfigDetails(
            java.util.List<PortMapping> portMappings, java.util.List<SshUser> sshUsers) {
        super();
        this.portMappings = portMappings;
        this.sshUsers = sshUsers;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * This is a collection of port mapping pairs, where the route represents a URI path prefix,
         * and the port specifies the corresponding port. For example, a PortMapping entity like, {
         * "route": "/exampleRoute", "port": 9999 } If a customer attempts to access
         * /exampleRoute/{xyz}, the traffic will be routed to port 9999, equivalent to request
         * host:9999/{xyz}. Constraints: Key: Must be a valid URI path and cannot exceed 128
         * characters in length. Value: Must be within the valid port range. Maximum accepted
         * key-value pairs is 5.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("portMappings")
        private java.util.List<PortMapping> portMappings;

        /**
         * This is a collection of port mapping pairs, where the route represents a URI path prefix,
         * and the port specifies the corresponding port. For example, a PortMapping entity like, {
         * "route": "/exampleRoute", "port": 9999 } If a customer attempts to access
         * /exampleRoute/{xyz}, the traffic will be routed to port 9999, equivalent to request
         * host:9999/{xyz}. Constraints: Key: Must be a valid URI path and cannot exceed 128
         * characters in length. Value: Must be within the valid port range. Maximum accepted
         * key-value pairs is 5.
         *
         * @param portMappings the value to set
         * @return this builder
         */
        public Builder portMappings(java.util.List<PortMapping> portMappings) {
            this.portMappings = portMappings;
            this.__explicitlySet__.add("portMappings");
            return this;
        }
        /**
         * This is a list of SSH users allowed to access the Notebook session. Each entry includes
         * the user's OCID and their full public key in OpenSSH format. For example, an object like,
         * { "userId": "ocid1.user.oc1..exampleuniqueID", "pubKey": "ssh-rsa AAAAB3NzaC1yc2EA...==
         * user"} Constraints: - userId: Must be a string of a valid user ocid. - pubKey : Must be a
         * full public key in OpenSSH format - userTenancy: Optional value supplied if the user
         * belongs to a tenancy other than the notebook. Must be a string of a valid tenancy ocid. -
         * Maximum accepted entities is 10.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("sshUsers")
        private java.util.List<SshUser> sshUsers;

        /**
         * This is a list of SSH users allowed to access the Notebook session. Each entry includes
         * the user's OCID and their full public key in OpenSSH format. For example, an object like,
         * { "userId": "ocid1.user.oc1..exampleuniqueID", "pubKey": "ssh-rsa AAAAB3NzaC1yc2EA...==
         * user"} Constraints: - userId: Must be a string of a valid user ocid. - pubKey : Must be a
         * full public key in OpenSSH format - userTenancy: Optional value supplied if the user
         * belongs to a tenancy other than the notebook. Must be a string of a valid tenancy ocid. -
         * Maximum accepted entities is 10.
         *
         * @param sshUsers the value to set
         * @return this builder
         */
        public Builder sshUsers(java.util.List<SshUser> sshUsers) {
            this.sshUsers = sshUsers;
            this.__explicitlySet__.add("sshUsers");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public NotebookSessionIngressConfigDetails build() {
            NotebookSessionIngressConfigDetails model =
                    new NotebookSessionIngressConfigDetails(this.portMappings, this.sshUsers);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(NotebookSessionIngressConfigDetails model) {
            if (model.wasPropertyExplicitlySet("portMappings")) {
                this.portMappings(model.getPortMappings());
            }
            if (model.wasPropertyExplicitlySet("sshUsers")) {
                this.sshUsers(model.getSshUsers());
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
     * This is a collection of port mapping pairs, where the route represents a URI path prefix, and
     * the port specifies the corresponding port. For example, a PortMapping entity like, { "route":
     * "/exampleRoute", "port": 9999 } If a customer attempts to access /exampleRoute/{xyz}, the
     * traffic will be routed to port 9999, equivalent to request host:9999/{xyz}. Constraints: Key:
     * Must be a valid URI path and cannot exceed 128 characters in length. Value: Must be within
     * the valid port range. Maximum accepted key-value pairs is 5.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("portMappings")
    private final java.util.List<PortMapping> portMappings;

    /**
     * This is a collection of port mapping pairs, where the route represents a URI path prefix, and
     * the port specifies the corresponding port. For example, a PortMapping entity like, { "route":
     * "/exampleRoute", "port": 9999 } If a customer attempts to access /exampleRoute/{xyz}, the
     * traffic will be routed to port 9999, equivalent to request host:9999/{xyz}. Constraints: Key:
     * Must be a valid URI path and cannot exceed 128 characters in length. Value: Must be within
     * the valid port range. Maximum accepted key-value pairs is 5.
     *
     * @return the value
     */
    public java.util.List<PortMapping> getPortMappings() {
        return portMappings;
    }

    /**
     * This is a list of SSH users allowed to access the Notebook session. Each entry includes the
     * user's OCID and their full public key in OpenSSH format. For example, an object like, {
     * "userId": "ocid1.user.oc1..exampleuniqueID", "pubKey": "ssh-rsa AAAAB3NzaC1yc2EA...== user"}
     * Constraints: - userId: Must be a string of a valid user ocid. - pubKey : Must be a full
     * public key in OpenSSH format - userTenancy: Optional value supplied if the user belongs to a
     * tenancy other than the notebook. Must be a string of a valid tenancy ocid. - Maximum accepted
     * entities is 10.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("sshUsers")
    private final java.util.List<SshUser> sshUsers;

    /**
     * This is a list of SSH users allowed to access the Notebook session. Each entry includes the
     * user's OCID and their full public key in OpenSSH format. For example, an object like, {
     * "userId": "ocid1.user.oc1..exampleuniqueID", "pubKey": "ssh-rsa AAAAB3NzaC1yc2EA...== user"}
     * Constraints: - userId: Must be a string of a valid user ocid. - pubKey : Must be a full
     * public key in OpenSSH format - userTenancy: Optional value supplied if the user belongs to a
     * tenancy other than the notebook. Must be a string of a valid tenancy ocid. - Maximum accepted
     * entities is 10.
     *
     * @return the value
     */
    public java.util.List<SshUser> getSshUsers() {
        return sshUsers;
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
        sb.append("NotebookSessionIngressConfigDetails(");
        sb.append("super=").append(super.toString());
        sb.append("portMappings=").append(String.valueOf(this.portMappings));
        sb.append(", sshUsers=").append(String.valueOf(this.sshUsers));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof NotebookSessionIngressConfigDetails)) {
            return false;
        }

        NotebookSessionIngressConfigDetails other = (NotebookSessionIngressConfigDetails) o;
        return java.util.Objects.equals(this.portMappings, other.portMappings)
                && java.util.Objects.equals(this.sshUsers, other.sshUsers)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.portMappings == null ? 43 : this.portMappings.hashCode());
        result = (result * PRIME) + (this.sshUsers == null ? 43 : this.sshUsers.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
