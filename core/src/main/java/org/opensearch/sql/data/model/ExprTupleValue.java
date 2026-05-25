/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.data.utils.ComparableLinkedHashMap;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;
import org.opensearch.sql.storage.bindingtuple.LazyBindingTuple;

/**
 * Expression Tuple Value.
 */
@RequiredArgsConstructor
public class ExprTupleValue extends AbstractExprValue {

    private final LinkedHashMap<String, ExprValue> valueMap;

    public static ExprTupleValue fromExprValueMap(Map<String, ExprValue> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprTupleValue empty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object valueForCalcite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingTuple bindingTuples() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, ExprValue> tupleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue keyValue(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override the equals method.
     *
     * @return true for equal, otherwise false.
     */
    public boolean equal(ExprValue o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Only compare the size of the map.
     */
    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements mergeTo by merging deeply
     */
    @Override
    public ExprTupleValue mergeTo(ExprValue base) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
