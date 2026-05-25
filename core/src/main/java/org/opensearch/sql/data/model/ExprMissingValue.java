/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import java.util.Objects;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;

/**
 * Expression Missing Value.
 */
public class ExprMissingValue extends AbstractExprValue {

    private static final ExprMissingValue instance = new ExprMissingValue();

    private ExprMissingValue() {
    }

    public static ExprMissingValue of() {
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
    public boolean isMissing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Missing value is equal to Missing value. Notes, this function should only used for Java Object
     * Compare.
     */
    @Override
    public boolean equal(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
