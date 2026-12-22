/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/** Service for the stack */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
public enum Service implements com.oracle.bmc.http.internal.BmcEnum {
    Adb("ADB"),
    Ggcs("GGCS"),
    Objectstorage("OBJECTSTORAGE"),
    Genai("GENAI"),
    Dataflow("DATAFLOW"),
    Aidataplatform("AIDATAPLATFORM"),
    Omk("OMK"),
    Oke("OKE"),
    Managedkafka("MANAGEDKAFKA"),
    Cache("CACHE"),
    Dataintegration("DATAINTEGRATION"),
    Enterpriseai("ENTERPRISEAI"),
    Opensearch("OPENSEARCH"),
    Postgresql("POSTGRESQL"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger(Service.class);

    private final String value;
    private static java.util.Map<String, Service> map;

    static {
        map = new java.util.HashMap<>();
        for (Service v : Service.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    Service(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static Service create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn("Received unknown value '{}' for enum 'Service', returning UnknownEnumValue", key);
        return UnknownEnumValue;
    }
}
