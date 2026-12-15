/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms;

import com.oracle.bmc.jms.requests.*;
import com.oracle.bmc.jms.responses.*;

/**
 * Collection of helper methods that can be used to provide an {@link java.lang.Iterable} interface
 * to any list operations of JavaManagementService where multiple pages of data may be fetched. Two
 * styles of iteration are supported:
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
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
public class JavaManagementServicePaginators {
    private final JavaManagementService client;

    public JavaManagementServicePaginators(JavaManagementService client) {
        this.client = client;
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listAgentInstallers operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListAgentInstallersResponse> listAgentInstallersResponseIterator(
            final ListAgentInstallersRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListAgentInstallersRequest.Builder,
                ListAgentInstallersRequest,
                ListAgentInstallersResponse>(
                new java.util.function.Supplier<ListAgentInstallersRequest.Builder>() {
                    @Override
                    public ListAgentInstallersRequest.Builder get() {
                        return ListAgentInstallersRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListAgentInstallersResponse, String>() {
                    @Override
                    public String apply(ListAgentInstallersResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListAgentInstallersRequest.Builder>,
                        ListAgentInstallersRequest>() {
                    @Override
                    public ListAgentInstallersRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListAgentInstallersRequest.Builder>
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
                        ListAgentInstallersRequest, ListAgentInstallersResponse>() {
                    @Override
                    public ListAgentInstallersResponse apply(ListAgentInstallersRequest request) {
                        return client.listAgentInstallers(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.AgentInstallerSummary} objects contained in responses from the
     * listAgentInstallers operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.AgentInstallerSummary} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.AgentInstallerSummary>
            listAgentInstallersRecordIterator(final ListAgentInstallersRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListAgentInstallersRequest.Builder,
                ListAgentInstallersRequest,
                ListAgentInstallersResponse,
                com.oracle.bmc.jms.model.AgentInstallerSummary>(
                new java.util.function.Supplier<ListAgentInstallersRequest.Builder>() {
                    @Override
                    public ListAgentInstallersRequest.Builder get() {
                        return ListAgentInstallersRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListAgentInstallersResponse, String>() {
                    @Override
                    public String apply(ListAgentInstallersResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListAgentInstallersRequest.Builder>,
                        ListAgentInstallersRequest>() {
                    @Override
                    public ListAgentInstallersRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListAgentInstallersRequest.Builder>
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
                        ListAgentInstallersRequest, ListAgentInstallersResponse>() {
                    @Override
                    public ListAgentInstallersResponse apply(ListAgentInstallersRequest request) {
                        return client.listAgentInstallers(request);
                    }
                },
                new java.util.function.Function<
                        ListAgentInstallersResponse,
                        java.util.List<com.oracle.bmc.jms.model.AgentInstallerSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.AgentInstallerSummary> apply(
                            ListAgentInstallersResponse response) {
                        return response.getAgentInstallerCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listAnnouncements operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListAnnouncementsResponse> listAnnouncementsResponseIterator(
            final ListAnnouncementsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListAnnouncementsRequest.Builder,
                ListAnnouncementsRequest,
                ListAnnouncementsResponse>(
                new java.util.function.Supplier<ListAnnouncementsRequest.Builder>() {
                    @Override
                    public ListAnnouncementsRequest.Builder get() {
                        return ListAnnouncementsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListAnnouncementsResponse, String>() {
                    @Override
                    public String apply(ListAnnouncementsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListAnnouncementsRequest.Builder>,
                        ListAnnouncementsRequest>() {
                    @Override
                    public ListAnnouncementsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListAnnouncementsRequest.Builder>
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
                        ListAnnouncementsRequest, ListAnnouncementsResponse>() {
                    @Override
                    public ListAnnouncementsResponse apply(ListAnnouncementsRequest request) {
                        return client.listAnnouncements(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.AnnouncementSummary} objects contained in responses from the
     * listAnnouncements operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.AnnouncementSummary} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.AnnouncementSummary> listAnnouncementsRecordIterator(
            final ListAnnouncementsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListAnnouncementsRequest.Builder,
                ListAnnouncementsRequest,
                ListAnnouncementsResponse,
                com.oracle.bmc.jms.model.AnnouncementSummary>(
                new java.util.function.Supplier<ListAnnouncementsRequest.Builder>() {
                    @Override
                    public ListAnnouncementsRequest.Builder get() {
                        return ListAnnouncementsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListAnnouncementsResponse, String>() {
                    @Override
                    public String apply(ListAnnouncementsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListAnnouncementsRequest.Builder>,
                        ListAnnouncementsRequest>() {
                    @Override
                    public ListAnnouncementsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListAnnouncementsRequest.Builder>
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
                        ListAnnouncementsRequest, ListAnnouncementsResponse>() {
                    @Override
                    public ListAnnouncementsResponse apply(ListAnnouncementsRequest request) {
                        return client.listAnnouncements(request);
                    }
                },
                new java.util.function.Function<
                        ListAnnouncementsResponse,
                        java.util.List<com.oracle.bmc.jms.model.AnnouncementSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.AnnouncementSummary> apply(
                            ListAnnouncementsResponse response) {
                        return response.getAnnouncementCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listBlocklists
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListBlocklistsResponse> listBlocklistsResponseIterator(
            final ListBlocklistsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListBlocklistsRequest.Builder, ListBlocklistsRequest, ListBlocklistsResponse>(
                new java.util.function.Supplier<ListBlocklistsRequest.Builder>() {
                    @Override
                    public ListBlocklistsRequest.Builder get() {
                        return ListBlocklistsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListBlocklistsResponse, String>() {
                    @Override
                    public String apply(ListBlocklistsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListBlocklistsRequest.Builder>,
                        ListBlocklistsRequest>() {
                    @Override
                    public ListBlocklistsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListBlocklistsRequest.Builder>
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
                new java.util.function.Function<ListBlocklistsRequest, ListBlocklistsResponse>() {
                    @Override
                    public ListBlocklistsResponse apply(ListBlocklistsRequest request) {
                        return client.listBlocklists(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link com.oracle.bmc.jms.model.Blocklist}
     * objects contained in responses from the listBlocklists operation. This iterable will fetch
     * more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.Blocklist} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.Blocklist> listBlocklistsRecordIterator(
            final ListBlocklistsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListBlocklistsRequest.Builder,
                ListBlocklistsRequest,
                ListBlocklistsResponse,
                com.oracle.bmc.jms.model.Blocklist>(
                new java.util.function.Supplier<ListBlocklistsRequest.Builder>() {
                    @Override
                    public ListBlocklistsRequest.Builder get() {
                        return ListBlocklistsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListBlocklistsResponse, String>() {
                    @Override
                    public String apply(ListBlocklistsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListBlocklistsRequest.Builder>,
                        ListBlocklistsRequest>() {
                    @Override
                    public ListBlocklistsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListBlocklistsRequest.Builder>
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
                new java.util.function.Function<ListBlocklistsRequest, ListBlocklistsResponse>() {
                    @Override
                    public ListBlocklistsResponse apply(ListBlocklistsRequest request) {
                        return client.listBlocklists(request);
                    }
                },
                new java.util.function.Function<
                        ListBlocklistsResponse,
                        java.util.List<com.oracle.bmc.jms.model.Blocklist>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.Blocklist> apply(
                            ListBlocklistsResponse response) {
                        return response.getBlocklistCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listContainers
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListContainersResponse> listContainersResponseIterator(
            final ListContainersRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListContainersRequest.Builder, ListContainersRequest, ListContainersResponse>(
                new java.util.function.Supplier<ListContainersRequest.Builder>() {
                    @Override
                    public ListContainersRequest.Builder get() {
                        return ListContainersRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListContainersResponse, String>() {
                    @Override
                    public String apply(ListContainersResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListContainersRequest.Builder>,
                        ListContainersRequest>() {
                    @Override
                    public ListContainersRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListContainersRequest.Builder>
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
                new java.util.function.Function<ListContainersRequest, ListContainersResponse>() {
                    @Override
                    public ListContainersResponse apply(ListContainersRequest request) {
                        return client.listContainers(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.ContainerSummary} objects contained in responses from the
     * listContainers operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.ContainerSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.ContainerSummary> listContainersRecordIterator(
            final ListContainersRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListContainersRequest.Builder,
                ListContainersRequest,
                ListContainersResponse,
                com.oracle.bmc.jms.model.ContainerSummary>(
                new java.util.function.Supplier<ListContainersRequest.Builder>() {
                    @Override
                    public ListContainersRequest.Builder get() {
                        return ListContainersRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListContainersResponse, String>() {
                    @Override
                    public String apply(ListContainersResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListContainersRequest.Builder>,
                        ListContainersRequest>() {
                    @Override
                    public ListContainersRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListContainersRequest.Builder>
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
                new java.util.function.Function<ListContainersRequest, ListContainersResponse>() {
                    @Override
                    public ListContainersResponse apply(ListContainersRequest request) {
                        return client.listContainers(request);
                    }
                },
                new java.util.function.Function<
                        ListContainersResponse,
                        java.util.List<com.oracle.bmc.jms.model.ContainerSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.ContainerSummary> apply(
                            ListContainersResponse response) {
                        return response.getContainerCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listCryptoAnalysisResults operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListCryptoAnalysisResultsResponse> listCryptoAnalysisResultsResponseIterator(
            final ListCryptoAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListCryptoAnalysisResultsRequest.Builder,
                ListCryptoAnalysisResultsRequest,
                ListCryptoAnalysisResultsResponse>(
                new java.util.function.Supplier<ListCryptoAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListCryptoAnalysisResultsRequest.Builder get() {
                        return ListCryptoAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListCryptoAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListCryptoAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListCryptoAnalysisResultsRequest.Builder>,
                        ListCryptoAnalysisResultsRequest>() {
                    @Override
                    public ListCryptoAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListCryptoAnalysisResultsRequest.Builder>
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
                        ListCryptoAnalysisResultsRequest, ListCryptoAnalysisResultsResponse>() {
                    @Override
                    public ListCryptoAnalysisResultsResponse apply(
                            ListCryptoAnalysisResultsRequest request) {
                        return client.listCryptoAnalysisResults(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.CryptoAnalysisResultSummary} objects contained in responses from the
     * listCryptoAnalysisResults operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.CryptoAnalysisResultSummary} objects contained in responses
     *     received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.CryptoAnalysisResultSummary>
            listCryptoAnalysisResultsRecordIterator(
                    final ListCryptoAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListCryptoAnalysisResultsRequest.Builder,
                ListCryptoAnalysisResultsRequest,
                ListCryptoAnalysisResultsResponse,
                com.oracle.bmc.jms.model.CryptoAnalysisResultSummary>(
                new java.util.function.Supplier<ListCryptoAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListCryptoAnalysisResultsRequest.Builder get() {
                        return ListCryptoAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListCryptoAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListCryptoAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListCryptoAnalysisResultsRequest.Builder>,
                        ListCryptoAnalysisResultsRequest>() {
                    @Override
                    public ListCryptoAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListCryptoAnalysisResultsRequest.Builder>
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
                        ListCryptoAnalysisResultsRequest, ListCryptoAnalysisResultsResponse>() {
                    @Override
                    public ListCryptoAnalysisResultsResponse apply(
                            ListCryptoAnalysisResultsRequest request) {
                        return client.listCryptoAnalysisResults(request);
                    }
                },
                new java.util.function.Function<
                        ListCryptoAnalysisResultsResponse,
                        java.util.List<com.oracle.bmc.jms.model.CryptoAnalysisResultSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.CryptoAnalysisResultSummary>
                            apply(ListCryptoAnalysisResultsResponse response) {
                        return response.getCryptoAnalysisResultCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listDrsFiles
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListDrsFilesResponse> listDrsFilesResponseIterator(
            final ListDrsFilesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListDrsFilesRequest.Builder, ListDrsFilesRequest, ListDrsFilesResponse>(
                new java.util.function.Supplier<ListDrsFilesRequest.Builder>() {
                    @Override
                    public ListDrsFilesRequest.Builder get() {
                        return ListDrsFilesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListDrsFilesResponse, String>() {
                    @Override
                    public String apply(ListDrsFilesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListDrsFilesRequest.Builder>,
                        ListDrsFilesRequest>() {
                    @Override
                    public ListDrsFilesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListDrsFilesRequest.Builder>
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
                new java.util.function.Function<ListDrsFilesRequest, ListDrsFilesResponse>() {
                    @Override
                    public ListDrsFilesResponse apply(ListDrsFilesRequest request) {
                        return client.listDrsFiles(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.DrsFileSummary} objects contained in responses from the listDrsFiles
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.DrsFileSummary} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.DrsFileSummary> listDrsFilesRecordIterator(
            final ListDrsFilesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListDrsFilesRequest.Builder,
                ListDrsFilesRequest,
                ListDrsFilesResponse,
                com.oracle.bmc.jms.model.DrsFileSummary>(
                new java.util.function.Supplier<ListDrsFilesRequest.Builder>() {
                    @Override
                    public ListDrsFilesRequest.Builder get() {
                        return ListDrsFilesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListDrsFilesResponse, String>() {
                    @Override
                    public String apply(ListDrsFilesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListDrsFilesRequest.Builder>,
                        ListDrsFilesRequest>() {
                    @Override
                    public ListDrsFilesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListDrsFilesRequest.Builder>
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
                new java.util.function.Function<ListDrsFilesRequest, ListDrsFilesResponse>() {
                    @Override
                    public ListDrsFilesResponse apply(ListDrsFilesRequest request) {
                        return client.listDrsFiles(request);
                    }
                },
                new java.util.function.Function<
                        ListDrsFilesResponse,
                        java.util.List<com.oracle.bmc.jms.model.DrsFileSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.DrsFileSummary> apply(
                            ListDrsFilesResponse response) {
                        return response.getDrsFileCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listFleetDiagnoses operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListFleetDiagnosesResponse> listFleetDiagnosesResponseIterator(
            final ListFleetDiagnosesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListFleetDiagnosesRequest.Builder,
                ListFleetDiagnosesRequest,
                ListFleetDiagnosesResponse>(
                new java.util.function.Supplier<ListFleetDiagnosesRequest.Builder>() {
                    @Override
                    public ListFleetDiagnosesRequest.Builder get() {
                        return ListFleetDiagnosesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetDiagnosesResponse, String>() {
                    @Override
                    public String apply(ListFleetDiagnosesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetDiagnosesRequest.Builder>,
                        ListFleetDiagnosesRequest>() {
                    @Override
                    public ListFleetDiagnosesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetDiagnosesRequest.Builder>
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
                        ListFleetDiagnosesRequest, ListFleetDiagnosesResponse>() {
                    @Override
                    public ListFleetDiagnosesResponse apply(ListFleetDiagnosesRequest request) {
                        return client.listFleetDiagnoses(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.FleetDiagnosisSummary} objects contained in responses from the
     * listFleetDiagnoses operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.FleetDiagnosisSummary} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.FleetDiagnosisSummary>
            listFleetDiagnosesRecordIterator(final ListFleetDiagnosesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListFleetDiagnosesRequest.Builder,
                ListFleetDiagnosesRequest,
                ListFleetDiagnosesResponse,
                com.oracle.bmc.jms.model.FleetDiagnosisSummary>(
                new java.util.function.Supplier<ListFleetDiagnosesRequest.Builder>() {
                    @Override
                    public ListFleetDiagnosesRequest.Builder get() {
                        return ListFleetDiagnosesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetDiagnosesResponse, String>() {
                    @Override
                    public String apply(ListFleetDiagnosesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetDiagnosesRequest.Builder>,
                        ListFleetDiagnosesRequest>() {
                    @Override
                    public ListFleetDiagnosesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetDiagnosesRequest.Builder>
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
                        ListFleetDiagnosesRequest, ListFleetDiagnosesResponse>() {
                    @Override
                    public ListFleetDiagnosesResponse apply(ListFleetDiagnosesRequest request) {
                        return client.listFleetDiagnoses(request);
                    }
                },
                new java.util.function.Function<
                        ListFleetDiagnosesResponse,
                        java.util.List<com.oracle.bmc.jms.model.FleetDiagnosisSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.FleetDiagnosisSummary> apply(
                            ListFleetDiagnosesResponse response) {
                        return response.getFleetDiagnosisCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listFleetErrors operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListFleetErrorsResponse> listFleetErrorsResponseIterator(
            final ListFleetErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListFleetErrorsRequest.Builder, ListFleetErrorsRequest, ListFleetErrorsResponse>(
                new java.util.function.Supplier<ListFleetErrorsRequest.Builder>() {
                    @Override
                    public ListFleetErrorsRequest.Builder get() {
                        return ListFleetErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetErrorsResponse, String>() {
                    @Override
                    public String apply(ListFleetErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetErrorsRequest.Builder>,
                        ListFleetErrorsRequest>() {
                    @Override
                    public ListFleetErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetErrorsRequest.Builder>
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
                new java.util.function.Function<ListFleetErrorsRequest, ListFleetErrorsResponse>() {
                    @Override
                    public ListFleetErrorsResponse apply(ListFleetErrorsRequest request) {
                        return client.listFleetErrors(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.FleetErrorSummary} objects contained in responses from the
     * listFleetErrors operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.FleetErrorSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.FleetErrorSummary> listFleetErrorsRecordIterator(
            final ListFleetErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListFleetErrorsRequest.Builder,
                ListFleetErrorsRequest,
                ListFleetErrorsResponse,
                com.oracle.bmc.jms.model.FleetErrorSummary>(
                new java.util.function.Supplier<ListFleetErrorsRequest.Builder>() {
                    @Override
                    public ListFleetErrorsRequest.Builder get() {
                        return ListFleetErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetErrorsResponse, String>() {
                    @Override
                    public String apply(ListFleetErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetErrorsRequest.Builder>,
                        ListFleetErrorsRequest>() {
                    @Override
                    public ListFleetErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetErrorsRequest.Builder>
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
                new java.util.function.Function<ListFleetErrorsRequest, ListFleetErrorsResponse>() {
                    @Override
                    public ListFleetErrorsResponse apply(ListFleetErrorsRequest request) {
                        return client.listFleetErrors(request);
                    }
                },
                new java.util.function.Function<
                        ListFleetErrorsResponse,
                        java.util.List<com.oracle.bmc.jms.model.FleetErrorSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.FleetErrorSummary> apply(
                            ListFleetErrorsResponse response) {
                        return response.getFleetErrorCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listFleets
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListFleetsResponse> listFleetsResponseIterator(
            final ListFleetsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListFleetsRequest.Builder, ListFleetsRequest, ListFleetsResponse>(
                new java.util.function.Supplier<ListFleetsRequest.Builder>() {
                    @Override
                    public ListFleetsRequest.Builder get() {
                        return ListFleetsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetsResponse, String>() {
                    @Override
                    public String apply(ListFleetsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetsRequest.Builder>,
                        ListFleetsRequest>() {
                    @Override
                    public ListFleetsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetsRequest.Builder>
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
                new java.util.function.Function<ListFleetsRequest, ListFleetsResponse>() {
                    @Override
                    public ListFleetsResponse apply(ListFleetsRequest request) {
                        return client.listFleets(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.FleetSummary} objects contained in responses from the listFleets
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.FleetSummary} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.FleetSummary> listFleetsRecordIterator(
            final ListFleetsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListFleetsRequest.Builder,
                ListFleetsRequest,
                ListFleetsResponse,
                com.oracle.bmc.jms.model.FleetSummary>(
                new java.util.function.Supplier<ListFleetsRequest.Builder>() {
                    @Override
                    public ListFleetsRequest.Builder get() {
                        return ListFleetsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListFleetsResponse, String>() {
                    @Override
                    public String apply(ListFleetsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListFleetsRequest.Builder>,
                        ListFleetsRequest>() {
                    @Override
                    public ListFleetsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListFleetsRequest.Builder>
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
                new java.util.function.Function<ListFleetsRequest, ListFleetsResponse>() {
                    @Override
                    public ListFleetsResponse apply(ListFleetsRequest request) {
                        return client.listFleets(request);
                    }
                },
                new java.util.function.Function<
                        ListFleetsResponse,
                        java.util.List<com.oracle.bmc.jms.model.FleetSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.FleetSummary> apply(
                            ListFleetsResponse response) {
                        return response.getFleetCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listInstallationSites operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListInstallationSitesResponse> listInstallationSitesResponseIterator(
            final ListInstallationSitesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListInstallationSitesRequest.Builder,
                ListInstallationSitesRequest,
                ListInstallationSitesResponse>(
                new java.util.function.Supplier<ListInstallationSitesRequest.Builder>() {
                    @Override
                    public ListInstallationSitesRequest.Builder get() {
                        return ListInstallationSitesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListInstallationSitesResponse, String>() {
                    @Override
                    public String apply(ListInstallationSitesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListInstallationSitesRequest.Builder>,
                        ListInstallationSitesRequest>() {
                    @Override
                    public ListInstallationSitesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListInstallationSitesRequest.Builder>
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
                        ListInstallationSitesRequest, ListInstallationSitesResponse>() {
                    @Override
                    public ListInstallationSitesResponse apply(
                            ListInstallationSitesRequest request) {
                        return client.listInstallationSites(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.InstallationSiteSummary} objects contained in responses from the
     * listInstallationSites operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.InstallationSiteSummary} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.InstallationSiteSummary>
            listInstallationSitesRecordIterator(final ListInstallationSitesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListInstallationSitesRequest.Builder,
                ListInstallationSitesRequest,
                ListInstallationSitesResponse,
                com.oracle.bmc.jms.model.InstallationSiteSummary>(
                new java.util.function.Supplier<ListInstallationSitesRequest.Builder>() {
                    @Override
                    public ListInstallationSitesRequest.Builder get() {
                        return ListInstallationSitesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListInstallationSitesResponse, String>() {
                    @Override
                    public String apply(ListInstallationSitesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListInstallationSitesRequest.Builder>,
                        ListInstallationSitesRequest>() {
                    @Override
                    public ListInstallationSitesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListInstallationSitesRequest.Builder>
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
                        ListInstallationSitesRequest, ListInstallationSitesResponse>() {
                    @Override
                    public ListInstallationSitesResponse apply(
                            ListInstallationSitesRequest request) {
                        return client.listInstallationSites(request);
                    }
                },
                new java.util.function.Function<
                        ListInstallationSitesResponse,
                        java.util.List<com.oracle.bmc.jms.model.InstallationSiteSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.InstallationSiteSummary> apply(
                            ListInstallationSitesResponse response) {
                        return response.getInstallationSiteCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listJavaFamilies operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListJavaFamiliesResponse> listJavaFamiliesResponseIterator(
            final ListJavaFamiliesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListJavaFamiliesRequest.Builder, ListJavaFamiliesRequest, ListJavaFamiliesResponse>(
                new java.util.function.Supplier<ListJavaFamiliesRequest.Builder>() {
                    @Override
                    public ListJavaFamiliesRequest.Builder get() {
                        return ListJavaFamiliesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJavaFamiliesResponse, String>() {
                    @Override
                    public String apply(ListJavaFamiliesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaFamiliesRequest.Builder>,
                        ListJavaFamiliesRequest>() {
                    @Override
                    public ListJavaFamiliesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaFamiliesRequest.Builder>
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
                        ListJavaFamiliesRequest, ListJavaFamiliesResponse>() {
                    @Override
                    public ListJavaFamiliesResponse apply(ListJavaFamiliesRequest request) {
                        return client.listJavaFamilies(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.JavaFamilySummary} objects contained in responses from the
     * listJavaFamilies operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.JavaFamilySummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.JavaFamilySummary> listJavaFamiliesRecordIterator(
            final ListJavaFamiliesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListJavaFamiliesRequest.Builder,
                ListJavaFamiliesRequest,
                ListJavaFamiliesResponse,
                com.oracle.bmc.jms.model.JavaFamilySummary>(
                new java.util.function.Supplier<ListJavaFamiliesRequest.Builder>() {
                    @Override
                    public ListJavaFamiliesRequest.Builder get() {
                        return ListJavaFamiliesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJavaFamiliesResponse, String>() {
                    @Override
                    public String apply(ListJavaFamiliesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaFamiliesRequest.Builder>,
                        ListJavaFamiliesRequest>() {
                    @Override
                    public ListJavaFamiliesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaFamiliesRequest.Builder>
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
                        ListJavaFamiliesRequest, ListJavaFamiliesResponse>() {
                    @Override
                    public ListJavaFamiliesResponse apply(ListJavaFamiliesRequest request) {
                        return client.listJavaFamilies(request);
                    }
                },
                new java.util.function.Function<
                        ListJavaFamiliesResponse,
                        java.util.List<com.oracle.bmc.jms.model.JavaFamilySummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.JavaFamilySummary> apply(
                            ListJavaFamiliesResponse response) {
                        return response.getJavaFamilyCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listJavaMigrationAnalysisResults operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListJavaMigrationAnalysisResultsResponse>
            listJavaMigrationAnalysisResultsResponseIterator(
                    final ListJavaMigrationAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListJavaMigrationAnalysisResultsRequest.Builder,
                ListJavaMigrationAnalysisResultsRequest,
                ListJavaMigrationAnalysisResultsResponse>(
                new java.util.function.Supplier<ListJavaMigrationAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsRequest.Builder get() {
                        return ListJavaMigrationAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListJavaMigrationAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListJavaMigrationAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaMigrationAnalysisResultsRequest.Builder>,
                        ListJavaMigrationAnalysisResultsRequest>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaMigrationAnalysisResultsRequest.Builder>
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
                        ListJavaMigrationAnalysisResultsRequest,
                        ListJavaMigrationAnalysisResultsResponse>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsResponse apply(
                            ListJavaMigrationAnalysisResultsRequest request) {
                        return client.listJavaMigrationAnalysisResults(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary} objects contained in responses
     * from the listJavaMigrationAnalysisResults operation. This iterable will fetch more data from
     * the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary>
            listJavaMigrationAnalysisResultsRecordIterator(
                    final ListJavaMigrationAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListJavaMigrationAnalysisResultsRequest.Builder,
                ListJavaMigrationAnalysisResultsRequest,
                ListJavaMigrationAnalysisResultsResponse,
                com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary>(
                new java.util.function.Supplier<ListJavaMigrationAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsRequest.Builder get() {
                        return ListJavaMigrationAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListJavaMigrationAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListJavaMigrationAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaMigrationAnalysisResultsRequest.Builder>,
                        ListJavaMigrationAnalysisResultsRequest>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaMigrationAnalysisResultsRequest.Builder>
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
                        ListJavaMigrationAnalysisResultsRequest,
                        ListJavaMigrationAnalysisResultsResponse>() {
                    @Override
                    public ListJavaMigrationAnalysisResultsResponse apply(
                            ListJavaMigrationAnalysisResultsRequest request) {
                        return client.listJavaMigrationAnalysisResults(request);
                    }
                },
                new java.util.function.Function<
                        ListJavaMigrationAnalysisResultsResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.jms.model.JavaMigrationAnalysisResultSummary>
                            apply(ListJavaMigrationAnalysisResultsResponse response) {
                        return response.getJavaMigrationAnalysisResultCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listJavaReleases operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListJavaReleasesResponse> listJavaReleasesResponseIterator(
            final ListJavaReleasesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListJavaReleasesRequest.Builder, ListJavaReleasesRequest, ListJavaReleasesResponse>(
                new java.util.function.Supplier<ListJavaReleasesRequest.Builder>() {
                    @Override
                    public ListJavaReleasesRequest.Builder get() {
                        return ListJavaReleasesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJavaReleasesResponse, String>() {
                    @Override
                    public String apply(ListJavaReleasesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaReleasesRequest.Builder>,
                        ListJavaReleasesRequest>() {
                    @Override
                    public ListJavaReleasesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaReleasesRequest.Builder>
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
                        ListJavaReleasesRequest, ListJavaReleasesResponse>() {
                    @Override
                    public ListJavaReleasesResponse apply(ListJavaReleasesRequest request) {
                        return client.listJavaReleases(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.JavaReleaseSummary} objects contained in responses from the
     * listJavaReleases operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.JavaReleaseSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.JavaReleaseSummary> listJavaReleasesRecordIterator(
            final ListJavaReleasesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListJavaReleasesRequest.Builder,
                ListJavaReleasesRequest,
                ListJavaReleasesResponse,
                com.oracle.bmc.jms.model.JavaReleaseSummary>(
                new java.util.function.Supplier<ListJavaReleasesRequest.Builder>() {
                    @Override
                    public ListJavaReleasesRequest.Builder get() {
                        return ListJavaReleasesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJavaReleasesResponse, String>() {
                    @Override
                    public String apply(ListJavaReleasesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJavaReleasesRequest.Builder>,
                        ListJavaReleasesRequest>() {
                    @Override
                    public ListJavaReleasesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJavaReleasesRequest.Builder>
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
                        ListJavaReleasesRequest, ListJavaReleasesResponse>() {
                    @Override
                    public ListJavaReleasesResponse apply(ListJavaReleasesRequest request) {
                        return client.listJavaReleases(request);
                    }
                },
                new java.util.function.Function<
                        ListJavaReleasesResponse,
                        java.util.List<com.oracle.bmc.jms.model.JavaReleaseSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.JavaReleaseSummary> apply(
                            ListJavaReleasesResponse response) {
                        return response.getJavaReleaseCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listJmsPlugins
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListJmsPluginsResponse> listJmsPluginsResponseIterator(
            final ListJmsPluginsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListJmsPluginsRequest.Builder, ListJmsPluginsRequest, ListJmsPluginsResponse>(
                new java.util.function.Supplier<ListJmsPluginsRequest.Builder>() {
                    @Override
                    public ListJmsPluginsRequest.Builder get() {
                        return ListJmsPluginsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJmsPluginsResponse, String>() {
                    @Override
                    public String apply(ListJmsPluginsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJmsPluginsRequest.Builder>,
                        ListJmsPluginsRequest>() {
                    @Override
                    public ListJmsPluginsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJmsPluginsRequest.Builder>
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
                new java.util.function.Function<ListJmsPluginsRequest, ListJmsPluginsResponse>() {
                    @Override
                    public ListJmsPluginsResponse apply(ListJmsPluginsRequest request) {
                        return client.listJmsPlugins(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.JmsPluginSummary} objects contained in responses from the
     * listJmsPlugins operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.JmsPluginSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.JmsPluginSummary> listJmsPluginsRecordIterator(
            final ListJmsPluginsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListJmsPluginsRequest.Builder,
                ListJmsPluginsRequest,
                ListJmsPluginsResponse,
                com.oracle.bmc.jms.model.JmsPluginSummary>(
                new java.util.function.Supplier<ListJmsPluginsRequest.Builder>() {
                    @Override
                    public ListJmsPluginsRequest.Builder get() {
                        return ListJmsPluginsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJmsPluginsResponse, String>() {
                    @Override
                    public String apply(ListJmsPluginsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJmsPluginsRequest.Builder>,
                        ListJmsPluginsRequest>() {
                    @Override
                    public ListJmsPluginsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJmsPluginsRequest.Builder>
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
                new java.util.function.Function<ListJmsPluginsRequest, ListJmsPluginsResponse>() {
                    @Override
                    public ListJmsPluginsResponse apply(ListJmsPluginsRequest request) {
                        return client.listJmsPlugins(request);
                    }
                },
                new java.util.function.Function<
                        ListJmsPluginsResponse,
                        java.util.List<com.oracle.bmc.jms.model.JmsPluginSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.JmsPluginSummary> apply(
                            ListJmsPluginsResponse response) {
                        return response.getJmsPluginCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listJreUsage
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListJreUsageResponse> listJreUsageResponseIterator(
            final ListJreUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListJreUsageRequest.Builder, ListJreUsageRequest, ListJreUsageResponse>(
                new java.util.function.Supplier<ListJreUsageRequest.Builder>() {
                    @Override
                    public ListJreUsageRequest.Builder get() {
                        return ListJreUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJreUsageResponse, String>() {
                    @Override
                    public String apply(ListJreUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJreUsageRequest.Builder>,
                        ListJreUsageRequest>() {
                    @Override
                    public ListJreUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJreUsageRequest.Builder>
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
                new java.util.function.Function<ListJreUsageRequest, ListJreUsageResponse>() {
                    @Override
                    public ListJreUsageResponse apply(ListJreUsageRequest request) {
                        return client.listJreUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link com.oracle.bmc.jms.model.JreUsage}
     * objects contained in responses from the listJreUsage operation. This iterable will fetch more
     * data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.JreUsage} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.JreUsage> listJreUsageRecordIterator(
            final ListJreUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListJreUsageRequest.Builder,
                ListJreUsageRequest,
                ListJreUsageResponse,
                com.oracle.bmc.jms.model.JreUsage>(
                new java.util.function.Supplier<ListJreUsageRequest.Builder>() {
                    @Override
                    public ListJreUsageRequest.Builder get() {
                        return ListJreUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListJreUsageResponse, String>() {
                    @Override
                    public String apply(ListJreUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListJreUsageRequest.Builder>,
                        ListJreUsageRequest>() {
                    @Override
                    public ListJreUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListJreUsageRequest.Builder>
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
                new java.util.function.Function<ListJreUsageRequest, ListJreUsageResponse>() {
                    @Override
                    public ListJreUsageResponse apply(ListJreUsageRequest request) {
                        return client.listJreUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListJreUsageResponse, java.util.List<com.oracle.bmc.jms.model.JreUsage>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.JreUsage> apply(
                            ListJreUsageResponse response) {
                        return response.getJreUsageCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listLabels
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListLabelsResponse> listLabelsResponseIterator(
            final ListLabelsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListLabelsRequest.Builder, ListLabelsRequest, ListLabelsResponse>(
                new java.util.function.Supplier<ListLabelsRequest.Builder>() {
                    @Override
                    public ListLabelsRequest.Builder get() {
                        return ListLabelsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLabelsResponse, String>() {
                    @Override
                    public String apply(ListLabelsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLabelsRequest.Builder>,
                        ListLabelsRequest>() {
                    @Override
                    public ListLabelsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLabelsRequest.Builder>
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
                new java.util.function.Function<ListLabelsRequest, ListLabelsResponse>() {
                    @Override
                    public ListLabelsResponse apply(ListLabelsRequest request) {
                        return client.listLabels(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.LabelSummary} objects contained in responses from the listLabels
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.LabelSummary} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.LabelSummary> listLabelsRecordIterator(
            final ListLabelsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListLabelsRequest.Builder,
                ListLabelsRequest,
                ListLabelsResponse,
                com.oracle.bmc.jms.model.LabelSummary>(
                new java.util.function.Supplier<ListLabelsRequest.Builder>() {
                    @Override
                    public ListLabelsRequest.Builder get() {
                        return ListLabelsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLabelsResponse, String>() {
                    @Override
                    public String apply(ListLabelsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLabelsRequest.Builder>,
                        ListLabelsRequest>() {
                    @Override
                    public ListLabelsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLabelsRequest.Builder>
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
                new java.util.function.Function<ListLabelsRequest, ListLabelsResponse>() {
                    @Override
                    public ListLabelsResponse apply(ListLabelsRequest request) {
                        return client.listLabels(request);
                    }
                },
                new java.util.function.Function<
                        ListLabelsResponse,
                        java.util.List<com.oracle.bmc.jms.model.LabelSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.LabelSummary> apply(
                            ListLabelsResponse response) {
                        return response.getLabelCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listLibraryApplicationUsage operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListLibraryApplicationUsageResponse>
            listLibraryApplicationUsageResponseIterator(
                    final ListLibraryApplicationUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListLibraryApplicationUsageRequest.Builder,
                ListLibraryApplicationUsageRequest,
                ListLibraryApplicationUsageResponse>(
                new java.util.function.Supplier<ListLibraryApplicationUsageRequest.Builder>() {
                    @Override
                    public ListLibraryApplicationUsageRequest.Builder get() {
                        return ListLibraryApplicationUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLibraryApplicationUsageResponse, String>() {
                    @Override
                    public String apply(ListLibraryApplicationUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLibraryApplicationUsageRequest.Builder>,
                        ListLibraryApplicationUsageRequest>() {
                    @Override
                    public ListLibraryApplicationUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLibraryApplicationUsageRequest.Builder>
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
                        ListLibraryApplicationUsageRequest, ListLibraryApplicationUsageResponse>() {
                    @Override
                    public ListLibraryApplicationUsageResponse apply(
                            ListLibraryApplicationUsageRequest request) {
                        return client.listLibraryApplicationUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.LibraryApplicationUsageSummary} objects contained in responses from
     * the listLibraryApplicationUsage operation. This iterable will fetch more data from the server
     * as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.LibraryApplicationUsageSummary} objects contained in responses
     *     received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.LibraryApplicationUsageSummary>
            listLibraryApplicationUsageRecordIterator(
                    final ListLibraryApplicationUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListLibraryApplicationUsageRequest.Builder,
                ListLibraryApplicationUsageRequest,
                ListLibraryApplicationUsageResponse,
                com.oracle.bmc.jms.model.LibraryApplicationUsageSummary>(
                new java.util.function.Supplier<ListLibraryApplicationUsageRequest.Builder>() {
                    @Override
                    public ListLibraryApplicationUsageRequest.Builder get() {
                        return ListLibraryApplicationUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLibraryApplicationUsageResponse, String>() {
                    @Override
                    public String apply(ListLibraryApplicationUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLibraryApplicationUsageRequest.Builder>,
                        ListLibraryApplicationUsageRequest>() {
                    @Override
                    public ListLibraryApplicationUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLibraryApplicationUsageRequest.Builder>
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
                        ListLibraryApplicationUsageRequest, ListLibraryApplicationUsageResponse>() {
                    @Override
                    public ListLibraryApplicationUsageResponse apply(
                            ListLibraryApplicationUsageRequest request) {
                        return client.listLibraryApplicationUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListLibraryApplicationUsageResponse,
                        java.util.List<com.oracle.bmc.jms.model.LibraryApplicationUsageSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.LibraryApplicationUsageSummary>
                            apply(ListLibraryApplicationUsageResponse response) {
                        return response.getLibraryApplicationUsageCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listLibraryManagedInstanceUsage operation. This iterable will fetch more data from the server
     * as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListLibraryManagedInstanceUsageResponse>
            listLibraryManagedInstanceUsageResponseIterator(
                    final ListLibraryManagedInstanceUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListLibraryManagedInstanceUsageRequest.Builder,
                ListLibraryManagedInstanceUsageRequest,
                ListLibraryManagedInstanceUsageResponse>(
                new java.util.function.Supplier<ListLibraryManagedInstanceUsageRequest.Builder>() {
                    @Override
                    public ListLibraryManagedInstanceUsageRequest.Builder get() {
                        return ListLibraryManagedInstanceUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLibraryManagedInstanceUsageResponse, String>() {
                    @Override
                    public String apply(ListLibraryManagedInstanceUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLibraryManagedInstanceUsageRequest.Builder>,
                        ListLibraryManagedInstanceUsageRequest>() {
                    @Override
                    public ListLibraryManagedInstanceUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLibraryManagedInstanceUsageRequest.Builder>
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
                        ListLibraryManagedInstanceUsageRequest,
                        ListLibraryManagedInstanceUsageResponse>() {
                    @Override
                    public ListLibraryManagedInstanceUsageResponse apply(
                            ListLibraryManagedInstanceUsageRequest request) {
                        return client.listLibraryManagedInstanceUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary} objects contained in responses
     * from the listLibraryManagedInstanceUsage operation. This iterable will fetch more data from
     * the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary>
            listLibraryManagedInstanceUsageRecordIterator(
                    final ListLibraryManagedInstanceUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListLibraryManagedInstanceUsageRequest.Builder,
                ListLibraryManagedInstanceUsageRequest,
                ListLibraryManagedInstanceUsageResponse,
                com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary>(
                new java.util.function.Supplier<ListLibraryManagedInstanceUsageRequest.Builder>() {
                    @Override
                    public ListLibraryManagedInstanceUsageRequest.Builder get() {
                        return ListLibraryManagedInstanceUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListLibraryManagedInstanceUsageResponse, String>() {
                    @Override
                    public String apply(ListLibraryManagedInstanceUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListLibraryManagedInstanceUsageRequest.Builder>,
                        ListLibraryManagedInstanceUsageRequest>() {
                    @Override
                    public ListLibraryManagedInstanceUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListLibraryManagedInstanceUsageRequest.Builder>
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
                        ListLibraryManagedInstanceUsageRequest,
                        ListLibraryManagedInstanceUsageResponse>() {
                    @Override
                    public ListLibraryManagedInstanceUsageResponse apply(
                            ListLibraryManagedInstanceUsageRequest request) {
                        return client.listLibraryManagedInstanceUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListLibraryManagedInstanceUsageResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.jms.model.LibraryManagedInstanceUsageSummary>
                            apply(ListLibraryManagedInstanceUsageResponse response) {
                        return response.getLibraryManagedInstanceUsageCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listPerformanceTuningAnalysisResults operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListPerformanceTuningAnalysisResultsResponse>
            listPerformanceTuningAnalysisResultsResponseIterator(
                    final ListPerformanceTuningAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListPerformanceTuningAnalysisResultsRequest.Builder,
                ListPerformanceTuningAnalysisResultsRequest,
                ListPerformanceTuningAnalysisResultsResponse>(
                new java.util.function.Supplier<
                        ListPerformanceTuningAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsRequest.Builder get() {
                        return ListPerformanceTuningAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListPerformanceTuningAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListPerformanceTuningAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListPerformanceTuningAnalysisResultsRequest.Builder>,
                        ListPerformanceTuningAnalysisResultsRequest>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListPerformanceTuningAnalysisResultsRequest.Builder>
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
                        ListPerformanceTuningAnalysisResultsRequest,
                        ListPerformanceTuningAnalysisResultsResponse>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsResponse apply(
                            ListPerformanceTuningAnalysisResultsRequest request) {
                        return client.listPerformanceTuningAnalysisResults(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.PerformanceTuningAnalysisResultSummary} objects contained in
     * responses from the listPerformanceTuningAnalysisResults operation. This iterable will fetch
     * more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.PerformanceTuningAnalysisResultSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.PerformanceTuningAnalysisResultSummary>
            listPerformanceTuningAnalysisResultsRecordIterator(
                    final ListPerformanceTuningAnalysisResultsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListPerformanceTuningAnalysisResultsRequest.Builder,
                ListPerformanceTuningAnalysisResultsRequest,
                ListPerformanceTuningAnalysisResultsResponse,
                com.oracle.bmc.jms.model.PerformanceTuningAnalysisResultSummary>(
                new java.util.function.Supplier<
                        ListPerformanceTuningAnalysisResultsRequest.Builder>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsRequest.Builder get() {
                        return ListPerformanceTuningAnalysisResultsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<
                        ListPerformanceTuningAnalysisResultsResponse, String>() {
                    @Override
                    public String apply(ListPerformanceTuningAnalysisResultsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListPerformanceTuningAnalysisResultsRequest.Builder>,
                        ListPerformanceTuningAnalysisResultsRequest>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListPerformanceTuningAnalysisResultsRequest.Builder>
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
                        ListPerformanceTuningAnalysisResultsRequest,
                        ListPerformanceTuningAnalysisResultsResponse>() {
                    @Override
                    public ListPerformanceTuningAnalysisResultsResponse apply(
                            ListPerformanceTuningAnalysisResultsRequest request) {
                        return client.listPerformanceTuningAnalysisResults(request);
                    }
                },
                new java.util.function.Function<
                        ListPerformanceTuningAnalysisResultsResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model
                                        .PerformanceTuningAnalysisResultSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.jms.model.PerformanceTuningAnalysisResultSummary>
                            apply(ListPerformanceTuningAnalysisResultsResponse response) {
                        return response.getPerformanceTuningAnalysisResultCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listPluginErrors operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListPluginErrorsResponse> listPluginErrorsResponseIterator(
            final ListPluginErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListPluginErrorsRequest.Builder, ListPluginErrorsRequest, ListPluginErrorsResponse>(
                new java.util.function.Supplier<ListPluginErrorsRequest.Builder>() {
                    @Override
                    public ListPluginErrorsRequest.Builder get() {
                        return ListPluginErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListPluginErrorsResponse, String>() {
                    @Override
                    public String apply(ListPluginErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListPluginErrorsRequest.Builder>,
                        ListPluginErrorsRequest>() {
                    @Override
                    public ListPluginErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListPluginErrorsRequest.Builder>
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
                        ListPluginErrorsRequest, ListPluginErrorsResponse>() {
                    @Override
                    public ListPluginErrorsResponse apply(ListPluginErrorsRequest request) {
                        return client.listPluginErrors(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.PluginErrorSummary} objects contained in responses from the
     * listPluginErrors operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.PluginErrorSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.PluginErrorSummary> listPluginErrorsRecordIterator(
            final ListPluginErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListPluginErrorsRequest.Builder,
                ListPluginErrorsRequest,
                ListPluginErrorsResponse,
                com.oracle.bmc.jms.model.PluginErrorSummary>(
                new java.util.function.Supplier<ListPluginErrorsRequest.Builder>() {
                    @Override
                    public ListPluginErrorsRequest.Builder get() {
                        return ListPluginErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListPluginErrorsResponse, String>() {
                    @Override
                    public String apply(ListPluginErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListPluginErrorsRequest.Builder>,
                        ListPluginErrorsRequest>() {
                    @Override
                    public ListPluginErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListPluginErrorsRequest.Builder>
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
                        ListPluginErrorsRequest, ListPluginErrorsResponse>() {
                    @Override
                    public ListPluginErrorsResponse apply(ListPluginErrorsRequest request) {
                        return client.listPluginErrors(request);
                    }
                },
                new java.util.function.Function<
                        ListPluginErrorsResponse,
                        java.util.List<com.oracle.bmc.jms.model.PluginErrorSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.PluginErrorSummary> apply(
                            ListPluginErrorsResponse response) {
                        return response.getPluginErrorCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listTaskSchedules operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListTaskSchedulesResponse> listTaskSchedulesResponseIterator(
            final ListTaskSchedulesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListTaskSchedulesRequest.Builder,
                ListTaskSchedulesRequest,
                ListTaskSchedulesResponse>(
                new java.util.function.Supplier<ListTaskSchedulesRequest.Builder>() {
                    @Override
                    public ListTaskSchedulesRequest.Builder get() {
                        return ListTaskSchedulesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListTaskSchedulesResponse, String>() {
                    @Override
                    public String apply(ListTaskSchedulesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListTaskSchedulesRequest.Builder>,
                        ListTaskSchedulesRequest>() {
                    @Override
                    public ListTaskSchedulesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListTaskSchedulesRequest.Builder>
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
                        ListTaskSchedulesRequest, ListTaskSchedulesResponse>() {
                    @Override
                    public ListTaskSchedulesResponse apply(ListTaskSchedulesRequest request) {
                        return client.listTaskSchedules(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.TaskScheduleSummary} objects contained in responses from the
     * listTaskSchedules operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.TaskScheduleSummary} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.TaskScheduleSummary> listTaskSchedulesRecordIterator(
            final ListTaskSchedulesRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListTaskSchedulesRequest.Builder,
                ListTaskSchedulesRequest,
                ListTaskSchedulesResponse,
                com.oracle.bmc.jms.model.TaskScheduleSummary>(
                new java.util.function.Supplier<ListTaskSchedulesRequest.Builder>() {
                    @Override
                    public ListTaskSchedulesRequest.Builder get() {
                        return ListTaskSchedulesRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListTaskSchedulesResponse, String>() {
                    @Override
                    public String apply(ListTaskSchedulesResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListTaskSchedulesRequest.Builder>,
                        ListTaskSchedulesRequest>() {
                    @Override
                    public ListTaskSchedulesRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListTaskSchedulesRequest.Builder>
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
                        ListTaskSchedulesRequest, ListTaskSchedulesResponse>() {
                    @Override
                    public ListTaskSchedulesResponse apply(ListTaskSchedulesRequest request) {
                        return client.listTaskSchedules(request);
                    }
                },
                new java.util.function.Function<
                        ListTaskSchedulesResponse,
                        java.util.List<com.oracle.bmc.jms.model.TaskScheduleSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.TaskScheduleSummary> apply(
                            ListTaskSchedulesResponse response) {
                        return response.getTaskScheduleCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listUncorrelatedPackageApplicationUsage operation. This iterable will fetch more data from
     * the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListUncorrelatedPackageApplicationUsageResponse>
            listUncorrelatedPackageApplicationUsageResponseIterator(
                    final ListUncorrelatedPackageApplicationUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListUncorrelatedPackageApplicationUsageRequest.Builder,
                ListUncorrelatedPackageApplicationUsageRequest,
                ListUncorrelatedPackageApplicationUsageResponse>(
                new java.util.function.Supplier<
                        ListUncorrelatedPackageApplicationUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageRequest.Builder get() {
                        return ListUncorrelatedPackageApplicationUsageRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageApplicationUsageResponse, String>() {
                    @Override
                    public String apply(ListUncorrelatedPackageApplicationUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageApplicationUsageRequest.Builder>,
                        ListUncorrelatedPackageApplicationUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageApplicationUsageRequest.Builder>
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
                        ListUncorrelatedPackageApplicationUsageRequest,
                        ListUncorrelatedPackageApplicationUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageResponse apply(
                            ListUncorrelatedPackageApplicationUsageRequest request) {
                        return client.listUncorrelatedPackageApplicationUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.UncorrelatedPackageApplicationUsageSummary} objects contained in
     * responses from the listUncorrelatedPackageApplicationUsage operation. This iterable will
     * fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.UncorrelatedPackageApplicationUsageSummary} objects contained in
     *     responses received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.UncorrelatedPackageApplicationUsageSummary>
            listUncorrelatedPackageApplicationUsageRecordIterator(
                    final ListUncorrelatedPackageApplicationUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListUncorrelatedPackageApplicationUsageRequest.Builder,
                ListUncorrelatedPackageApplicationUsageRequest,
                ListUncorrelatedPackageApplicationUsageResponse,
                com.oracle.bmc.jms.model.UncorrelatedPackageApplicationUsageSummary>(
                new java.util.function.Supplier<
                        ListUncorrelatedPackageApplicationUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageRequest.Builder get() {
                        return ListUncorrelatedPackageApplicationUsageRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageApplicationUsageResponse, String>() {
                    @Override
                    public String apply(ListUncorrelatedPackageApplicationUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageApplicationUsageRequest.Builder>,
                        ListUncorrelatedPackageApplicationUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageApplicationUsageRequest.Builder>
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
                        ListUncorrelatedPackageApplicationUsageRequest,
                        ListUncorrelatedPackageApplicationUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageApplicationUsageResponse apply(
                            ListUncorrelatedPackageApplicationUsageRequest request) {
                        return client.listUncorrelatedPackageApplicationUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageApplicationUsageResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model
                                        .UncorrelatedPackageApplicationUsageSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.jms.model
                                            .UncorrelatedPackageApplicationUsageSummary>
                            apply(ListUncorrelatedPackageApplicationUsageResponse response) {
                        return response.getUncorrelatedPackageApplicationUsageCollection()
                                .getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listUncorrelatedPackageManagedInstanceUsage operation. This iterable will fetch more data
     * from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListUncorrelatedPackageManagedInstanceUsageResponse>
            listUncorrelatedPackageManagedInstanceUsageResponseIterator(
                    final ListUncorrelatedPackageManagedInstanceUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListUncorrelatedPackageManagedInstanceUsageRequest.Builder,
                ListUncorrelatedPackageManagedInstanceUsageRequest,
                ListUncorrelatedPackageManagedInstanceUsageResponse>(
                new java.util.function.Supplier<
                        ListUncorrelatedPackageManagedInstanceUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageRequest.Builder get() {
                        return ListUncorrelatedPackageManagedInstanceUsageRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageManagedInstanceUsageResponse, String>() {
                    @Override
                    public String apply(
                            ListUncorrelatedPackageManagedInstanceUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageManagedInstanceUsageRequest.Builder>,
                        ListUncorrelatedPackageManagedInstanceUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageManagedInstanceUsageRequest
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
                        ListUncorrelatedPackageManagedInstanceUsageRequest,
                        ListUncorrelatedPackageManagedInstanceUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageResponse apply(
                            ListUncorrelatedPackageManagedInstanceUsageRequest request) {
                        return client.listUncorrelatedPackageManagedInstanceUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.UncorrelatedPackageManagedInstanceUsageSummary} objects contained in
     * responses from the listUncorrelatedPackageManagedInstanceUsage operation. This iterable will
     * fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.UncorrelatedPackageManagedInstanceUsageSummary} objects
     *     contained in responses received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.UncorrelatedPackageManagedInstanceUsageSummary>
            listUncorrelatedPackageManagedInstanceUsageRecordIterator(
                    final ListUncorrelatedPackageManagedInstanceUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListUncorrelatedPackageManagedInstanceUsageRequest.Builder,
                ListUncorrelatedPackageManagedInstanceUsageRequest,
                ListUncorrelatedPackageManagedInstanceUsageResponse,
                com.oracle.bmc.jms.model.UncorrelatedPackageManagedInstanceUsageSummary>(
                new java.util.function.Supplier<
                        ListUncorrelatedPackageManagedInstanceUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageRequest.Builder get() {
                        return ListUncorrelatedPackageManagedInstanceUsageRequest.builder()
                                .copy(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageManagedInstanceUsageResponse, String>() {
                    @Override
                    public String apply(
                            ListUncorrelatedPackageManagedInstanceUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageManagedInstanceUsageRequest.Builder>,
                        ListUncorrelatedPackageManagedInstanceUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageManagedInstanceUsageRequest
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
                        ListUncorrelatedPackageManagedInstanceUsageRequest,
                        ListUncorrelatedPackageManagedInstanceUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageManagedInstanceUsageResponse apply(
                            ListUncorrelatedPackageManagedInstanceUsageRequest request) {
                        return client.listUncorrelatedPackageManagedInstanceUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageManagedInstanceUsageResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model
                                        .UncorrelatedPackageManagedInstanceUsageSummary>>() {
                    @Override
                    public java.util.List<
                                    com.oracle.bmc.jms.model
                                            .UncorrelatedPackageManagedInstanceUsageSummary>
                            apply(ListUncorrelatedPackageManagedInstanceUsageResponse response) {
                        return response.getUncorrelatedPackageManagedInstanceUsageCollection()
                                .getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listUncorrelatedPackageUsage operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListUncorrelatedPackageUsageResponse>
            listUncorrelatedPackageUsageResponseIterator(
                    final ListUncorrelatedPackageUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListUncorrelatedPackageUsageRequest.Builder,
                ListUncorrelatedPackageUsageRequest,
                ListUncorrelatedPackageUsageResponse>(
                new java.util.function.Supplier<ListUncorrelatedPackageUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageUsageRequest.Builder get() {
                        return ListUncorrelatedPackageUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListUncorrelatedPackageUsageResponse, String>() {
                    @Override
                    public String apply(ListUncorrelatedPackageUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageUsageRequest.Builder>,
                        ListUncorrelatedPackageUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageUsageRequest.Builder>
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
                        ListUncorrelatedPackageUsageRequest,
                        ListUncorrelatedPackageUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageUsageResponse apply(
                            ListUncorrelatedPackageUsageRequest request) {
                        return client.listUncorrelatedPackageUsage(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary} objects contained in responses from
     * the listUncorrelatedPackageUsage operation. This iterable will fetch more data from the
     * server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary} objects contained in responses
     *     received from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary>
            listUncorrelatedPackageUsageRecordIterator(
                    final ListUncorrelatedPackageUsageRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListUncorrelatedPackageUsageRequest.Builder,
                ListUncorrelatedPackageUsageRequest,
                ListUncorrelatedPackageUsageResponse,
                com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary>(
                new java.util.function.Supplier<ListUncorrelatedPackageUsageRequest.Builder>() {
                    @Override
                    public ListUncorrelatedPackageUsageRequest.Builder get() {
                        return ListUncorrelatedPackageUsageRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListUncorrelatedPackageUsageResponse, String>() {
                    @Override
                    public String apply(ListUncorrelatedPackageUsageResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListUncorrelatedPackageUsageRequest.Builder>,
                        ListUncorrelatedPackageUsageRequest>() {
                    @Override
                    public ListUncorrelatedPackageUsageRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListUncorrelatedPackageUsageRequest.Builder>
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
                        ListUncorrelatedPackageUsageRequest,
                        ListUncorrelatedPackageUsageResponse>() {
                    @Override
                    public ListUncorrelatedPackageUsageResponse apply(
                            ListUncorrelatedPackageUsageRequest request) {
                        return client.listUncorrelatedPackageUsage(request);
                    }
                },
                new java.util.function.Function<
                        ListUncorrelatedPackageUsageResponse,
                        java.util.List<
                                com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.UncorrelatedPackageUsageSummary>
                            apply(ListUncorrelatedPackageUsageResponse response) {
                        return response.getUncorrelatedPackageUsageCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the listWorkItems
     * operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListWorkItemsResponse> listWorkItemsResponseIterator(
            final ListWorkItemsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListWorkItemsRequest.Builder, ListWorkItemsRequest, ListWorkItemsResponse>(
                new java.util.function.Supplier<ListWorkItemsRequest.Builder>() {
                    @Override
                    public ListWorkItemsRequest.Builder get() {
                        return ListWorkItemsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkItemsResponse, String>() {
                    @Override
                    public String apply(ListWorkItemsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkItemsRequest.Builder>,
                        ListWorkItemsRequest>() {
                    @Override
                    public ListWorkItemsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkItemsRequest.Builder>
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
                new java.util.function.Function<ListWorkItemsRequest, ListWorkItemsResponse>() {
                    @Override
                    public ListWorkItemsResponse apply(ListWorkItemsRequest request) {
                        return client.listWorkItems(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.WorkItemSummary} objects contained in responses from the
     * listWorkItems operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.WorkItemSummary} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.WorkItemSummary> listWorkItemsRecordIterator(
            final ListWorkItemsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListWorkItemsRequest.Builder,
                ListWorkItemsRequest,
                ListWorkItemsResponse,
                com.oracle.bmc.jms.model.WorkItemSummary>(
                new java.util.function.Supplier<ListWorkItemsRequest.Builder>() {
                    @Override
                    public ListWorkItemsRequest.Builder get() {
                        return ListWorkItemsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkItemsResponse, String>() {
                    @Override
                    public String apply(ListWorkItemsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkItemsRequest.Builder>,
                        ListWorkItemsRequest>() {
                    @Override
                    public ListWorkItemsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkItemsRequest.Builder>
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
                new java.util.function.Function<ListWorkItemsRequest, ListWorkItemsResponse>() {
                    @Override
                    public ListWorkItemsResponse apply(ListWorkItemsRequest request) {
                        return client.listWorkItems(request);
                    }
                },
                new java.util.function.Function<
                        ListWorkItemsResponse,
                        java.util.List<com.oracle.bmc.jms.model.WorkItemSummary>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.WorkItemSummary> apply(
                            ListWorkItemsResponse response) {
                        return response.getWorkItemCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listWorkRequestErrors operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListWorkRequestErrorsResponse> listWorkRequestErrorsResponseIterator(
            final ListWorkRequestErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListWorkRequestErrorsRequest.Builder,
                ListWorkRequestErrorsRequest,
                ListWorkRequestErrorsResponse>(
                new java.util.function.Supplier<ListWorkRequestErrorsRequest.Builder>() {
                    @Override
                    public ListWorkRequestErrorsRequest.Builder get() {
                        return ListWorkRequestErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestErrorsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestErrorsRequest.Builder>,
                        ListWorkRequestErrorsRequest>() {
                    @Override
                    public ListWorkRequestErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestErrorsRequest.Builder>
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
                        ListWorkRequestErrorsRequest, ListWorkRequestErrorsResponse>() {
                    @Override
                    public ListWorkRequestErrorsResponse apply(
                            ListWorkRequestErrorsRequest request) {
                        return client.listWorkRequestErrors(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.WorkRequestError} objects contained in responses from the
     * listWorkRequestErrors operation. This iterable will fetch more data from the server as
     * needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.WorkRequestError} objects contained in responses received from
     *     the service.
     */
    public Iterable<com.oracle.bmc.jms.model.WorkRequestError> listWorkRequestErrorsRecordIterator(
            final ListWorkRequestErrorsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListWorkRequestErrorsRequest.Builder,
                ListWorkRequestErrorsRequest,
                ListWorkRequestErrorsResponse,
                com.oracle.bmc.jms.model.WorkRequestError>(
                new java.util.function.Supplier<ListWorkRequestErrorsRequest.Builder>() {
                    @Override
                    public ListWorkRequestErrorsRequest.Builder get() {
                        return ListWorkRequestErrorsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestErrorsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestErrorsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestErrorsRequest.Builder>,
                        ListWorkRequestErrorsRequest>() {
                    @Override
                    public ListWorkRequestErrorsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestErrorsRequest.Builder>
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
                        ListWorkRequestErrorsRequest, ListWorkRequestErrorsResponse>() {
                    @Override
                    public ListWorkRequestErrorsResponse apply(
                            ListWorkRequestErrorsRequest request) {
                        return client.listWorkRequestErrors(request);
                    }
                },
                new java.util.function.Function<
                        ListWorkRequestErrorsResponse,
                        java.util.List<com.oracle.bmc.jms.model.WorkRequestError>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.WorkRequestError> apply(
                            ListWorkRequestErrorsResponse response) {
                        return response.getWorkRequestErrorCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listWorkRequestLogs operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListWorkRequestLogsResponse> listWorkRequestLogsResponseIterator(
            final ListWorkRequestLogsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListWorkRequestLogsRequest.Builder,
                ListWorkRequestLogsRequest,
                ListWorkRequestLogsResponse>(
                new java.util.function.Supplier<ListWorkRequestLogsRequest.Builder>() {
                    @Override
                    public ListWorkRequestLogsRequest.Builder get() {
                        return ListWorkRequestLogsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestLogsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestLogsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestLogsRequest.Builder>,
                        ListWorkRequestLogsRequest>() {
                    @Override
                    public ListWorkRequestLogsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestLogsRequest.Builder>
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
                        ListWorkRequestLogsRequest, ListWorkRequestLogsResponse>() {
                    @Override
                    public ListWorkRequestLogsResponse apply(ListWorkRequestLogsRequest request) {
                        return client.listWorkRequestLogs(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.WorkRequestLogEntry} objects contained in responses from the
     * listWorkRequestLogs operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.WorkRequestLogEntry} objects contained in responses received
     *     from the service.
     */
    public Iterable<com.oracle.bmc.jms.model.WorkRequestLogEntry> listWorkRequestLogsRecordIterator(
            final ListWorkRequestLogsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListWorkRequestLogsRequest.Builder,
                ListWorkRequestLogsRequest,
                ListWorkRequestLogsResponse,
                com.oracle.bmc.jms.model.WorkRequestLogEntry>(
                new java.util.function.Supplier<ListWorkRequestLogsRequest.Builder>() {
                    @Override
                    public ListWorkRequestLogsRequest.Builder get() {
                        return ListWorkRequestLogsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestLogsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestLogsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestLogsRequest.Builder>,
                        ListWorkRequestLogsRequest>() {
                    @Override
                    public ListWorkRequestLogsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestLogsRequest.Builder>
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
                        ListWorkRequestLogsRequest, ListWorkRequestLogsResponse>() {
                    @Override
                    public ListWorkRequestLogsResponse apply(ListWorkRequestLogsRequest request) {
                        return client.listWorkRequestLogs(request);
                    }
                },
                new java.util.function.Function<
                        ListWorkRequestLogsResponse,
                        java.util.List<com.oracle.bmc.jms.model.WorkRequestLogEntry>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.WorkRequestLogEntry> apply(
                            ListWorkRequestLogsResponse response) {
                        return response.getWorkRequestLogEntryCollection().getItems();
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the responses received from the
     * listWorkRequests operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the responses
     *     received from the service.
     */
    public Iterable<ListWorkRequestsResponse> listWorkRequestsResponseIterator(
            final ListWorkRequestsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseIterable<
                ListWorkRequestsRequest.Builder, ListWorkRequestsRequest, ListWorkRequestsResponse>(
                new java.util.function.Supplier<ListWorkRequestsRequest.Builder>() {
                    @Override
                    public ListWorkRequestsRequest.Builder get() {
                        return ListWorkRequestsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestsRequest.Builder>,
                        ListWorkRequestsRequest>() {
                    @Override
                    public ListWorkRequestsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestsRequest.Builder>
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
                        ListWorkRequestsRequest, ListWorkRequestsResponse>() {
                    @Override
                    public ListWorkRequestsResponse apply(ListWorkRequestsRequest request) {
                        return client.listWorkRequests(request);
                    }
                });
    }

    /**
     * Creates a new iterable which will iterate over the {@link
     * com.oracle.bmc.jms.model.WorkRequest} objects contained in responses from the
     * listWorkRequests operation. This iterable will fetch more data from the server as needed.
     *
     * @param request a request which can be sent to the service operation
     * @return an {@link java.lang.Iterable} which can be used to iterate over the {@link
     *     com.oracle.bmc.jms.model.WorkRequest} objects contained in responses received from the
     *     service.
     */
    public Iterable<com.oracle.bmc.jms.model.WorkRequest> listWorkRequestsRecordIterator(
            final ListWorkRequestsRequest request) {
        return new com.oracle.bmc.paginator.internal.ResponseRecordIterable<
                ListWorkRequestsRequest.Builder,
                ListWorkRequestsRequest,
                ListWorkRequestsResponse,
                com.oracle.bmc.jms.model.WorkRequest>(
                new java.util.function.Supplier<ListWorkRequestsRequest.Builder>() {
                    @Override
                    public ListWorkRequestsRequest.Builder get() {
                        return ListWorkRequestsRequest.builder().copy(request);
                    }
                },
                new java.util.function.Function<ListWorkRequestsResponse, String>() {
                    @Override
                    public String apply(ListWorkRequestsResponse response) {
                        return response.getOpcNextPage();
                    }
                },
                new java.util.function.Function<
                        com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                ListWorkRequestsRequest.Builder>,
                        ListWorkRequestsRequest>() {
                    @Override
                    public ListWorkRequestsRequest apply(
                            com.oracle.bmc.paginator.internal.RequestBuilderAndToken<
                                            ListWorkRequestsRequest.Builder>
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
                        ListWorkRequestsRequest, ListWorkRequestsResponse>() {
                    @Override
                    public ListWorkRequestsResponse apply(ListWorkRequestsRequest request) {
                        return client.listWorkRequests(request);
                    }
                },
                new java.util.function.Function<
                        ListWorkRequestsResponse,
                        java.util.List<com.oracle.bmc.jms.model.WorkRequest>>() {
                    @Override
                    public java.util.List<com.oracle.bmc.jms.model.WorkRequest> apply(
                            ListWorkRequestsResponse response) {
                        return response.getWorkRequestCollection().getItems();
                    }
                });
    }
}
