/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import org.opensearch.sql.storage.TableScanOperator;
import org.opensearch.sql.storage.write.TableWriteOperator;

/**
 * The visitor of {@link PhysicalPlan}.
 *
 * @param <R> return object type.
 * @param <C> context type.
 */
public abstract class PhysicalPlanNodeVisitor<R, C> {

    protected R visitNode(PhysicalPlan node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitFilter(FilterOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitAggregation(AggregationOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRename(RenameOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTableScan(TableScanOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTableWrite(TableWriteOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitProject(ProjectOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitWindow(WindowOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRemove(RemoveOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitEval(EvalOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitNested(NestedOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitDedupe(DedupeOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitValues(ValuesOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitSort(SortOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTakeOrdered(TakeOrderedOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRareTopN(RareTopNOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitLimit(LimitOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitMLCommons(PhysicalPlan node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitAD(PhysicalPlan node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitML(PhysicalPlan node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTrendline(TrendlineOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitCursorClose(CursorCloseOperator node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
