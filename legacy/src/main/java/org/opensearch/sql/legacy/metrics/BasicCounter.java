/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.metrics;

import java.util.concurrent.atomic.LongAdder;

public class BasicCounter implements Counter<Long> {

    private final LongAdder count = new LongAdder();

    @Override
    public void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void add(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
