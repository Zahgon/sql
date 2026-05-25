/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rule;

import static org.opensearch.sql.calcite.utils.PlanUtils.ROW_NUMBER_COLUMN_FOR_DEDUP;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexWindowBounds;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.tools.RelBuilder;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rel.LogicalDedup;

/**
 * Planner rule that converts a logical dedup into equivalent composite of logical operators, e.g.
 *
 * <pre>
 * | dedup 2 a, b keepempty=true
 *
 * becomes:
 *
 * LogicalDedup(dedupeFields=[a, b], allowedDuplication=2, keepempty=true)
 *
 * which is then converted to:
 *
 * LogicalProject(...)
 * +- LogicalFilter(condition=[OR(IS NULL(a), IS NULL(b), <=(_row_number_dedup_, 2))])
 *    +- LogicalProject(..., _row_number_dedup_=[ROW_NUMBER() OVER (PARTITION BY a, b ORDER BY a, b)])
 * </pre>
 */
@Value.Enclosing
public class PPLDedupConvertRule extends RelRule<PPLDedupConvertRule.Config> {

    /**
     * Creates a PPLDedupConvertRule.
     */
    protected PPLDedupConvertRule(Config config) {
        super(config);
    }

    @Override
    public void onMatch(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve {@code collation}'s indices against {@code currentNames} (dedup's current input row
     * type). If the indices are still valid against {@code currentNames}, return {@code collation}
     * unchanged. Otherwise, look each collation field up by name in {@code originalNames} (the row
     * type captured at LogicalDedup creation time) and find its position in {@code currentNames}; if
     * any field is no longer present, drop that key.
     */
    @Nullable
    private static RelCollation resolveCollationToCurrentInput(@Nullable RelCollation collation, @Nullable List<String> originalNames, List<String> currentNames) {
        if (collation == null || collation.getFieldCollations().isEmpty()) {
            return collation;
        }
        int currentSize = currentNames.size();
        int maxIdx = -1;
        for (RelFieldCollation fc : collation.getFieldCollations()) {
            maxIdx = Math.max(maxIdx, fc.getFieldIndex());
        }
        if (maxIdx < currentSize) {
            // Collation is already in the current input's index space — nothing to do.
            return collation;
        }
        if (originalNames == null) {
            return null;
        }
        List<RelFieldCollation> remapped = new ArrayList<>();
        for (RelFieldCollation fc : collation.getFieldCollations()) {
            int oldIdx = fc.getFieldIndex();
            if (oldIdx < 0 || oldIdx >= originalNames.size()) {
                continue;
            }
            int newIdx = currentNames.indexOf(originalNames.get(oldIdx));
            if (newIdx < 0) {
                continue;
            }
            remapped.add(fc.withFieldIndex(newIdx));
        }
        if (remapped.isEmpty()) {
            return null;
        }
        return RelCollations.of(remapped);
    }

    public static void buildDedupOrNull(RelBuilder relBuilder, List<RexNode> dedupeFields, Integer allowedDuplication, RelCollation inputCollation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void buildDedupNotNull(RelBuilder relBuilder, List<RexNode> dedupeFields, Integer allowedDuplication, RelCollation inputCollation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert a RelCollation to a list of RexNode order keys using the RelBuilder's field references.
     */
    private static List<RexNode> collationToOrderKeys(RelBuilder relBuilder, RelCollation collation) {
        if (collation == null || collation.getFieldCollations().isEmpty()) {
            return List.of();
        }
        List<RexNode> orderKeys = new ArrayList<>();
        for (RelFieldCollation fieldCollation : collation.getFieldCollations()) {
            RexNode fieldRef = relBuilder.field(fieldCollation.getFieldIndex());
            if (fieldCollation.direction.isDescending()) {
                fieldRef = relBuilder.desc(fieldRef);
            }
            if (fieldCollation.nullDirection == RelFieldCollation.NullDirection.LAST) {
                fieldRef = relBuilder.nullsLast(fieldRef);
            } else if (fieldCollation.nullDirection == RelFieldCollation.NullDirection.FIRST) {
                fieldRef = relBuilder.nullsFirst(fieldRef);
            }
            orderKeys.add(fieldRef);
        }
        return orderKeys;
    }

    /**
     * Re-apply a sort after dedup to restore the input order that may have been disrupted by the
     * window operator. EnumerableWindow can re-partition data by the PARTITION BY key, destroying any
     * upstream sort order. This explicit re-sort ensures the final output preserves the original
     * order.
     */
    private static void restoreInputOrder(RelBuilder relBuilder, RelCollation inputCollation) {
        if (inputCollation != null && !inputCollation.getFieldCollations().isEmpty()) {
            List<RexNode> sortKeys = collationToOrderKeys(relBuilder, inputCollation);
            relBuilder.sort(sortKeys);
        }
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        Config DEDUP_CONVERTER = ImmutablePPLDedupConvertRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalDedup.class).anyInputs());

        @Override
        default PPLDedupConvertRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static final PPLDedupConvertRule DEDUP_CONVERT_RULE = PPLDedupConvertRule.Config.DEDUP_CONVERTER.toRule();
}
