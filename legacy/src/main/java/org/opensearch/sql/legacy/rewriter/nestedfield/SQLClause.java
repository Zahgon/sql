/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.nestedfield;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLObject;
import com.alibaba.druid.sql.ast.expr.SQLAggregateExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.ast.expr.SQLInSubQueryExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLNotExpr;
import com.alibaba.druid.sql.ast.statement.SQLSelectItem;
import com.alibaba.druid.sql.ast.statement.SQLSelectOrderByItem;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlSelectGroupByExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import java.util.List;
import org.opensearch.sql.legacy.utils.Util;

/**
 * Abstract class for SQL clause domain class.
 *
 * @param <T> concrete type of clause
 */
abstract class SQLClause<T> {

    protected final T expr;

    SQLClause(T expr) {
        this.expr = expr;
    }

    /**
     * Rewrite nested fields in query according to/fill into information in scope.
     *
     * @param scope Scope of current query
     */
    abstract void rewrite(Scope scope);

    SQLMethodInvokeExpr replaceByNestedFunction(SQLExpr expr, String nestedPath) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Replace expr by nested(expr) and set pointer in parent properly
     */
    SQLMethodInvokeExpr replaceByNestedFunction(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private SQLMethodInvokeExpr wrapNestedFunction(SQLExpr expr) {
        SQLMethodInvokeExpr nestedFunc = new SQLMethodInvokeExpr("nested");
        nestedFunc.setParent(expr.getParent());
        // this will auto set parent of expr
        nestedFunc.addParameter(expr);
        return nestedFunc;
    }

    String pathFromIdentifier(SQLExpr identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
