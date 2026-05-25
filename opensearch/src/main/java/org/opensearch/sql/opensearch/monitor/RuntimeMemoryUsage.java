/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.monitor;

/**
 * Get memory usage from runtime, which is used in v2.
 */
public class RuntimeMemoryUsage implements MemoryUsage {

    private RuntimeMemoryUsage() {
    }

    private static class Holder {

        static final MemoryUsage INSTANCE = new RuntimeMemoryUsage();
    }

    public static MemoryUsage getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public long usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void setUsage(long usage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
