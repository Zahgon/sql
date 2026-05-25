/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.logical.LogicalFilter;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexFieldCollation;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexWindow;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.tools.RelBuilder;
import org.apache.calcite.util.Pair;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rel.LogicalDedup;
import org.opensearch.sql.calcite.utils.PlanUtils;

/**
 * Planner rule that simplify a composite of logical operators into a logical dedup, e.g.
 *
 * <pre>
 * | dedup 2 a, b keepempty=true
 *
 * becomes:
 * LogicalProject(...)
 * +- LogicalFilter(condition=[OR(IS NULL(a), IS NULL(b), <=(_row_number_dedup_, 2))])
 *    +- LogicalProject(..., _row_number_dedup_=[ROW_NUMBER() OVER (PARTITION BY a, b ORDER BY a, b)])
 *
 * which is simplified to:
 *
 * LogicalDedup(dedupeFields=[a, b], allowedDuplication=2, keepempty=true)
 * </pre>
 */
@Value.Enclosing
public class PPLSimplifyDedupRule extends RelRule<PPLSimplifyDedupRule.Config> {

    /**
     * Creates a PPLSimplifyDedupRule.
     */
    protected PPLSimplifyDedupRule(Config config) {
        super(config);
    }

    @Override
    public void onMatch(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Applies the simplification rule to transform a composite pattern into a LogicalDedup.
     *
     * @param call the rule call context
     * @param finalProject the outer projection
     * @param numOfDedupFilter the filter containing the row number condition
     * @param projectWithWindow the projection containing the ROW_NUMBER window function
     * @param bucketNonNullFilter the filter for non-null partition keys
     */
    protected void apply(RelOptRuleCall call, LogicalProject finalProject, LogicalFilter numOfDedupFilter, LogicalProject projectWithWindow, LogicalFilter bucketNonNullFilter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private static RelCollation extractCollationFromWindow(RexWindow window) {
        if (window.orderKeys.isEmpty()) {
            return null;
        }
        List<RelFieldCollation> fieldCollations = new ArrayList<>();
        for (RexFieldCollation rfc : window.orderKeys) {
            if (!(rfc.left instanceof RexInputRef ref)) {
                return null;
            }
            fieldCollations.add(new RelFieldCollation(ref.getIndex(), rfc.getDirection(), rfc.getNullDirection()));
        }
        RelCollation collation = RelCollations.of(fieldCollations);
        if (collation.equals(RelCollations.EMPTY)) {
            return null;
        }
        return collation;
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        Config DEFAULT = ImmutablePPLSimplifyDedupRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalProject.class).predicate(Predicate.not(PlanUtils::containsRowNumberDedup)).oneInput(b1 -> b1.operand(LogicalFilter.class).predicate(Config::validDedupNumberChecker).oneInput(b2 -> b2.operand(LogicalProject.class).predicate(PlanUtils::containsRowNumberDedup).oneInput(b3 -> b3.operand(LogicalFilter.class).predicate(PlanUtils::mayBeFilterFromBucketNonNull).anyInputs()))));

        @Override
        default PPLSimplifyDedupRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static boolean validDedupNumberChecker(LogicalFilter filter) {
            return filter.getCondition().isA(SqlKind.LESS_THAN_OR_EQUAL) && PlanUtils.containsRowNumberDedup(filter);
        }

        /**
         * Check if the condition is null or less than. Should be useful if we can push down Dedup with
         * keepEmpty=true in the future.
         */
        private static boolean isNullOrLessThan(RexNode node) {
            if (node.isA(SqlKind.LESS_THAN_OR_EQUAL))
                return true;
            if (!node.isA(SqlKind.OR))
                return false;
            boolean hasLessThan = false;
            for (RexNode operand : ((RexCall) node).getOperands()) {
                if (operand.isA(SqlKind.LESS_THAN_OR_EQUAL)) {
                    // only one less than
                    if (hasLessThan)
                        return false;
                    hasLessThan = true;
                } else if (!operand.isA(SqlKind.IS_NULL)) {
                    // only null if not less_than
                    return false;
                }
            }
            // should be one less than
            return hasLessThan;
        }
    }

    public static final PPLSimplifyDedupRule DEDUP_SIMPLIFY_RULE = PPLSimplifyDedupRule.Config.DEFAULT.toRule();
}
