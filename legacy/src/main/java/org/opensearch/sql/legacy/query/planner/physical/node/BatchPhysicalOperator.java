/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node;

import static org.opensearch.sql.legacy.query.planner.core.ExecuteParams.ExecuteParamType.RESOURCE_MANAGER;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.legacy.query.planner.core.ExecuteParams;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.resource.ResourceManager;

/**
 * Abstraction for physical operators that load large volume of data and generally prefetch for
 * efficiency.
 *
 * @param <T>
 */
public abstract class BatchPhysicalOperator<T> implements PhysicalOperator<T> {

    protected static final Logger LOG = LogManager.getLogger();

    /**
     * Resource monitor to avoid consuming too much resource
     */
    private ResourceManager resourceMgr;

    /**
     * Current batch of data
     */
    private Iterator<Row<T>> curBatch;

    @Override
    public void open(ExecuteParams params) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Row<T> next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Prefetch next batch safely by checking resource monitor
     */
    private Collection<Row<T>> prefetchSafely() {
        Objects.requireNonNull(resourceMgr, "ResourceManager is not set so unable to do sanity check");
        boolean isHealthy = resourceMgr.isHealthy();
        boolean isTimeout = resourceMgr.isTimeout();
        if (isHealthy && !isTimeout) {
            try {
                return prefetch();
            } catch (Exception e) {
                throw new IllegalStateException("Failed to prefetch next batch", e);
            }
        }
        throw new IllegalStateException("Exit due to " + (isHealthy ? "time out" : "insufficient resource"));
    }

    /**
     * Prefetch next batch if current is exhausted.
     *
     * @return next batch
     */
    protected abstract Collection<Row<T>> prefetch() throws Exception;

    private boolean isNoMoreDataInCurrentBatch() {
        return curBatch == null || !curBatch.hasNext();
    }
}
