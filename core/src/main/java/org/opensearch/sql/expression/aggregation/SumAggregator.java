/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.data.model.ExprValueUtils.doubleValue;
import static org.opensearch.sql.data.model.ExprValueUtils.floatValue;
import static org.opensearch.sql.data.model.ExprValueUtils.getDoubleValue;
import static org.opensearch.sql.data.model.ExprValueUtils.getFloatValue;
import static org.opensearch.sql.data.model.ExprValueUtils.getIntegerValue;
import static org.opensearch.sql.data.model.ExprValueUtils.getLongValue;
import static org.opensearch.sql.data.model.ExprValueUtils.integerValue;
import static org.opensearch.sql.data.model.ExprValueUtils.longValue;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.List;
import java.util.Locale;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.aggregation.SumAggregator.SumState;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * The sum aggregator aggregate the value evaluated by the expression. If the expression evaluated
 * result is NULL or MISSING, then the result is NULL.
 */
public class SumAggregator extends Aggregator<SumState> {

    public SumAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.SUM.getName(), arguments, returnType);
    }

    @Override
    public SumState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected SumState iterate(ExprValue value, SumState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Sum State.
     */
    protected static class SumState implements AggregationState {

        private final ExprCoreType type;

        private ExprValue sumResult;

        private boolean isEmptyCollection;

        SumState(ExprCoreType type) {
            this.type = type;
            sumResult = ExprValueUtils.integerValue(0);
            isEmptyCollection = true;
        }

        /**
         * Add value to current sumResult.
         */
        public void add(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
