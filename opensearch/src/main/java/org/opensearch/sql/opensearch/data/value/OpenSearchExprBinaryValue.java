/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.data.value;

import lombok.EqualsAndHashCode;
import org.opensearch.sql.data.model.AbstractExprValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.data.type.OpenSearchBinaryType;

/**
 * OpenSearch BinaryValue.<br>
 * Todo, add this to avoid the unknown value type exception, the implementation will be changed.
 */
@EqualsAndHashCode(callSuper = false)
public class OpenSearchExprBinaryValue extends AbstractExprValue {

    private final String encodedString;

    public OpenSearchExprBinaryValue(String encodedString) {
        this.encodedString = encodedString;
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
}
