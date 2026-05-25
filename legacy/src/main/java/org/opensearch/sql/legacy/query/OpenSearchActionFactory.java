/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query;

import static org.opensearch.sql.legacy.domain.IndexStatement.StatementType;
import static org.opensearch.sql.legacy.utils.Util.toSqlExpr;
import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLAggregateExpr;
import com.alibaba.druid.sql.ast.expr.SQLAllColumnExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLQueryExpr;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import com.alibaba.druid.sql.ast.statement.SQLSelectGroupByClause;
import com.alibaba.druid.sql.ast.statement.SQLSelectItem;
import com.alibaba.druid.sql.ast.statement.SQLUnionQuery;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import com.alibaba.druid.sql.dialect.mysql.parser.MySqlStatementParser;
import com.alibaba.druid.sql.dialect.mysql.visitor.MySqlASTVisitorAdapter;
import com.alibaba.druid.sql.parser.SQLStatementParser;
import com.google.common.annotations.VisibleForTesting;
import java.sql.SQLFeatureNotSupportedException;
import java.util.ArrayList;
import java.util.List;
import org.opensearch.search.SearchHit;
import org.opensearch.search.SearchHits;
import org.opensearch.sql.legacy.domain.ColumnTypeProvider;
import org.opensearch.sql.legacy.domain.IndexStatement;
import org.opensearch.sql.legacy.domain.JoinSelect;
import org.opensearch.sql.legacy.domain.QueryActionRequest;
import org.opensearch.sql.legacy.domain.Select;
import org.opensearch.sql.legacy.esdomain.LocalClusterState;
import org.opensearch.sql.legacy.exception.SQLFeatureDisabledException;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.executor.ElasticResultHandler;
import org.opensearch.sql.legacy.executor.Format;
import org.opensearch.sql.legacy.executor.QueryActionElasticExecutor;
import org.opensearch.sql.legacy.executor.adapter.QueryPlanQueryAction;
import org.opensearch.sql.legacy.executor.adapter.QueryPlanRequestBuilder;
import org.opensearch.sql.legacy.parser.ElasticLexer;
import org.opensearch.sql.legacy.parser.SqlParser;
import org.opensearch.sql.legacy.parser.SubQueryExpression;
import org.opensearch.sql.legacy.query.join.OpenSearchJoinQueryActionFactory;
import org.opensearch.sql.legacy.query.multi.MultiQueryAction;
import org.opensearch.sql.legacy.query.multi.MultiQuerySelect;
import org.opensearch.sql.legacy.query.planner.core.BindingTupleQueryPlanner;
import org.opensearch.sql.legacy.rewriter.RewriteRuleExecutor;
import org.opensearch.sql.legacy.rewriter.alias.TableAliasPrefixRemoveRule;
import org.opensearch.sql.legacy.rewriter.identifier.UnquoteIdentifierRule;
import org.opensearch.sql.legacy.rewriter.join.JoinRewriteRule;
import org.opensearch.sql.legacy.rewriter.matchtoterm.TermFieldRewriter;
import org.opensearch.sql.legacy.rewriter.matchtoterm.TermFieldRewriter.TermRewriterFilter;
import org.opensearch.sql.legacy.rewriter.nestedfield.NestedFieldRewriter;
import org.opensearch.sql.legacy.rewriter.ordinal.OrdinalRewriterRule;
import org.opensearch.sql.legacy.rewriter.parent.SQLExprParentSetterRule;
import org.opensearch.sql.legacy.rewriter.subquery.SubQueryRewriteRule;
import org.opensearch.transport.client.Client;

public class OpenSearchActionFactory {

    public static QueryAction create(Client client, String sql) throws SqlParseException, SQLFeatureNotSupportedException, SQLFeatureDisabledException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create the compatible Query object based on the SQL query.
     *
     * @param request The SQL query.
     * @return Query object.
     */
    public static QueryAction create(Client client, QueryActionRequest request) throws SqlParseException, SQLFeatureNotSupportedException, SQLFeatureDisabledException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getFirstWord(String sql) {
        int endOfFirstWord = sql.indexOf(' ');
        return sql.substring(0, endOfFirstWord > 0 ? endOfFirstWord : sql.length()).toUpperCase();
    }

    private static boolean isMulti(SQLQueryExpr sqlExpr) {
        return sqlExpr.getSubQuery().getQuery() instanceof SQLUnionQuery;
    }

    private static void executeAndFillSubQuery(Client client, SubQueryExpression subQueryExpression, QueryAction queryAction) throws SqlParseException {
        List<Object> values = new ArrayList<>();
        Object queryResult;
        try {
            queryResult = QueryActionElasticExecutor.executeAnyAction(client, queryAction);
        } catch (Exception e) {
            throw new SqlParseException("could not execute SubQuery: " + e.getMessage());
        }
        String returnField = subQueryExpression.getReturnField();
        if (queryResult instanceof SearchHits) {
            SearchHits hits = (SearchHits) queryResult;
            for (SearchHit hit : hits) {
                values.add(ElasticResultHandler.getFieldValue(hit, returnField));
            }
        } else {
            throw new SqlParseException("on sub queries only support queries that return Hits and not aggregations");
        }
        subQueryExpression.setValues(values.toArray());
    }

    private static QueryAction handleSelect(Client client, Select select) {
        if (select.isAggregate) {
            return new AggregationQueryAction(client, select);
        } else {
            return new DefaultQueryAction(client, select);
        }
    }

    private static SQLStatementParser createSqlStatementParser(String sql) {
        ElasticLexer lexer = new ElasticLexer(sql);
        lexer.nextToken();
        return new MySqlStatementParser(lexer);
    }

    private static boolean isJoin(SQLQueryExpr sqlExpr, String sql) {
        MySqlSelectQueryBlock query = (MySqlSelectQueryBlock) sqlExpr.getSubQuery().getQuery();
        return query.getFrom() instanceof SQLJoinTableSource && ((SQLJoinTableSource) query.getFrom()).getJoinType() != SQLJoinTableSource.JoinType.COMMA;
    }

    @VisibleForTesting
    public static boolean shouldMigrateToQueryPlan(SQLQueryExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class QueryPlannerScopeDecider extends MySqlASTVisitorAdapter {

        private boolean hasAggregationFunc = false;

        private boolean hasNestedFunction = false;

        private boolean hasGroupBy = false;

        private boolean hasAllColumnExpr = false;

        public boolean isInScope(SQLQueryExpr expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean visit(SQLSelectItem expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean visit(SQLSelectGroupByClause expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean visit(SQLAggregateExpr expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean visit(SQLMethodInvokeExpr expr) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
