/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.data.utils;

import com.fasterxml.jackson.databind.node.ArrayNode;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;

/**
 * The Implementation of Content to represent {@link Object}.
 */
@RequiredArgsConstructor
public class ObjectContent implements Content {

    private final Object value;

    /**
     * The parse method parses the value as double value, since the key values histogram buckets are
     * defaulted to double.
     */
    @Override
    public Integer intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Short shortValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Byte byteValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Float floatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double doubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String stringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean booleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object objectValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Iterator<Map.Entry<String, Content>> map() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Iterator<? extends Content> array() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isByte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Pair<Double, Double> geoValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T parseNumberValue(Object value, Function<String, T> stringTFunction, Function<Number, T> numberTFunction) {
        if (value instanceof String) {
            return stringTFunction.apply((String) value);
        } else {
            return numberTFunction.apply((Number) value);
        }
    }
}
