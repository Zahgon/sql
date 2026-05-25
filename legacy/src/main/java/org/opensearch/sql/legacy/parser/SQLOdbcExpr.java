/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.visitor.SQLASTVisitor;

/**
 * Created by jheimbouch on 3/17/15.
 */
public class SQLOdbcExpr extends SQLCharExpr {

    private static final long serialVersionUID = 1L;

    public SQLOdbcExpr() {
    }

    public SQLOdbcExpr(String text) {
        super(text);
    }

    @Override
    public void output(StringBuffer buf) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void accept0(SQLASTVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
