/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor;

import java.io.IOException;
import java.util.List;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.search.SearchHits;
import org.opensearch.search.aggregations.Aggregations;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.executor.adapter.QueryPlanQueryAction;
import org.opensearch.sql.legacy.executor.adapter.QueryPlanRequestBuilder;
import org.opensearch.sql.legacy.executor.join.ElasticJoinExecutor;
import org.opensearch.sql.legacy.executor.multi.MultiRequestExecutorFactory;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.query.AggregationQueryAction;
import org.opensearch.sql.legacy.query.DefaultQueryAction;
import org.opensearch.sql.legacy.query.DeleteQueryAction;
import org.opensearch.sql.legacy.query.DescribeQueryAction;
import org.opensearch.sql.legacy.query.QueryAction;
import org.opensearch.sql.legacy.query.ShowQueryAction;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;
import org.opensearch.sql.legacy.query.SqlOpenSearchRequestBuilder;
import org.opensearch.sql.legacy.query.join.OpenSearchJoinQueryAction;
import org.opensearch.sql.legacy.query.multi.MultiQueryAction;
import org.opensearch.sql.legacy.query.multi.MultiQueryRequestBuilder;
import org.opensearch.transport.client.Client;

/**
 * Created by Eliran on 3/10/2015.
 */
public class QueryActionElasticExecutor {

    public static SearchHits executeSearchAction(DefaultQueryAction searchQueryAction) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SearchHits executeJoinSearchAction(Client client, OpenSearchJoinQueryAction joinQueryAction) throws IOException, SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregations executeAggregationAction(AggregationQueryAction aggregationQueryAction) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<BindingTuple> executeQueryPlanQueryAction(QueryPlanQueryAction queryPlanQueryAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActionResponse executeShowQueryAction(ShowQueryAction showQueryAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActionResponse executeDescribeQueryAction(DescribeQueryAction describeQueryAction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ActionResponse executeDeleteAction(DeleteQueryAction deleteQueryAction) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SearchHits executeMultiQueryAction(Client client, MultiQueryAction queryAction) throws SqlParseException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object executeAnyAction(Client client, QueryAction queryAction) throws SqlParseException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
