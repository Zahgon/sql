/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.sql.parser;

import static java.util.Collections.emptyList;
import static org.opensearch.sql.ast.dsl.AstDSL.qualifiedName;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.FromClauseContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.HavingClauseContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SelectClauseContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SelectElementContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SubqueryAsRelationContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TableAsRelationContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TableFunctionRelationContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.WhereClauseContext;
import static org.opensearch.sql.sql.parser.ParserUtils.getTextInQuery;
import static org.opensearch.sql.utils.SystemIndexUtils.TABLE_INFO;
import static org.opensearch.sql.utils.SystemIndexUtils.mappingTable;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Locale;
import java.util.Optional;
import org.antlr.v4.runtime.tree.ParseTree;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.UnresolvedArgument;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.tree.DescribeRelation;
import org.opensearch.sql.ast.tree.Filter;
import org.opensearch.sql.ast.tree.Limit;
import org.opensearch.sql.ast.tree.Project;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.RelationSubquery;
import org.opensearch.sql.ast.tree.SubqueryAlias;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ast.tree.Values;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.QuerySpecificationContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParserBaseVisitor;
import org.opensearch.sql.sql.parser.context.ParsingContext;

/**
 * Abstract syntax tree (AST) builder.
 */
public class AstBuilder extends OpenSearchSQLParserBaseVisitor<UnresolvedPlan> {

    private final AstExpressionBuilder expressionBuilder;

    /**
     * Parsing context stack that contains context for current query parsing.
     */
    private final ParsingContext context = new ParsingContext();

    /**
     * SQL query to get original token text. This is necessary because token.getText() returns text
     * without whitespaces or other characters discarded by lexer.
     */
    private final String query;

    public AstBuilder(String query) {
        this.query = query;
        this.expressionBuilder = createExpressionBuilder();
    }

    @Override
    public UnresolvedPlan visitShowStatement(OpenSearchSQLParser.ShowStatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitDescribeStatement(OpenSearchSQLParser.DescribeStatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitQuerySpecification(QuerySpecificationContext queryContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitSelectClause(SelectClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitLimitClause(OpenSearchSQLParser.LimitClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitFromClause(FromClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ensure NESTED function is not used in HAVING clause and fallback to legacy engine. Can remove
     * when support is added for NESTED function in HAVING clause.
     *
     * @param func : Function in HAVING clause
     */
    private void verifySupportsCondition(UnresolvedExpression func) {
        if (func instanceof Function) {
            if (((Function) func).getFuncName().equalsIgnoreCase(BuiltinFunctionName.NESTED.name())) {
                throw new SyntaxCheckException("Falling back to legacy engine. Nested function is not supported in the HAVING" + " clause.");
            }
            ((Function) func).getFuncArgs().stream().forEach(e -> verifySupportsCondition(e));
        }
    }

    @Override
    public UnresolvedPlan visitTableAsRelation(TableAsRelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitSubqueryAsRelation(SubqueryAsRelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitTableFunctionRelation(TableFunctionRelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitWhereClause(WhereClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitJoinClause(OpenSearchSQLParser.JoinClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitHavingClause(HavingClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected UnresolvedPlan aggregateResult(UnresolvedPlan aggregate, UnresolvedPlan nextResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit expression tree node and convert to UnresolvedExpression. Protected to allow subclass
     * access (e.g., ExtendedAstBuilder for join conditions).
     */
    protected UnresolvedExpression visitAstExpression(ParseTree tree) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override to provide a custom expression builder (e.g., with subquery support).
     */
    protected AstExpressionBuilder createExpressionBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private UnresolvedExpression visitSelectItem(SelectElementContext ctx) {
        String name = StringUtils.unquoteIdentifier(getTextInQuery(ctx.expression(), query));
        UnresolvedExpression expr = visitAstExpression(ctx.expression());
        if (ctx.alias() == null) {
            return Alias.newAliasAllowMetaMetaField(name, expr, null);
        } else {
            String alias = StringUtils.unquoteIdentifier(ctx.alias().getText());
            return Alias.newAliasAllowMetaMetaField(name, expr, alias);
        }
    }
}
