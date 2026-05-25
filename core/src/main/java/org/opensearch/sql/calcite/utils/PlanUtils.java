/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils;

import static org.apache.calcite.rex.RexWindowBounds.CURRENT_ROW;
import static org.apache.calcite.rex.RexWindowBounds.UNBOUNDED_FOLLOWING;
import static org.apache.calcite.rex.RexWindowBounds.UNBOUNDED_PRECEDING;
import static org.apache.calcite.rex.RexWindowBounds.following;
import static org.apache.calcite.rex.RexWindowBounds.preceding;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.isTimeBasedType;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.volcano.VolcanoPlanner;
import org.apache.calcite.rel.BiRel;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelHomogeneousShuttle;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.RelShuttle;
import org.apache.calcite.rel.core.Aggregate;
import org.apache.calcite.rel.core.AggregateCall;
import org.apache.calcite.rel.core.Project;
import org.apache.calcite.rel.core.SetOp;
import org.apache.calcite.rel.core.Sort;
import org.apache.calcite.rel.core.TableScan;
import org.apache.calcite.rel.core.Uncollect;
import org.apache.calcite.rel.logical.LogicalFilter;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rel.logical.LogicalSort;
import org.apache.calcite.rel.metadata.RelMetadataQuery;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexCorrelVariable;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexOver;
import org.apache.calcite.rex.RexSlot;
import org.apache.calcite.rex.RexVisitorImpl;
import org.apache.calcite.rex.RexWindow;
import org.apache.calcite.rex.RexWindowBound;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.tools.RelBuilder;
import org.apache.calcite.util.Pair;
import org.apache.calcite.util.Util;
import org.apache.calcite.util.mapping.Mapping;
import org.apache.calcite.util.mapping.Mappings;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.Node;
import org.opensearch.sql.ast.expression.IntervalUnit;
import org.opensearch.sql.ast.expression.SpanUnit;
import org.opensearch.sql.ast.expression.WindowBound;
import org.opensearch.sql.ast.expression.WindowFrame;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

public interface PlanUtils {

    /**
     * this is only for dedup command, do not reuse it in other command
     */
    String ROW_NUMBER_COLUMN_FOR_DEDUP = "_row_number_dedup_";

    String ROW_NUMBER_COLUMN_FOR_RARE_TOP = "_row_number_rare_top_";

    String ROW_NUMBER_COLUMN_FOR_MAIN = "_row_number_main_";

    String ROW_NUMBER_COLUMN_FOR_SUBSEARCH = "_row_number_subsearch_";

    String ROW_NUMBER_COLUMN_FOR_STREAMSTATS = "__stream_seq__";

    String ROW_NUMBER_COLUMN_FOR_CHART = "_row_number_chart_";

    String ROW_NUMBER_COLUMN_FOR_TRANSPOSE = "_row_number_transpose_";

    String VALUE_COLUMN_FOR_TRANSPOSE = "_value_transpose_";

    static SpanUnit intervalUnitToSpanUnit(IntervalUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static IntervalUnit spanUnitToIntervalUnit(SpanUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RexNode makeOver(CalcitePlanContext context, BuiltinFunctionName functionName, RexNode field, List<RexNode> argList, List<RexNode> partitions, List<RexNode> orderKeys, @Nullable WindowFrame windowFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RexNode makeOver(CalcitePlanContext context, BuiltinFunctionName functionName, boolean distinct, RexNode field, List<RexNode> argList, List<RexNode> partitions, List<RexNode> orderKeys, @Nullable WindowFrame windowFrame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static RexNode sumOver(CalcitePlanContext ctx, RexNode operation, List<RexNode> partitions, boolean rows, RexWindowBound lowerBound, RexWindowBound upperBound) {
        return withOver(ctx.relBuilder.sum(operation), partitions, List.of(), rows, lowerBound, upperBound);
    }

    private static RexNode countOver(CalcitePlanContext ctx, RexNode operation, List<RexNode> partitions, boolean rows, RexWindowBound lowerBound, RexWindowBound upperBound) {
        return withOver(ctx.relBuilder.count(ImmutableList.of(operation)), partitions, List.of(), rows, lowerBound, upperBound);
    }

    private static RexNode withOver(RelBuilder.AggCall aggCall, List<RexNode> partitions, List<RexNode> orderKeys, boolean rows, RexWindowBound lowerBound, RexWindowBound upperBound) {
        return aggCall.over().partitionBy(partitions).orderBy(orderKeys).let(c -> rows ? c.rowsBetween(lowerBound, upperBound) : c.rangeBetween(lowerBound, upperBound)).toRex();
    }

    private static RexNode variance(CalcitePlanContext ctx, RexNode operator, List<RexNode> partitions, boolean rows, RexWindowBound lowerBound, RexWindowBound upperBound, boolean biased, boolean sqrt) {
        RexNode argSquared = ctx.relBuilder.call(SqlStdOperatorTable.MULTIPLY, operator, operator);
        RexNode sumArgSquared = sumOver(ctx, argSquared, partitions, rows, lowerBound, upperBound);
        RexNode sum = sumOver(ctx, operator, partitions, rows, lowerBound, upperBound);
        RexNode sumSquared = ctx.relBuilder.call(SqlStdOperatorTable.MULTIPLY, sum, sum);
        RexNode count = countOver(ctx, operator, partitions, rows, lowerBound, upperBound);
        RexNode countCast = ctx.relBuilder.cast(count, SqlTypeName.DOUBLE);
        RexNode avgSumSquared = ctx.relBuilder.call(SqlStdOperatorTable.DIVIDE, sumSquared, countCast);
        RexNode diff = ctx.relBuilder.call(SqlStdOperatorTable.MINUS, sumArgSquared, avgSumSquared);
        RexNode denominator;
        if (biased) {
            denominator = countCast;
        } else {
            RexNode one = ctx.relBuilder.literal(1);
            denominator = ctx.relBuilder.call(SqlStdOperatorTable.MINUS, countCast, one);
        }
        RexNode div = ctx.relBuilder.call(SqlStdOperatorTable.DIVIDE, diff, denominator);
        RexNode result = div;
        if (sqrt) {
            RexNode half = ctx.relBuilder.literal(0.5);
            result = ctx.relBuilder.call(SqlStdOperatorTable.POWER, div, half);
        }
        return result;
    }

    static RexWindowBound convert(CalcitePlanContext context, WindowBound windowBound) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RelBuilder.AggCall makeAggCall(CalcitePlanContext context, BuiltinFunctionName functionName, boolean distinct, RexNode field, List<RexNode> argList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all uniq input references from a RexNode.
     */
    static List<RexInputRef> getInputRefs(RexNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all uniq input references from a list of RexNodes.
     */
    static List<RexInputRef> getInputRefs(List<RexNode> nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all uniq RexCall from RexNode with a predicate
     */
    static List<RexCall> getRexCall(RexNode node, Predicate<RexCall> predicate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all uniq input references from a list of agg calls.
     */
    static List<RexInputRef> getInputRefsFromAggCall(List<RelBuilder.AggCall> aggCalls) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit the children of an unresolved plan to find it leaf relation
     *
     * @param node to visit its children
     * @return the relation if found
     */
    static UnresolvedPlan getRelation(UnresolvedPlan node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Similar to {@link org.apache.calcite.plan.RelOptUtil#findTable(RelNode, String) }
     */
    static RelOptTable findTable(RelNode root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transform plan to attach specified child to the first leaf node.
     *
     * @param node to transform
     * @param child to attach
     */
    static void transformPlanToAttachChild(UnresolvedPlan node, UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the first value RexNode of the valid map RexCall structure
     *
     * @param rexNode RexNode that expects type of MAP_VALUE_CONSTRUCTOR RexCall
     * @return first value of the valid map RexCall
     */
    static RexNode derefMapCall(RexNode rexNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if contains dedup, it should be put in the last position
     */
    static boolean containsRowNumberDedup(RelNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if contains dedup for top/rare
     */
    static boolean containsRowNumberRareTop(RelNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get all RexWindow list from LogicalProject
     */
    static List<RexWindow> getRexWindowFromProject(LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<Integer> getSelectColumns(List<RexNode> rexNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // `RelDecorrelator` may generate a Project with duplicated fields, e.g. Project($0,$0).
    // There will be problem if pushing down the pattern like `Aggregate(AGG($0),{1})-Project($0,$0)`,
    // as it will lead to field-name conflict.
    // We should wait and rely on `AggregateProjectMergeRule` to mitigate it by having this constraint
    // Nevertheless, that rule cannot handle all cases if there is RexCall in the Project,
    // e.g. Project($0, $0, +($0,1)). We cannot push down the Aggregate for this corner case.
    // TODO: Simplify the Project where there is RexCall by adding a new rule.
    static boolean distinctProjectList(LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The LogicalSort is a LIMIT that should be pushed down when its fetch field is not null and its
     * collation is empty. For example: <code>sort name | head 5</code> should not be pushed down
     * because it has a field collation.
     *
     * @param sort The LogicalSort to check.
     * @return True if the LogicalSort is a LIMIT, false otherwise.
     */
    static boolean isLogicalSortLimit(LogicalSort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean containsRexCall(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean sortByFieldsOnly(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the sort collation points to non field project expression.
     *
     * @param sort the sort operator adding sort order over project
     * @param project project operation that may contain non field expressions
     * @return flag to indicate whether non field project expression will be sorted
     */
    static boolean sortReferencesExpr(Sort sort, Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get a string representation of the argument types expressed in ExprType for error messages.
     *
     * @param argTypes the list of argument types as {@link RelDataType}
     * @return a string in the format [type1,type2,...] representing the argument types
     */
    static String getActualSignature(List<RelDataType> argTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the RexNode contains any CorrelVariable.
     *
     * @param node the RexNode to check
     * @return true if the RexNode contains any CorrelVariable, false otherwise
     */
    static boolean containsCorrelVariable(RexNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Walk down the plan tree to find the first Sort node with non-empty collation. Stops at blocking
     * operators that destroy ordering:
     *
     * <ul>
     *   <li>Aggregate - aggregation destroys input ordering
     *   <li>BiRel - covers Join, Correlate, and other binary relations
     *   <li>SetOp - covers Union, Intersect, Except
     *   <li>Uncollect - unnesting operation that may change ordering
     *   <li>Project with window functions (RexOver) - ordering determined by window's ORDER BY
     * </ul>
     *
     * @param node the starting RelNode to backtrack from
     * @return the collation found, or null if no sort or blocking operator encountered
     */
    @Nullable
    public static RelCollation findInputCollation(RelNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Strip the Sort node from the input on the RelBuilder stack, returning its collation (remapped
     * through any intermediate Projects). This is necessary because EnumerableWindow re-partitions
     * data by PARTITION BY key, which can destroy input sort order. Calcite's metadata system
     * (RelMdCollation) incorrectly propagates the input's collation through the Window, causing the
     * optimizer to eliminate a post-dedup Sort as "redundant". By stripping the Sort before the
     * window and re-adding it after, we break this incorrect metadata chain.
     *
     * @return the remapped collation of the stripped Sort, or null if no Sort was found or the sort
     *     field was projected away
     */
    @Nullable
    public static RelCollation stripInputSort(RelBuilder relBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Remove the first Sort node found in the tree, replacing it with its input. Only traverses
     * through single-input operators (Filter, Project) that preserve order.
     */
    private static RelNode removeSortFromTree(RelNode node) {
        if (node instanceof Sort sort) {
            if (sort.getCollation() != null && !sort.getCollation().getFieldCollations().isEmpty() && sort.fetch == null && sort.offset == null) {
                return sort.getInput();
            }
        }
        if (node.getInputs().size() == 1) {
            RelNode child = node.getInput(0);
            RelNode newChild = removeSortFromTree(child);
            if (newChild != child) {
                return node.copy(node.getTraitSet(), List.of(newChild));
            }
        }
        return node;
    }

    /**
     * Reverses the direction of a RelCollation.
     *
     * @param original The original collation to reverse
     * @return A new RelCollation with reversed directions
     */
    public static RelCollation reverseCollation(RelCollation original) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a rel node to the top of the stack while preserving the field names and aliases.
     */
    static void replaceTop(RelBuilder relBuilder, RelNode relNode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract the RexLiteral from the aggregate call if the aggregate call is a LITERAL_AGG.
     */
    @Nullable
    static RexLiteral getObjectFromLiteralAgg(AggregateCall aggCall) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This is a helper method to create a target mapping easily for replacing calling {@link
     * Mappings#target(List, int)}
     *
     * @param rexNodes the rex list in schema
     * @param schema the schema which contains the rex list
     * @return the target mapping
     */
    static Mapping mapping(List<RexNode> rexNodes, RelDataType schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean mayBeFilterFromBucketNonNull(LogicalFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNotNullOnRef(RexNode rex) {
        return rex instanceof RexCall rexCall && rexCall.isA(SqlKind.IS_NOT_NULL) && rexCall.getOperands().get(0) instanceof RexInputRef;
    }

    Predicate<Aggregate> aggIgnoreNullBucket = PPLHintUtils::ignoreNullBucket;

    Predicate<Aggregate> maybeTimeSpanAgg = agg -> agg.getGroupSet().stream().allMatch(group -> isTimeBasedType(agg.getInput().getRowType().getFieldList().get(group).getType()));

    static boolean isTimeSpan(RexNode rex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the condition is NOT NULL derived from an aggregate.
     *
     * @param condition the condition to check, composite of single or multiple NOT NULL conditions
     * @param aggregate the aggregate where the condition is derived from
     * @param project the project between the aggregate and the filter
     * @param otherMapping the other mapping generated from ProjectIndexScanRule when applied on the
     *     above project with non-ref expressions.
     * @return true if the condition is single or multiple NOT NULL derived from an aggregate, false
     *     otherwise
     */
    static boolean isNotNullDerivedFromAgg(RexNode condition, Aggregate aggregate, @Nullable Project project, @Nullable List<Integer> otherMapping) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Try to prune all RelNodes in the RuleCall from top to down. We can prune a RelNode if:
     *
     * <p>1. It's the root RelNode of the current RuleCall. Or,
     *
     * <p>2. It's logical RelNode and it only has one parent which is pruned. TODO: To be more
     * precisely, we can prun a RelNode whose parents are all pruned, but `prunedNodes` in
     * VolcanoPlanner is not available.
     *
     * @param call the RuleCall to prune
     */
    static void tryPruneRelNodes(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
