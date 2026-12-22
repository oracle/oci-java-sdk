/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/**
 * Details to create a Managed Kafka cluster. <br>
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
        builder = ManagedKafkaDetail.Builder.class)
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class ManagedKafkaDetail
        extends com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel {
    @Deprecated
    @java.beans.ConstructorProperties({
        "instanceId",
        "accessSubnets",
        "brokerShape",
        "coordinationType",
        "kafkaVersion",
        "superUserSecretId"
    })
    public ManagedKafkaDetail(
            String instanceId,
            java.util.List<String> accessSubnets,
            KafkaBrokerShape brokerShape,
            String coordinationType,
            String kafkaVersion,
            String superUserSecretId) {
        super();
        this.instanceId = instanceId;
        this.accessSubnets = accessSubnets;
        this.brokerShape = brokerShape;
        this.coordinationType = coordinationType;
        this.kafkaVersion = kafkaVersion;
        this.superUserSecretId = superUserSecretId;
    }

    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * Identifier for the Kafka cluster to be provisioned. Should be alphanumeric, \u226420
         * characters, unique per stack.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
        private String instanceId;

        /**
         * Identifier for the Kafka cluster to be provisioned. Should be alphanumeric, \u226420
         * characters, unique per stack.
         *
         * @param instanceId the value to set
         * @return this builder
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            this.__explicitlySet__.add("instanceId");
            return this;
        }
        /** Subnets where broker/coordinator VNICs will be created. */
        @com.fasterxml.jackson.annotation.JsonProperty("accessSubnets")
        private java.util.List<String> accessSubnets;

        /**
         * Subnets where broker/coordinator VNICs will be created.
         *
         * @param accessSubnets the value to set
         * @return this builder
         */
        public Builder accessSubnets(java.util.List<String> accessSubnets) {
            this.accessSubnets = accessSubnets;
            this.__explicitlySet__.add("accessSubnets");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonProperty("brokerShape")
        private KafkaBrokerShape brokerShape;

        public Builder brokerShape(KafkaBrokerShape brokerShape) {
            this.brokerShape = brokerShape;
            this.__explicitlySet__.add("brokerShape");
            return this;
        }
        /** The Kafka metadata management mode (coordinationType). */
        @com.fasterxml.jackson.annotation.JsonProperty("coordinationType")
        private String coordinationType;

        /**
         * The Kafka metadata management mode (coordinationType).
         *
         * @param coordinationType the value to set
         * @return this builder
         */
        public Builder coordinationType(String coordinationType) {
            this.coordinationType = coordinationType;
            this.__explicitlySet__.add("coordinationType");
            return this;
        }
        /** Kafka version for the cluster. */
        @com.fasterxml.jackson.annotation.JsonProperty("kafkaVersion")
        private String kafkaVersion;

        /**
         * Kafka version for the cluster.
         *
         * @param kafkaVersion the value to set
         * @return this builder
         */
        public Builder kafkaVersion(String kafkaVersion) {
            this.kafkaVersion = kafkaVersion;
            this.__explicitlySet__.add("kafkaVersion");
            return this;
        }
        /** OCID of the secret where the generated superuser password will be stored. */
        @com.fasterxml.jackson.annotation.JsonProperty("superUserSecretId")
        private String superUserSecretId;

        /**
         * OCID of the secret where the generated superuser password will be stored.
         *
         * @param superUserSecretId the value to set
         * @return this builder
         */
        public Builder superUserSecretId(String superUserSecretId) {
            this.superUserSecretId = superUserSecretId;
            this.__explicitlySet__.add("superUserSecretId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public ManagedKafkaDetail build() {
            ManagedKafkaDetail model =
                    new ManagedKafkaDetail(
                            this.instanceId,
                            this.accessSubnets,
                            this.brokerShape,
                            this.coordinationType,
                            this.kafkaVersion,
                            this.superUserSecretId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(ManagedKafkaDetail model) {
            if (model.wasPropertyExplicitlySet("instanceId")) {
                this.instanceId(model.getInstanceId());
            }
            if (model.wasPropertyExplicitlySet("accessSubnets")) {
                this.accessSubnets(model.getAccessSubnets());
            }
            if (model.wasPropertyExplicitlySet("brokerShape")) {
                this.brokerShape(model.getBrokerShape());
            }
            if (model.wasPropertyExplicitlySet("coordinationType")) {
                this.coordinationType(model.getCoordinationType());
            }
            if (model.wasPropertyExplicitlySet("kafkaVersion")) {
                this.kafkaVersion(model.getKafkaVersion());
            }
            if (model.wasPropertyExplicitlySet("superUserSecretId")) {
                this.superUserSecretId(model.getSuperUserSecretId());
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
     * Identifier for the Kafka cluster to be provisioned. Should be alphanumeric, \u226420
     * characters, unique per stack.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("instanceId")
    private final String instanceId;

    /**
     * Identifier for the Kafka cluster to be provisioned. Should be alphanumeric, \u226420
     * characters, unique per stack.
     *
     * @return the value
     */
    public String getInstanceId() {
        return instanceId;
    }

    /** Subnets where broker/coordinator VNICs will be created. */
    @com.fasterxml.jackson.annotation.JsonProperty("accessSubnets")
    private final java.util.List<String> accessSubnets;

    /**
     * Subnets where broker/coordinator VNICs will be created.
     *
     * @return the value
     */
    public java.util.List<String> getAccessSubnets() {
        return accessSubnets;
    }

    @com.fasterxml.jackson.annotation.JsonProperty("brokerShape")
    private final KafkaBrokerShape brokerShape;

    public KafkaBrokerShape getBrokerShape() {
        return brokerShape;
    }

    /** The Kafka metadata management mode (coordinationType). */
    @com.fasterxml.jackson.annotation.JsonProperty("coordinationType")
    private final String coordinationType;

    /**
     * The Kafka metadata management mode (coordinationType).
     *
     * @return the value
     */
    public String getCoordinationType() {
        return coordinationType;
    }

    /** Kafka version for the cluster. */
    @com.fasterxml.jackson.annotation.JsonProperty("kafkaVersion")
    private final String kafkaVersion;

    /**
     * Kafka version for the cluster.
     *
     * @return the value
     */
    public String getKafkaVersion() {
        return kafkaVersion;
    }

    /** OCID of the secret where the generated superuser password will be stored. */
    @com.fasterxml.jackson.annotation.JsonProperty("superUserSecretId")
    private final String superUserSecretId;

    /**
     * OCID of the secret where the generated superuser password will be stored.
     *
     * @return the value
     */
    public String getSuperUserSecretId() {
        return superUserSecretId;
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
        sb.append("ManagedKafkaDetail(");
        sb.append("super=").append(super.toString());
        sb.append("instanceId=").append(String.valueOf(this.instanceId));
        sb.append(", accessSubnets=").append(String.valueOf(this.accessSubnets));
        sb.append(", brokerShape=").append(String.valueOf(this.brokerShape));
        sb.append(", coordinationType=").append(String.valueOf(this.coordinationType));
        sb.append(", kafkaVersion=").append(String.valueOf(this.kafkaVersion));
        sb.append(", superUserSecretId=").append(String.valueOf(this.superUserSecretId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ManagedKafkaDetail)) {
            return false;
        }

        ManagedKafkaDetail other = (ManagedKafkaDetail) o;
        return java.util.Objects.equals(this.instanceId, other.instanceId)
                && java.util.Objects.equals(this.accessSubnets, other.accessSubnets)
                && java.util.Objects.equals(this.brokerShape, other.brokerShape)
                && java.util.Objects.equals(this.coordinationType, other.coordinationType)
                && java.util.Objects.equals(this.kafkaVersion, other.kafkaVersion)
                && java.util.Objects.equals(this.superUserSecretId, other.superUserSecretId)
                && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = (result * PRIME) + (this.instanceId == null ? 43 : this.instanceId.hashCode());
        result =
                (result * PRIME)
                        + (this.accessSubnets == null ? 43 : this.accessSubnets.hashCode());
        result = (result * PRIME) + (this.brokerShape == null ? 43 : this.brokerShape.hashCode());
        result =
                (result * PRIME)
                        + (this.coordinationType == null ? 43 : this.coordinationType.hashCode());
        result = (result * PRIME) + (this.kafkaVersion == null ? 43 : this.kafkaVersion.hashCode());
        result =
                (result * PRIME)
                        + (this.superUserSecretId == null ? 43 : this.superUserSecretId.hashCode());
        result = (result * PRIME) + super.hashCode();
        return result;
    }
}
