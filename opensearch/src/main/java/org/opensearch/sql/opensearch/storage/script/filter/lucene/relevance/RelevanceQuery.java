/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.NamedArgumentExpression;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.LuceneQuery;

/**
 * Base class for query abstraction that builds a relevance query from function expression.
 */
@RequiredArgsConstructor
public abstract class RelevanceQuery<T extends QueryBuilder> extends LuceneQuery {

    @Getter
    private final Map<String, QueryBuilderStep<T>> queryBuildActions;

    protected void ignoreArguments(List<NamedArgumentExpression> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void checkValidArguments(String argNormalized, T queryBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected T loadArguments(List<NamedArgumentExpression> arguments) throws SemanticCheckException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryBuilder build(FunctionExpression func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the minimum number of parameters required by the query. Subclasses can override this
     * method to allow different minimum parameter counts.
     *
     * @return minimum parameter count
     */
    protected int getMinimumParameterCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Enrich initially created opensearch index query builder with optional arguments that are
     * wrapped in Calcite MAP RexCall.
     *
     * @param queryBuilder queryBuilder Initially created opensearch index relevance query builder
     * @param optionalArguments Map contains optional relevance query argument key value pairs
     * @return enriched QueryBuilder
     */
    protected T applyArguments(T queryBuilder, Map<String, String> optionalArguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract T createQueryBuilder(List<NamedArgumentExpression> arguments);

    protected abstract String getQueryName();

    /**
     * Convenience interface for a function that updates a QueryBuilder based on ExprValue.
     *
     * @param <T> Concrete query builder
     */
    protected interface QueryBuilderStep<T extends QueryBuilder> extends BiFunction<T, ExprValue, T> {
    }
}
