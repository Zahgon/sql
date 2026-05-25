/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.alias;

import static com.alibaba.druid.sql.ast.expr.SQLBinaryOperator.Divide;
import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.statement.SQLExprTableSource;
import com.google.common.base.Strings;

/**
 * Util class for table expression parsing
 */
class Table {

    private final SQLExprTableSource tableExpr;

    Table(SQLExprTableSource tableExpr) {
        this.tableExpr = tableExpr;
    }

    boolean hasAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String alias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void removeAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extract table name in table expression
     */
    String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return true for table name along with type name, for example 'accounts/_doc'
     */
    private boolean isTableWithType(SQLExpr expr) {
        return expr instanceof SQLBinaryOpExpr && ((SQLBinaryOpExpr) expr).getLeft() instanceof SQLIdentifierExpr && ((SQLBinaryOpExpr) expr).getOperator() == Divide;
    }
}
