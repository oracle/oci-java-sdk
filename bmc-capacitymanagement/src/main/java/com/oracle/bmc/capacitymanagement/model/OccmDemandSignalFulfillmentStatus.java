/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.capacitymanagement.model;

/** Production fulfillment status for a demand signal item or delivery. */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20231107")
public enum OccmDemandSignalFulfillmentStatus implements com.oracle.bmc.http.internal.BmcEnum {
    NotCommitted("NOT_COMMITTED"),
    NotSupplied("NOT_SUPPLIED"),
    PartiallySupplied("PARTIALLY_SUPPLIED"),
    Supplied("SUPPLIED"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(OccmDemandSignalFulfillmentStatus.class);

    private final String value;
    private static java.util.Map<String, OccmDemandSignalFulfillmentStatus> map;

    static {
        map = new java.util.HashMap<>();
        for (OccmDemandSignalFulfillmentStatus v : OccmDemandSignalFulfillmentStatus.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    OccmDemandSignalFulfillmentStatus(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static OccmDemandSignalFulfillmentStatus create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'OccmDemandSignalFulfillmentStatus', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
