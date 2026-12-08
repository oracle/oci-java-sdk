/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.datasafe.model;

/**
 * The policy condition that can be overridden on the target during deployment. When
 * UNIFIED_AUDIT_POLICY is specified, the enabled conditions configured for unified audit policies
 * in the corresponding security policy override the existing enabled conditions on the target.
 */
@jakarta.annotation.Generated(value = "OracleSDKGenerator", comments = "API Version: 20181201")
public enum SecurityPolicyDeploymentOverridePolicyCondition
        implements com.oracle.bmc.http.internal.BmcEnum {
    UnifiedAuditPolicy("UNIFIED_AUDIT_POLICY"),

    /**
     * This value is used if a service returns a value for this enum that is not recognized by this
     * version of the SDK.
     */
    UnknownEnumValue(null);

    private static final org.slf4j.Logger LOG =
            org.slf4j.LoggerFactory.getLogger(
                    SecurityPolicyDeploymentOverridePolicyCondition.class);

    private final String value;
    private static java.util.Map<String, SecurityPolicyDeploymentOverridePolicyCondition> map;

    static {
        map = new java.util.HashMap<>();
        for (SecurityPolicyDeploymentOverridePolicyCondition v :
                SecurityPolicyDeploymentOverridePolicyCondition.values()) {
            if (v != UnknownEnumValue) {
                map.put(v.getValue(), v);
            }
        }
    }

    SecurityPolicyDeploymentOverridePolicyCondition(String value) {
        this.value = value;
    }

    @com.fasterxml.jackson.annotation.JsonValue
    public String getValue() {
        return value;
    }

    @com.fasterxml.jackson.annotation.JsonCreator
    public static SecurityPolicyDeploymentOverridePolicyCondition create(String key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }
        LOG.warn(
                "Received unknown value '{}' for enum 'SecurityPolicyDeploymentOverridePolicyCondition', returning UnknownEnumValue",
                key);
        return UnknownEnumValue;
    }
}
