/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.metrics;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public class Metrics {

    private static final Metrics metrics = new Metrics();

    private final ConcurrentHashMap<String, Metric> registeredMetricsByName = new ConcurrentHashMap<>();

    public static Metrics getInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Metrics() {
    }

    public void registerDefaultMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void registerMetric(Metric metric) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void unregisterMetric(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Metric getMetric(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NumericMetric getNumericalMetric(MetricName metricName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Metric> getAllMetrics() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String collectToJSON() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
