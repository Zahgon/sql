/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.tree.RareTopN.CommandType;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.LiteralExpression;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.aggregation.NamedAggregator;
import org.opensearch.sql.expression.window.WindowDefinition;

/**
 * Physical Plan DSL.
 */
@UtilityClass
public class PhysicalPlanDSL {

    public static AggregationOperator agg(PhysicalPlan input, List<NamedAggregator> aggregators, List<NamedExpression> groups) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FilterOperator filter(PhysicalPlan input, Expression condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RenameOperator rename(PhysicalPlan input, Map<ReferenceExpression, ReferenceExpression> renameMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProjectOperator project(PhysicalPlan input, NamedExpression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ProjectOperator project(PhysicalPlan input, List<NamedExpression> fields, List<NamedExpression> namedParseExpressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RemoveOperator remove(PhysicalPlan input, ReferenceExpression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static EvalOperator eval(PhysicalPlan input, Pair<ReferenceExpression, Expression>... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SortOperator sort(PhysicalPlan input, Pair<SortOption, Expression>... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TakeOrderedOperator takeOrdered(PhysicalPlan input, Integer limit, Integer offset, Pair<SortOption, Expression>... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DedupeOperator dedupe(PhysicalPlan input, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DedupeOperator dedupe(PhysicalPlan input, int allowedDuplication, boolean keepEmpty, boolean consecutive, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public WindowOperator window(PhysicalPlan input, NamedExpression windowFunction, WindowDefinition windowDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RareTopNOperator rareTopN(PhysicalPlan input, CommandType commandType, List<Expression> groups, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RareTopNOperator rareTopN(PhysicalPlan input, CommandType commandType, int noOfResults, List<Expression> groups, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public ValuesOperator values(List<LiteralExpression>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LimitOperator limit(PhysicalPlan input, Integer limit, Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NestedOperator nested(PhysicalPlan input, Set<String> args, Map<String, List<String>> groupedFieldsByPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
