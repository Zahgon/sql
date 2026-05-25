/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import com.google.common.base.Objects;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.utils.DateTimeFormatters;

/**
 * Expression Date Value.
 */
@RequiredArgsConstructor
public class ExprDateValue extends AbstractExprValue {

    private final LocalDate date;

    /**
     * Constructor with date string.
     *
     * @param date a date or timestamp string (does not accept time string)
     */
    public ExprDateValue(String date) {
        try {
            LocalDateTime ldt;
            try {
                ldt = LocalDateTime.parse(date, DateTimeFormatters.DATE_TIMESTAMP_FORMATTER);
            } catch (DateTimeParseException ignored) {
                ZonedDateTime zdt = ZonedDateTime.parse(date, DateTimeFormatter.ISO_DATE_TIME);
                ldt = zdt.withZoneSameInstant(ZoneOffset.UTC).toLocalDateTime();
            }
            this.date = ldt.toLocalDate();
        } catch (DateTimeParseException e) {
            throw new ExpressionEvaluationException(String.format("date:%s in unsupported format, please use 'yyyy-MM-dd'", date));
        }
    }

    @Override
    public String value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate dateValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalTime timeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant timestampValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equal(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
