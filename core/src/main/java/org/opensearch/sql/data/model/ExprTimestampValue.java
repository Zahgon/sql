/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import static org.opensearch.sql.utils.DateTimeFormatters.DATE_TIME_FORMATTER_VARIABLE_NANOS;
import static org.opensearch.sql.utils.DateTimeFormatters.DATE_TIME_FORMATTER_WITHOUT_NANO;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.utils.DateTimeFormatters;

/**
 * Expression Timestamp Value.
 */
@RequiredArgsConstructor
public class ExprTimestampValue extends AbstractExprValue {

    private final Instant timestamp;

    /**
     * Constructor with timestamp string.
     *
     * @param timestamp a date or timestamp string (does not accept time string). It accepts both ISO
     *     8601 format and {@code yyyy-MM-dd HH:mm:ss[.SSSSSSSSS]} format
     */
    public ExprTimestampValue(String timestamp) {
        try {
            LocalDateTime ldt;
            try {
                ldt = LocalDateTime.parse(timestamp, DateTimeFormatters.DATE_TIMESTAMP_FORMATTER);
            } catch (DateTimeParseException ignored) {
                ZonedDateTime zdt = ZonedDateTime.parse(timestamp, DateTimeFormatter.ISO_DATE_TIME);
                ldt = zdt.withZoneSameInstant(ZoneOffset.UTC).toLocalDateTime();
            }
            this.timestamp = ldt.toInstant(ZoneOffset.UTC);
        } catch (DateTimeParseException e) {
            throw new ExpressionEvaluationException(String.format("timestamp:%s in unsupported format, please use 'yyyy-MM-dd HH:mm:ss[.SSSSSSSSS]' or" + " ISO 8601 format", timestamp));
        }
    }

    /**
     * localDateTime Constructor.
     */
    public ExprTimestampValue(LocalDateTime localDateTime) {
        this.timestamp = localDateTime.atZone(ZoneOffset.UTC).toInstant();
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
    public Instant timestampValue() {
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
