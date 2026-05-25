/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.logical;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.tree.RareTopN.CommandType;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.LiteralExpression;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.aggregation.NamedAggregator;
import org.opensearch.sql.expression.window.WindowDefinition;
import org.opensearch.sql.storage.StorageEngine;
import org.opensearch.sql.storage.Table;

/**
 * Logical Plan DSL.
 */
@UtilityClass
public class LogicalPlanDSL {

    public static LogicalPlan fetchCursor(String cursor, StorageEngine engine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan write(LogicalPlan input, Table table, List<String> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build a logical aggregation with nullable bucket always true.
     */
    public static LogicalPlan aggregation(LogicalPlan input, List<NamedAggregator> aggregatorList, List<NamedExpression> groupByList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build a logical aggregation with nullable bucket parameter
     */
    public static LogicalPlan aggregation(LogicalPlan input, List<NamedAggregator> aggregatorList, List<NamedExpression> groupByList, boolean bucketNullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan filter(LogicalPlan input, Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan relation(String tableName, Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan rename(LogicalPlan input, Map<ReferenceExpression, ReferenceExpression> renameMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan paginate(LogicalPlan input, int fetchSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan project(LogicalPlan input, NamedExpression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan project(LogicalPlan input, List<NamedExpression> fields, List<NamedExpression> namedParseExpressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogicalPlan window(LogicalPlan input, NamedExpression windowFunction, WindowDefinition windowDefinition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogicalPlan highlight(LogicalPlan input, Expression field, Map<String, Literal> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan nested(LogicalPlan input, List<Map<String, ReferenceExpression>> nestedArgs, List<NamedExpression> projectList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan remove(LogicalPlan input, ReferenceExpression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan eval(LogicalPlan input, Pair<ReferenceExpression, Expression>... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan sort(LogicalPlan input, Pair<SortOption, Expression>... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan sort(LogicalPlan input, Integer count, Pair<SortOption, Expression>... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan dedupe(LogicalPlan input, Expression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan dedupe(LogicalPlan input, int allowedDuplication, boolean keepEmpty, boolean consecutive, Expression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan rareTopN(LogicalPlan input, CommandType commandType, List<Expression> groupByList, Expression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan rareTopN(LogicalPlan input, CommandType commandType, int noOfResults, List<Expression> groupByList, Expression... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalTrendline trendline(LogicalPlan input, Pair<Trendline.TrendlineComputation, ExprCoreType>... computations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SafeVarargs
    public LogicalPlan values(List<LiteralExpression>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalPlan limit(LogicalPlan input, Integer limit, Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
