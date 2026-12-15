/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.redis;

import com.oracle.bmc.redis.requests.*;
import com.oracle.bmc.redis.responses.*;

/**
 * Use the OCI Cache API to create and manage clusters. A cluster is a memory-based storage
 * solution. For more information, see [OCI
 * Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm). The OCI Cache API provides both
 * IPv4-only and dual-stack (IPv4 and IPv6) endpoints. By default, OCI-published SDKs and the CLIs
 * use IPv4-only endpoints. Use a dual-stack endpoint to connect over IPv4 or IPv6 while remaining
 * compatible with IPv4-only endpoints. Dual-stack endpoints use the following format: {@code
 * https://{service}.{region}.ds.oci.{secondLevelDomain}}.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20220315")
public interface RedisClusterAsync extends AutoCloseable {

    /** Rebuilds the client from scratch. Useful to refresh certificates. */
    void refreshClient();

    /**
     * Sets the endpoint to call (ex, https://www.example.com).
     *
     * @param endpoint The endpoint of the serice.
     */
    void setEndpoint(String endpoint);

    /** Gets the set endpoint for REST call (ex, https://www.example.com) */
    String getEndpoint();

    /**
     * Sets the region to call (ex, Region.US_PHOENIX_1).
     *
     * <p>Note, this will call {@link #setEndpoint(String) setEndpoint} after resolving the
     * endpoint. If the service is not available in this region, however, an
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
     * Attach existing OCI cache users to a redis cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<AttachOciCacheUsersResponse> attachOciCacheUsers(
            AttachOciCacheUsersRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            AttachOciCacheUsersRequest, AttachOciCacheUsersResponse>
                    handler);

    /**
     * Cancels the specified work request.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<CancelWorkRequestResponse> cancelWorkRequest(
            CancelWorkRequestRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            CancelWorkRequestRequest, CancelWorkRequestResponse>
                    handler);

    /**
     * Moves an OCI Cache cluster into a different compartment within the same tenancy. A cluster is
     * a memory-based storage solution. For more information, see [OCI
     * Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ChangeRedisClusterCompartmentResponse>
            changeRedisClusterCompartment(
                    ChangeRedisClusterCompartmentRequest request,
                    com.oracle.bmc.responses.AsyncHandler<
                                    ChangeRedisClusterCompartmentRequest,
                                    ChangeRedisClusterCompartmentResponse>
                            handler);

    /**
     * Converts an existing cluster into a secondary cluster by transforming it into a replica cache
     * that replicates data from the specified primary cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ConvertToSecondaryClusterResponse> convertToSecondaryCluster(
            ConvertToSecondaryClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ConvertToSecondaryClusterRequest, ConvertToSecondaryClusterResponse>
                    handler);

    /**
     * Converts a secondary cluster into a standalone cluster so that it operates as an independent
     * cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ConvertToStandaloneClusterResponse> convertToStandaloneCluster(
            ConvertToStandaloneClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ConvertToStandaloneClusterRequest, ConvertToStandaloneClusterResponse>
                    handler);

    /**
     * Creates a new OCI Cache cluster. A cluster is a memory-based storage solution. You can
     * optionally initialize the cluster data by restoring from an OCI Cache Backup (backupId) or by
     * importing from Object Storage RDB file(s) (importFromObjectStorageDetails). For more
     * information, see [OCI Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<CreateRedisClusterResponse> createRedisCluster(
            CreateRedisClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            CreateRedisClusterRequest, CreateRedisClusterResponse>
                    handler);

    /**
     * Deletes the specified OCI Cache cluster. A cluster is a memory-based storage solution. For
     * more information, see [OCI Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<DeleteRedisClusterResponse> deleteRedisCluster(
            DeleteRedisClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            DeleteRedisClusterRequest, DeleteRedisClusterResponse>
                    handler);

    /**
     * Detach existing OCI cache users to a redis cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<DetachOciCacheUsersResponse> detachOciCacheUsers(
            DetachOciCacheUsersRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            DetachOciCacheUsersRequest, DetachOciCacheUsersResponse>
                    handler);

    /**
     * Retrieves the specified OCI Cache cluster. A cluster is a memory-based storage solution. For
     * more information, see [OCI Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<GetRedisClusterResponse> getRedisCluster(
            GetRedisClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<GetRedisClusterRequest, GetRedisClusterResponse>
                    handler);

    /**
     * Gets the status of the work request with the given ID.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<GetWorkRequestResponse> getWorkRequest(
            GetWorkRequestRequest request,
            com.oracle.bmc.responses.AsyncHandler<GetWorkRequestRequest, GetWorkRequestResponse>
                    handler);

    /**
     * Gets a list of associated OCI cache users for a redis cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListAttachedOciCacheUsersResponse> listAttachedOciCacheUsers(
            ListAttachedOciCacheUsersRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ListAttachedOciCacheUsersRequest, ListAttachedOciCacheUsersResponse>
                    handler);

    /**
     * Gets the list of all nodes in a cluster.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListRedisClusterNodesResponse> listRedisClusterNodes(
            ListRedisClusterNodesRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ListRedisClusterNodesRequest, ListRedisClusterNodesResponse>
                    handler);

    /**
     * Lists the OCI Cache clusters in the specified compartment. A cluster is a memory-based
     * storage solution. For more information, see [OCI
     * Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListRedisClustersResponse> listRedisClusters(
            ListRedisClustersRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ListRedisClustersRequest, ListRedisClustersResponse>
                    handler);

    /**
     * Returns a list of errors for a given work request.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListWorkRequestErrorsResponse> listWorkRequestErrors(
            ListWorkRequestErrorsRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ListWorkRequestErrorsRequest, ListWorkRequestErrorsResponse>
                    handler);

    /**
     * Returns a list of logs for a given work request.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListWorkRequestLogsResponse> listWorkRequestLogs(
            ListWorkRequestLogsRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            ListWorkRequestLogsRequest, ListWorkRequestLogsResponse>
                    handler);

    /**
     * Lists the work requests in a compartment.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListWorkRequestsResponse> listWorkRequests(
            ListWorkRequestsRequest request,
            com.oracle.bmc.responses.AsyncHandler<ListWorkRequestsRequest, ListWorkRequestsResponse>
                    handler);

    /**
     * Switchover the roles between a secondary cluster and its primary cluster, making the
     * secondary cluster the new primary and the original primary its secondary.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<SwitchoverResponse> switchover(
            SwitchoverRequest request,
            com.oracle.bmc.responses.AsyncHandler<SwitchoverRequest, SwitchoverResponse> handler);

    /**
     * Updates the specified OCI Cache cluster. A cluster is a memory-based storage solution. For
     * more information, see [OCI Cache](https://docs.oracle.com/iaas/Content/ocicache/home.htm).
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<UpdateRedisClusterResponse> updateRedisCluster(
            UpdateRedisClusterRequest request,
            com.oracle.bmc.responses.AsyncHandler<
                            UpdateRedisClusterRequest, UpdateRedisClusterResponse>
                    handler);
}
