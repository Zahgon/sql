/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.sql.ast.tree.Sort;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.ExpressionNodeVisitor;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.function.OpenSearchFunctions;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder.PushDownUnSupportedException;
import org.opensearch.sql.opensearch.storage.script.filter.FilterQueryBuilder;
import org.opensearch.sql.opensearch.storage.script.filter.FilterQueryBuilder.ScriptQueryUnSupportedException;
import org.opensearch.sql.opensearch.storage.script.sort.SortQueryBuilder;
import org.opensearch.sql.opensearch.storage.serde.DefaultExpressionSerializer;
import org.opensearch.sql.planner.logical.LogicalFilter;
import org.opensearch.sql.planner.logical.LogicalHighlight;
import org.opensearch.sql.planner.logical.LogicalLimit;
import org.opensearch.sql.planner.logical.LogicalNested;
import org.opensearch.sql.planner.logical.LogicalPaginate;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalSort;

/**
 * Index scan builder for simple non-aggregate query used by {@link OpenSearchIndexScanBuilder}
 * internally.
 */
@VisibleForTesting
@EqualsAndHashCode
class OpenSearchIndexScanQueryBuilder implements PushDownQueryBuilder {

    private static final Logger LOG = LogManager.getLogger(OpenSearchIndexScanQueryBuilder.class);

    final OpenSearchRequestBuilder requestBuilder;

    public OpenSearchIndexScanQueryBuilder(OpenSearchRequestBuilder requestBuilder) {
        this.requestBuilder = requestBuilder;
    }

    @Override
    public boolean pushDownFilter(LogicalFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pushDownSort(LogicalSort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pushDownLimit(LogicalLimit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pushDownProject(LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pushDownHighlight(LogicalHighlight highlight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean pushDownPageSize(LogicalPaginate paginate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean trackScoresFromOpenSearchFunction(Expression condition) {
        if (condition instanceof OpenSearchFunctions.OpenSearchFunction && ((OpenSearchFunctions.OpenSearchFunction) condition).isScoreTracked()) {
            return true;
        }
        if (condition instanceof FunctionExpression) {
            return ((FunctionExpression) condition).getArguments().stream().anyMatch(this::trackScoresFromOpenSearchFunction);
        }
        return false;
    }

    @Override
    public boolean pushDownNested(LogicalNested nested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OpenSearchRequestBuilder build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find reference expression from expression.
     *
     * @param expressions a list of expression.
     * @return a set of ReferenceExpression
     */
    public static Set<ReferenceExpression> findReferenceExpressions(List<NamedExpression> expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Find reference expression from expression.
     *
     * @param expression expression.
     * @return a list of ReferenceExpression
     */
    public static List<ReferenceExpression> findReferenceExpression(NamedExpression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
