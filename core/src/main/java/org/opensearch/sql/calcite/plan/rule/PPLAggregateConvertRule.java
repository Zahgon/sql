/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rule;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.IntStream;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelRule;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.core.AggregateCall;
import org.apache.calcite.rel.core.Project;
import org.apache.calcite.rel.logical.LogicalAggregate;
import org.apache.calcite.rel.logical.LogicalProject;
import org.apache.calcite.rel.rules.SubstitutionRule;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.runtime.PairList;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.tools.RelBuilder;
import org.apache.commons.lang3.tuple.Pair;
import org.immutables.value.Value;
import org.opensearch.sql.calcite.utils.PlanUtils;

/**
 * Planner rule that converts specific aggCall to a more efficient expressions, which includes:
 *
 * <p>- SUM(FIELD + NUMBER) -> SUM(FIELD) + NUMBER * COUNT()
 *
 * <p>- SUM(FIELD - NUMBER) -> SUM(FIELD) - NUMBER * COUNT()
 *
 * <p>- SUM(FIELD * NUMBER) -> SUM(FIELD) * NUMBER
 *
 * <p>- SUM(FIELD / NUMBER) -> SUM(FIELD) / NUMBER, Don't support this because of precision issue
 *
 * <p>TODO:
 *
 * <p>- AVG/MAX/MIN(FIELD [+|-|*|+|/] NUMBER) -> AVG/MAX/MIN(FIELD) [+|-|*|+|/] NUMBER
 */
@Value.Enclosing
public class PPLAggregateConvertRule extends RelRule<PPLAggregateConvertRule.Config> implements SubstitutionRule {

    /**
     * Creates a OpenSearchAggregateConvertRule.
     */
    protected PPLAggregateConvertRule(Config config) {
        super(config);
    }

    @Override
    public void onMatch(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void apply(RelOptRuleCall call, LogicalAggregate aggregate, LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface OperatorConstructor {

        RexNode apply(RelNode input);
    }

    private int putToDistinctAggregateCalls(List<AggregateCall> distinctAggregateCalls, AggregateCall aggCall) {
        int i = distinctAggregateCalls.indexOf(aggCall);
        if (i < 0) {
            i = distinctAggregateCalls.size();
            distinctAggregateCalls.add(aggCall);
        }
        return i;
    }

    private boolean isConvertableAggCall(AggregateCall aggCall, Project project) {
        return aggCall.getAggregation().getKind() == SqlKind.SUM && Config.isCallWithLiteral(project.getProjects().get(aggCall.getArgList().getFirst()));
    }

    private static Pair<RexInputRef, RexLiteral> getFieldAndLiteral(RexNode node) {
        RexCall call = (RexCall) node;
        RexNode arg1 = call.getOperands().getFirst();
        RexNode arg2 = call.getOperands().getLast();
        return arg1.getKind() == SqlKind.INPUT_REF ? Pair.of((RexInputRef) arg1, (RexLiteral) arg2) : Pair.of((RexInputRef) arg2, (RexLiteral) arg1);
    }

    private static RexNode convertToNewOperand(RexNode operand, Function<RexNode, RexNode> fieldConverter, Function<RexNode, RexNode> literalConverter) {
        if (operand.getKind() == SqlKind.INPUT_REF) {
            return fieldConverter.apply(operand);
        } else {
            return literalConverter.apply(operand);
        }
    }

    private RexNode aliasMaybe(RelBuilder builder, RexNode node, String alias) {
        return alias == null ? node : builder.alias(node, alias);
    }

    /**
     * Rule configuration.
     */
    @Value.Immutable
    public interface Config extends OpenSearchRuleConfig {

        Config SUM_CONVERTER = ImmutablePPLAggregateConvertRule.Config.builder().build().withOperandSupplier(b0 -> b0.operand(LogicalAggregate.class).predicate(Config::containsSumAggCall).oneInput(b1 -> b1.operand(LogicalProject.class).predicate(Config::containsCallWithNumber).anyInputs()));

        static boolean containsSumAggCall(LogicalAggregate aggregate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static boolean containsCallWithNumber(LogicalProject project) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static boolean isCallWithLiteral(RexNode node) {
            if (CONVERTABLE_FUNCTIONS.contains(node.getKind()) && node instanceof RexCall call) {
                RexNode arg1 = call.getOperands().getFirst();
                RexNode arg2 = call.getOperands().getLast();
                return (arg1.getKind() == SqlKind.INPUT_REF && arg2.getKind() == SqlKind.LITERAL) || (arg1.getKind() == SqlKind.LITERAL && arg2.getKind() == SqlKind.INPUT_REF);
            }
            return false;
        }

        List<SqlKind> CONVERTABLE_FUNCTIONS = List.of(SqlKind.PLUS, SqlKind.MINUS, SqlKind.TIMES);

        @Override
        default PPLAggregateConvertRule toRule() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
