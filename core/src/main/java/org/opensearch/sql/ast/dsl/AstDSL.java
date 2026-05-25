/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.dsl;

import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.expression.And;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Between;
import org.opensearch.sql.ast.expression.Case;
import org.opensearch.sql.ast.expression.Cast;
import org.opensearch.sql.ast.expression.Compare;
import org.opensearch.sql.ast.expression.DataType;
import org.opensearch.sql.ast.expression.EqualTo;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.HighlightFunction;
import org.opensearch.sql.ast.expression.In;
import org.opensearch.sql.ast.expression.Interval;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Map;
import org.opensearch.sql.ast.expression.NestedAllTupleFields;
import org.opensearch.sql.ast.expression.Not;
import org.opensearch.sql.ast.expression.Or;
import org.opensearch.sql.ast.expression.ParseMethod;
import org.opensearch.sql.ast.expression.PatternMethod;
import org.opensearch.sql.ast.expression.PatternMode;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.ScoreFunction;
import org.opensearch.sql.ast.expression.Span;
import org.opensearch.sql.ast.expression.SpanUnit;
import org.opensearch.sql.ast.expression.UnresolvedArgument;
import org.opensearch.sql.ast.expression.UnresolvedAttribute;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.expression.When;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.expression.Xor;
import org.opensearch.sql.ast.expression.subquery.ExistsSubquery;
import org.opensearch.sql.ast.expression.subquery.InSubquery;
import org.opensearch.sql.ast.tree.Aggregation;
import org.opensearch.sql.ast.tree.AppendPipe;
import org.opensearch.sql.ast.tree.Bin;
import org.opensearch.sql.ast.tree.CountBin;
import org.opensearch.sql.ast.tree.Dedupe;
import org.opensearch.sql.ast.tree.DefaultBin;
import org.opensearch.sql.ast.tree.DescribeRelation;
import org.opensearch.sql.ast.tree.Eval;
import org.opensearch.sql.ast.tree.Expand;
import org.opensearch.sql.ast.tree.FillNull;
import org.opensearch.sql.ast.tree.Filter;
import org.opensearch.sql.ast.tree.Head;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Limit;
import org.opensearch.sql.ast.tree.MinSpanBin;
import org.opensearch.sql.ast.tree.MvCombine;
import org.opensearch.sql.ast.tree.MvExpand;
import org.opensearch.sql.ast.tree.Parse;
import org.opensearch.sql.ast.tree.Patterns;
import org.opensearch.sql.ast.tree.Project;
import org.opensearch.sql.ast.tree.RangeBin;
import org.opensearch.sql.ast.tree.RareTopN;
import org.opensearch.sql.ast.tree.RareTopN.CommandType;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.RelationSubquery;
import org.opensearch.sql.ast.tree.Rename;
import org.opensearch.sql.ast.tree.SPath;
import org.opensearch.sql.ast.tree.Search;
import org.opensearch.sql.ast.tree.Sort;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.ast.tree.SpanBin;
import org.opensearch.sql.ast.tree.SubqueryAlias;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ast.tree.Values;
import org.opensearch.sql.calcite.plan.OpenSearchConstants;

/**
 * Class of static methods to create specific node instances.
 */
@UtilityClass
public class AstDSL {

    public static UnresolvedPlan filter(UnresolvedPlan input, UnresolvedExpression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan relation(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan relation(List<String> tableNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan relation(QualifiedName tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan relation(String tableName, String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan describe(String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan search(UnresolvedPlan input, String queryString) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan subqueryAlias(UnresolvedPlan child, String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedPlan tableFunction(List<String> functionName, UnresolvedExpression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan project(UnresolvedPlan input, UnresolvedExpression... projectList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Eval eval(UnresolvedPlan input, Let... projectList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Expand expand(UnresolvedPlan input, Field field, String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan projectWithArg(UnresolvedPlan input, List<Argument> argList, UnresolvedExpression... projectList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan agg(UnresolvedPlan input, List<UnresolvedExpression> aggList, List<UnresolvedExpression> sortList, List<UnresolvedExpression> groupList, List<Argument> argList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan agg(UnresolvedPlan input, List<UnresolvedExpression> aggList, List<UnresolvedExpression> sortList, List<UnresolvedExpression> groupList, UnresolvedExpression span, List<Argument> argList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan rename(UnresolvedPlan input, Map... maps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Initialize Values node by rows of literals.
     *
     * @param values rows in which each row is a list of literal values
     * @return Values node
     */
    @SafeVarargs
    public UnresolvedPlan values(List<Literal>... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QualifiedName qualifiedName(String... parts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression equalTo(UnresolvedExpression left, UnresolvedExpression right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression unresolvedAttr(String attr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan relationSubquery(UnresolvedPlan subquery, String subqueryAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Literal literal(Object value, DataType type) {
        return new Literal(value, type);
    }

    public static Let let(Field var, UnresolvedExpression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal intLiteral(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal longLiteral(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal shortLiteral(Short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal floatLiteral(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal dateLiteral(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal timeLiteral(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal timestampLiteral(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal doubleLiteral(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal decimalLiteral(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal decimalLiteral(BigDecimal value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal stringLiteral(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal booleanLiteral(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Interval intervalLiteral(Object value, DataType type, String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Literal nullLiteral() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map map(String origin, String target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map map(UnresolvedExpression origin, UnresolvedExpression target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression aggregate(String func, UnresolvedExpression field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression aggregate(String func, UnresolvedExpression field, UnresolvedExpression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression filteredAggregate(String func, UnresolvedExpression field, UnresolvedExpression condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression distinctAggregate(String func, UnresolvedExpression field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression filteredDistinctCount(String func, UnresolvedExpression field, UnresolvedExpression condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Function function(String funcName, UnresolvedExpression... funcArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * CASE
     *    WHEN search_condition THEN result_expr<br>
     *    [WHEN search_condition THEN result_expr] ...
     *    [ELSE result_expr]
     * END
     * </pre>
     */
    public UnresolvedExpression caseWhen(UnresolvedExpression elseClause, When... whenClauses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * CASE case_value_expr
     *     WHEN compare_expr THEN result_expr
     *     [WHEN compare_expr THEN result_expr] ...
     *     [ELSE result_expr]
     * END
     * </pre>
     */
    public UnresolvedExpression caseWhen(UnresolvedExpression caseValueExpr, UnresolvedExpression elseClause, When... whenClauses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedExpression cast(UnresolvedExpression expr, Literal type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public When when(UnresolvedExpression condition, UnresolvedExpression result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedExpression highlight(UnresolvedExpression fieldName, java.util.Map<String, Literal> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedExpression score(UnresolvedExpression relevanceQuery, Literal relevanceFieldWeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public UnresolvedExpression window(UnresolvedExpression function, List<UnresolvedExpression> partitionByList, List<Pair<SortOption, UnresolvedExpression>> sortList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression not(UnresolvedExpression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression or(UnresolvedExpression left, UnresolvedExpression right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression and(UnresolvedExpression left, UnresolvedExpression right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression xor(UnresolvedExpression left, UnresolvedExpression right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression in(UnresolvedExpression field, UnresolvedExpression... valueList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression in(UnresolvedExpression field, List<UnresolvedExpression> valueList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression compare(String operator, UnresolvedExpression left, UnresolvedExpression right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedExpression between(UnresolvedExpression value, UnresolvedExpression lowerBound, UnresolvedExpression upperBound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Argument argument(String argName, Literal argValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedArgument unresolvedArg(String argName, UnresolvedExpression argValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AllFields allFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(UnresolvedExpression field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(UnresolvedExpression field, Argument... fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(String field, Argument... fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(UnresolvedExpression field, List<Argument> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Field field(String field, List<Argument> fieldArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Alias alias(String name, UnresolvedExpression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public Alias alias(String name, UnresolvedExpression expr, String alias) {
        return new Alias(name, expr, alias);
    }

    public NestedAllTupleFields nestedAllTupleFields(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<UnresolvedExpression> exprList(UnresolvedExpression... exprList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> exprList(Argument... exprList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<UnresolvedArgument> unresolvedArgList(UnresolvedArgument... exprList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> defaultFieldsArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default Stats Command Args.
     */
    public static List<Argument> defaultStatsArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Default Dedup Command Args.
     */
    public static List<Argument> defaultDedupArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MvCombine mvcombine(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static MvCombine mvcombine(Field field, String delim) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build an MVEXPAND plan node and attach it to the input plan.
     *
     * <p>`@param` input input plan `@param` field field to expand `@param` limit optional
     * per-document limit `@return` MvExpand plan attached to the input
     */
    public static UnresolvedPlan mvexpand(UnresolvedPlan input, Field field, Integer limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> sortOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> defaultSortFieldArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Span span(UnresolvedExpression field, UnresolvedExpression value, SpanUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Span expression from a field and a span length literal. Parses string literals to
     * extract numeric value and time unit (e.g., "1h" -> value=1, unit=h).
     *
     * @param field The field expression to apply the span to
     * @param spanLengthLiteral The literal value containing either a string with embedded unit (e.g.,
     *     "1h", "30m") or a plain number
     * @return A Span expression with parsed value and unit
     */
    public static Span spanFromSpanLengthLiteral(UnresolvedExpression field, Literal spanLengthLiteral) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Sort sort(UnresolvedPlan input, Field... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Sort sort(UnresolvedPlan input, Integer count, Field... sorts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Dedupe dedupe(UnresolvedPlan input, List<Argument> options, Field... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Head head(UnresolvedPlan input, Integer size, Integer from) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> defaultTopArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RareTopN rareTopN(UnresolvedPlan input, CommandType commandType, List<Argument> noOfResults, List<UnresolvedExpression> groupList, Field... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Limit limit(UnresolvedPlan input, Integer limit, Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Trendline trendline(UnresolvedPlan input, Optional<Field> sortField, Trendline.TrendlineComputation... computations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static AppendPipe appendPipe(UnresolvedPlan input, UnresolvedPlan subquery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Trendline.TrendlineComputation computation(Integer numDataPoints, Field dataField, String alias, Trendline.TrendlineType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Parse parse(UnresolvedPlan input, ParseMethod parseMethod, UnresolvedExpression sourceField, Literal pattern, java.util.Map<String, Literal> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SPath spath(UnresolvedPlan input, String inField, String outField, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Patterns patterns(UnresolvedPlan input, UnresolvedExpression sourceField, List<UnresolvedExpression> partitionByList, String alias, PatternMethod patternMethod, PatternMode patternMode, UnresolvedExpression patternMaxSampleCount, UnresolvedExpression patternBufferLimit, UnresolvedExpression showNumberedToken, java.util.Map<String, Literal> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull fillNull(UnresolvedPlan input, UnresolvedExpression replacement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull fillNull(UnresolvedPlan input, UnresolvedExpression replacement, boolean useValueSyntax) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull fillNull(UnresolvedPlan input, UnresolvedExpression replacement, Field... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull fillNull(UnresolvedPlan input, UnresolvedExpression replacement, boolean useValueSyntax, Field... fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull fillNull(UnresolvedPlan input, List<Pair<Field, UnresolvedExpression>> fieldAndReplacements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Bin node with an input plan for binning field values into discrete buckets.
     *
     * @param input the input plan
     * @param field the field expression to bin
     * @param arguments optional arguments for bin configuration (span, bins, minspan, aligntime,
     *     start, end, alias)
     * @return Bin node attached to the input plan
     */
    public static Bin bin(UnresolvedPlan input, UnresolvedExpression field, Argument... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Bin node for binning field values into discrete buckets. Returns the appropriate Bin
     * subclass based on parameter priority: 1. SPAN (highest) -> SpanBin 2. MINSPAN -> MinSpanBin 3.
     * BINS -> CountBin 4. START/END only -> RangeBin 5. No params -> DefaultBin
     *
     * @param field the field expression to bin
     * @param arguments optional arguments for bin configuration (span, bins, minspan, aligntime,
     *     start, end, alias)
     * @return Bin node with the specified field and configuration
     */
    public static Bin bin(UnresolvedExpression field, Argument... arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a reference to the implicit timestamp field {@code @timestamp}
     */
    public static Field implicitTimestampField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static UnresolvedPlan join(UnresolvedPlan right, Join.JoinType joinType, Optional<UnresolvedExpression> condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static InSubquery inSubquery(UnresolvedPlan query, UnresolvedExpression... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExistsSubquery existsSubquery(UnresolvedPlan query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
