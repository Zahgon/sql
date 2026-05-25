/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.data.model.ExprValueUtils.LITERAL_NULL;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.List;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * The minimum aggregator aggregate the value evaluated by the expression. If the expression
 * evaluated result is NULL or MISSING, then the result is NULL.
 */
public class MinAggregator extends Aggregator<MinAggregator.MinState> {

    public MinAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.MIN.getName(), arguments, returnType);
    }

    @Override
    public MinState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MinState iterate(ExprValue value, MinState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class MinState implements AggregationState {

        private ExprValue minResult;

        MinState() {
            minResult = LITERAL_NULL;
        }

        public void min(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
