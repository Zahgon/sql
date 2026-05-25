/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.visitor;

import static java.util.Collections.emptyList;
import static java.util.Collections.singleton;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.AggregateWindowedFunctionContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.AtomTableItemContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.BinaryComparisonPredicateContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.BooleanLiteralContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.ComparisonOperatorContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.ConstantContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.DecimalLiteralContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.FromClauseContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.FullColumnNameContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.FunctionNameBaseContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.InPredicateContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.IsExpressionContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.MathOperatorContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.MinusSelectContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.OuterJoinContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.PredicateContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.RegexpPredicateContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.RootContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.ScalarFunctionCallContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SelectElementsContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SelectExpressionElementContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SelectFunctionElementContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SimpleTableNameContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.StringLiteralContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.TableAndTypeNameContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.TableSourceBaseContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.TableSourceItemContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.TableSourcesContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.UdfFunctionCallContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.UidContext;
import static org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.UnionSelectContext;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.InnerJoinContext;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.QuerySpecificationContext;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SelectColumnElementContext;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.SubqueryTableItemContext;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParser.TableNamePatternContext;
import org.opensearch.sql.legacy.antlr.parser.OpenSearchLegacySqlParserBaseVisitor;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.utils.Util;

/**
 * ANTLR parse tree visitor to drive the analysis process.
 */
public class AntlrSqlParseTreeVisitor<T extends Reducible> extends OpenSearchLegacySqlParserBaseVisitor<T> {

    /**
     * Generic visitor to perform the real action on parse tree
     */
    private final GenericSqlParseTreeVisitor<T> visitor;

    public AntlrSqlParseTreeVisitor(GenericSqlParseTreeVisitor<T> visitor) {
        this.visitor = visitor;
    }

    @Override
    public T visitRoot(RootContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitUnionSelect(UnionSelectContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitMinusSelect(MinusSelectContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitInPredicate(InPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTableSources(TableSourcesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTableSourceBase(TableSourceBaseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitInnerJoin(InnerJoinContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitOuterJoin(OuterJoinContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * Enforce visit order because ANTLR is generic and unaware.
     *
     * Visiting order is:
     *  FROM
     *  => WHERE
     *   => SELECT
     *    => GROUP BY
     *     => HAVING
     *      => ORDER BY
     *       => LIMIT
     *  </pre>
     */
    @Override
    public T visitQuerySpecification(QuerySpecificationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSubqueryTableItem(SubqueryTableItemContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit here instead of tableName because we need alias
     */
    @Override
    public T visitAtomTableItem(AtomTableItemContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSimpleTableName(SimpleTableNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTableNamePattern(TableNamePatternContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitTableAndTypeName(TableAndTypeNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitFullColumnName(FullColumnNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitUdfFunctionCall(UdfFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitScalarFunctionCall(ScalarFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitMathOperator(MathOperatorContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitRegexpPredicate(RegexpPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSelectElements(SelectElementsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSelectStarElement(OpenSearchLegacySqlParser.SelectStarElementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSelectColumnElement(SelectColumnElementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSelectFunctionElement(SelectFunctionElementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitSelectExpressionElement(SelectExpressionElementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitAggregateWindowedFunction(AggregateWindowedFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitFunctionNameBase(FunctionNameBaseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitGroupByItem(OpenSearchLegacySqlParser.GroupByItemContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean detectJoinInFromClause(ParserRuleContext fromClause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitBinaryComparisonPredicate(BinaryComparisonPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitIsExpression(IsExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitConvertedDataType(OpenSearchLegacySqlParser.ConvertedDataTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitComparisonOperator(ComparisonOperatorContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitConstant(ConstantContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitStringLiteral(StringLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitDecimalLiteral(DecimalLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T visitBooleanLiteral(BooleanLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected T defaultResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected T aggregateResult(T aggregate, T nextResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Named argument, ex. TOPHITS('size'=3), is under FunctionArgs -> Predicate And the function name
     * should be contained in openSearchFunctionNameBase
     */
    private boolean isNamedArgument(BinaryComparisonPredicateContext ctx) {
        if (ctx.getParent() != null && ctx.getParent().getParent() != null && ctx.getParent().getParent().getParent() != null && ctx.getParent().getParent().getParent() instanceof ScalarFunctionCallContext) {
            ScalarFunctionCallContext parent = (ScalarFunctionCallContext) ctx.getParent().getParent().getParent();
            return parent.scalarFunctionName().functionNameBase().openSearchFunctionNameBase() != null;
        }
        return false;
    }

    /**
     * Enforce visiting result of table instead of ON clause as result
     */
    private T visitJoin(List<ParseTree> children, TableSourceItemContext tableCtx) {
        T result = defaultResult();
        for (ParseTree child : children) {
            if (child == tableCtx) {
                result = visit(tableCtx);
            } else {
                visit(child);
            }
        }
        return result;
    }

    /**
     * Visit select items for type check and alias definition
     */
    private T visitSelectItem(ParserRuleContext item, UidContext uid) {
        T result = visit(item);
        if (uid != null) {
            visitor.visitAs(uid.getText(), result);
        }
        return result;
    }

    private T reduce(T reducer, ParserRuleContext ctx) {
        return reduce(reducer, (ctx == null) ? emptyList() : ctx.children);
    }

    /**
     * Make constructor apply arguments and return result type
     */
    private <Node extends ParseTree> T reduce(T reducer, List<Node> nodes) {
        List<T> args;
        if (nodes == null) {
            args = emptyList();
        } else {
            args = nodes.stream().map(this::visit).filter(type -> type != defaultResult()).collect(Collectors.toList());
        }
        return reducer.reduce(args);
    }

    /**
     * Combine an item and a list of items to a single list
     */
    private <Node1 extends ParseTree, Node2 extends ParseTree> List<ParseTree> asList(Node1 first, List<Node2> rest) {
        List<ParseTree> result = new ArrayList<>(singleton(first));
        result.addAll(rest);
        return result;
    }
}
