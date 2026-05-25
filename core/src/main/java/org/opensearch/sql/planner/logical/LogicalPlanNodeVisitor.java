/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.logical;

import org.opensearch.sql.storage.read.TableScanBuilder;
import org.opensearch.sql.storage.write.TableWriteBuilder;

/**
 * The visitor of {@link LogicalPlan}.
 *
 * @param <R> return object type.
 * @param <C> context type.
 */
public abstract class LogicalPlanNodeVisitor<R, C> {

    public R visitNode(LogicalPlan plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRelation(LogicalRelation plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTableScanBuilder(TableScanBuilder plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitWrite(LogicalWrite plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTableWriteBuilder(TableWriteBuilder plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitFilter(LogicalFilter plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitHighlight(LogicalHighlight plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitAggregation(LogicalAggregation plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitDedupe(LogicalDedupe plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRename(LogicalRename plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitProject(LogicalProject plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitWindow(LogicalWindow plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRemove(LogicalRemove plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitEval(LogicalEval plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitNested(LogicalNested plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitSort(LogicalSort plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitValues(LogicalValues plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitRareTopN(LogicalRareTopN plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitLimit(LogicalLimit plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitMLCommons(LogicalMLCommons plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitML(LogicalML plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitAD(LogicalAD plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitTrendline(LogicalTrendline plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitPaginate(LogicalPaginate plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitFetchCursor(LogicalFetchCursor plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public R visitCloseCursor(LogicalCloseCursor plan, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
