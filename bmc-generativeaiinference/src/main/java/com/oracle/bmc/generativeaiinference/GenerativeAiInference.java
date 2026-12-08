/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.generativeaiinference;

import com.oracle.bmc.generativeaiinference.requests.*;
import com.oracle.bmc.generativeaiinference.responses.*;

/**
 * OCI Generative AI is Oracle Cloud Infrastructure's Enterprise AI platform for building,
 * deploying, and governing AI applications at scale. It provides access to foundational models,
 * imported models, and fine-tuned custom models, along with agent-development capabilities and
 * governance controls for production AI workloads.
 *
 * <p>Use the OCI Generative AI service inference API to invoke on-demand foundational models and
 * endpoints hosted on dedicated AI clusters. Dedicated endpoints can serve foundational, imported,
 * or fine-tuned custom models. You can use the API to chat with models, embed and rerank text, and
 * apply guardrails to evaluate and help control model inputs and outputs.
 *
 * <p>Use the {@link #eNGenerative-aiLatest(ENGenerative-aiLatestRequest) eNGenerative-aiLatest} to
 * create and manage Generative AI resources, including imported models, custom models, dedicated AI
 * clusters, endpoints, guardrails, hosted applications, semantic stores, and vector stores.
 *
 * <p>For Enterprise AI NL2SQL, see the [NL2SQL
 * API](https://docs.oracle.com/iaas/api/#/en/generative-ai-nl2sql/latest/).
 *
 * <p>To learn more about the service, see the [Generative AI
 * documentation](https://docs.oracle.com/iaas/Content/generative-ai/home.htm).
 *
 * <p>*Important:** The IP addresses behind each DNS endpoint might change over time. Always use the
 * DNS hostname listed under the following **API Endpoints** section and avoid using hard-coded
 * fixed IP addresses.
 *
 * <p>*IPv6 Endpoints:** The Generative AI Service API provides both IPv4 and dual-stack (IPv4 and
 * IPv6) endpoints. By default, OCI-published SDKs and the CLI use IPv4-only endpoints. Use the
 * dual-stack API endpoint to connect over IPv6 while remaining compatible with IPv4-only endpoints.
 * Dual-stack endpoints use the dual-stack API endpoint format: <code>
 * https://{service}.{region}.ds.oci.{secondLevelDomain}</code>.
 *
 * <p>This service client uses CircuitBreakerUtils.DEFAULT_CIRCUIT_BREAKER for all the operations by
 * default if no circuit breaker configuration is defined by the user.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231130")
public interface GenerativeAiInference extends AutoCloseable {

    /** Rebuilds the client from scratch. Useful to refresh certificates. */
    void refreshClient();

    /**
     * Sets the endpoint to call (ex, https://www.example.com).
     *
     * @param endpoint The endpoint of the service.
     */
    void setEndpoint(String endpoint);

    /** Gets the set endpoint for REST call (ex, https://www.example.com) */
    String getEndpoint();

    /**
     * Sets the region to call (ex, Region.US_PHOENIX_1).
     *
     * <p>Note, this will call {@link #setEndpoint(String) setEndpoint} after resolving the
     * endpoint. If the service is not available in this Region, however, an
     * IllegalArgumentException will be raised.
     *
     * @param region The region of the service.
     */
    void setRegion(com.oracle.bmc.Region region);

    /**
     * Sets the region to call (ex, 'us-phoenix-1').
     *
     * <p>Note, this will first try to map the region ID to a known Region and call {@link
     * #setRegion(Region) setRegion}.
     *
     * <p>If no known Region could be determined, it will create an endpoint based on the default
     * endpoint format ({@link com.oracle.bmc.Region#formatDefaultRegionEndpoint(Service, String)}
     * and then call {@link #setEndpoint(String) setEndpoint}.
     *
     * @param regionId The public region ID.
     */
    void setRegion(String regionId);

    /**
     * Determines whether realm specific endpoint should be used or not. Set
     * realmSpecificEndpointTemplateEnabled to "true" if the user wants to enable use of realm
     * specific endpoint template, otherwise set it to "false"
     *
     * @param realmSpecificEndpointTemplateEnabled flag to enable the use of realm specific endpoint
     *     template
     */
    void useRealmSpecificEndpointTemplate(boolean realmSpecificEndpointTemplateEnabled);

    /**
     * Determines whether dual stack endpoint should be used or not. Set
     * dualStackEndpointTemplateEnabled to "true" if the user wants to enable use of dual stack
     * endpoint template. Default value is "false"
     *
     * @param dualStackEndpointTemplateEnabled flag to enable the use of dual stack endpoint
     *     template
     */
    void enableDualStackEndpoints(boolean dualStackEndpointTemplateEnabled);

    /**
     * Applies guardrails to the input content, including content moderation, PII detection, and
     * prompt injection protection. Topic moderation evaluates the request against customer-defined
     * topics supplied in `guardrailConfigs.topicConfig`. The topic configuration is request-scoped
     * and is not stored as a reusable customer resource. When topic moderation is configured, the
     * response contains one classification result for every supplied topic, in the same order as
     * the request. When topic moderation is configured, `input` must be omitted, `multimodalInput`
     * must contain exactly one text item, and `guardrailVersionConfig.guardrailVersion` must
     * specify a topic-supported guardrail version. The text item's `languageCode` is optional; when
     * provided, it must be `en` or an English regional variant. Images in a mixed request are
     * ignored by topic moderation. Supplying `input`, an image-only request, multiple text items,
     * an invalid or non-English language code, or an unsupported guardrail version results in a 400
     * response. Topic validation failures use one of these error codes: `INVALID_TOPIC`,
     * `DUPLICATE_TOPIC`, `TOPIC_LIMIT_EXCEEDED`, `INVALID_TOPIC_EXAMPLE`, `UNSUPPORTED_LANGUAGE`,
     * or `UNSUPPORTED_TOPIC_INPUT`. Case 1: Use `input` when the customer wants simple single-text
     * moderation. Existing customers can continue to use this field without changing their current
     * integration. Case 2: Use `multimodalInput` when the customer wants moderation over text,
     * image, or a combination of both. `multimodalInput` supports a single text item, an array of
     * text items only, an array of images only, or a mixed ordered combination of text and image
     * items. Clients may provide `input`, `multimodalInput`, or both. At least one of these fields
     * must be provided. If both `input` and `multimodalInput` are provided, the service will
     * process `input` and discard `multimodalInput`.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/ApplyGuardrailsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use ApplyGuardrails
     *     API.
     */
    ApplyGuardrailsResponse applyGuardrails(ApplyGuardrailsRequest request);

    /**
     * Creates a response for the given conversation.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/ChatExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use Chat API.
     */
    ChatResponse chat(ChatRequest request);

    /**
     * Produces embeddings for the inputs.
     *
     * <p>An embedding is numeric representation of a piece of text. This text can be a phrase, a
     * sentence, or one or more paragraphs. The Generative AI embedding model transforms each
     * phrase, sentence, or paragraph that you input, into an array with 1024 numbers. You can use
     * these embeddings for finding similarity in your input text such as finding phrases that are
     * similar in context or category. Embeddings are mostly used for semantic searches where the
     * search function focuses on the meaning of the text that it's searching through rather than
     * finding results based on keywords.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/EmbedTextExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use EmbedText API.
     */
    EmbedTextResponse embedText(EmbedTextRequest request);

    /**
     * Generates a text response based on the user prompt.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/GenerateTextExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use GenerateText API.
     */
    GenerateTextResponse generateText(GenerateTextRequest request);

    /**
     * List the available guardrail system versions.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/ListGuardrailVersionsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListGuardrailVersions API.
     */
    ListGuardrailVersionsResponse listGuardrailVersions(ListGuardrailVersionsRequest request);

    /**
     * Reranks the text responses based on the input documents and a prompt.
     *
     * <p>Rerank assigns an index and a relevance score to each document, indicating which document
     * is most related to the prompt.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/RerankTextExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use RerankText API.
     */
    RerankTextResponse rerankText(RerankTextRequest request);

    /**
     * Summarizes the input text.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/generativeaiinference/SummarizeTextExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use SummarizeText API.
     */
    SummarizeTextResponse summarizeText(SummarizeTextRequest request);

    /**
     * Gets the pre-configured paginators available for list operations in this service which may
     * return multiple pages of data. These paginators provide an {@link java.lang.Iterable}
     * interface so that service responses, or resources/records, can be iterated through without
     * having to manually deal with pagination and page tokens.
     *
     * @return The service paginators.
     */
    GenerativeAiInferencePaginators getPaginators();
}
