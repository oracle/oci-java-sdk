/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.jms.model;

/** The fleet error reason. */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20210610")
public enum FleetErrorReason implements com.oracle.bmc.http.internal.BmcEnum {
    NoManagedInstances("NO_MANAGED_INSTANCES"),
    InventoryLog("INVENTORY_LOG"),
    GenericError("GENERIC_ERROR"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(FleetErrorReason.class);

    private final String value;
    private static java.util.Map<String, FleetErrorReason> map;

    static {
        map = new java.util.HashMap<>();
        for (FleetErrorReason v : FleetErrorReason.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    FleetErrorReason(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static FleetErrorReason create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'FleetErrorReason', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
