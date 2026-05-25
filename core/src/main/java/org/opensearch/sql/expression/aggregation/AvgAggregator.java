/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static java.time.temporal.ChronoUnit.MILLIS;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.time.Instant;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import org.opensearch.sql.data.model.ExprDateValue;
import org.opensearch.sql.data.model.ExprDoubleValue;
import org.opensearch.sql.data.model.ExprIntegerValue;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprTimeValue;
import org.opensearch.sql.data.model.ExprTimestampValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.DSL;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * The average aggregator aggregate the value evaluated by the expression. If the expression
 * evaluated result is NULL or MISSING, then the result is NULL.
 */
public class AvgAggregator extends Aggregator<AvgAggregator.AvgState> {

    /**
     * To process by different ways different data types, we need to store the type. Input data has
     * the same type as the result.
     */
    private final ExprCoreType dataType;

    public AvgAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.AVG.getName(), arguments, returnType);
        dataType = returnType;
    }

    @Override
    public AvgState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected AvgState iterate(ExprValue value, AvgState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Average State.
     */
    protected abstract static class AvgState implements AggregationState {

        protected ExprValue count;

        protected ExprValue total;

        AvgState() {
            this.count = new ExprIntegerValue(0);
            this.total = new ExprDoubleValue(0D);
        }

        @Override
        public abstract ExprValue result();

        protected AvgState iterate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class DoubleAvgState extends AvgState {

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected AvgState iterate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class DateAvgState extends AvgState {

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected AvgState iterate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class TimestampAvgState extends AvgState {

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected AvgState iterate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected static class TimeAvgState extends AvgState {

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected AvgState iterate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
