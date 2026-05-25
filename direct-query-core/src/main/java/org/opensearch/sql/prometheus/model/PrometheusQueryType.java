/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.model;

import lombok.Getter;

/**
 * @opensearch.experimental
 *
 * Enum representing the types of Prometheus queries.
 */
@Getter
public enum PrometheusQueryType {

    INSTANT("instant"), RANGE("range");

    private final String value;

    PrometheusQueryType(String value) {
        this.value = value;
    }

    public static PrometheusQueryType fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
