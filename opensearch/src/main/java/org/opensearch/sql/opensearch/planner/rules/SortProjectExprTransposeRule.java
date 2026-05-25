/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollationTraitDef;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelFieldCollation.Direction;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.core.Project;
import org.apache.calcite.rel.core.Sort;
import org.apache.calcite.rex.RexNode;
import org.apache.commons.lang3.tuple.Pair;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRuleConfig;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.opensearch.util.OpenSearchRelOptUtil;

/**
 * An optimization rule to support translating a project expression collation to its input
 * collation. Limited expressions are supported like +, -, *, CAST. With this translation, we can
 * transpose Sort - Project pattern to allow pushing down equivalent field sort into scan as if we
 * push down sort expression script into scan.
 */
@Value.Enclosing
public class SortProjectExprTransposeRule extends InterruptibleRelRule<SortProjectExprTransposeRule.Config> {

    protected SortProjectExprTransposeRule(Config config) {
        super(config);
    }

    @Override
    protected void onMatchImpl(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Only match logical sort and project to reduce RelSubset searching space. To support limit
     * transpose, we can only match LogicalSort because limit operator is different between logical
     * and physical conventions, aka LogicalSort with fetch vs EnumerableLimit.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        SortProjectExprTransposeRule.Config DEFAULT = ImmutableSortProjectExprTransposeRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(Sort.class).oneInput(b1 -> b1.operand(Project.class).predicate(Predicate.not(Project::containsOver).and(PlanUtils::containsRexCall)).anyInputs()));

        @Override
        default SortProjectExprTransposeRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
