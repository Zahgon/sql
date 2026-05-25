/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import java.util.List;
import java.util.function.Predicate;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.logical.LogicalFilter;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rel.rules.SubstitutionRule;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexFieldCollation;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexWindow;
import org.apache.calcite.sql.SqlKind;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRuleConfig;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.storage.scan.AbstractCalciteIndexScan;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;
import org.opensearch.sql.opensearch.storage.scan.context.RareTopDigest;

@Value.Enclosing
public class RareTopPushdownRule extends InterruptibleRelRule<RareTopPushdownRule.Config> implements SubstitutionRule {

    protected RareTopPushdownRule(Config config) {
        super(config);
    }

    @Override
    protected void onMatchImpl(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns {@code true} when a second {@link RexFieldCollation} is present but is not the stable
     * tie-break shape this rule recognises (rare/top target field, ASC). A single-key shape (no
     * tie-break) is always accepted because the OpenSearch terms aggregation tie-breaks on {@code
     * _key:asc} natively. {@code orderKeys} arity is pre-checked by the caller.
     */
    private static boolean hasIncompatibleTieBreak(List<RexFieldCollation> orderKeys, List<String> fieldNameList, String targetName) {
        if (orderKeys.size() != 2) {
            return false;
        }
        RexFieldCollation tieBreakKey = orderKeys.get(1);
        if (tieBreakKey.getDirection() != RelFieldCollation.Direction.ASCENDING) {
            return true;
        }
        List<Integer> tieBreakIndices = PlanUtils.getSelectColumns(List.of(tieBreakKey.getKey()));
        List<String> tieBreakList = tieBreakIndices.stream().map(fieldNameList::get).toList();
        return tieBreakList.size() != 1 || !tieBreakList.getFirst().equals(targetName);
    }

    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        RareTopPushdownRule.Config DEFAULT = ImmutableRareTopPushdownRule.Config.builder().build().withDescription("Filter-Project(window)-TableScan(agg-pushed)").withOperandSupplier(b0 -> b0.operand(LogicalFilter.class).predicate(filter -> filter.getCondition().getKind() == SqlKind.LESS_THAN_OR_EQUAL).oneInput(b1 -> b1.operand(LogicalProject.class).predicate(PlanUtils::containsRowNumberRareTop).oneInput(b2 -> b2.operand(CalciteLogicalIndexScan.class).predicate(Predicate.not(AbstractCalciteIndexScan::noAggregatePushed)).noInputs())));

        @Override
        default RareTopPushdownRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
