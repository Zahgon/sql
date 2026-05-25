/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.scroll;

import java.util.Iterator;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.query.AggregationQueryAction;
import org.opensearch.sql.legacy.query.QueryAction;
import org.opensearch.sql.legacy.query.planner.core.ExecuteParams;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.physical.estimation.Cost;

/**
 * The definition of Scroll Operator.
 */
@RequiredArgsConstructor
public class PhysicalScroll implements PhysicalOperator<BindingTuple> {

    private final QueryAction queryAction;

    private Iterator<BindingTupleRow> rowIterator;

    @Override
    public Cost estimate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Row<BindingTuple> next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void open(ExecuteParams params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SneakyThrows
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
