/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference.model;

/**
 * The model's serving mode is on-demand serving on a shared infrastructure. <br>
 * Note: Objects should always be created or deserialized using the {@link Builder}. This model
 * distinguishes fields that are {@code null} because they are unset from fields that are explicitly
 * set to {@code null}. This is done in the setter methods of the {@link Builder}, which maintain a
 * set of all explicitly set fields called {@link Builder#__explicitlySet__}. The {@link
 * #hashCode()} and {@link #equals(Object)} methods are implemented to take the explicitly set
 * fields into account. The constructor, on the other hand, does not take the explicitly set fields
 * into account (since the constructor cannot distinguish explicit {@code null} from unset {@code
 * null}).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231130")
@com.fasterxml.jackson.databind.annotation.JsonDeserialize(
        builder = OnDemandServingMode.Builder.class)
@com.fasterxml.jackson.annotation.JsonTypeInfo(
        use = com.fasterxml.jackson.annotation.JsonTypeInfo.Id.NAME,
        include = com.fasterxml.jackson.annotation.JsonTypeInfo.As.PROPERTY,
        property = "servingType")
@com.fasterxml.jackson.annotation.JsonFilter(
        com.oracle.bmc.http.client.internal.ExplicitlySetBmcModel.EXPLICITLY_SET_FILTER_NAME)
public final class OnDemandServingMode extends ServingMode {
    @com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder(withPrefix = "")
    public static class Builder {
        /**
         * The ID of the on-demand model or routing profile to use. Use ListModels to list available
         * models and ListRoutingProfiles to list available routing profiles.
         *
         * <p>For Chat, EmbedText, and RerankText, a region-only routing profile requires {@code
         * <routing-profile-ocid>/<model-id>}. The routing profile must belong to the region
         * receiving the request. The model ID selects the model for this request; it does not
         * change the stored profile. The separator is the first {@code /} after the complete
         * routing profile OCID. The remaining model ID is preserved, including any {@code /}
         * characters. Do not URL-encode this value. A direct model ID, including a
         * provider-qualified ID containing {@code /}, remains a direct model ID and is not
         * interpreted as a routing profile reference.
         *
         * <p>Use a model-bound routing profile's OCID without a model suffix to select its stored
         * model. A region-only profile without a model suffix, a model-bound profile with a model
         * suffix, an empty suffix, and a suffix referencing another routing profile or a dedicated
         * endpoint are invalid. The compound form is supported for Chat, EmbedText, and RerankText
         * only; it does not enable unsupported API/model combinations or other operations using
         * this serving mode. The profile's allowed regions constrain every execution attempt.
         * Providing both a routing profile and the opc-genai-preferred-routing-regions header
         * returns HTTP 400, even if their regions match. Existing profile READ and
         * operation-specific model authorization still apply; the inference compartment is not
         * replaced by the profile's compartment.
         */
        @com.fasterxml.jackson.annotation.JsonProperty("modelId")
        private String modelId;

        /**
         * The ID of the on-demand model or routing profile to use. Use ListModels to list available
         * models and ListRoutingProfiles to list available routing profiles.
         *
         * <p>For Chat, EmbedText, and RerankText, a region-only routing profile requires {@code
         * <routing-profile-ocid>/<model-id>}. The routing profile must belong to the region
         * receiving the request. The model ID selects the model for this request; it does not
         * change the stored profile. The separator is the first {@code /} after the complete
         * routing profile OCID. The remaining model ID is preserved, including any {@code /}
         * characters. Do not URL-encode this value. A direct model ID, including a
         * provider-qualified ID containing {@code /}, remains a direct model ID and is not
         * interpreted as a routing profile reference.
         *
         * <p>Use a model-bound routing profile's OCID without a model suffix to select its stored
         * model. A region-only profile without a model suffix, a model-bound profile with a model
         * suffix, an empty suffix, and a suffix referencing another routing profile or a dedicated
         * endpoint are invalid. The compound form is supported for Chat, EmbedText, and RerankText
         * only; it does not enable unsupported API/model combinations or other operations using
         * this serving mode. The profile's allowed regions constrain every execution attempt.
         * Providing both a routing profile and the opc-genai-preferred-routing-regions header
         * returns HTTP 400, even if their regions match. Existing profile READ and
         * operation-specific model authorization still apply; the inference compartment is not
         * replaced by the profile's compartment.
         *
         * @param modelId the value to set
         * @return this builder
         */
        public Builder modelId(String modelId) {
            this.modelId = modelId;
            this.__explicitlySet__.add("modelId");
            return this;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        private final java.util.Set<String> __explicitlySet__ = new java.util.HashSet<String>();

        public OnDemandServingMode build() {
            OnDemandServingMode model = new OnDemandServingMode(this.modelId);
            for (String explicitlySetProperty : this.__explicitlySet__) {
                model.markPropertyAsExplicitlySet(explicitlySetProperty);
            }
            return model;
        }

        @com.fasterxml.jackson.annotation.JsonIgnore
        public Builder copy(OnDemandServingMode model) {
            if (model.wasPropertyExplicitlySet("modelId")) {
                this.modelId(model.getModelId());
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
    public OnDemandServingMode(String modelId) {
        super();
        this.modelId = modelId;
    }

    /**
     * The ID of the on-demand model or routing profile to use. Use ListModels to list available
     * models and ListRoutingProfiles to list available routing profiles.
     *
     * <p>For Chat, EmbedText, and RerankText, a region-only routing profile requires {@code
     * <routing-profile-ocid>/<model-id>}. The routing profile must belong to the region receiving
     * the request. The model ID selects the model for this request; it does not change the stored
     * profile. The separator is the first {@code /} after the complete routing profile OCID. The
     * remaining model ID is preserved, including any {@code /} characters. Do not URL-encode this
     * value. A direct model ID, including a provider-qualified ID containing {@code /}, remains a
     * direct model ID and is not interpreted as a routing profile reference.
     *
     * <p>Use a model-bound routing profile's OCID without a model suffix to select its stored
     * model. A region-only profile without a model suffix, a model-bound profile with a model
     * suffix, an empty suffix, and a suffix referencing another routing profile or a dedicated
     * endpoint are invalid. The compound form is supported for Chat, EmbedText, and RerankText
     * only; it does not enable unsupported API/model combinations or other operations using this
     * serving mode. The profile's allowed regions constrain every execution attempt. Providing both
     * a routing profile and the opc-genai-preferred-routing-regions header returns HTTP 400, even
     * if their regions match. Existing profile READ and operation-specific model authorization
     * still apply; the inference compartment is not replaced by the profile's compartment.
     */
    @com.fasterxml.jackson.annotation.JsonProperty("modelId")
    private final String modelId;

    /**
     * The ID of the on-demand model or routing profile to use. Use ListModels to list available
     * models and ListRoutingProfiles to list available routing profiles.
     *
     * <p>For Chat, EmbedText, and RerankText, a region-only routing profile requires {@code
     * <routing-profile-ocid>/<model-id>}. The routing profile must belong to the region receiving
     * the request. The model ID selects the model for this request; it does not change the stored
     * profile. The separator is the first {@code /} after the complete routing profile OCID. The
     * remaining model ID is preserved, including any {@code /} characters. Do not URL-encode this
     * value. A direct model ID, including a provider-qualified ID containing {@code /}, remains a
     * direct model ID and is not interpreted as a routing profile reference.
     *
     * <p>Use a model-bound routing profile's OCID without a model suffix to select its stored
     * model. A region-only profile without a model suffix, a model-bound profile with a model
     * suffix, an empty suffix, and a suffix referencing another routing profile or a dedicated
     * endpoint are invalid. The compound form is supported for Chat, EmbedText, and RerankText
     * only; it does not enable unsupported API/model combinations or other operations using this
     * serving mode. The profile's allowed regions constrain every execution attempt. Providing both
     * a routing profile and the opc-genai-preferred-routing-regions header returns HTTP 400, even
     * if their regions match. Existing profile READ and operation-specific model authorization
     * still apply; the inference compartment is not replaced by the profile's compartment.
     *
     * @return the value
     */
    public String getModelId() {
        return modelId;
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
        sb.append("OnDemandServingMode(");
        sb.append("super=").append(super.toString(includeByteArrayContents));
        sb.append(", modelId=").append(String.valueOf(this.modelId));
        sb.append(")");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OnDemandServingMode)) {
            return false;
        }

        OnDemandServingMode other = (OnDemandServingMode) o;
        return java.util.Objects.equals(this.modelId, other.modelId) && super.equals(other);
    }

    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = super.hashCode();
        result = (result * PRIME) + (this.modelId == null ? 43 : this.modelId.hashCode());
        return result;
    }
}
