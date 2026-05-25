/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.executor.execution;

import static java.util.Objects.requireNonNull;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.statement.Explain;
import org.opensearch.sql.ast.statement.ExplainMode;
import org.opensearch.sql.ast.statement.Query;
import org.opensearch.sql.ast.statement.Statement;
import org.opensearch.sql.ast.tree.CloseCursor;
import org.opensearch.sql.ast.tree.FetchCursor;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.common.response.ResponseListener;
import org.opensearch.sql.exception.UnsupportedCursorRequestException;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.executor.QueryId;
import org.opensearch.sql.executor.QueryService;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.executor.pagination.CanPaginateVisitor;

/**
 * QueryExecution Factory.
 */
@RequiredArgsConstructor
public class QueryPlanFactory extends AbstractNodeVisitor<AbstractPlan, Pair<ResponseListener<ExecutionEngine.QueryResponse>, ResponseListener<ExecutionEngine.ExplainResponse>>> {

    /**
     * Query Service.
     */
    private final QueryService queryService;

    /**
     * NO_CONSUMER_RESPONSE_LISTENER should never be called. It is only used as constructor parameter
     * of {@link QueryPlan}.
     */
    public static final ResponseListener<ExecutionEngine.QueryResponse> NO_CONSUMER_RESPONSE_LISTENER = new ResponseListener<>() {

        @Override
        public void onResponse(ExecutionEngine.QueryResponse response) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void onFailure(Exception e) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Create QueryExecution from Statement.
     */
    public AbstractPlan create(Statement statement, ResponseListener<ExecutionEngine.QueryResponse> queryListener, ResponseListener<ExecutionEngine.ExplainResponse> explainListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a QueryPlan from a cursor.
     */
    public AbstractPlan create(String cursor, boolean isExplain, QueryType queryType, String format, ResponseListener<ExecutionEngine.QueryResponse> queryResponseListener, ResponseListener<ExecutionEngine.ExplainResponse> explainListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean canConvertToCursor(UnresolvedPlan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a {@link CloseCursor} command on a cursor.
     */
    public AbstractPlan createCloseCursor(String cursor, QueryType queryType, ResponseListener<ExecutionEngine.QueryResponse> queryResponseListener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractPlan visitQuery(Query node, Pair<ResponseListener<ExecutionEngine.QueryResponse>, ResponseListener<ExecutionEngine.ExplainResponse>> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractPlan visitExplain(Explain node, Pair<ResponseListener<ExecutionEngine.QueryResponse>, ResponseListener<ExecutionEngine.ExplainResponse>> context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
