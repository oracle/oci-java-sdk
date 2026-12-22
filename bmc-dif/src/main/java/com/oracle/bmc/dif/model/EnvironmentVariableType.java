/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/** Type of environment variable used for Enterprise AI Hosted Application. */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
public enum EnvironmentVariableType implements com.oracle.bmc.http.internal.BmcEnum {
    Plaintext("PLAINTEXT"),
    Vault("VAULT"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(EnvironmentVariableType.class);

    private final String value;
    private static java.util.Map<String, EnvironmentVariableType> map;

    static {
        map = new java.util.HashMap<>();
        for (EnvironmentVariableType v : EnvironmentVariableType.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    EnvironmentVariableType(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static EnvironmentVariableType create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'EnvironmentVariableType', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
