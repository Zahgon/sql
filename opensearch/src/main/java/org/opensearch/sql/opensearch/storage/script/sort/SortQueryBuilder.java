/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.sort;

import static org.opensearch.sql.analysis.NestedAnalyzer.generatePath;
import static org.opensearch.sql.analysis.NestedAnalyzer.isNestedFunction;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.opensearch.search.sort.FieldSortBuilder;
import org.opensearch.search.sort.NestedSortBuilder;
import org.opensearch.search.sort.SortBuilder;
import org.opensearch.search.sort.SortBuilders;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.ast.tree.Sort;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;

/**
 * Builder of {@link SortBuilder}.
 */
public class SortQueryBuilder {

    /**
     * The mapping between Core Engine sort order and OpenSearch sort order.
     */
    private final Map<Sort.SortOrder, SortOrder> sortOrderMap = new ImmutableMap.Builder<Sort.SortOrder, SortOrder>().put(Sort.SortOrder.ASC, SortOrder.ASC).put(Sort.SortOrder.DESC, SortOrder.DESC).build();

    /**
     * The mapping between Core Engine null order and OpenSearch null order.
     */
    private final Map<Sort.NullOrder, String> missingMap = new ImmutableMap.Builder<Sort.NullOrder, String>().put(Sort.NullOrder.NULL_FIRST, "_first").put(Sort.NullOrder.NULL_LAST, "_last").build();

    /**
     * Build {@link SortBuilder}.
     *
     * @param expression expression
     * @param option sort option
     * @return SortBuilder.
     */
    public SortBuilder<?> build(Expression expression, Sort.SortOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validate semantics for arguments in nested function.
     *
     * @param nestedFunc Nested function expression.
     */
    private void validateNestedArgs(FunctionExpression nestedFunc) {
        if (nestedFunc.getArguments().size() < 1 || nestedFunc.getArguments().size() > 2) {
            throw new IllegalArgumentException("nested function supports 2 parameters (field, path) or 1 parameter (field)");
        }
        for (Expression arg : nestedFunc.getArguments()) {
            if (!(arg instanceof ReferenceExpression)) {
                throw new IllegalArgumentException(String.format("Illegal nested field name: %s", arg.toString()));
            }
        }
    }

    private FieldSortBuilder fieldBuild(ReferenceExpression ref, Sort.SortOption option) {
        return SortBuilders.fieldSort(OpenSearchTextType.convertTextToKeyword(ref.getAttr(), ref.type())).order(sortOrderMap.get(option.getSortOrder())).missing(missingMap.get(option.getNullOrder()));
    }
}
