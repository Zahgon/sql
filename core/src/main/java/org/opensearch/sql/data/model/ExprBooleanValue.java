/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import com.google.common.base.Objects;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;

/**
 * Expression Boolean Value.
 */
public class ExprBooleanValue extends AbstractExprValue {

    private static final ExprBooleanValue TRUE = new ExprBooleanValue(true);

    private static final ExprBooleanValue FALSE = new ExprBooleanValue(false);

    private final Boolean value;

    private ExprBooleanValue(Boolean value) {
        this.value = value;
    }

    public static ExprBooleanValue of(Boolean value) {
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
    public Boolean booleanValue() {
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
