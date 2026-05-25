/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.adapter;

import com.google.common.base.Strings;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.query.QueryAction;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;

/**
 * The definition of QueryPlan of QueryAction which works as the adapter to the current QueryAction
 * framework.
 */
public class QueryPlanQueryAction extends QueryAction {

    private final QueryPlanRequestBuilder requestBuilder;

    public QueryPlanQueryAction(QueryPlanRequestBuilder requestBuilder) {
        super(null, null);
        this.requestBuilder = requestBuilder;
    }

    @Override
    public SqlElasticRequestBuilder explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<List<String>> getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
