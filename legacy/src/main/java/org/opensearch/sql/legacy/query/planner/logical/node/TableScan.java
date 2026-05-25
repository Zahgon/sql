/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.logical.node;

import java.util.Map;
import org.opensearch.sql.legacy.query.join.TableInJoinRequestBuilder;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.logical.LogicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.node.pointInTime.PointInTime;

/**
 * Table scan
 */
public class TableScan implements LogicalOperator {

    /**
     * Request builder for the table
     */
    private final TableInJoinRequestBuilder request;

    /**
     * Page size for physical operator
     */
    private final int pageSize;

    public TableScan(TableInJoinRequestBuilder request, int pageSize) {
        this.request = request;
        this.pageSize = pageSize;
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> PhysicalOperator[] toPhysical(Map<LogicalOperator, PhysicalOperator<T>> optimalOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ******************************************
     *           Getters for Explain
     * *******************************************
     */
    public String getTableAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
