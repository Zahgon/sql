/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLPropertyExpr;
import com.alibaba.druid.sql.ast.expr.SQLTextLiteralExpr;
import java.util.List;
import org.opensearch.sql.legacy.domain.Where;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.utils.Util;

/**
 * Created by Razma Tazz on 14/04/2016.
 */
public class ChildrenType {

    public String field;

    public String childType;

    public Where where;

    private boolean simple;

    public boolean tryFillFromExpr(SQLExpr expr) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSimple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
