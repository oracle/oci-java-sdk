/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.queue.model;

/**
 * The queue type. STANDARD queues provide fair subqueues through channels without a FIFO ordering
 * guarantee. FIFO queues guarantee ordering within each queue and channel. Messages in different
 * channels can be processed independently, and there is no ordering guarantee across channels. FIFO
 * queues do not support consumer groups.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210201")
public enum QueueType implements com.oracle.bmc.http.internal.BmcEnum {
    Standard("STANDARD"),
    Fifo("FIFO"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(QueueType.class);

    private final String value;
    private static java.util.Map<String, QueueType> map;

    static {
        map = new java.util.HashMap<>();
        for (QueueType v : QueueType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    QueueType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static QueueType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'QueueType', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
