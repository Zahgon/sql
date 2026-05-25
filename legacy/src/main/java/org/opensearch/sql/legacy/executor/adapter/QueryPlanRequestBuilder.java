/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.adapter;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestBuilder;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;
import org.opensearch.sql.legacy.query.planner.core.BindingTupleQueryPlanner;
import org.opensearch.sql.legacy.query.planner.core.ColumnNode;

/**
 * The definition of QueryPlan SqlElasticRequestBuilder.
 */
@RequiredArgsConstructor
public class QueryPlanRequestBuilder implements SqlElasticRequestBuilder {

    private final BindingTupleQueryPlanner queryPlanner;

    public List<BindingTuple> execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ColumnNode> outputColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequest request() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionResponse get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequestBuilder getBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
