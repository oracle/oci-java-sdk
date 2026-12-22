/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.dif.model;

/** Helm chart action for an OKE artifact deployment. Allowed values are "CREATE" or "DELETE". */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20250830")
public enum OkeArtifactAction implements com.oracle.bmc.http.internal.BmcEnum {
    Create("CREATE"),
    Delete("DELETE"),
    ;

    private final String value;
    private static java.util.Map<String, OkeArtifactAction> map;

    static {
        map = new java.util.HashMap<>();
        for (OkeArtifactAction v : OkeArtifactAction.values()) {
            map.put(v.getValue(), v);
        }
    }

    OkeArtifactAction(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static OkeArtifactAction create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        throw new IllegalArgumentException("Invalid OkeArtifactAction: " + key);
    }
}
