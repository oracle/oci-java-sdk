/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.auth;

import com.oracle.bmc.ConfigFileReader;
import com.oracle.bmc.auth.internal.ConfigFileDelegationTokenUtils;
import org.junit.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ConfigFileAuthenticationDetailsProviderTest {

    @Test
    public void loadConfigFileResourcePrincipalAuthenticationDetailsProviderFromConfigFileTest()
            throws IOException {
        try (MockedStatic<ResourcePrincipalAuthenticationDetailsProvider> providers =
                Mockito.mockStatic(ResourcePrincipalAuthenticationDetailsProvider.class)) {
            ResourcePrincipalAuthenticationDetailsProvider mockRp =
                    Mockito.mock(ResourcePrincipalAuthenticationDetailsProvider.class);
            ResourcePrincipalAuthenticationDetailsProvider
                            .ResourcePrincipalAuthenticationDetailsProviderBuilder
                    mockRpBuilder =
                            Mockito.mock(
                                    ResourcePrincipalAuthenticationDetailsProvider
                                            .ResourcePrincipalAuthenticationDetailsProviderBuilder
                                            .class);
            providers
                    .when(ResourcePrincipalAuthenticationDetailsProvider::builder)
                    .thenReturn(mockRpBuilder);
            Mockito.when(mockRpBuilder.build()).thenReturn(mockRp);

            final ConfigFileReader.ConfigFile configFile =
                    ConfigFileReader.parse(
                            "src/test/resources/unit_test_config_resource_principal", "DEFAULT");
            final ConfigFileAuthenticationDetailsProvider configFileAuthenticationDetailsProvider =
                    new ConfigFileAuthenticationDetailsProvider(configFile);

            assertTrue(
                    configFileAuthenticationDetailsProvider.delegate
                            instanceof
                            ConfigFileAuthenticationDetailsProvider
                                    .ConfigFileResourcePrincipalAuthenticationDetailsProvider);
            assertEquals(
                    ConfigFileDelegationTokenUtils.parseAndGetToken(configFile),
                    "test_delegation_token_resource_principal");
        }
    }

    @Test
    public void loadConfigFileInstancePrincipalAuthenticationDetailsProviderFromConfigFileTest()
            throws IOException {

        try (MockedStatic<InstancePrincipalsAuthenticationDetailsProvider> providers =
                Mockito.mockStatic(InstancePrincipalsAuthenticationDetailsProvider.class)) {
            InstancePrincipalsAuthenticationDetailsProvider mockIp =
                    Mockito.mock(InstancePrincipalsAuthenticationDetailsProvider.class);
            InstancePrincipalsAuthenticationDetailsProvider
                            .InstancePrincipalsAuthenticationDetailsProviderBuilder
                    mockIpBuilder =
                            Mockito.mock(
                                    InstancePrincipalsAuthenticationDetailsProvider
                                            .InstancePrincipalsAuthenticationDetailsProviderBuilder
                                            .class);
            providers
                    .when(InstancePrincipalsAuthenticationDetailsProvider::builder)
                    .thenReturn(mockIpBuilder);
            Mockito.when(mockIpBuilder.build()).thenReturn(mockIp);

            final ConfigFileReader.ConfigFile configFile =
                    ConfigFileReader.parse(
                            "src/test/resources/unit_test_config_instance_principal", "DEFAULT");
            final ConfigFileAuthenticationDetailsProvider configFileAuthenticationDetailsProvider =
                    new ConfigFileAuthenticationDetailsProvider(configFile);

            assertTrue(
                    configFileAuthenticationDetailsProvider.delegate
                            instanceof
                            ConfigFileAuthenticationDetailsProvider
                                    .ConfigFileInstancePrincipalAuthenticationDetailsProvider);
            assertEquals(
                    ConfigFileDelegationTokenUtils.parseAndGetToken(configFile),
                    "test_delegation_token_instance_principal");
        }
    }
}
