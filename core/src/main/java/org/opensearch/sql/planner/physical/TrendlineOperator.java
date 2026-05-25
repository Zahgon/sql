/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import static java.time.temporal.ChronoUnit.MILLIS;
import com.google.common.collect.EvictingQueue;
import com.google.common.collect.ImmutableMap.Builder;
import java.time.Instant;
import java.time.LocalTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.DSL;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.LiteralExpression;

/**
 * Trendline command implementation
 */
@ToString
@EqualsAndHashCode(callSuper = false)
public class TrendlineOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final List<Pair<Trendline.TrendlineComputation, ExprCoreType>> computations;

    @EqualsAndHashCode.Exclude
    private final List<TrendlineAccumulator> accumulators;

    @EqualsAndHashCode.Exclude
    private final Map<String, Integer> fieldToIndexMap;

    @EqualsAndHashCode.Exclude
    private final HashSet<String> aliases;

    public TrendlineOperator(PhysicalPlan input, List<Pair<Trendline.TrendlineComputation, ExprCoreType>> computations) {
        this.input = input;
        this.computations = computations;
        this.accumulators = computations.stream().map(TrendlineOperator::createAccumulator).toList();
        fieldToIndexMap = new HashMap<>(computations.size());
        aliases = new HashSet<>(computations.size());
        for (int i = 0; i < computations.size(); ++i) {
            final Trendline.TrendlineComputation computation = computations.get(i).getKey();
            fieldToIndexMap.put(computation.getDataField().getChild().get(0).toString(), i);
            aliases.add(computation.getAlias());
        }
    }

    @Override
    public <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PhysicalPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, ExprValue> consumeInputTuple(ExprValue inputValue) {
        final Map<String, ExprValue> tupleValue = ExprValueUtils.getTupleValue(inputValue);
        for (String bindName : tupleValue.keySet()) {
            final Integer index = fieldToIndexMap.get(bindName);
            if (index != null) {
                final ExprValue fieldValue = tupleValue.get(bindName);
                if (!fieldValue.isNull()) {
                    accumulators.get(index).accumulate(fieldValue);
                }
            }
        }
        tupleValue.keySet().removeAll(aliases);
        return tupleValue;
    }

    private static TrendlineAccumulator createAccumulator(Pair<Trendline.TrendlineComputation, ExprCoreType> computation) {
        // Add a switch statement based on computation type to choose the accumulator when more
        // types of computations are supported.
        return new SimpleMovingAverageAccumulator(computation.getKey(), computation.getValue());
    }

    /**
     * Maintains stateful information for calculating the trendline.
     */
    private interface TrendlineAccumulator {

        void accumulate(ExprValue value);

        ExprValue calculate();

        static ArithmeticEvaluator getEvaluator(ExprCoreType type) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class SimpleMovingAverageAccumulator implements TrendlineAccumulator {

        private final LiteralExpression dataPointsNeeded;

        private final EvictingQueue<ExprValue> receivedValues;

        private final ArithmeticEvaluator evaluator;

        private Expression runningTotal = null;

        public SimpleMovingAverageAccumulator(Trendline.TrendlineComputation computation, ExprCoreType type) {
            dataPointsNeeded = DSL.literal(computation.getNumberOfDataPoints().doubleValue());
            receivedValues = EvictingQueue.create(computation.getNumberOfDataPoints());
            evaluator = TrendlineAccumulator.getEvaluator(type);
        }

        @Override
        public void accumulate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue calculate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private interface ArithmeticEvaluator {

        Expression calculateFirstTotal(List<ExprValue> dataPoints);

        Expression add(Expression runningTotal, ExprValue incomingValue, ExprValue evictedValue);

        ExprValue evaluate(Expression runningTotal, LiteralExpression numberOfDataPoints);
    }

    private static class NumericArithmeticEvaluator implements ArithmeticEvaluator {

        private static final NumericArithmeticEvaluator INSTANCE = new NumericArithmeticEvaluator();

        private NumericArithmeticEvaluator() {
        }

        @Override
        public Expression calculateFirstTotal(List<ExprValue> dataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression add(Expression runningTotal, ExprValue incomingValue, ExprValue evictedValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue evaluate(Expression runningTotal, LiteralExpression numberOfDataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class DateArithmeticEvaluator implements ArithmeticEvaluator {

        private static final DateArithmeticEvaluator INSTANCE = new DateArithmeticEvaluator();

        private DateArithmeticEvaluator() {
        }

        @Override
        public Expression calculateFirstTotal(List<ExprValue> dataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression add(Expression runningTotal, ExprValue incomingValue, ExprValue evictedValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue evaluate(Expression runningTotal, LiteralExpression numberOfDataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class TimeArithmeticEvaluator implements ArithmeticEvaluator {

        private static final TimeArithmeticEvaluator INSTANCE = new TimeArithmeticEvaluator();

        private TimeArithmeticEvaluator() {
        }

        @Override
        public Expression calculateFirstTotal(List<ExprValue> dataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression add(Expression runningTotal, ExprValue incomingValue, ExprValue evictedValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue evaluate(Expression runningTotal, LiteralExpression numberOfDataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class TimestampArithmeticEvaluator implements ArithmeticEvaluator {

        private static final TimestampArithmeticEvaluator INSTANCE = new TimestampArithmeticEvaluator();

        private TimestampArithmeticEvaluator() {
        }

        @Override
        public Expression calculateFirstTotal(List<ExprValue> dataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression add(Expression runningTotal, ExprValue incomingValue, ExprValue evictedValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue evaluate(Expression runningTotal, LiteralExpression numberOfDataPoints) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
