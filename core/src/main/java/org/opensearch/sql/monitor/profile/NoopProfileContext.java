/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.monitor.profile;

import java.util.Objects;

/**
 * Disabled profiling context.
 */
public final class NoopProfileContext implements ProfileContext {

    public static final NoopProfileContext INSTANCE = new NoopProfileContext();

    private NoopProfileContext() {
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
    public void setPlanRoot(ProfilePlanNode planRoot) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public QueryProfile finish() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
