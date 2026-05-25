/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import javax.annotation.Nullable;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.logical.LogicalAggregate;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rel.rules.SubstitutionRule;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.tools.RelBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rel.LogicalDedup;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRuleConfig;
import org.opensearch.sql.calcite.utils.PPLHintUtils;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.storage.scan.AbstractCalciteIndexScan;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;
import org.opensearch.sql.utils.Utils;

@Value.Enclosing
public class DedupPushdownRule extends InterruptibleRelRule<DedupPushdownRule.Config> implements SubstitutionRule {

    private static final Logger LOG = LogManager.getLogger();

    protected DedupPushdownRule(Config config) {
        super(config);
    }

    @Override
    protected void onMatchImpl(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void apply(RelOptRuleCall call, LogicalDedup dedup, LogicalProject project, CalciteLogicalIndexScan scan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Rewrite {@code dedup.inputCollation} into scan-schema indices. The collation was captured in
     * {@link org.opensearch.sql.calcite.plan.rule.PPLSimplifyDedupRule} against a specific row type;
     * by the time we reach this rule Calcite may have swapped in a different input, so the
     * collation's indices may be stale. Strategy:
     *
     * <ol>
     *   <li>If the collation's indices are all valid in {@code project}'s output, permute them
     *       through {@code project.getProjects()} into scan indices (mirrors {@code
     *       Project.getMapping} + {@code RelCollations.permute}).
     *   <li>Otherwise, resolve each collation position by name: look up {@code
     *       dedup.inputCollationFieldNames[idx]} in the scan's row type.
     * </ol>
     *
     * A computed-column sort key (non-{@code RexInputRef}) is not pushable as an OS field sort, so
     * returns {@code null} in that case. Returns {@code null} also if any sort key cannot be resolved
     * by either path.
     */
    @Nullable
    private static RelCollation resolveCollationToScanSchema(LogicalDedup dedup, LogicalProject project) {
        RelCollation collation = dedup.getInputCollation();
        int projectOutputSize = project.getRowType().getFieldCount();
        int maxIdx = -1;
        for (RelFieldCollation fc : collation.getFieldCollations()) {
            maxIdx = Math.max(maxIdx, fc.getFieldIndex());
        }
        if (maxIdx < projectOutputSize) {
            List<RexNode> projections = project.getProjects();
            List<RelFieldCollation> remapped = new ArrayList<>();
            for (RelFieldCollation fc : collation.getFieldCollations()) {
                RexNode expr = projections.get(fc.getFieldIndex());
                if (!(expr instanceof RexInputRef ref)) {
                    return null;
                }
                remapped.add(fc.withFieldIndex(ref.getIndex()));
            }
            return RelCollations.of(remapped);
        }
        List<String> originalNames = dedup.getInputCollationFieldNames();
        if (originalNames == null) {
            return null;
        }
        List<String> scanNames = project.getInput().getRowType().getFieldNames();
        List<RelFieldCollation> remapped = new ArrayList<>();
        for (RelFieldCollation fc : collation.getFieldCollations()) {
            int oldIdx = fc.getFieldIndex();
            if (oldIdx < 0 || oldIdx >= originalNames.size()) {
                return null;
            }
            int scanIdx = scanNames.indexOf(originalNames.get(oldIdx));
            if (scanIdx < 0) {
                return null;
            }
            remapped.add(fc.withFieldIndex(scanIdx));
        }
        return RelCollations.of(remapped);
    }

    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        // +- LogicalDedup
        //    +- LogicalProject
        //       +- CalciteLogicalIndexScan
        Config DEFAULT = ImmutableDedupPushdownRule.Config.builder().build().withDescription("Dedup-to-Aggregate").withOperandSupplier(b0 -> b0.operand(LogicalDedup.class).// Cannot push dedup operator if keepEmpty=true
        predicate(dedup -> !dedup.getKeepEmpty()).oneInput(b1 -> b1.operand(LogicalProject.class).oneInput(b2 -> b2.operand(CalciteLogicalIndexScan.class).predicate(Config::tableScanChecker).noInputs())));

        /**
         * Project must be not pushed since the name of expression would lose after project pushed. E.g.
         * in query "eval new_a = a + 1 | dedup b", the "new_a" will lose.
         */
        private static boolean tableScanChecker(AbstractCalciteIndexScan scan) {
            return Predicate.not(AbstractCalciteIndexScan::isLimitPushed).and(AbstractCalciteIndexScan::noAggregatePushed).test(scan);
        }

        @Override
        default DedupPushdownRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
