/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/** The type of trail deviation. */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20181201")
public enum TrailDeviationType implements com.oracle.bmc.http.internal.BmcEnum {
    RetentionWindowExceeded("RETENTION_WINDOW_EXCEEDED"),
    StartDateDeviation("START_DATE_DEVIATION"),
    StatusDeviation("STATUS_DEVIATION"),
    AutoPurgeDeviation("AUTO_PURGE_DEVIATION"),
    UpdateLastArchivalTimeDeviation("UPDATE_LAST_ARCHIVAL_TIME_DEVIATION"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(TrailDeviationType.class);

    private final String value;
    private static java.util.Map<String, TrailDeviationType> map;

    static {
        map = new java.util.HashMap<>();
        for (TrailDeviationType v : TrailDeviationType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    TrailDeviationType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static TrailDeviationType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'TrailDeviationType', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
