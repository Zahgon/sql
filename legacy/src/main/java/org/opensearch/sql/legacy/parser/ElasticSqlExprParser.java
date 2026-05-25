/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import static org.opensearch.sql.legacy.utils.StringUtils.isQuoted;
import com.alibaba.druid.sql.ast.SQLCommentHint;
import com.alibaba.druid.sql.ast.SQLDataType;
import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLName;
import com.alibaba.druid.sql.ast.SQLOrderBy;
import com.alibaba.druid.sql.ast.SQLOrderingSpecification;
import com.alibaba.druid.sql.ast.expr.SQLAggregateExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOperator;
import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.ast.expr.SQLDefaultExpr;
import com.alibaba.druid.sql.ast.expr.SQLExistsExpr;
import com.alibaba.druid.sql.ast.expr.SQLHexExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLIntegerExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLNotExpr;
import com.alibaba.druid.sql.ast.expr.SQLPropertyExpr;
import com.alibaba.druid.sql.ast.expr.SQLUnaryExpr;
import com.alibaba.druid.sql.ast.expr.SQLUnaryOperator;
import com.alibaba.druid.sql.ast.expr.SQLVariantRefExpr;
import com.alibaba.druid.sql.ast.statement.SQLAssignItem;
import com.alibaba.druid.sql.ast.statement.SQLColumnDefinition;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlPrimaryKey;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlUnique;
import com.alibaba.druid.sql.dialect.mysql.ast.MysqlForeignKey;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlCharExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlExtractExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlIntervalExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlIntervalUnit;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlMatchAgainstExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlOutFileExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlSelectGroupByExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlUserName;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSQLColumnDefinition;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import com.alibaba.druid.sql.parser.Lexer;
import com.alibaba.druid.sql.parser.ParserException;
import com.alibaba.druid.sql.parser.SQLExprParser;
import com.alibaba.druid.sql.parser.SQLSelectParser;
import com.alibaba.druid.sql.parser.Token;
import com.alibaba.druid.util.JdbcConstants;
import java.util.List;

/**
 * Created by Eliran on 18/8/2015.
 */
public class ElasticSqlExprParser extends SQLExprParser {

    public ElasticSqlExprParser(Lexer lexer) {
        super(lexer);
        this.aggregateFunctions = AGGREGATE_FUNCTIONS;
    }

    public ElasticSqlExprParser(String sql) {
        this(new ElasticLexer(sql));
        this.lexer.nextToken();
    }

    @SuppressWarnings({ "unchecked", "rawtypes" })
    @Override
    public void parseHints(List hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected SQLExpr methodRest(SQLExpr expr, boolean acceptLPAREN) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr primary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String[] AGGREGATE_FUNCTIONS = { "AVG", "COUNT", "GROUP_CONCAT", "MAX", "MIN", "STDDEV", "SUM" };

    public SQLExpr relationalRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr multiplicativeRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr notRationalRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr primary2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public final SQLExpr primaryRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SQLExpr bracketRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLSelectParser createSelectParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SQLExpr parseInterval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLColumnDefinition parseColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLColumnDefinition parseColumnRest(SQLColumnDefinition column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SQLDataType parseDataTypeRest(SQLDataType dataType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr orRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr additiveRest(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLAssignItem parseAssignItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLName nameRest(SQLName name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySqlSelectQueryBlock.Limit parseLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public MySqlPrimaryKey parsePrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySqlUnique parseUnique() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MysqlForeignKey parseForeignKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SQLAggregateExpr parseAggregateExprRest(SQLAggregateExpr aggregateExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySqlSelectGroupByExpr parseSelectGroupByItem() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
