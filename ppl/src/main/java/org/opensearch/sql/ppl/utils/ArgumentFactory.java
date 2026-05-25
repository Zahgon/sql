/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ppl.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.antlr.v4.runtime.ParserRuleContext;
import org.opensearch.sql.ast.dsl.AstDSL;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.DataType;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.RareTopN;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.BooleanLiteralContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.ChartCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.DecimalLiteralContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.DedupCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.EventstatsCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.FieldsCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.IntegerLiteralContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.StreamstatsCommandContext;
import org.opensearch.sql.ppl.parser.AstExpressionBuilder;

/**
 * Util class to get all arguments as a list from the PPL command.
 */
public class ArgumentFactory {

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx FieldsCommandContext instance
     * @return the list of arguments fetched from the fields command
     */
    public static List<Argument> getArgumentList(FieldsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx StatsCommandContext instance
     * @return the list of arguments fetched from the stats command
     */
    public static List<Argument> getArgumentList(OpenSearchPPLParser.StatsCommandContext ctx, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx StreamstatsCommandContext instance
     * @return the list of arguments fetched from the streamstats command
     */
    public static List<Argument> getArgumentList(StreamstatsCommandContext ctx, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx EventstatsCommandContext instance
     * @return the list of arguments fetched from the eventstats command
     */
    public static List<Argument> getArgumentList(EventstatsCommandContext ctx, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx DedupCommandContext instance
     * @return the list of arguments fetched from the dedup command
     */
    public static List<Argument> getArgumentList(DedupCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an "asc" argument for sort field direction.
     *
     * @param ascending true for ascending sort, false for descending
     * @return Argument representing the sort direction
     */
    public static Argument createSortDirectionArgument(boolean ascending) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper method to get type argument from sortFieldExpression.
     */
    public static Argument getTypeArgument(OpenSearchPPLParser.SortFieldExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> getArgumentList(ChartCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<Argument> getArgumentList(OpenSearchPPLParser.TimechartCommandContext timechartCtx, AstExpressionBuilder expressionBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Argument> getArgumentList(OpenSearchPPLParser.TransposeCommandContext transposeCommandContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of {@link Argument}.
     *
     * @param ctx RareCommandContext instance
     * @param settings Settings instance
     * @return the list of argument with default number of results for the rare command
     */
    public static List<Argument> getArgumentList(OpenSearchPPLParser.RareTopCommandContext ctx, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * parse argument value into Literal.
     *
     * @param ctx ParserRuleContext instance
     * @return Literal
     */
    private static Literal getArgumentValue(ParserRuleContext ctx) {
        if (ctx instanceof IntegerLiteralContext) {
            return new Literal(Integer.parseInt(ctx.getText()), DataType.INTEGER);
        } else if (ctx instanceof DecimalLiteralContext) {
            return new Literal(Double.parseDouble(ctx.getText()), DataType.DOUBLE);
        } else if (ctx instanceof BooleanLiteralContext) {
            return new Literal(Boolean.valueOf(ctx.getText()), DataType.BOOLEAN);
        } else {
            return new Literal(StringUtils.unquoteText(ctx.getText()), DataType.STRING);
        }
    }

    /**
     * parse argument value into Literal.
     *
     * @param ctx ParserRuleContext instance
     * @return Literal
     */
    public static Argument getArgumentValue(OpenSearchPPLParser.JoinTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Join.JoinType getJoinType(OpenSearchPPLParser.SqlLikeJoinTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Join.JoinType getJoinType(OpenSearchPPLParser.JoinTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Join.JoinType getJoinType(Argument.ArgumentMap argumentMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
