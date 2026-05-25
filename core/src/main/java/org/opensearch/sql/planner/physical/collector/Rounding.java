/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical.collector;

import static org.opensearch.sql.data.type.ExprCoreType.DATE;
import static org.opensearch.sql.data.type.ExprCoreType.DOUBLE;
import static org.opensearch.sql.data.type.ExprCoreType.LONG;
import static org.opensearch.sql.data.type.ExprCoreType.TIME;
import static org.opensearch.sql.data.type.ExprCoreType.TIMESTAMP;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoField;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.model.ExprDateValue;
import org.opensearch.sql.data.model.ExprTimeValue;
import org.opensearch.sql.data.model.ExprTimestampValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.expression.span.SpanExpression;
import org.opensearch.sql.utils.DateTimeUtils;

/**
 * Rounding.
 */
@EqualsAndHashCode
public abstract class Rounding<T> {

    /**
     * Create Rounding instance.
     */
    public static Rounding<?> createRounding(SpanExpression span) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract ExprValue round(ExprValue value);

    public static class TimestampRounding extends Rounding<Instant> {

        private final ExprValue interval;

        private final DateTimeUnit dateTimeUnit;

        public TimestampRounding(ExprValue interval, String unit) {
            this.interval = interval;
            this.dateTimeUnit = DateTimeUnit.resolve(unit);
        }

        @Override
        public ExprValue round(ExprValue var) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class DateRounding extends Rounding<LocalDate> {

        private final ExprValue interval;

        private final DateTimeUnit dateTimeUnit;

        public DateRounding(ExprValue interval, String unit) {
            this.interval = interval;
            this.dateTimeUnit = DateTimeUnit.resolve(unit);
        }

        @Override
        public ExprValue round(ExprValue var) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class TimeRounding extends Rounding<LocalTime> {

        private final ExprValue interval;

        private final DateTimeUnit dateTimeUnit;

        public TimeRounding(ExprValue interval, String unit) {
            this.interval = interval;
            this.dateTimeUnit = DateTimeUnit.resolve(unit);
        }

        @Override
        public ExprValue round(ExprValue var) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class LongRounding extends Rounding<Long> {

        private final Long longInterval;

        protected LongRounding(ExprValue interval) {
            longInterval = interval.longValue();
        }

        @Override
        public ExprValue round(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DoubleRounding extends Rounding<Double> {

        private final Double doubleInterval;

        protected DoubleRounding(ExprValue interval) {
            doubleInterval = interval.doubleValue();
        }

        @Override
        public ExprValue round(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @RequiredArgsConstructor
    static class UnknownRounding extends Rounding<Object> {

        @Override
        public ExprValue round(ExprValue var) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @RequiredArgsConstructor
    public enum DateTimeUnit {

        MILLISECOND(1, "ms", true, ChronoField.MILLI_OF_SECOND.getBaseUnit().getDuration().toMillis()) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        SECOND(2, "s", true, ChronoField.SECOND_OF_MINUTE.getBaseUnit().getDuration().toMillis()) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        MINUTE(3, "m", true, ChronoField.MINUTE_OF_HOUR.getBaseUnit().getDuration().toMillis()) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        HOUR(4, "h", true, ChronoField.HOUR_OF_DAY.getBaseUnit().getDuration().toMillis()) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        DAY(5, "d", true, ChronoField.DAY_OF_MONTH.getBaseUnit().getDuration().toMillis()) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        WEEK(6, "w", true, TimeUnit.DAYS.toMillis(7L)) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        MONTH(7, "M", false, 1) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        QUARTER(8, "q", false, 3) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ,
        YEAR(9, "y", false, 12) {

            @Override
            public long round(long utcMillis, int interval) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }
        ;

        @Getter
        private final int id;

        @Getter
        private final String name;

        protected final boolean isMillisBased;

        protected final long ratio;

        public abstract long round(long utcMillis, int interval);

        /**
         * Resolve the date time unit.
         */
        public static Rounding.DateTimeUnit resolve(String name) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
