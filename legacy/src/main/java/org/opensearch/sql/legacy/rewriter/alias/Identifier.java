/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.alias;

import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;

/**
 * Util class for identifier expression parsing
 */
class Identifier {

    private final SQLIdentifierExpr idExpr;

    Identifier(SQLIdentifierExpr idExpr) {
        this.idExpr = idExpr;
    }

    String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean hasPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assumption: identifier has prefix
     */
    String prefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Assumption: identifier has prefix
     */
    void removePrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int firstDotIndex() {
        return name().indexOf('.', 1);
    }
}
