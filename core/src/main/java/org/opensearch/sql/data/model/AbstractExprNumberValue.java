/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import com.google.common.base.Objects;
import lombok.RequiredArgsConstructor;

/**
 * Expression Number Value.
 */
@RequiredArgsConstructor
public abstract class AbstractExprNumberValue extends AbstractExprValue {

    private final Number value;

    @Override
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Byte byteValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Short shortValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer integerValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long longValue() {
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
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
