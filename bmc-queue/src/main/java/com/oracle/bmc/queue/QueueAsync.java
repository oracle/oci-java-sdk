/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.queue;

import com.oracle.bmc.queue.requests.*;
import com.oracle.bmc.queue.responses.*;

/**
 * Use the Queue API to produce and consume messages, create queues, and manage related items. For
 * more information, see [Queue](https://docs.oracle.com/iaas/Content/queue/overview.htm).
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210201")
public interface QueueAsync extends AutoCloseable {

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
     * Deletes the message represented by the receipt from the queue. For FIFO queues, the receipt
     * identifies the message and its ordering channel; no channel selector is required. You must
     * use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to delete messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<DeleteMessageResponse> deleteMessage(
            DeleteMessageRequest request,
            com.oracle.bmc.responses.AsyncHandler<DeleteMessageRequest, DeleteMessageResponse>
                    handler);

    /**
     * Deletes multiple messages from the queue or the consumer group. Only messages from the same
     * queue/consumer group can be deleted at once. You must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to delete messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<DeleteMessagesResponse> deleteMessages(
            DeleteMessagesRequest request,
            com.oracle.bmc.responses.AsyncHandler<DeleteMessagesRequest, DeleteMessagesResponse>
                    handler);

    /**
     * Consumes messages from the queue. You must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to consume messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`. GetMessages accepts optional channelFilter query parameter that can
     * filter source channels of the messages. When channelFilter is present, service will return
     * available messages from the channel which ID exactly matched the filter. When filter is not
     * specified, messages will be returned from a random non-empty channel within a queue. For FIFO
     * queues, channelFilter selects a single ordering channel by its exact channel ID. If omitted,
     * messages are returned from a random channel with deliverable messages and no in-flight
     * messages. A FIFO response contains up to limit messages from one channel in channel order. A
     * channel can have only one receive batch in flight at a time, including single-message
     * receives. If an explicitly selected FIFO channel has any in-flight messages, the request
     * immediately returns HTTP 409 with error code ChannelBusy. This applies to both short polling
     * and long polling, regardless of timeoutInSeconds; the request does not wait or switch to
     * another channel. Checking whether a FIFO channel is idle and marking the returned messages in
     * flight must be atomic, so concurrent receives cannot deliver overlapping batches from the
     * same channel. Deleting only some messages in a batch does not allow another receive from that
     * channel. All messages in the batch must leave the in-flight state before the channel can
     * deliver another batch. Without channelFilter, busy FIFO channels are skipped. If no channel
     * can deliver, short polling returns an empty response and long polling waits up to
     * timeoutInSeconds using the normal timeout behavior. FIFO guarantees ordered delivery within a
     * channel. Applications requiring ordered processing must process entries in a returned batch
     * sequentially. Visibility expiry can cause redelivery. FIFO queues do not support consumer
     * groups.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<GetMessagesResponse> getMessages(
            GetMessagesRequest request,
            com.oracle.bmc.responses.AsyncHandler<GetMessagesRequest, GetMessagesResponse> handler);

    /**
     * Gets the statistics for the queue and its dead letter queue. You must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to get a queue's statistics. The messages endpoint may be different for different queues. Use
     * {@link #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<GetStatsResponse> getStats(
            GetStatsRequest request,
            com.oracle.bmc.responses.AsyncHandler<GetStatsRequest, GetStatsResponse> handler);

    /**
     * Gets the list of IDs of non-empty channels. It will return an approximate list of IDs of
     * non-empty channels. That information is based on the queue level statistics. API supports
     * optional channelFilter parameter which will filter the returned results according to the
     * specified filter. List of channel IDs is approximate, because statistics is refreshed once
     * per-second, and that list represents a snapshot of the past information. API is paginated.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<ListChannelsResponse> listChannels(
            ListChannelsRequest request,
            com.oracle.bmc.responses.AsyncHandler<ListChannelsRequest, ListChannelsResponse>
                    handler);

    /**
     * Puts messages into the queue. You must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to produce messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`. For FIFO queues, each message entry must include metadata.channelId. The
     * channel ID is the ordering key within the queue. FIFO queues support batch publishing. All
     * message entries in a single FIFO request must use the same metadata.channelId; a missing
     * channel ID or a batch containing different channel IDs is invalid. For FIFO queues, each
     * entry can include messageDeduplicationId. Deduplication is scoped to the queue and channel
     * and evaluated per message in request order. A successful FIFO batch request can contain mixed
     * per-message outcomes, where some messages are newly inserted and others are deduplicated
     * against existing queue messages. FIFO queues do not support consumer groups.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<PutMessagesResponse> putMessages(
            PutMessagesRequest request,
            com.oracle.bmc.responses.AsyncHandler<PutMessagesRequest, PutMessagesResponse> handler);

    /**
     * Updates the visibility of the message represented by the receipt. For FIFO queues, the
     * receipt identifies the message and its ordering channel; no channel selector is required. You
     * must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to update messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<UpdateMessageResponse> updateMessage(
            UpdateMessageRequest request,
            com.oracle.bmc.responses.AsyncHandler<UpdateMessageRequest, UpdateMessageResponse>
                    handler);

    /**
     * Updates multiple messages in the queue or the consumer group. Only messages from the same
     * queue/consumer group can be updated at once. You must use the [messages
     * endpoint](https://docs.oracle.com/iaas/Content/queue/messages.htm#messages__messages-endpoint)
     * to update messages. The messages endpoint may be different for different queues. Use {@link
     * #getQueue(GetQueueRequest, Consumer, Consumer) getQueue} to find the queue's
     * `messagesEndpoint`.
     *
     * @param request The request object containing the details to send
     * @param handler The request handler to invoke upon completion, may be null.
     * @return A Future that can be used to get the response if no AsyncHandler was provided. Note,
     *     if you provide an AsyncHandler and use the Future, some types of responses (like
     *     java.io.InputStream) may not be able to be read in both places as the underlying stream
     *     may only be consumed once.
     */
    java.util.concurrent.Future<UpdateMessagesResponse> updateMessages(
            UpdateMessagesRequest request,
            com.oracle.bmc.responses.AsyncHandler<UpdateMessagesRequest, UpdateMessagesResponse>
                    handler);
}
