/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.metrics;

public abstract class Metric<T> implements java.io.Serializable {

    private static final long serialVersionUID = 1L;

    private final String name;

    public Metric(String name) {
        this.name = name;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract T getValue();
}
