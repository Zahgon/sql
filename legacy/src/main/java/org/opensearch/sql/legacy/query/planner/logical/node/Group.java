/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.logical.node;

import java.util.Map;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.logical.LogicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;

/**
 * Project-Filter-TableScan group for push down optimization convenience.
 */
public class Group implements LogicalOperator {

    /**
     * Optional pushed down projection
     */
    private final Project<?> project;

    /**
     * Optional pushed down filter (selection)
     */
    private final Filter filter;

    /**
     * Required table scan operator
     */
    private final TableScan tableScan;

    public Group(TableScan tableScan) {
        this.tableScan = tableScan;
        this.filter = new Filter(tableScan);
        this.project = new Project<>(filter);
    }

    @Override
    public boolean isNoOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> PhysicalOperator[] toPhysical(Map<LogicalOperator, PhysicalOperator<T>> optimalOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private PlanNode topNonNullNode() {
        return project != null ? project : (filter != null ? filter : tableScan);
    }

    public String id() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushDown(Project<?> project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushDown(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
