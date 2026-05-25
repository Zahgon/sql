/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.metrics;

public class NumericMetric<T> extends Metric<T> {

    private final Counter<T> counter;

    public NumericMetric(String name, Counter counter) {
        super(name);
        this.counter = counter;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Counter<T> getCounter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void increment(long n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T getValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
