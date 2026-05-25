/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner;

import org.opensearch.sql.executor.pagination.PlanSerializer;
import org.opensearch.sql.planner.logical.LogicalAggregation;
import org.opensearch.sql.planner.logical.LogicalCloseCursor;
import org.opensearch.sql.planner.logical.LogicalDedupe;
import org.opensearch.sql.planner.logical.LogicalEval;
import org.opensearch.sql.planner.logical.LogicalFetchCursor;
import org.opensearch.sql.planner.logical.LogicalFilter;
import org.opensearch.sql.planner.logical.LogicalLimit;
import org.opensearch.sql.planner.logical.LogicalNested;
import org.opensearch.sql.planner.logical.LogicalPaginate;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.logical.LogicalPlanNodeVisitor;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalRareTopN;
import org.opensearch.sql.planner.logical.LogicalRelation;
import org.opensearch.sql.planner.logical.LogicalRemove;
import org.opensearch.sql.planner.logical.LogicalRename;
import org.opensearch.sql.planner.logical.LogicalSort;
import org.opensearch.sql.planner.logical.LogicalTrendline;
import org.opensearch.sql.planner.logical.LogicalValues;
import org.opensearch.sql.planner.logical.LogicalWindow;
import org.opensearch.sql.planner.physical.AggregationOperator;
import org.opensearch.sql.planner.physical.CursorCloseOperator;
import org.opensearch.sql.planner.physical.DedupeOperator;
import org.opensearch.sql.planner.physical.EvalOperator;
import org.opensearch.sql.planner.physical.FilterOperator;
import org.opensearch.sql.planner.physical.LimitOperator;
import org.opensearch.sql.planner.physical.NestedOperator;
import org.opensearch.sql.planner.physical.PhysicalPlan;
import org.opensearch.sql.planner.physical.ProjectOperator;
import org.opensearch.sql.planner.physical.RareTopNOperator;
import org.opensearch.sql.planner.physical.RemoveOperator;
import org.opensearch.sql.planner.physical.RenameOperator;
import org.opensearch.sql.planner.physical.SortOperator;
import org.opensearch.sql.planner.physical.TakeOrderedOperator;
import org.opensearch.sql.planner.physical.TrendlineOperator;
import org.opensearch.sql.planner.physical.ValuesOperator;
import org.opensearch.sql.planner.physical.WindowOperator;
import org.opensearch.sql.storage.read.TableScanBuilder;
import org.opensearch.sql.storage.write.TableWriteBuilder;

/**
 * Default implementor for implementing logical to physical translation. "Default" here means all
 * logical operator will be translated to correspondent physical operator to pipeline operations in
 * post-processing style in memory. Different storage can override methods here to optimize default
 * pipelining operator, for example a storage has the flexibility to override visitFilter and
 * visitRelation to push down filtering operation and return a single physical index scan operator.
 *
 * @param <C> context type
 */
public class DefaultImplementor<C> extends LogicalPlanNodeVisitor<PhysicalPlan, C> {

    @Override
    public PhysicalPlan visitRareTopN(LogicalRareTopN node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitDedupe(LogicalDedupe node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitProject(LogicalProject node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitWindow(LogicalWindow node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRemove(LogicalRemove node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitEval(LogicalEval node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitNested(LogicalNested node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitSort(LogicalSort node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRename(LogicalRename node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitAggregation(LogicalAggregation node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitFilter(LogicalFilter node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitValues(LogicalValues node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitLimit(LogicalLimit node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitTableScanBuilder(TableScanBuilder plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitTableWriteBuilder(TableWriteBuilder plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRelation(LogicalRelation node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitFetchCursor(LogicalFetchCursor plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitCloseCursor(LogicalCloseCursor node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitTrendline(LogicalTrendline plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Called when paging query requested without `FROM` clause only
    @Override
    public PhysicalPlan visitPaginate(LogicalPaginate plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PhysicalPlan visitChild(LogicalPlan node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
