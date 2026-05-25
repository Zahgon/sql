/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import java.util.Objects;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.rel.AbstractRelNode;
import org.apache.calcite.rel.logical.LogicalSort;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRuleConfig;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;

/**
 * Planner rule that push a {@link LogicalSort} with a semantic meaning of LIMIT ... [OFFSET ...]
 * down to {@link CalciteLogicalIndexScan}
 */
@Value.Enclosing
public class LimitIndexScanRule extends InterruptibleRelRule<LimitIndexScanRule.Config> {

    protected LimitIndexScanRule(Config config) {
        super(config);
    }

    @Override
    protected void onMatchImpl(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer extractLimitValue(RexNode fetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the offset value from the given <code>RexNode</code>. If the offset is <code>null
     * </code>, it defaults to 0. For example:
     *
     * <ul>
     *   <li><code>source=people | head 1</code> will have a <code>null</code> offset, which is
     *       converted to 0.
     *   <li><code>source=people | head 1 from 2</code> will have an offset of 2.
     * </ul>
     *
     * @param offset The <code>RexNode</code> representing the offset.
     * @return The extracted offset value, or <code>null</code> if it cannot be determined.
     */
    public static Integer extractOffsetValue(RexNode offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        LimitIndexScanRule.Config DEFAULT = ImmutableLimitIndexScanRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalSort.class).predicate(PlanUtils::isLogicalSortLimit).oneInput(b1 -> b1.operand(CalciteLogicalIndexScan.class).noInputs()));

        @Override
        default LimitIndexScanRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
