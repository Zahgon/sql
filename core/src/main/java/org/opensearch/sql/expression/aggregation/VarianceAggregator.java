/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.data.model.ExprValueUtils.doubleValue;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.stat.descriptive.moment.Variance;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * Variance Aggregator.
 */
public class VarianceAggregator extends Aggregator<VarianceAggregator.VarianceState> {

    private final boolean isSampleVariance;

    /**
     * Build Population Variance {@link VarianceAggregator}.
     */
    public static Aggregator variancePopulation(List<Expression> arguments, ExprCoreType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build Sample Variance {@link VarianceAggregator}.
     */
    public static Aggregator varianceSample(List<Expression> arguments, ExprCoreType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * VarianceAggregator constructor.
     *
     * @param isSampleVariance true for sample variance aggregator, false for population variance
     *     aggregator.
     * @param arguments aggregator arguments.
     * @param returnType aggregator return types.
     */
    public VarianceAggregator(Boolean isSampleVariance, List<Expression> arguments, ExprCoreType returnType) {
        super(isSampleVariance ? BuiltinFunctionName.VARSAMP.getName() : BuiltinFunctionName.VARPOP.getName(), arguments, returnType);
        this.isSampleVariance = isSampleVariance;
    }

    @Override
    public VarianceState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected VarianceState iterate(ExprValue value, VarianceState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class VarianceState implements AggregationState {

        private final Variance variance;

        private final List<Double> values = new ArrayList<>();

        public VarianceState(boolean isSampleVariance) {
            this.variance = new Variance(isSampleVariance);
        }

        public void evaluate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
