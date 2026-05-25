/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.aggregation.CountAggregator.CountState;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

public class CountAggregator extends Aggregator<CountState> {

    public CountAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.COUNT.getName(), arguments, returnType);
    }

    @Override
    public CountAggregator.CountState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected CountState iterate(ExprValue value, CountState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count State.
     */
    protected static class CountState implements AggregationState {

        protected long count;

        CountState() {
            this.count = 0;
        }

        public void count(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class DistinctCountState extends CountState {

        private final Set<ExprValue> distinctValues = new HashSet<>();

        @Override
        public void count(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
