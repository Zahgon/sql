/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.executor.protector;

import lombok.RequiredArgsConstructor;
import org.opensearch.sql.monitor.ResourceMonitor;
import org.opensearch.sql.opensearch.planner.physical.ADOperator;
import org.opensearch.sql.opensearch.planner.physical.MLCommonsOperator;
import org.opensearch.sql.opensearch.planner.physical.MLOperator;
import org.opensearch.sql.opensearch.planner.physical.OpenSearchEvalOperator;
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
import org.opensearch.sql.storage.TableScanOperator;

/**
 * OpenSearch Execution Protector.
 */
@RequiredArgsConstructor
public class OpenSearchExecutionProtector extends ExecutionProtector {

    /**
     * OpenSearch resource monitor.
     */
    private final ResourceMonitor resourceMonitor;

    public PhysicalPlan protect(PhysicalPlan physicalPlan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Don't protect {@link CursorCloseOperator} and entire nested tree, because {@link
     * CursorCloseOperator} as designed as no-op.
     */
    @Override
    public PhysicalPlan visitCursorClose(CursorCloseOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitFilter(FilterOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitAggregation(AggregationOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRareTopN(RareTopNOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRename(RenameOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decorate with {@link ResourceMonitorPlan}.
     */
    @Override
    public PhysicalPlan visitTableScan(TableScanOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitProject(ProjectOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitRemove(RemoveOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitEval(EvalOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitNested(NestedOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitDedupe(DedupeOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitWindow(WindowOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decorate with {@link ResourceMonitorPlan}.
     */
    @Override
    public PhysicalPlan visitSort(SortOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decorate with {@link ResourceMonitorPlan}.
     */
    @Override
    public PhysicalPlan visitTakeOrdered(TakeOrderedOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Values are a sequence of rows of literal value in memory which doesn't need memory protection.
     */
    @Override
    public PhysicalPlan visitValues(ValuesOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitLimit(LimitOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitMLCommons(PhysicalPlan node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitAD(PhysicalPlan node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitML(PhysicalPlan node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PhysicalPlan visitTrendline(TrendlineOperator node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    PhysicalPlan visitInput(PhysicalPlan node, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected PhysicalPlan doProtect(PhysicalPlan node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isProtected(PhysicalPlan node) {
        return (node instanceof ResourceMonitorPlan);
    }
}
