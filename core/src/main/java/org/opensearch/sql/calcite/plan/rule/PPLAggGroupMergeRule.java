/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rule;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.rel.logical.LogicalAggregate;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rel.rules.SubstitutionRule;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexUtil;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.tools.RelBuilder;
import org.apache.calcite.util.ImmutableBitSet;
import org.apache.calcite.util.mapping.Mapping;
import org.apache.calcite.util.mapping.Mappings;
import org.apache.commons.lang3.tuple.Pair;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.utils.CalciteUtils;
import org.opensearch.sql.calcite.utils.PlanUtils;

/**
 * Planner rule that merge multiple agg group fields into a single one, on which all other group
 * fields depend. e.g.
 *
 * <p>stats ... by a, f1(a), f2(a) -> stats ... by a | eval `f1(a)` = f1(a), `f2(a)` = f2(a)
 *
 * <p>TODO: this rule could be expanded further for more cases: 1. support multiple base group
 * fields, e.g. stats ... by a, f1(a), b, f2(b), f3(a, b) -> stats ... by a, b | eval `f1(a)` =
 * f1(a), `f2(b)` = f2(b), `f3(a, b)` = f3(a, b) 2. support no base fields, e.g. stats ... by f1(a),
 * f2(a) -> stats ... by a | eval `f1(a)` = f1(a), `f2(a)` = f2(a) | fields - a Note that one of
 * these UDFs' output must have equivalent cardinality as `a`.
 */
@Value.Enclosing
public class PPLAggGroupMergeRule extends RelRule<PPLAggGroupMergeRule.Config> implements SubstitutionRule {

    /**
     * Creates a OpenSearchAggregateConvertRule.
     */
    protected PPLAggGroupMergeRule(Config config) {
        super(config);
    }

    @Override
    public void onMatch(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(RelOptRuleCall call, LogicalAggregate aggregate, LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        Config GROUP_MERGE = ImmutablePPLAggGroupMergeRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalAggregate.class).predicate(Config::containsMultipleGroupSets).oneInput(b1 -> b1.operand(LogicalProject.class).predicate(Config::containsDependentFields).anyInputs()));

        static boolean containsMultipleGroupSets(LogicalAggregate aggregate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // Only rough predication here since we don't know which fields are group fields currently.
        static boolean containsDependentFields(LogicalProject project) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        default PPLAggGroupMergeRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static boolean isDependentField(RexNode node, Collection<RexNode> baseFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
