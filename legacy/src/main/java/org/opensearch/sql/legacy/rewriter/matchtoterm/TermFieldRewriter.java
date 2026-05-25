/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.matchtoterm;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLObject;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOperator;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLInListExpr;
import com.alibaba.druid.sql.ast.expr.SQLInSubQueryExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.statement.SQLExprTableSource;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import com.alibaba.druid.sql.ast.statement.SQLSelectItem;
import com.alibaba.druid.sql.ast.statement.SQLSelectOrderByItem;
import com.alibaba.druid.sql.ast.statement.SQLTableSource;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlSelectGroupByExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import com.alibaba.druid.sql.dialect.mysql.visitor.MySqlASTVisitorAdapter;
import com.alibaba.druid.sql.parser.ParserException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Stream;
import org.opensearch.index.IndexNotFoundException;
import org.opensearch.sql.legacy.esdomain.LocalClusterState;
import org.opensearch.sql.legacy.esdomain.mapping.FieldMappings;
import org.opensearch.sql.legacy.esdomain.mapping.IndexMappings;

/**
 * Visitor to rewrite AST (abstract syntax tree) for supporting term_query in WHERE and IN condition
 * Simple changing the matchQuery() to termQuery() will not work when mapping is both text and
 * keyword The approach is to implement SQLIdentifier.visit() based on the correct field mapping.
 */
public class TermFieldRewriter extends MySqlASTVisitorAdapter {

    private final Deque<TermFieldScope> environment = new ArrayDeque<>();

    private final TermRewriterFilter filterType;

    public TermFieldRewriter() {
        this.filterType = TermRewriterFilter.COMMA;
    }

    public TermFieldRewriter(TermRewriterFilter filterType) {
        this.filterType = filterType;
    }

    @Override
    public boolean visit(MySqlSelectQueryBlock query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void endVisit(MySqlSelectQueryBlock query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean visit(SQLSelectItem sqlSelectItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean visit(SQLJoinTableSource tableSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean visit(SQLExprTableSource tableSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fix null parent problem which is required when visiting SQLIdentifier
     */
    public boolean visit(SQLInListExpr inListExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean visit(SQLIdentifierExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void collect(SQLTableSource tableSource, Map<String, String> indexToType, Map<String, String> aliases) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Current scope which is top of the stack
     */
    private TermFieldScope curScope() {
        return environment.peek();
    }

    public String isBothTextAndKeyword(Map<String, Object> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isValidIdentifierForTerm(SQLIdentifierExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean checkIfNestedIdentifier(SQLIdentifierExpr expr) {
        return expr.getParent() instanceof SQLMethodInvokeExpr && ((SQLMethodInvokeExpr) expr.getParent()).getMethodName().equals("nested") && isValidIdentifier(expr.getParent());
    }

    private boolean isValidIdentifier(SQLObject expr) {
        SQLObject parent = expr.getParent();
        return isBinaryExprWithValidOperators(parent) || parent instanceof SQLInListExpr || parent instanceof SQLInSubQueryExpr || parent instanceof SQLSelectOrderByItem || parent instanceof MySqlSelectGroupByExpr;
    }

    private boolean isBinaryExprWithValidOperators(SQLObject expr) {
        if (!(expr instanceof SQLBinaryOpExpr)) {
            return false;
        }
        return Stream.of(SQLBinaryOperator.Equality, SQLBinaryOperator.Is, SQLBinaryOperator.IsNot).anyMatch(operator -> operator == ((SQLBinaryOpExpr) expr).getOperator());
    }

    private void checkMappingCompatibility(TermFieldScope scope, Map<String, String> indexToType) {
        if (scope.getMapper().isEmpty()) {
            throw new VerificationException("Unknown index " + indexToType.keySet());
        }
    }

    public IndexMappings getMappings(Map<String, String> indexToType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum TermRewriterFilter {

        // No joins, multiple tables in SELECT
        COMMA(","),
        // All JOINs
        JOIN("JOIN"),
        // MINUS and UNION
        MULTI_QUERY("MULTI_QUERY");

        public final String name;

        TermRewriterFilter(String name) {
            this.name = name;
        }

        public static String toString(TermRewriterFilter filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
