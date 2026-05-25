/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.data.model.ExprValueUtils.doubleValue;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.math3.stat.descriptive.moment.StandardDeviation;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * StandardDeviation Aggregator.
 */
public class StdDevAggregator extends Aggregator<StdDevAggregator.StdDevState> {

    private final boolean isSampleStdDev;

    /**
     * Build Population Variance {@link VarianceAggregator}.
     */
    public static Aggregator stddevPopulation(List<Expression> arguments, ExprCoreType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build Sample Variance {@link VarianceAggregator}.
     */
    public static Aggregator stddevSample(List<Expression> arguments, ExprCoreType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * VarianceAggregator constructor.
     *
     * @param isSampleStdDev true for sample standard deviation aggregator, false for population
     *     standard deviation aggregator.
     * @param arguments aggregator arguments.
     * @param returnType aggregator return types.
     */
    public StdDevAggregator(Boolean isSampleStdDev, List<Expression> arguments, ExprCoreType returnType) {
        super(isSampleStdDev ? BuiltinFunctionName.STDDEV_SAMP.getName() : BuiltinFunctionName.STDDEV_POP.getName(), arguments, returnType);
        this.isSampleStdDev = isSampleStdDev;
    }

    @Override
    public StdDevAggregator.StdDevState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected StdDevAggregator.StdDevState iterate(ExprValue value, StdDevAggregator.StdDevState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class StdDevState implements AggregationState {

        private final StandardDeviation standardDeviation;

        private final List<Double> values = new ArrayList<>();

        public StdDevState(boolean isSampleStdDev) {
            this.standardDeviation = new StandardDeviation(isSampleStdDev);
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
