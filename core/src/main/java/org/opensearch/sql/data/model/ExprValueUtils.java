/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import static org.opensearch.sql.data.type.ExprCoreType.*;
import static org.opensearch.sql.utils.ExpressionUtils.PATH_SEP;
import inet.ipaddr.IPAddress;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;

/**
 * The definition of {@link ExprValue} factory.
 */
@UtilityClass
public class ExprValueUtils {

    public static final ExprValue LITERAL_TRUE = ExprBooleanValue.of(true);

    public static final ExprValue LITERAL_FALSE = ExprBooleanValue.of(false);

    public static final ExprValue LITERAL_NULL = ExprNullValue.of();

    public static final ExprValue LITERAL_MISSING = ExprMissingValue.of();

    public static ExprValue booleanValue(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue byteValue(Byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue shortValue(Short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue integerValue(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue doubleValue(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue floatValue(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue longValue(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue stringValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue intervalValue(TemporalAmount value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue dateValue(LocalDate value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue timeValue(LocalTime value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue timestampValue(Instant value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue ipValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link ExprTupleValue} constructor.
     */
    public static ExprValue tupleValue(Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link ExprCollectionValue} constructor.
     */
    public static ExprValue collectionValue(List<Object> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue missingValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue nullValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct ExprValue from Object.
     */
    public static ExprValue fromObjectValue(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct ExprValue from Object with ExprCoreType.
     */
    public static ExprValue fromObjectValue(Object o, ExprType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Byte getByteValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Short getShortValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Integer getIntegerValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double getDoubleValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getLongValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float getFloatValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getStringValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ExprValue> getCollectionValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, ExprValue> getTupleValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IPAddress getIpValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getBooleanValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue resolveRefPaths(ExprValue value, List<String> paths) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
