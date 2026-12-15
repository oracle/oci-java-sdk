/**
 * Copyright (c) 2016, 2026, Oracle and/or its affiliates.  All rights reserved.
 * This software is dual-licensed to you under the Universal Permissive License (UPL) 1.0 as shown at https://oss.oracle.com/licenses/upl or Apache License 2.0 as shown at http://www.apache.org/licenses/LICENSE-2.0. You may choose either license.
 */
package com.oracle.bmc.retrier;

import java.io.IOException;
import java.io.InputStream;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

/** Tests for {@link Retriers}. */
public class RetriersTest {
    private AutoCloseable mocks;

    @After
    public void closeMocks() throws Exception {
        if (mocks != null) {
            mocks.close();
        }
    }

    @Mock private InputStream is;

    @Before
    public void setup() {
        mocks = MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testTryResetStreamForRetry_CanReset() throws IOException {
        when(is.markSupported()).thenReturn(true);

        Retriers.tryResetStreamForRetry(is, true);

        verify(is).markSupported();
        verify(is).reset();
        verifyNoMoreInteractions(is);
    }
}
