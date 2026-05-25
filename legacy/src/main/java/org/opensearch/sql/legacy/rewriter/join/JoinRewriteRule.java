/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.join;

import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLQueryExpr;
import com.alibaba.druid.sql.ast.statement.SQLExprTableSource;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import com.alibaba.druid.sql.ast.statement.SQLSelectQuery;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import com.alibaba.druid.sql.dialect.mysql.visitor.MySqlASTVisitorAdapter;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.opensearch.sql.legacy.esdomain.LocalClusterState;
import org.opensearch.sql.legacy.esdomain.mapping.FieldMappings;
import org.opensearch.sql.legacy.rewriter.RewriteRule;
import org.opensearch.sql.legacy.rewriter.matchtoterm.VerificationException;
import org.opensearch.sql.legacy.utils.StringUtils;

/**
 * <pre>
 *  Rewrite rule to add table alias to columnNames for JOIN queries without table alias.
 * <p>
 *  We use a map from columnName to tableName. This is required to remove any ambiguity
 *  while mapping fields to right table. If there is no explicit alias we create one and use that
 *  to prefix columnName.
 *
 * <p>Different tableName on either side of join: Case a: If columnName(without alias) present in
 * both tables, throw error. Case b: If columnName already has some alias, and that alias is a table
 * name, change it to explicit alias of that table. Case c: If columnName is unique to a table
 *
 * <p>Same tableName on either side of join: Case a: If neither has explicit alias, throw error.
 * Case b: If any one table has explicit alias, use explicit alias of other table for columnNames
 * with tableName as prefix. (See below example)
 *
 *       ex: SELECT table.field_a , a.field_b  | SELECT table.field_a , a.field_b
 *            FROM table a                     |  FROM table
 *             JOIN table                      |   JOIN table a
 *              ON table.field_c = a.field_d   |    ON table.field_c = a.field_d
 *
 *       both after rewrite: SELECT table_0.field_a , a.field_b
 *                            FROM table a
 *                             JOIN table table_0
 *                              ON table_0.field_c = a.field_d
 * </pre>
 */
public class JoinRewriteRule implements RewriteRule<SQLQueryExpr> {

    private static final String DOT = ".";

    private int aliasSuffix = 0;

    private final LocalClusterState clusterState;

    public JoinRewriteRule(LocalClusterState clusterState) {
        this.clusterState = clusterState;
    }

    @Override
    public boolean match(SQLQueryExpr root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isJoin(SQLQueryExpr sqlExpr) {
        SQLSelectQuery sqlSelectQuery = sqlExpr.getSubQuery().getQuery();
        if (!(sqlSelectQuery instanceof MySqlSelectQueryBlock)) {
            return false;
        }
        MySqlSelectQueryBlock query = (MySqlSelectQueryBlock) sqlSelectQuery;
        return query.getFrom() instanceof SQLJoinTableSource && ((SQLJoinTableSource) query.getFrom()).getJoinType() != SQLJoinTableSource.JoinType.COMMA;
    }

    @Override
    public void rewrite(SQLQueryExpr root) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void visitTable(SQLQueryExpr root, Consumer<SQLExprTableSource> visit) {
        root.accept(new MySqlASTVisitorAdapter() {

            @Override
            public void endVisit(SQLExprTableSource tableExpr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private void visitColumnName(SQLQueryExpr expr, Consumer<SQLIdentifierExpr> visit) {
        expr.accept(new MySqlASTVisitorAdapter() {

            @Override
            public boolean visit(SQLExprTableSource x) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void endVisit(SQLIdentifierExpr idExpr) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        });
    }

    private String createAlias(String alias) {
        return String.format("%s_%d", alias, next());
    }

    private Integer next() {
        return aliasSuffix++;
    }

    private static class Table {

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Table Name.
         */
        private final String name;

        /**
         * Table Alias.
         */
        private final String alias;

        Table(String name, String alias) {
            this.name = name;
            this.alias = alias;
        }

        // Added for debugging
        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
