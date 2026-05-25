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

public class MaxAggregator extends Aggregator<MaxAggregator.MaxState> {

    public MaxAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.MAX.getName(), arguments, returnType);
    }

    @Override
    public MaxState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected MaxState iterate(ExprValue value, MaxState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static class MaxState implements AggregationState {

        private ExprValue maxResult;

        MaxState() {
            maxResult = LITERAL_NULL;
        }

        public void max(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
