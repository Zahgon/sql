/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;

/**
 * Expression Byte Value.
 */
public class ExprByteValue extends AbstractExprNumberValue {

    public ExprByteValue(Number value) {
        super(value);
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
    public Object value() {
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
}
