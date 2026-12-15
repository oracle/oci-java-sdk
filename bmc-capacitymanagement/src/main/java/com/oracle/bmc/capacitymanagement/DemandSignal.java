/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement;

import com.oracle.bmc.capacitymanagement.requests.*;
import com.oracle.bmc.capacitymanagement.responses.*;

/**
 * OCI Control Center (OCC) Capacity Management enables you to manage capacity requests in realms
 * where OCI Control Center Capacity Management is available. For more information, see [OCI Control
 * Center](https://docs.oracle.com/iaas/Content/control-center/home.htm). This service client uses
 * CircuitBreakerUtils.DEFAULT_CIRCUIT_BREAKER for all the operations by default if no circuit
 * breaker configuration is defined by the user.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public interface DemandSignal extends AutoCloseable {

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
     * This API will help in bulk creation of demand signal items. This API is atomic i.e either all
     * the demand signal item resources will be created or none will be created.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/BulkCreateOccmDemandSignalItemExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     BulkCreateOccmDemandSignalItem API.
     */
    BulkCreateOccmDemandSignalItemResponse bulkCreateOccmDemandSignalItem(
            BulkCreateOccmDemandSignalItemRequest request);

    /**
     * This is a post API to create occm demand signal.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/CreateOccmDemandSignalExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     CreateOccmDemandSignal API.
     */
    CreateOccmDemandSignalResponse createOccmDemandSignal(CreateOccmDemandSignalRequest request);

    /**
     * This API will create a demand signal item representing a resource request. This needs to be
     * grouped under a demand signal.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/CreateOccmDemandSignalItemExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     CreateOccmDemandSignalItem API.
     */
    CreateOccmDemandSignalItemResponse createOccmDemandSignalItem(
            CreateOccmDemandSignalItemRequest request);

    /**
     * This is a post API to create occm demand signal notification configuration. compartmentId is
     * the immutable owning compartment or tenancy and is used for authorization. topicCompartmentId
     * identifies the destination ONS topic's compartment and does not set ownership.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/CreateOccmDemandSignalNotificationConfExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     CreateOccmDemandSignalNotificationConf API.
     */
    CreateOccmDemandSignalNotificationConfResponse createOccmDemandSignalNotificationConf(
            CreateOccmDemandSignalNotificationConfRequest request);

    /**
     * Marks the latest demand signal version as deleted. The demand signal, its version history,
     * demand signal items, and delivery schedules are retained.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/DeleteOccmDemandSignalExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     DeleteOccmDemandSignal API.
     */
    DeleteOccmDemandSignalResponse deleteOccmDemandSignal(DeleteOccmDemandSignalRequest request);

    /**
     * This is a DELETE API which deletes a demand signal item with the provided demand signal item
     * ocid.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/DeleteOccmDemandSignalItemExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     DeleteOccmDemandSignalItem API.
     */
    DeleteOccmDemandSignalItemResponse deleteOccmDemandSignalItem(
            DeleteOccmDemandSignalItemRequest request);

    /**
     * Marks the demand signal notification configuration as deleted.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/DeleteOccmDemandSignalNotificationConfExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     DeleteOccmDemandSignalNotificationConf API.
     */
    DeleteOccmDemandSignalNotificationConfResponse deleteOccmDemandSignalNotificationConf(
            DeleteOccmDemandSignalNotificationConfRequest request);

    /**
     * Get a saved capacity movement instruction. Confirmed supplied resources are available through
     * the delivery resource LIST filtered by capacityMoveRequestId. Resolve authorization from
     * saved ownership. A missing or unauthorized resource returns NotAuthorizedOrNotFound.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmCapacityMoveRequestExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmCapacityMoveRequest API.
     */
    GetOccmCapacityMoveRequestResponse getOccmCapacityMoveRequest(
            GetOccmCapacityMoveRequestRequest request);

    /**
     * Gets all configuration entries for the customer group associated with the specified
     * compartment. Each top-level key in the stored configuration is returned as a separate item.
     * This is a read-only configuration endpoint; the configuration has no separate resource OCID.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmCustomerGroupConfigExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmCustomerGroupConfig API.
     */
    GetOccmCustomerGroupConfigResponse getOccmCustomerGroupConfig(
            GetOccmCustomerGroupConfigRequest request);

    /**
     * This is a GET API which gets the detailed information about a specific demand signal.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use GetOccmDemandSignal
     *     API.
     */
    GetOccmDemandSignalResponse getOccmDemandSignal(GetOccmDemandSignalRequest request);

    /**
     * Get the fulfillment summary attributed to this delivery schedule. Schedule quantities are
     * informational; customers initiate movement only against an item. Require
     * CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_READ. Resolve compartment and customer ownership from
     * the saved resource identified by the path parameter, never from caller-supplied ownership
     * claims. Allow every existing authorized resource. Missing and unauthorized resources receive
     * NotAuthorizedOrNotFound. Existing item and delivery API contracts are unchanged. Return every
     * summary property with explicit null for an unknown value, never N/A or an invented zero. This
     * GET returns one summary; use the corresponding fulfillment LIST for a paginated collection.
     * No resource history or date breakdown is returned.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalDeliveryFulfillmentExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmDemandSignalDeliveryFulfillment API.
     */
    GetOccmDemandSignalDeliveryFulfillmentResponse getOccmDemandSignalDeliveryFulfillment(
            GetOccmDemandSignalDeliveryFulfillmentRequest request);

    /**
     * This is a GET API to get the details of a demand signal item resource representing the
     * details of the resource demanded by you.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalItemExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmDemandSignalItem API.
     */
    GetOccmDemandSignalItemResponse getOccmDemandSignalItem(GetOccmDemandSignalItemRequest request);

    /**
     * Get the aggregate fulfillment summary for this exact demand signal item version. Require
     * CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_READ. Resolve compartment and customer ownership from
     * the saved resource identified by the path parameter, never from caller-supplied ownership
     * claims. Allow every existing authorized resource. Missing and unauthorized resources receive
     * NotAuthorizedOrNotFound. Existing item and delivery API contracts are unchanged. Return every
     * summary property with explicit null for an unknown value, never N/A or an invented zero. This
     * GET returns one summary; use the corresponding fulfillment LIST for a paginated collection.
     * No resource history or date breakdown is returned.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalItemFulfillmentExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmDemandSignalItemFulfillment API.
     */
    GetOccmDemandSignalItemFulfillmentResponse getOccmDemandSignalItemFulfillment(
            GetOccmDemandSignalItemFulfillmentRequest request);

    /**
     * This is a GET API which gets the detailed information about a specific demand signal
     * notification configuration.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/GetOccmDemandSignalNotificationConfExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     GetOccmDemandSignalNotificationConf API.
     */
    GetOccmDemandSignalNotificationConfResponse getOccmDemandSignalNotificationConf(
            GetOccmDemandSignalNotificationConfRequest request);

    /**
     * List saved capacity movement instructions and their current progress. Supply compartmentId
     * for collection listing, or capacityMoveRequestId for an exact single-request lookup without
     * requiring compartmentId. Omitting both parameters returns MissingParameter. Other filters do
     * not replace this scope requirement. For collection listing, authorize
     * CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT against the requested compartment. For an
     * ID-only lookup, resolve the persisted owning compartment internally and authorize the same
     * INSPECT permission there; this ownership lookup does not require the caller's DELIVERY_READ
     * permission. Return only the inspect-safe summary collection, not the full GET representation.
     * All supplied filters apply together against persisted customer ownership and saved
     * demand/item relationships. When compartmentId is supplied, a request from another compartment
     * does not match. Query filters never grant access. Unauthorized scopes receive
     * NotAuthorizedOrNotFound. For ID-only lookup, a missing request or unresolvable saved owner
     * also returns NotAuthorizedOrNotFound. Within an authorized scope, no matching request returns
     * 200 with an empty items array. Apply exact capacityMoveRequestId filtering before pagination,
     * so the first page contains at most one summary and has no opc-next-page token. Page tokens
     * bind the complete filter set, including capacityMoveRequestId, compartment scope and sort
     * order; reject reuse with changed filters. Page tokens do not reserve capacity. Each entry
     * represents one movement request with request-wide quantities, even when the request is
     * fulfilled across multiple delivery schedules. Timestamp ranges are optional and inclusive.
     * Supply complete RFC 3339 timestamps with a timezone; date-only values are invalid. Either
     * bound may be omitted; equal bounds are valid. Invalid timestamps or a From bound after To
     * return 400. Compare full instants, including offsets and fractional seconds. Apply all
     * filters before pagination and bind each supplied bound to continuation tokens. Unknown values
     * do not match an explicit bound; omitting a range preserves the existing view and does not set
     * a default window.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmCapacityMoveRequestsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmCapacityMoveRequests API.
     */
    ListOccmCapacityMoveRequestsResponse listOccmCapacityMoveRequests(
            ListOccmCapacityMoveRequestsRequest request);

    /**
     * This API will list all the resources across all demand signal catalogs for a given namespace
     * and customer group containing the caller compartment.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalCatalogResourcesExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalCatalogResources API.
     */
    ListOccmDemandSignalCatalogResourcesResponse listOccmDemandSignalCatalogResources(
            ListOccmDemandSignalCatalogResourcesRequest request);

    /**
     * This GET call is used to list all demand signals delivery resources within the compartment
     * passed as a query param.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveriesExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalDeliveries API.
     */
    ListOccmDemandSignalDeliveriesResponse listOccmDemandSignalDeliveries(
            ListOccmDemandSignalDeliveriesRequest request);

    /**
     * List one coherent current fulfillment summary per matching delivery. Supply compartmentId for
     * collection listing, or occmDemandSignalDeliveryId for an exact lookup without requiring
     * compartmentId. Omitting both returns MissingParameter; other filters do not replace this
     * scope requirement. For an ID-only lookup, resolve the persisted owning compartment internally
     * and authorize CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT there. This ownership lookup does
     * not require the caller's DELIVERY_READ permission and returns only an inspect-safe summary
     * collection. With no demand, item or delivery ID filter, include only resources from the
     * latest demand signal versions. Each supplied ID selects that exact saved version, including
     * historical versions; never substitute an ID from a newer version. All filters intersect the
     * saved compartment, customer ownership and relationships. Mismatched relationships do not
     * match. An item filter selects all that item's deliveries; an exact delivery filter returns at
     * most one row. Require CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT. Unauthorized scopes
     * receive NotAuthorizedOrNotFound. An ID-only lookup for a missing resource or unresolvable
     * saved owner also returns NotAuthorizedOrNotFound. When compartmentId is supplied, a resource
     * from another compartment does not match. Filters never grant access; an authorized scope with
     * no matches returns 200 with an empty items array. An exact delivery filter is applied before
     * pagination and returns at most one summary without an opc-next-page token. Continuation
     * tokens bind the complete filter set, scope and sorting; reject reuse with changed filters.
     * Default to descending selected resource OCID order (demandSignalItemId for items,
     * demandSignalDeliveryId for deliveries). Each row is coherent, but pages are not a frozen
     * historical snapshot. Unknown status matches no explicit status filter; omitting the filter
     * includes it. Return unknown optional facts as JSON null and known empty systemTags as {}.
     * Quantities, attribution and status follow the corresponding exact-version GET. Delivery
     * quantities are informational; customers request movement only against an item. For
     * resource-ID sorting, each request examines at most 1000 candidates after the cursor and stops
     * when the requested limit is reached. A filtered ID-sorted page may contain fewer results,
     * including zero, and still include opc-next-page. Continue until that header is absent.
     * Quantity sorting calculates and sorts the complete matching result on every request, then
     * applies offset pagination. Unknown quantities sort last in both directions; equal quantities
     * use resource OCID ascending. This can increase latency for large collections. Pages reflect
     * current data rather than a frozen snapshot, so changing quantities may shift rows between
     * pages. Tokens bind the filters, sort field and direction; ID and quantity cursors are not
     * interchangeable. Optional ociCommittedDateFrom and ociCommittedDateTo select an inclusive
     * YYYY-MM-DD range against the latest saved commitment date; timestamps use their UTC calendar
     * date. Either bound may be supplied alone. Reject invalid dates or a from bound after the to
     * bound. Item lists match if any nondeleted delivery falls within the complete range, without
     * narrowing the item's returned quantities. Delivery lists match the selected delivery only.
     * Missing or invalid saved dates do not match an active date filter. Date bounds also bind
     * continuation tokens and intersect all existing filters.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryFulfillmentsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalDeliveryFulfillments API.
     */
    ListOccmDemandSignalDeliveryFulfillmentsResponse listOccmDemandSignalDeliveryFulfillments(
            ListOccmDemandSignalDeliveryFulfillmentsRequest request);

    /**
     * List physical holding entries with positive holdingQuantity, including expired entries that
     * still contain capacity. Pending and requestable balances are provided by fulfillment;
     * customers request movement against an item, not a holding entry. Read current allocation
     * quantity, physical arrival, source location, reported update time and stored expiry from
     * OCCM_PARTNER_ALLOCATION. Read commitment from the associated saved Kiev delivery
     * timeDelivered. Derive expiryIntervalInDays as complete elapsed days between the later of
     * arrival and commitment and the stored expiry, discarding partial days; missing inputs produce
     * null. Return stored expiry directly without applying a 30/45-day formula. compartmentId is
     * required. With no item or delivery filter, return all matching entries in that compartment.
     * An item filter includes entries across that item's deliveries; a delivery filter selects
     * entries for that delivery. Supplied demand, item and delivery filters all apply together to
     * the saved relationships and never grant access. Require
     * CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT and enforce saved customer ownership and
     * server-controlled feature entitlement. Never-enabled customer groups receive
     * NotAuthorizedOrNotFound. All scopes use the same paginated response. Bind continuation tokens
     * to the authorized scope, filters and sort order; tokens do not reserve capacity. Default to
     * timeExpires ASC (earliest expiration first), with unknown sort values last and an internal
     * stable tie-breaker. Return unknown optional facts as JSON null. Timestamp ranges are optional
     * and inclusive. Supply complete RFC 3339 timestamps with a timezone; date-only values are
     * invalid. Either bound may be omitted; equal bounds are valid. Invalid timestamps or a From
     * bound after To return 400. Compare full instants, including offsets and fractional seconds.
     * Apply all filters before pagination and bind each supplied bound to continuation tokens.
     * Missing physical availability returns 500; unknown optional expiry does not match an explicit
     * bound; omitting a range preserves the existing view and does not set a default window.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryHoldingAvailabilitiesExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalDeliveryHoldingAvailabilities API.
     */
    ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse
            listOccmDemandSignalDeliveryHoldingAvailabilities(
                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request);

    /**
     * List one historical entry per resource in each confirmed supply event. Resource IDs may
     * repeat across events. Resource-specific details are returned in resourceProperties; its keys
     * vary by resource type and are not filterable. Returned resource and location details are
     * inspect-safe customer summaries. Filter by demand signal, item, delivery, movement request,
     * region or availability domain; all supplied filters apply together against saved ownership
     * and attribution. Results are restricted to persisted customer ownership. Query filters never
     * grant access. Never-enabled customer groups receive NotAuthorizedOrNotFound. Page tokens bind
     * the query scope and sort order and do not reserve capacity. Sort by actual timeSupplied,
     * defaulting to DESC; equal values use a stable internal record tie-breaker. Timestamp ranges
     * are optional and inclusive. Supply complete RFC 3339 timestamps with a timezone; date-only
     * values are invalid. Either bound may be omitted; equal bounds are valid. Invalid timestamps
     * or a From bound after To return 400. Compare full instants, including offsets and fractional
     * seconds. Apply all filters before pagination and bind each supplied bound to continuation
     * tokens. Missing saved supply times return 500; omitting a range preserves the existing view
     * and does not set a default window.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalDeliveryResourcesExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalDeliveryResources API.
     */
    ListOccmDemandSignalDeliveryResourcesResponse listOccmDemandSignalDeliveryResources(
            ListOccmDemandSignalDeliveryResourcesRequest request);

    /**
     * List one coherent current fulfillment summary per matching item. Supply compartmentId for
     * collection listing, or occmDemandSignalItemId for an exact lookup without requiring
     * compartmentId. Omitting both returns MissingParameter; other filters do not replace this
     * scope requirement. For an ID-only lookup, resolve the persisted owning compartment internally
     * and authorize CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT there. This ownership lookup does
     * not require the caller's DELIVERY_READ permission and returns only an inspect-safe summary
     * collection. With no demand, item or delivery ID filter, include only resources from the
     * latest demand signal versions. Each supplied ID selects that exact saved version, including
     * historical versions; never substitute an ID from a newer version. All filters intersect the
     * saved compartment, customer ownership and relationships. Mismatched relationships do not
     * match. An exact item filter returns at most one row. Require
     * CONTROL_CENTER_DEMAND_SIGNAL_DELIVERY_INSPECT. Unauthorized scopes receive
     * NotAuthorizedOrNotFound. An ID-only lookup for a missing resource or unresolvable saved owner
     * also returns NotAuthorizedOrNotFound. When compartmentId is supplied, a resource from another
     * compartment does not match. Filters never grant access; an authorized scope with no matches
     * returns 200 with an empty items array. An exact item filter is applied before pagination and
     * returns at most one summary without an opc-next-page token. Continuation tokens bind the
     * complete filter set, scope and sorting; reject reuse with changed filters. Default to
     * descending selected resource OCID order (demandSignalItemId for items, demandSignalDeliveryId
     * for deliveries). Each row is coherent, but pages are not a frozen historical snapshot.
     * Unknown status matches no explicit status filter; omitting the filter includes it. Return
     * unknown optional facts as JSON null and known empty systemTags as {}. Quantities, attribution
     * and status follow the corresponding exact-version GET. Delivery quantities are informational;
     * customers request movement only against an item. For resource-ID sorting, each request
     * examines at most 1000 candidates after the cursor and stops when the requested limit is
     * reached. A filtered ID-sorted page may contain fewer results, including zero, and still
     * include opc-next-page. Continue until that header is absent. Quantity sorting calculates and
     * sorts the complete matching result on every request, then applies offset pagination. Unknown
     * quantities sort last in both directions; equal quantities use resource OCID ascending. This
     * can increase latency for large collections. Pages reflect current data rather than a frozen
     * snapshot, so changing quantities may shift rows between pages. Tokens bind the filters, sort
     * field and direction; ID and quantity cursors are not interchangeable. Optional
     * ociCommittedDateFrom and ociCommittedDateTo select an inclusive YYYY-MM-DD range against the
     * latest saved commitment date; timestamps use their UTC calendar date. Either bound may be
     * supplied alone. Reject invalid dates or a from bound after the to bound. Item lists match if
     * any nondeleted delivery falls within the complete range, without narrowing the item's
     * returned quantities. Delivery lists match the selected delivery only. Missing or invalid
     * saved dates do not match an active date filter. Date bounds also bind continuation tokens and
     * intersect all existing filters.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalItemFulfillmentsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalItemFulfillments API.
     */
    ListOccmDemandSignalItemFulfillmentsResponse listOccmDemandSignalItemFulfillments(
            ListOccmDemandSignalItemFulfillmentsRequest request);

    /**
     * This API will list the detailed information about the resources demanded as part of the
     * demand signal.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalItemsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalItems API.
     */
    ListOccmDemandSignalItemsResponse listOccmDemandSignalItems(
            ListOccmDemandSignalItemsRequest request);

    /**
     * Lists notification configurations in the required owning compartment or tenancy,
     * compartmentId. Authorize INSPECT against compartmentId and return only configurations with
     * that saved ownership. Other filters, including topicId, intersect with this scope and do not
     * grant access. topicCompartmentId is the destination topic's compartment, not the
     * configuration's ownership scope. Configurations have no user-assigned name or displayName, so
     * name-based filtering is not exposed. Use the topicId filter to select configurations within
     * the required owning compartment. notificationType describes the events the configuration
     * publishes. Apply filters before pagination and bind continuation tokens to compartmentId and
     * all supplied filters.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalNotificationConfsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignalNotificationConfs API.
     */
    ListOccmDemandSignalNotificationConfsResponse listOccmDemandSignalNotificationConfs(
            ListOccmDemandSignalNotificationConfsRequest request);

    /**
     * This GET call is used to list all demand signals within the compartment passed as a query
     * parameter.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/ListOccmDemandSignalsExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     ListOccmDemandSignals API.
     */
    ListOccmDemandSignalsResponse listOccmDemandSignals(ListOccmDemandSignalsRequest request);

    /**
     * Synchronously create a durable movement instruction for a positive quantity against one
     * existing demand signal item. Atomically persist the immutable instruction, protected claim
     * and recoverable dispatch intent before returning 201. Reconstruct the original creation
     * response from immutable saved facts for equivalent retries. The instruction is fully created
     * and immediately readable through GetOccmCapacityMoveRequest when the response is returned.
     * Return its complete resource representation and absolute resource URI in Location and
     * Content-Location. Creation does not wait for partner acceptance or physical movement, which
     * are subsequent business lifecycle transitions. Use the handover SLA defined in the existing
     * allocation tables. Track business progress using capacityMoveRequestId and the instruction
     * GET API. At admission, recompute the authoritative item-level requestableQuantity using
     * current eligibility, expiry and every saved outstanding claim, including claims awaiting CCMS
     * attribution. Check requestedQuantity against that value and protect it in the same
     * transaction as instruction creation. Raw holdingQuantity totals and only the known delivery
     * requestable totals are not admission limits. Reject excessive requests in full without
     * creating a request or clipping quantity. Saving the claim immediately contributes to the
     * item's pendingSupplyQuantity and reduces its requestableQuantity, before partner acceptance.
     * Other unclaimed item capacity remains requestable. Same-token equivalent retries return the
     * original 201 response, resource representation, resource URI, ETag, ID and creation time;
     * changed instructions conflict. Echo the current opc-request-id for each attempt. Never
     * release protection on timeout or uncertain outcomes. Persisted ownership and the operation's
     * authorization are required. Return every response field, using JSON null for unknown optional
     * values. The client cannot choose schedules, PORs, destination overrides or dates.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/RequestOccmCapacityMoveExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     RequestOccmCapacityMove API.
     */
    RequestOccmCapacityMoveResponse requestOccmCapacityMove(RequestOccmCapacityMoveRequest request);

    /**
     * Sends a test notification to the destination topic saved in the specified notification
     * configuration. Requires CONTROL_CENTER_DEMAND_SIGNAL_NOTIFICATION_CONF_READ in the
     * configuration's saved compartmentId. Reads the saved configuration without modifying it;
     * sending a test notification does not require UPDATE permission. Resolve ownership internally
     * and check READ against that saved owner. Derive the target-tenancyId header from the same
     * saved owner. Request-supplied compartment or topic values do not change the authorization
     * scope. A missing configuration or unresolvable owner returns NotAuthorizedOrNotFound.
     * Publishing to the configured ONS topic is a downstream service operation, not a cross-tenancy
     * grant to the caller.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/SendTestNotificationExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     SendTestNotification API.
     */
    SendTestNotificationResponse sendTestNotification(SendTestNotificationRequest request);

    /**
     * This is a PUT API which shall be used to update the metadata of the demand signal.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/UpdateOccmDemandSignalExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     UpdateOccmDemandSignal API.
     */
    UpdateOccmDemandSignalResponse updateOccmDemandSignal(UpdateOccmDemandSignalRequest request);

    /**
     * This is a PUT API which can be used to update the demand signal item resource.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/UpdateOccmDemandSignalItemExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     UpdateOccmDemandSignalItem API.
     */
    UpdateOccmDemandSignalItemResponse updateOccmDemandSignalItem(
            UpdateOccmDemandSignalItemRequest request);

    /**
     * This is a PUT API which shall be used to update the metadata of the demand signal
     * notification configuration. Authorize against the saved compartmentId. The owning compartment
     * or tenancy is immutable. Updating the destination topic does not change ownership.
     *
     * @param request The request object containing the details to send
     * @return A response object containing details about the completed operation
     * @throws BmcException when an error occurs. This operation uses
     *     RetryConfiguration.SDK_DEFAULT_RETRY_CONFIGURATION as default if no retry strategy is
     *     provided. The specifics of the default retry strategy are described here
     *     https://docs.oracle.com/en-us/iaas/Content/API/SDKDocs/javasdkconcepts.htm#javasdkconcepts_topic_Retries
     *     <p><b>Example: </b>Click <a
     *     href="https://docs.oracle.com/en-us/iaas/tools/java-sdk-examples/latest/capacitymanagement/UpdateOccmDemandSignalNotificationConfExample.java.html"
     *     target="_blank" rel="noopener noreferrer" >here</a> to see how to use
     *     UpdateOccmDemandSignalNotificationConf API.
     */
    UpdateOccmDemandSignalNotificationConfResponse updateOccmDemandSignalNotificationConf(
            UpdateOccmDemandSignalNotificationConfRequest request);

    /**
     * Gets the pre-configured waiters available for resources for this service.
     *
     * @return The service waiters.
     */
    DemandSignalWaiters getWaiters();

    /**
     * Gets the pre-configured paginators available for list operations in this service which may
     * return multiple pages of data. These paginators provide an {@link java.lang.Iterable}
     * interface so that service responses, or resources/records, can be iterated through without
     * having to manually deal with pagination and page tokens.
     *
     * @return The service paginators.
     */
    DemandSignalPaginators getPaginators();
}
