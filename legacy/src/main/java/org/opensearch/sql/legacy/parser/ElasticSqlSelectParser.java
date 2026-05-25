/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLSetQuantifier;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLLiteralExpr;
import com.alibaba.druid.sql.ast.statement.SQLSelectGroupByClause;
import com.alibaba.druid.sql.ast.statement.SQLSelectQuery;
import com.alibaba.druid.sql.ast.statement.SQLSelectQueryBlock;
import com.alibaba.druid.sql.ast.statement.SQLTableSource;
import com.alibaba.druid.sql.ast.statement.SQLUnionQuery;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlForceIndexHint;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlIgnoreIndexHint;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlIndexHint;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlIndexHintImpl;
import com.alibaba.druid.sql.dialect.mysql.ast.MySqlUseIndexHint;
import com.alibaba.druid.sql.dialect.mysql.ast.expr.MySqlOutFileExpr;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectGroupBy;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlSelectQueryBlock;
import com.alibaba.druid.sql.dialect.mysql.ast.statement.MySqlUnionQuery;
import com.alibaba.druid.sql.parser.SQLExprParser;
import com.alibaba.druid.sql.parser.SQLSelectParser;
import com.alibaba.druid.sql.parser.Token;
import org.opensearch.sql.legacy.exception.SqlFeatureNotImplementedException;

/**
 * Created by allwefantasy on 8/19/16.
 */
public class ElasticSqlSelectParser extends SQLSelectParser {

    public ElasticSqlSelectParser(SQLExprParser exprParser) {
        super(exprParser);
    }

    @Override
    public SQLSelectQuery query() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void parseInto(SQLSelectQueryBlock queryBlock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void parseGroupBy(SQLSelectQueryBlock queryBlock) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SQLTableSource parseTableSourceRest(SQLTableSource tableSource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void parseIndexHint(MySqlIndexHintImpl hint) {
        if (lexer.token() == Token.INDEX) {
            lexer.nextToken();
        } else {
            accept(Token.KEY);
        }
        if (lexer.token() == Token.FOR) {
            lexer.nextToken();
            if (lexer.token() == Token.JOIN) {
                lexer.nextToken();
                hint.setOption(MySqlIndexHint.Option.JOIN);
            } else if (lexer.token() == Token.ORDER) {
                lexer.nextToken();
                accept(Token.BY);
                hint.setOption(MySqlIndexHint.Option.ORDER_BY);
            } else {
                accept(Token.GROUP);
                accept(Token.BY);
                hint.setOption(MySqlIndexHint.Option.GROUP_BY);
            }
        }
        accept(Token.LPAREN);
        if (lexer.token() == Token.PRIMARY) {
            lexer.nextToken();
            hint.getIndexList().add(new SQLIdentifierExpr("PRIMARY"));
        } else {
            this.exprParser.names(hint.getIndexList());
        }
        accept(Token.RPAREN);
    }

    protected MySqlUnionQuery createSQLUnionQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLUnionQuery unionRest(SQLUnionQuery union) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MySqlSelectQueryBlock.Limit parseLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ElasticSqlExprParser getExprParser() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
