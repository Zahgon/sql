/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLObject;
import com.alibaba.druid.sql.ast.expr.SQLAggregateExpr;
import com.alibaba.druid.sql.ast.expr.SQLBetweenExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLInListExpr;
import com.alibaba.druid.sql.ast.expr.SQLNotExpr;
import com.alibaba.druid.sql.dialect.mysql.visitor.MySqlASTVisitorAdapter;
import java.util.ArrayList;
import java.util.List;
import org.opensearch.sql.legacy.domain.Field;
import org.opensearch.sql.legacy.domain.Where;
import org.opensearch.sql.legacy.exception.SqlParseException;

/**
 * Parse expression in the Having clause.
 */
public class HavingParser {

    private final WhereParser whereParser;

    private final List<Field> havingFields;

    private final HavingConditionRewriter havingConditionRewriter;

    public HavingParser(WhereParser whereParser) {
        this.whereParser = whereParser;
        this.havingFields = new ArrayList<>();
        this.havingConditionRewriter = new HavingConditionRewriter();
    }

    public void parseWhere(SQLExpr expr, Where where) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Field> getHavingFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private class HavingConditionRewriter extends MySqlASTVisitorAdapter {

        private int aliasSuffix = 0;

        @Override
        public boolean visit(SQLAggregateExpr expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * If the expr is {@link SQLAggregateExpr} 1) rewrite as {@link SQLIdentifierExpr} 2) add the
         * {@link SQLIdentifierExpr} to the havingFields
         *
         * <p>For example, the COUNT(age) is the {@link SQLAggregateExpr} in expression COUNT(age) > 1
         * 1) parsing COUNT(age) as {@link SQLIdentifierExpr} count_1 2) return {@link
         * SQLIdentifierExpr} count_1 to the havingFields
         */
        private SQLIdentifierExpr translateAggExpr(SQLAggregateExpr expr) {
            String methodAlias = methodAlias(expr.getMethodName());
            SQLIdentifierExpr sqlExpr = new SQLIdentifierExpr(methodAlias);
            try {
                havingFields.add(new FieldMaker().makeField(expr, methodAlias, null));
                return sqlExpr;
            } catch (SqlParseException e) {
                throw new IllegalStateException(e);
            }
        }

        private String methodAlias(String methodName) {
            return String.format("%s_%d", methodName.toLowerCase(), nextAlias());
        }

        private Integer nextAlias() {
            return aliasSuffix++;
        }
    }
}
