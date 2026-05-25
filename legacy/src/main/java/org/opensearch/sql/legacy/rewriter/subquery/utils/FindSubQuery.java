/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.subquery.utils;

import com.alibaba.druid.sql.ast.expr.SQLExistsExpr;
import com.alibaba.druid.sql.ast.expr.SQLInSubQueryExpr;
import com.alibaba.druid.sql.dialect.mysql.visitor.MySqlASTVisitorAdapter;
import java.util.ArrayList;
import java.util.List;

/**
 * Visitor which try to find the SubQuery.
 */
public class FindSubQuery extends MySqlASTVisitorAdapter {

    private final List<SQLInSubQueryExpr> sqlInSubQueryExprs = new ArrayList<>();

    private final List<SQLExistsExpr> sqlExistsExprs = new ArrayList<>();

    private boolean continueVisit = true;

    public FindSubQuery continueVisitWhenFound(boolean continueVisit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return true if has SubQuery.
     */
    public boolean hasSubQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean visit(SQLInSubQueryExpr query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean visit(SQLExistsExpr query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SQLInSubQueryExpr> getSqlInSubQueryExprs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SQLExistsExpr> getSqlExistsExprs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
