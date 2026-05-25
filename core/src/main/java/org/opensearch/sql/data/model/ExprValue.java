/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import inet.ipaddr.IPAddress;
import java.io.Serializable;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.TemporalAmount;
import java.util.List;
import java.util.Map;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * The definition of the Expression Value.
 */
public interface ExprValue extends Serializable, Comparable<ExprValue> {

    /**
     * Get the Object value of the Expression Value.
     */
    Object value();

    /**
     * Get the Object for Calcite engine compatibility
     */
    Object valueForCalcite();

    /**
     * Get the {@link ExprCoreType} of the Expression Value.
     */
    ExprType type();

    /**
     * Is null value.
     *
     * @return true: is null value, otherwise false
     */
    default boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Is missing value.
     *
     * @return true: is missing value, otherwise false
     */
    default boolean isMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Is Number value.
     *
     * @return true: is number value, otherwise false
     */
    default boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Is Datetime value.
     *
     * @return true: is a datetime value, otherwise false
     */
    default boolean isDateTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the {@link BindingTuple}.
     */
    default BindingTuple bindingTuples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get byte value.
     */
    default Byte byteValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get short value.
     */
    default Short shortValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get integer value.
     */
    default Integer integerValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get long value.
     */
    default Long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get float value.
     */
    default Float floatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get float value.
     */
    default Double doubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get IP address value.
     */
    default IPAddress ipValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get string value.
     */
    default String stringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get boolean value.
     */
    default Boolean booleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get timestamp value.
     */
    default Instant timestampValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get time value.
     */
    default LocalTime timeValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get date value.
     */
    default LocalDate dateValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get interval value.
     */
    default TemporalAmount intervalValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get map value.
     */
    default Map<String, ExprValue> tupleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get collection value.
     */
    default List<ExprValue> collectionValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the value specified by key from {@link ExprTupleValue}. This method only be implemented in
     * {@link ExprTupleValue}.
     */
    default ExprValue keyValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Merge the value to the base value. By default, it overrides the base value with the current
     *
     * <p>This method will be called when key conflict happens in the process of populating
     * ExprTupleValue See {@link OpenSearchExprValueFactory::populateValueRecursive}.
     *
     * @param base the target value to merge
     * @return The merged value
     */
    default ExprValue mergeTo(ExprValue base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
