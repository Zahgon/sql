/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.monitor.profile;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Default implementation that records profiling metrics.
 */
public class DefaultProfileContext implements ProfileContext {

    private final long startNanos = System.nanoTime();

    private boolean finished;

    private final Map<MetricName, DefaultMetricImpl> metrics = new ConcurrentHashMap<>();

    private ProfilePlanNode planRoot;

    private QueryProfile profile;

    public DefaultProfileContext() {
    }

    @Override
    public boolean isEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ProfileMetric getOrCreateMetric(MetricName name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public synchronized void setPlanRoot(ProfilePlanNode planRoot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public synchronized QueryProfile finish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
