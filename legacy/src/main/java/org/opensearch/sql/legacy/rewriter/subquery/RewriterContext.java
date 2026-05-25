/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.subquery;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLExistsExpr;
import com.alibaba.druid.sql.ast.expr.SQLInSubQueryExpr;
import com.alibaba.druid.sql.ast.statement.SQLExprTableSource;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource.JoinType;
import com.alibaba.druid.sql.ast.statement.SQLTableSource;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Environment for rewriting the SQL.
 */
public class RewriterContext {

    private final Deque<SQLTableSource> tableStack = new ArrayDeque<>();

    private final Deque<SQLExpr> conditionStack = new ArrayDeque<>();

    private final List<SQLInSubQueryExpr> sqlInSubQueryExprs = new ArrayList<>();

    private final List<SQLExistsExpr> sqlExistsExprs = new ArrayList<>();

    private final NestedQueryContext nestedQueryDetector = new NestedQueryContext();

    public SQLTableSource popJoin() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr popWhere() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addWhere(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Add the Join right table and {@link JoinType} and {@link SQLBinaryOpExpr} which will merge the
     * left table in the tableStack.
     */
    public void addJoin(SQLTableSource right, JoinType joinType, SQLBinaryOpExpr condition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addJoin(SQLTableSource right, JoinType joinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTable(SQLTableSource table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNestedQuery(SQLExprTableSource table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInSubQuery(SQLInSubQueryExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExistsSubQuery(SQLExistsExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SQLInSubQueryExpr> getSqlInSubQueryExprs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SQLExistsExpr> getSqlExistsExprs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
