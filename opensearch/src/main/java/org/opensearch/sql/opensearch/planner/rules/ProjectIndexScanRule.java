/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import static java.util.Objects.requireNonNull;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexUtil;
import org.apache.calcite.rex.RexVisitorImpl;
import org.apache.calcite.util.mapping.Mapping;
import org.apache.calcite.util.mapping.Mappings;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRuleConfig;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;

/**
 * Planner rule that push a {@link LogicalProject} down to {@link CalciteLogicalIndexScan}
 */
@Value.Enclosing
public class ProjectIndexScanRule extends InterruptibleRelRule<ProjectIndexScanRule.Config> {

    /**
     * Creates a ProjectIndexScanRule.
     */
    protected ProjectIndexScanRule(Config config) {
        super(config);
    }

    @Override
    protected void onMatchImpl(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void apply(RelOptRuleCall call, LogicalProject project, CalciteLogicalIndexScan scan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static final class SelectedColumns extends ArrayList<Integer> {

        private boolean isSequential = true;

        private Integer current = 0;

        @Override
        public boolean add(Integer integer) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isIdentity(Integer size) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        /**
         * Config that matches Project on ProjectIndexScanRule.
         */
        Config DEFAULT = ImmutableProjectIndexScanRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalProject.class).oneInput(b1 -> b1.operand(CalciteLogicalIndexScan.class).noInputs()));

        @Override
        default ProjectIndexScanRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
