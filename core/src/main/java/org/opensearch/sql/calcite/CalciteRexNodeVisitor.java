/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite;

import static java.util.Objects.requireNonNull;
import static org.apache.calcite.sql.SqlKind.AS;
import static org.opensearch.sql.ast.expression.SpanUnit.NONE;
import static org.opensearch.sql.ast.expression.SpanUnit.UNKNOWN;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.TYPE_FACTORY;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLambdaRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.SqlIntervalQualifier;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.type.ArraySqlType;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.apache.calcite.tools.RelBuilder;
import org.apache.calcite.util.DateString;
import org.apache.calcite.util.TimeString;
import org.apache.calcite.util.TimestampString;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.util.Strings;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.And;
import org.opensearch.sql.ast.expression.Between;
import org.opensearch.sql.ast.expression.Case;
import org.opensearch.sql.ast.expression.Cast;
import org.opensearch.sql.ast.expression.Compare;
import org.opensearch.sql.ast.expression.EqualTo;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.HighlightFunction;
import org.opensearch.sql.ast.expression.In;
import org.opensearch.sql.ast.expression.Interval;
import org.opensearch.sql.ast.expression.LambdaFunction;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Not;
import org.opensearch.sql.ast.expression.Or;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.RelevanceFieldList;
import org.opensearch.sql.ast.expression.ScoreFunction;
import org.opensearch.sql.ast.expression.Span;
import org.opensearch.sql.ast.expression.SpanUnit;
import org.opensearch.sql.ast.expression.UnresolvedArgument;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.expression.When;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.expression.Xor;
import org.opensearch.sql.ast.expression.subquery.ExistsSubquery;
import org.opensearch.sql.ast.expression.subquery.InSubquery;
import org.opensearch.sql.ast.expression.subquery.ScalarSubquery;
import org.opensearch.sql.ast.expression.subquery.SubqueryExpression;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.ast.tree.Sort.SortOrder;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.calcite.plan.rel.LogicalSystemLimit;
import org.opensearch.sql.calcite.plan.rel.LogicalSystemLimit.SystemLimitType;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.calcite.utils.SubsearchUtils;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.CalciteUnsupportedException;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

@RequiredArgsConstructor
public class CalciteRexNodeVisitor extends AbstractNodeVisitor<RexNode, CalcitePlanContext> {

    private final CalciteRelNodeVisitor planVisitor;

    public RexNode analyze(UnresolvedExpression unresolved, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RexNode> analyze(List<UnresolvedExpression> list, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RexNode analyzeJoinCondition(UnresolvedExpression unresolved, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitLiteral(Literal node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitInterval(Interval node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitAnd(And node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitOr(Or node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitXor(Xor node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitNot(Not node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitIn(In node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitCompare(Compare node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitBetween(Between node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitEqualTo(EqualTo node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // ==================== Boolean NOT comparison helpers ====================
    // Calcite's RexSimplify transforms:
    // - "field = true" -> "field" (handled by PredicateAnalyzer detecting boolean field)
    // - "field = false" -> "NOT(field)" (handled by PredicateAnalyzer.prefix())
    // - "NOT(field = true)" -> "NOT(field)" -> would generate term{false}, have conflicted semantics
    // - "NOT(field = false)" -> "NOT(NOT(field))" -> "field" -> would generate term{true}, have
    // conflicted semantics
    // We intercept NOT(field = true/false) at AST level before Calcite optimization:
    // - "NOT(field = true)" -> IS_NOT_TRUE(field): matches false, null, missing
    // - "NOT(field = false)" -> IS_NOT_FALSE(field): matches true, null, missing
    /**
     * Try to convert boolean_field != literal or NOT(boolean_field = literal) to
     * IS_NOT_TRUE/IS_NOT_FALSE. This preserves correct null-handling semantics.
     */
    private RexNode tryMakeBooleanNotEquals(RexNode left, RexNode right, CalcitePlanContext context) {
        BooleanFieldComparison cmp = extractBooleanFieldComparison(left, right);
        if (cmp == null) {
            return null;
        }
        SqlOperator op = Boolean.FALSE.equals(cmp.literalValue) ? SqlStdOperatorTable.IS_NOT_FALSE : SqlStdOperatorTable.IS_NOT_TRUE;
        return context.rexBuilder.makeCall(op, cmp.field);
    }

    /**
     * Overload for NOT(Compare) AST pattern.
     */
    private RexNode tryMakeBooleanNotEquals(Compare compare, CalcitePlanContext context) {
        return tryMakeBooleanNotEquals(analyze(compare.getLeft(), context), analyze(compare.getRight(), context), context);
    }

    /**
     * Represents a comparison between a boolean field and a boolean literal.
     */
    private record BooleanFieldComparison(RexNode field, Boolean literalValue) {
    }

    /**
     * Extract boolean field and literal value from a comparison, normalizing operand order. Returns
     * null if the comparison is not between a boolean field and a boolean literal.
     */
    private BooleanFieldComparison extractBooleanFieldComparison(RexNode left, RexNode right) {
        if (isBooleanField(left) && isBooleanLiteral(right)) {
            return new BooleanFieldComparison(left, ((RexLiteral) right).getValueAs(Boolean.class));
        }
        if (isBooleanField(right) && isBooleanLiteral(left)) {
            return new BooleanFieldComparison(right, ((RexLiteral) left).getValueAs(Boolean.class));
        }
        return null;
    }

    private boolean isBooleanField(RexNode node) {
        // Only match actual field references, not arbitrary boolean expressions like CASE
        return node instanceof RexInputRef && node.getType().getSqlTypeName() == SqlTypeName.BOOLEAN;
    }

    private boolean isBooleanLiteral(RexNode node) {
        return node instanceof RexLiteral && node.getType().getSqlTypeName() == SqlTypeName.BOOLEAN;
    }

    /**
     * Resolve qualified name. Note, the name should be case-sensitive.
     */
    @Override
    public RexNode visitQualifiedName(QualifiedName node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitAlias(Alias node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitSpan(Span node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isTimeBased(SpanUnit unit) {
        return !(unit == NONE || unit == UNKNOWN);
    }

    @Override
    public RexNode visitLambdaFunction(LambdaFunction node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitLet(Let node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The function will clone a context for lambda function. For lambda like (x, y, z) -> ..., we
     * will map type for each lambda argument by the order of previous argument. Also, the function
     * will add these variables to the context so they can pass visitQualifiedName
     */
    public CalcitePlanContext prepareLambdaContext(CalcitePlanContext context, LambdaFunction node, List<RexNode> previousArgument, String functionName, @Nullable RelDataType defaultTypeForReduceAcc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param functionName function name
     * @param originalType the argument type by order
     * @return a modified types. Different functions need to implement its own order. Currently, only
     *     reduce has special logic.
     */
    private List<RelDataType> modifyLambdaTypeByFunction(String functionName, List<RelDataType> originalType, @Nullable RelDataType defaultTypeForReduceAcc) {
        switch(functionName.toUpperCase(Locale.ROOT)) {
            case // For reduce case, the first type is acc should be any since it is the output
            "REDUCE":
                // of accumulator lambda function
                if (originalType.size() == 2) {
                    if (defaultTypeForReduceAcc != null) {
                        return List.of(defaultTypeForReduceAcc, originalType.get(0));
                    }
                    return List.of(originalType.get(1), originalType.get(0));
                } else {
                    return List.of(originalType.get(2));
                }
            default:
                return originalType;
        }
    }

    @Override
    public RexNode visitFunction(Function node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitWindowFunction(WindowFunction node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<RexNode> translateOrderKeys(List<Pair<SortOption, UnresolvedExpression>> sortList, CalcitePlanContext context) {
        RelBuilder b = context.relBuilder;
        return sortList.stream().map(p -> {
            SortOption opt = p.getLeft();
            RexNode field = analyze(p.getRight(), context);
            if (opt.getSortOrder() == SortOrder.DESC) {
                field = b.desc(field);
            }
            return switch(opt.getNullOrder()) {
                case NULL_LAST ->
                    b.nullsLast(field);
                case NULL_FIRST ->
                    b.nullsFirst(field);
                default ->
                    field;
            };
        }).toList();
    }

    /**
     * extract the expression of Alias from a node
     */
    private RexNode extractRexNodeFromAlias(RexNode node) {
        requireNonNull(node);
        if (node.getKind() == AS) {
            return ((RexCall) node).getOperands().get(0);
        } else {
            return node;
        }
    }

    @Override
    public RexNode visitInSubquery(InSubquery node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitScalarSubquery(ScalarSubquery node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitExistsSubquery(ExistsSubquery node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RelNode resolveSubqueryPlan(UnresolvedPlan subquery, SubqueryExpression subqueryExpression, CalcitePlanContext context) {
        boolean isNestedSubquery = context.isResolvingSubquery();
        context.setResolvingSubquery(true);
        // clear and store the outer state
        boolean isResolvingJoinConditionOuter = context.isResolvingJoinCondition();
        if (isResolvingJoinConditionOuter) {
            context.setResolvingJoinCondition(false);
        }
        subquery.accept(planVisitor, context);
        // add subsearch.maxout limit to exists-in subsearch, 0 and negative means unlimited
        if (context.sysLimit.subsearchLimit() > 0 && !(subqueryExpression instanceof ScalarSubquery)) {
            // Cannot add system limit to the top of subquery simply.
            // Instead, add system limit under the correlated conditions.
            SubsearchUtils.SystemLimitInsertionShuttle shuttle = new SubsearchUtils.SystemLimitInsertionShuttle(context);
            RelNode replacement = context.relBuilder.peek().accept(shuttle);
            if (!shuttle.isCorrelatedConditionFound()) {
                // If no correlated condition found, add system limit to the top of subquery.
                replacement = LogicalSystemLimit.create(SystemLimitType.SUBSEARCH_MAXOUT, replacement, context.relBuilder.literal(context.sysLimit.subsearchLimit()));
            }
            PlanUtils.replaceTop(context.relBuilder, replacement);
        }
        // pop the inner plan
        RelNode subqueryRel = context.relBuilder.build();
        // clear the exists subquery resolving state
        // restore to the previous state
        if (isResolvingJoinConditionOuter) {
            context.setResolvingJoinCondition(true);
        }
        // Only need to set isResolvingSubquery to false if it's not nested subquery.
        if (!isNestedSubquery) {
            context.setResolvingSubquery(false);
        }
        return subqueryRel;
    }

    @Override
    public RexNode visitCast(Cast node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitCase(Case node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * Unsupported Expressions of PPL with Calcite for OpenSearch 3.0.0-beta
   */
    @Override
    public RexNode visitWhen(When node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitHighlightFunction(HighlightFunction node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitScoreFunction(ScoreFunction node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitRelevanceFieldList(RelevanceFieldList node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitUnresolvedArgument(UnresolvedArgument node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
