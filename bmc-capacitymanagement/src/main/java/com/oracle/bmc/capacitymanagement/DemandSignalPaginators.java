/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement;

import com.oracle.bmc.capacitymanagement.requests.*;
import com.oracle.bmc.capacitymanagement.responses.*;

/**
 * Collection of helper methods that can be used to provide an {@link java.lang.Iterable} interface
 * to any list operations of DemandSignal where multiple pages of data may be fetched. Two styles of
 * iteration are supported:
 *
 * <ul>
 *   <li>Iterating over the Response objects returned by the list operation. These are referred to
 *       as ResponseIterators, and the methods are suffixed with ResponseIterator. For example:
 *       <i>listUsersResponseIterator</i>
 *   <li>Iterating over the resources/records being listed. These are referred to as
 *       RecordIterators, and the methods are suffixed with RecordIterator. For example:
 *       <i>listUsersRecordIterator</i>
 * </ul>
 *
 * These iterables abstract away the need to write code to manually handle pagination via looping
 * and using the page tokens. They will automatically fetch more data from the service when
 * required.
 *
 * <p>As an example, if we were using the ListUsers operation in IdentityService, then the {@link
 * java.lang.Iterable} returned by calling a ResponseIterator method would iterate over the
 * ListUsersResponse objects returned by each ListUsers call, whereas the {@link java.lang.Iterable}
 * returned by calling a RecordIterator method would iterate over the User records and we don't have
 * to deal with ListUsersResponse objects at all. In either case, pagination will be automatically
 * handled so we can iterate until there are no more responses or no more resources/records
 * available.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public class DemandSignalPaginators {
    private final DemandSignal client;

    public DemandSignalPaginators(DemandSignal client) {
        this.client = client;
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmCapacityMoveRequests operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmCapacityMoveRequestsResponse>
            listOccmCapacityMoveRequestsResponseIterator(
                    final ListOccmCapacityMoveRequestsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmCapacityMoveRequestsRequest.Builder,
                ListOccmCapacityMoveRequestsRequest,
                ListOccmCapacityMoveRequestsResponse>(
                new java.util.function.Supplier<ListOccmCapacityMoveRequestsRequest.Builder>() {
                    @Override
                    public ListOccmCapacityMoveRequestsRequest.Builder get() {
                        return ListOccmCapacityMoveRequestsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmCapacityMoveRequestsResponse, String>() {
                    @Override
                    public String apply(ListOccmCapacityMoveRequestsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmCapacityMoveRequestsRequest.Builder>,
                        ListOccmCapacityMoveRequestsRequest>() {
                    @Override
                    public ListOccmCapacityMoveRequestsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmCapacityMoveRequestsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmCapacityMoveRequestsRequest,
                        ListOccmCapacityMoveRequestsResponse>() {
                    @Override
                    public ListOccmCapacityMoveRequestsResponse apply(
                            ListOccmCapacityMoveRequestsRequest request) {
                        return client.listOccmCapacityMoveRequests(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequestSummary} objects contained in
     * responses from the listOccmCapacityMoveRequests operation. This iterable will fetch more data
     * from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequestSummary} objects contained
     *     in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequestSummary>
            listOccmCapacityMoveRequestsRecordIterator(
                    final ListOccmCapacityMoveRequestsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmCapacityMoveRequestsRequest.Builder,
                ListOccmCapacityMoveRequestsRequest,
                ListOccmCapacityMoveRequestsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmCapacityMoveRequestSummary>(
                new java.util.function.Supplier<ListOccmCapacityMoveRequestsRequest.Builder>() {
                    @Override
                    public ListOccmCapacityMoveRequestsRequest.Builder get() {
                        return ListOccmCapacityMoveRequestsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmCapacityMoveRequestsResponse, String>() {
                    @Override
                    public String apply(ListOccmCapacityMoveRequestsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmCapacityMoveRequestsRequest.Builder>,
                        ListOccmCapacityMoveRequestsRequest>() {
                    @Override
                    public ListOccmCapacityMoveRequestsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmCapacityMoveRequestsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmCapacityMoveRequestsRequest,
                        ListOccmCapacityMoveRequestsResponse>() {
                    @Override
                    public ListOccmCapacityMoveRequestsResponse apply(
                            ListOccmCapacityMoveRequestsRequest request) {
                        return client.listOccmCapacityMoveRequests(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmCapacityMoveRequestsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmCapacityMoveRequestSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmCapacityMoveRequestSummary>
                            apply(ListOccmCapacityMoveRequestsResponse response) {
                        return response.getOccmCapacityMoveRequestCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalCatalogResources operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalCatalogResourcesResponse>
            listOccmDemandSignalCatalogResourcesResponseIterator(
                    final ListOccmDemandSignalCatalogResourcesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalCatalogResourcesRequest.Builder,
                ListOccmDemandSignalCatalogResourcesRequest,
                ListOccmDemandSignalCatalogResourcesResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalCatalogResourcesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesRequest.Builder get() {
                        return ListOccmDemandSignalCatalogResourcesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalCatalogResourcesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalCatalogResourcesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalCatalogResourcesRequest.Builder>,
                        ListOccmDemandSignalCatalogResourcesRequest>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalCatalogResourcesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalCatalogResourcesRequest,
                        ListOccmDemandSignalCatalogResourcesResponse>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesResponse apply(
                            ListOccmDemandSignalCatalogResourcesRequest request) {
                        return client.listOccmDemandSignalCatalogResources(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalCatalogResourceSummary} objects
     * contained in responses from the listOccmDemandSignalCatalogResources operation. This iterable
     * will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalCatalogResourceSummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalCatalogResourceSummary>
            listOccmDemandSignalCatalogResourcesRecordIterator(
                    final ListOccmDemandSignalCatalogResourcesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalCatalogResourcesRequest.Builder,
                ListOccmDemandSignalCatalogResourcesRequest,
                ListOccmDemandSignalCatalogResourcesResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalCatalogResourceSummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalCatalogResourcesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesRequest.Builder get() {
                        return ListOccmDemandSignalCatalogResourcesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalCatalogResourcesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalCatalogResourcesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalCatalogResourcesRequest.Builder>,
                        ListOccmDemandSignalCatalogResourcesRequest>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalCatalogResourcesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalCatalogResourcesRequest,
                        ListOccmDemandSignalCatalogResourcesResponse>() {
                    @Override
                    public ListOccmDemandSignalCatalogResourcesResponse apply(
                            ListOccmDemandSignalCatalogResourcesRequest request) {
                        return client.listOccmDemandSignalCatalogResources(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalCatalogResourcesResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalCatalogResourceSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalCatalogResourceSummary>
                            apply(ListOccmDemandSignalCatalogResourcesResponse response) {
                        return response.getOccmDemandSignalCatalogResourceCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalDeliveries operation. This iterable will fetch more data from the server
     * as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalDeliveriesResponse>
            listOccmDemandSignalDeliveriesResponseIterator(
                    final ListOccmDemandSignalDeliveriesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalDeliveriesRequest.Builder,
                ListOccmDemandSignalDeliveriesRequest,
                ListOccmDemandSignalDeliveriesResponse>(
                new java.util.function.Supplier<ListOccmDemandSignalDeliveriesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveriesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalDeliveriesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveriesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveriesRequest.Builder>,
                        ListOccmDemandSignalDeliveriesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveriesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveriesRequest,
                        ListOccmDemandSignalDeliveriesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesResponse apply(
                            ListOccmDemandSignalDeliveriesRequest request) {
                        return client.listOccmDemandSignalDeliveries(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliverySummary} objects contained in
     * responses from the listOccmDemandSignalDeliveries operation. This iterable will fetch more
     * data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliverySummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliverySummary>
            listOccmDemandSignalDeliveriesRecordIterator(
                    final ListOccmDemandSignalDeliveriesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalDeliveriesRequest.Builder,
                ListOccmDemandSignalDeliveriesRequest,
                ListOccmDemandSignalDeliveriesResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliverySummary>(
                new java.util.function.Supplier<ListOccmDemandSignalDeliveriesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveriesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalDeliveriesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveriesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveriesRequest.Builder>,
                        ListOccmDemandSignalDeliveriesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveriesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveriesRequest,
                        ListOccmDemandSignalDeliveriesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveriesResponse apply(
                            ListOccmDemandSignalDeliveriesRequest request) {
                        return client.listOccmDemandSignalDeliveries(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveriesResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalDeliverySummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalDeliverySummary>
                            apply(ListOccmDemandSignalDeliveriesResponse response) {
                        return response.getOccmDemandSignalDeliveryCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalDeliveryFulfillments operation. This iterable will fetch more data from
     * the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalDeliveryFulfillmentsResponse>
            listOccmDemandSignalDeliveryFulfillmentsResponseIterator(
                    final ListOccmDemandSignalDeliveryFulfillmentsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder,
                ListOccmDemandSignalDeliveryFulfillmentsRequest,
                ListOccmDemandSignalDeliveryFulfillmentsResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryFulfillmentsRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryFulfillmentsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveryFulfillmentsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>,
                        ListOccmDemandSignalDeliveryFulfillmentsRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryFulfillmentsRequest,
                        ListOccmDemandSignalDeliveryFulfillmentsResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsResponse apply(
                            ListOccmDemandSignalDeliveryFulfillmentsRequest request) {
                        return client.listOccmDemandSignalDeliveryFulfillments(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillmentSummary} objects
     * contained in responses from the listOccmDemandSignalDeliveryFulfillments operation. This
     * iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillmentSummary}
     *     objects contained in responses received from the service.
     */
    public Iterable<
                    com.oracle.bmc.capacitymanagement.model
                            .OccmDemandSignalDeliveryFulfillmentSummary>
            listOccmDemandSignalDeliveryFulfillmentsRecordIterator(
                    final ListOccmDemandSignalDeliveryFulfillmentsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder,
                ListOccmDemandSignalDeliveryFulfillmentsRequest,
                ListOccmDemandSignalDeliveryFulfillmentsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryFulfillmentSummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryFulfillmentsRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryFulfillmentsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveryFulfillmentsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>,
                        ListOccmDemandSignalDeliveryFulfillmentsRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryFulfillmentsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryFulfillmentsRequest,
                        ListOccmDemandSignalDeliveryFulfillmentsResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryFulfillmentsResponse apply(
                            ListOccmDemandSignalDeliveryFulfillmentsRequest request) {
                        return client.listOccmDemandSignalDeliveryFulfillments(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryFulfillmentsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalDeliveryFulfillmentSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalDeliveryFulfillmentSummary>
                            apply(ListOccmDemandSignalDeliveryFulfillmentsResponse response) {
                        return response.getOccmDemandSignalDeliveryFulfillmentCollection()
                                .getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalDeliveryHoldingAvailabilities operation. This iterable will fetch more
     * data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>
            listOccmDemandSignalDeliveryHoldingAvailabilitiesResponseIterator(
                    final ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder,
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest,
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse, String>() {
                    @Override
                    public String apply(
                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder>,
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
                                                    .Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest,
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse apply(
                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request) {
                        return client.listOccmDemandSignalDeliveryHoldingAvailabilities(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryHoldingAvailabilitySummary}
     * objects contained in responses from the listOccmDemandSignalDeliveryHoldingAvailabilities
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryHoldingAvailabilitySummary}
     *     objects contained in responses received from the service.
     */
    public Iterable<
                    com.oracle.bmc.capacitymanagement.model
                            .OccmDemandSignalDeliveryHoldingAvailabilitySummary>
            listOccmDemandSignalDeliveryHoldingAvailabilitiesRecordIterator(
                    final ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder,
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest,
                ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse,
                com.oracle.bmc.capacitymanagement.model
                        .OccmDemandSignalDeliveryHoldingAvailabilitySummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse, String>() {
                    @Override
                    public String apply(
                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest.Builder>,
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest
                                                    .Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest,
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse apply(
                            ListOccmDemandSignalDeliveryHoldingAvailabilitiesRequest request) {
                        return client.listOccmDemandSignalDeliveryHoldingAvailabilities(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalDeliveryHoldingAvailabilitySummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalDeliveryHoldingAvailabilitySummary>
                            apply(
                                    ListOccmDemandSignalDeliveryHoldingAvailabilitiesResponse
                                            response) {
                        return response.getOccmDemandSignalDeliveryHoldingAvailabilityCollection()
                                .getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalDeliveryResources operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalDeliveryResourcesResponse>
            listOccmDemandSignalDeliveryResourcesResponseIterator(
                    final ListOccmDemandSignalDeliveryResourcesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalDeliveryResourcesRequest.Builder,
                ListOccmDemandSignalDeliveryResourcesRequest,
                ListOccmDemandSignalDeliveryResourcesResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryResourcesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryResourcesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryResourcesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveryResourcesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryResourcesRequest.Builder>,
                        ListOccmDemandSignalDeliveryResourcesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryResourcesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryResourcesRequest,
                        ListOccmDemandSignalDeliveryResourcesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesResponse apply(
                            ListOccmDemandSignalDeliveryResourcesRequest request) {
                        return client.listOccmDemandSignalDeliveryResources(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryResourceSummary} objects
     * contained in responses from the listOccmDemandSignalDeliveryResources operation. This
     * iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryResourceSummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryResourceSummary>
            listOccmDemandSignalDeliveryResourcesRecordIterator(
                    final ListOccmDemandSignalDeliveryResourcesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalDeliveryResourcesRequest.Builder,
                ListOccmDemandSignalDeliveryResourcesRequest,
                ListOccmDemandSignalDeliveryResourcesResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalDeliveryResourceSummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalDeliveryResourcesRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesRequest.Builder get() {
                        return ListOccmDemandSignalDeliveryResourcesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryResourcesResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalDeliveryResourcesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalDeliveryResourcesRequest.Builder>,
                        ListOccmDemandSignalDeliveryResourcesRequest>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalDeliveryResourcesRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryResourcesRequest,
                        ListOccmDemandSignalDeliveryResourcesResponse>() {
                    @Override
                    public ListOccmDemandSignalDeliveryResourcesResponse apply(
                            ListOccmDemandSignalDeliveryResourcesRequest request) {
                        return client.listOccmDemandSignalDeliveryResources(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalDeliveryResourcesResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalDeliveryResourceSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalDeliveryResourceSummary>
                            apply(ListOccmDemandSignalDeliveryResourcesResponse response) {
                        return response.getOccmDemandSignalDeliveryResourceCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalItemFulfillments operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalItemFulfillmentsResponse>
            listOccmDemandSignalItemFulfillmentsResponseIterator(
                    final ListOccmDemandSignalItemFulfillmentsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalItemFulfillmentsRequest.Builder,
                ListOccmDemandSignalItemFulfillmentsRequest,
                ListOccmDemandSignalItemFulfillmentsResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalItemFulfillmentsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsRequest.Builder get() {
                        return ListOccmDemandSignalItemFulfillmentsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemFulfillmentsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalItemFulfillmentsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalItemFulfillmentsRequest.Builder>,
                        ListOccmDemandSignalItemFulfillmentsRequest>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalItemFulfillmentsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemFulfillmentsRequest,
                        ListOccmDemandSignalItemFulfillmentsResponse>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsResponse apply(
                            ListOccmDemandSignalItemFulfillmentsRequest request) {
                        return client.listOccmDemandSignalItemFulfillments(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillmentSummary} objects
     * contained in responses from the listOccmDemandSignalItemFulfillments operation. This iterable
     * will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillmentSummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillmentSummary>
            listOccmDemandSignalItemFulfillmentsRecordIterator(
                    final ListOccmDemandSignalItemFulfillmentsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalItemFulfillmentsRequest.Builder,
                ListOccmDemandSignalItemFulfillmentsRequest,
                ListOccmDemandSignalItemFulfillmentsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemFulfillmentSummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalItemFulfillmentsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsRequest.Builder get() {
                        return ListOccmDemandSignalItemFulfillmentsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemFulfillmentsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalItemFulfillmentsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalItemFulfillmentsRequest.Builder>,
                        ListOccmDemandSignalItemFulfillmentsRequest>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalItemFulfillmentsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemFulfillmentsRequest,
                        ListOccmDemandSignalItemFulfillmentsResponse>() {
                    @Override
                    public ListOccmDemandSignalItemFulfillmentsResponse apply(
                            ListOccmDemandSignalItemFulfillmentsRequest request) {
                        return client.listOccmDemandSignalItemFulfillments(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemFulfillmentsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalItemFulfillmentSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalItemFulfillmentSummary>
                            apply(ListOccmDemandSignalItemFulfillmentsResponse response) {
                        return response.getOccmDemandSignalItemFulfillmentCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalItems operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalItemsResponse> listOccmDemandSignalItemsResponseIterator(
            final ListOccmDemandSignalItemsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalItemsRequest.Builder,
                ListOccmDemandSignalItemsRequest,
                ListOccmDemandSignalItemsResponse>(
                new java.util.function.Supplier<ListOccmDemandSignalItemsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalItemsRequest.Builder get() {
                        return ListOccmDemandSignalItemsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalItemsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalItemsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalItemsRequest.Builder>,
                        ListOccmDemandSignalItemsRequest>() {
                    @Override
                    public ListOccmDemandSignalItemsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalItemsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemsRequest, ListOccmDemandSignalItemsResponse>() {
                    @Override
                    public ListOccmDemandSignalItemsResponse apply(
                            ListOccmDemandSignalItemsRequest request) {
                        return client.listOccmDemandSignalItems(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemSummary} objects contained in
     * responses from the listOccmDemandSignalItems operation. This iterable will fetch more data
     * from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemSummary>
            listOccmDemandSignalItemsRecordIterator(
                    final ListOccmDemandSignalItemsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalItemsRequest.Builder,
                ListOccmDemandSignalItemsRequest,
                ListOccmDemandSignalItemsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalItemSummary>(
                new java.util.function.Supplier<ListOccmDemandSignalItemsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalItemsRequest.Builder get() {
                        return ListOccmDemandSignalItemsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalItemsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalItemsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalItemsRequest.Builder>,
                        ListOccmDemandSignalItemsRequest>() {
                    @Override
                    public ListOccmDemandSignalItemsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalItemsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemsRequest, ListOccmDemandSignalItemsResponse>() {
                    @Override
                    public ListOccmDemandSignalItemsResponse apply(
                            ListOccmDemandSignalItemsRequest request) {
                        return client.listOccmDemandSignalItems(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalItemsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalItemSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalItemSummary>
                            apply(ListOccmDemandSignalItemsResponse response) {
                        return response.getOccmDemandSignalItemCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignalNotificationConfs operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalNotificationConfsResponse>
            listOccmDemandSignalNotificationConfsResponseIterator(
                    final ListOccmDemandSignalNotificationConfsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalNotificationConfsRequest.Builder,
                ListOccmDemandSignalNotificationConfsRequest,
                ListOccmDemandSignalNotificationConfsResponse>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalNotificationConfsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsRequest.Builder get() {
                        return ListOccmDemandSignalNotificationConfsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalNotificationConfsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalNotificationConfsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalNotificationConfsRequest.Builder>,
                        ListOccmDemandSignalNotificationConfsRequest>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalNotificationConfsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalNotificationConfsRequest,
                        ListOccmDemandSignalNotificationConfsResponse>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsResponse apply(
                            ListOccmDemandSignalNotificationConfsRequest request) {
                        return client.listOccmDemandSignalNotificationConfs(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConfSummary} objects
     * contained in responses from the listOccmDemandSignalNotificationConfs operation. This
     * iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConfSummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConfSummary>
            listOccmDemandSignalNotificationConfsRecordIterator(
                    final ListOccmDemandSignalNotificationConfsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalNotificationConfsRequest.Builder,
                ListOccmDemandSignalNotificationConfsRequest,
                ListOccmDemandSignalNotificationConfsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalNotificationConfSummary>(
                new java.util.function.Supplier<
                        ListOccmDemandSignalNotificationConfsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsRequest.Builder get() {
                        return ListOccmDemandSignalNotificationConfsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalNotificationConfsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalNotificationConfsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalNotificationConfsRequest.Builder>,
                        ListOccmDemandSignalNotificationConfsRequest>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalNotificationConfsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalNotificationConfsRequest,
                        ListOccmDemandSignalNotificationConfsResponse>() {
                    @Override
                    public ListOccmDemandSignalNotificationConfsResponse apply(
                            ListOccmDemandSignalNotificationConfsRequest request) {
                        return client.listOccmDemandSignalNotificationConfs(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalNotificationConfsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalNotificationConfSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model
                                            .OccmDemandSignalNotificationConfSummary>
                            apply(ListOccmDemandSignalNotificationConfsResponse response) {
                        return response.getOccmDemandSignalNotificationConfCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listOccmDemandSignals operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListOccmDemandSignalsResponse> listOccmDemandSignalsResponseIterator(
            final ListOccmDemandSignalsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListOccmDemandSignalsRequest.Builder,
                ListOccmDemandSignalsRequest,
                ListOccmDemandSignalsResponse>(
                new java.util.function.Supplier<ListOccmDemandSignalsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalsRequest.Builder get() {
                        return ListOccmDemandSignalsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalsRequest.Builder>,
                        ListOccmDemandSignalsRequest>() {
                    @Override
                    public ListOccmDemandSignalsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalsRequest, ListOccmDemandSignalsResponse>() {
                    @Override
                    public ListOccmDemandSignalsResponse apply(
                            ListOccmDemandSignalsRequest request) {
                        return client.listOccmDemandSignals(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.capacitymanagement.model.OccmDemandSignalSummary} objects contained in
     * responses from the listOccmDemandSignals operation. This iterable will fetch more data from
     * the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.capacitymanagement.model.OccmDemandSignalSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.capacitymanagement.model.OccmDemandSignalSummary>
            listOccmDemandSignalsRecordIterator(final ListOccmDemandSignalsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListOccmDemandSignalsRequest.Builder,
                ListOccmDemandSignalsRequest,
                ListOccmDemandSignalsResponse,
                com.oracle.bmc.capacitymanagement.model.OccmDemandSignalSummary>(
                new java.util.function.Supplier<ListOccmDemandSignalsRequest.Builder>() {
                    @Override
                    public ListOccmDemandSignalsRequest.Builder get() {
                        return ListOccmDemandSignalsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListOccmDemandSignalsResponse, String>() {
                    @Override
                    public String apply(ListOccmDemandSignalsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListOccmDemandSignalsRequest.Builder>,
                        ListOccmDemandSignalsRequest>() {
                    @Override
                    public ListOccmDemandSignalsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListOccmDemandSignalsRequest.Builder>
                                    input) {
                        if (input.getNextPageToken() == null) {
                            return input.getRequestBuilder().build();
                        } else {
                            return input.getRequestBuilder()
                                    .page(input.getNextPageToken().orElse(null))
                                    .build();
                        }
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalsRequest, ListOccmDemandSignalsResponse>() {
                    @Override
                    public ListOccmDemandSignalsResponse apply(
                            ListOccmDemandSignalsRequest request) {
                        return client.listOccmDemandSignals(request);
                    }
                },
                new java.util.function.Function<
                        ListOccmDemandSignalsResponse,
                        java.util.List<
                                com.oracle.bmc.capacitymanagement.model
                                        .OccmDemandSignalSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.capacitymanagement.model.OccmDemandSignalSummary>
                            apply(ListOccmDemandSignalsResponse response) {
                        return response.getOccmDemandSignalCollection().getItems();
                    }
                });
    }
}
