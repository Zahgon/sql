/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.NamedArgumentExpression;

/**
 * Base class to represent relevance queries that have no 'fields' array as an argument.
 *
 * @param <T> The builder class for the OpenSearch query.
 */
abstract class NoFieldQuery<T extends QueryBuilder> extends RelevanceQuery<T> {

    public NoFieldQuery(Map<String, QueryBuilderStep<T>> queryBuildActions) {
        super(queryBuildActions);
    }

    @Override
    protected void ignoreArguments(List<NamedArgumentExpression> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void checkValidArguments(String argNormalized, T queryBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override build function because RelevanceQuery requires 2 fields, but NoFieldQuery must have no
     * fields.
     *
     * @param func : Contains function name and passed in arguments.
     * @return : QueryBuilder object
     */
    @Override
    public QueryBuilder build(FunctionExpression func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T createQueryBuilder(List<NamedArgumentExpression> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract T createBuilder(String query);
}
