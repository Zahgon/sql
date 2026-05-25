/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types.operator;

import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.TYPE_ERROR;
import java.util.List;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Set operator between queries.
 */
public enum SetOperator implements Type {

    UNION, MINUS, IN;

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type construct(List<Type> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
