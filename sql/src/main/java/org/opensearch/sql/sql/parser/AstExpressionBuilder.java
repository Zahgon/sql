/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.sql.parser;

import static org.opensearch.sql.ast.dsl.AstDSL.between;
import static org.opensearch.sql.ast.dsl.AstDSL.not;
import static org.opensearch.sql.ast.dsl.AstDSL.qualifiedName;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_NOT_NULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_NULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LIKE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NOT_LIKE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.POSITION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REGEXP;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.AltMultiFieldRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.AltSingleFieldRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.AlternateMultiMatchFieldContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.BetweenPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.BinaryComparisonPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.BooleanContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.CaseFuncAlternativeContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.CaseFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ColumnFilterContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ConvertedDataTypeContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.CountStarFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.DataTypeFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.DateLiteralContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.DistinctCountFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ExistsSubqueryExpressionAtomContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ExtractFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.FilterClauseContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.FilteredAggregationFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.FunctionArgContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.GetFormatFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.HighlightFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.InPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.InSubqueryPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.IsNullPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.LikePredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.MathExpressionAtomContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.MultiFieldRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.NestedAllFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.NoFieldRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.NotExpressionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.NullLiteralContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.OverClauseContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.PositionFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.QualifiedNameContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.RegexpPredicateContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.RegularAggregateFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.RelevanceArgContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.RelevanceFieldAndWeightContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ScalarFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ScalarWindowFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ScoreRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ShowDescribePatternContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SignedDecimalContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SignedRealContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.SingleFieldRelevanceFunctionContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.StringContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.StringLiteralContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TableFilterContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TimeLiteralContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TimestampFunctionCallContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TimestampLiteralContext;
import static org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.WindowFunctionClauseContext;
import static org.opensearch.sql.sql.parser.ParserUtils.createSortOption;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.antlr.v4.runtime.RuleContext;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.dsl.AstDSL;
import org.opensearch.sql.ast.expression.*;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.AlternateMultiMatchQueryContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.AndExpressionContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.ColumnNameContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.IdentContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.IntervalLiteralContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.NestedExpressionAtomContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.OrExpressionContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParser.TableNameContext;
import org.opensearch.sql.sql.antlr.parser.OpenSearchSQLParserBaseVisitor;

/**
 * Expression builder to parse text to expression in AST.
 */
public class AstExpressionBuilder extends OpenSearchSQLParserBaseVisitor<UnresolvedExpression> {

    @Override
    public UnresolvedExpression visitTableName(TableNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitColumnName(ColumnNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitIdent(IdentContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitQualifiedName(QualifiedNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitMathExpressionAtom(MathExpressionAtomContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitNestedExpressionAtom(NestedExpressionAtomContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitNestedAllFunctionCall(NestedAllFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitScalarFunctionCall(ScalarFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitGetFormatFunctionCall(GetFormatFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitHighlightFunctionCall(HighlightFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitTimestampFunctionCall(TimestampFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitPositionFunction(PositionFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitTableFilter(TableFilterContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitColumnFilter(ColumnFilterContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitShowDescribePattern(ShowDescribePatternContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitFilteredAggregationFunctionCall(FilteredAggregationFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitWindowFunctionClause(WindowFunctionClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitScalarWindowFunction(ScalarWindowFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitRegularAggregateFunctionCall(RegularAggregateFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitDistinctCountFunctionCall(DistinctCountFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitCountStarFunctionCall(CountStarFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitFilterClause(FilterClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitIsNullPredicate(IsNullPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitBetweenPredicate(BetweenPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitLikePredicate(LikePredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitRegexpPredicate(RegexpPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitInPredicate(InPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitAndExpression(AndExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitOrExpression(OrExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitNotExpression(NotExpressionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitString(StringContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitSignedDecimal(SignedDecimalContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitSignedReal(SignedRealContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitBoolean(BooleanContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitStringLiteral(StringLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitNullLiteral(NullLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitDateLiteral(DateLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitTimeLiteral(TimeLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitTimestampLiteral(TimestampLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitIntervalLiteral(IntervalLiteralContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitBinaryComparisonPredicate(BinaryComparisonPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitCaseFunctionCall(CaseFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitCaseFuncAlternative(CaseFuncAlternativeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitDataTypeFunctionCall(DataTypeFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitConvertedDataType(ConvertedDataTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitPercentileApproxFunctionCall(OpenSearchSQLParser.PercentileApproxFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitNoFieldRelevanceFunction(NoFieldRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitSingleFieldRelevanceFunction(SingleFieldRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitAltSingleFieldRelevanceFunction(AltSingleFieldRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitMultiFieldRelevanceFunction(MultiFieldRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitAltMultiFieldRelevanceFunction(AltMultiFieldRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit score-relevance function and collect children.
     *
     * @param ctx the parse tree
     * @return children
     */
    public UnresolvedExpression visitScoreRelevanceFunction(ScoreRelevanceFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Function buildFunction(String functionName, List<FunctionArgContext> arg) {
        return new Function(functionName, arg.stream().map(this::visitFunctionArg).collect(Collectors.toList()));
    }

    @Override
    public UnresolvedExpression visitExtractFunctionCall(ExtractFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private QualifiedName visitIdentifiers(List<IdentContext> identifiers) {
        return new QualifiedName(identifiers.stream().map(RuleContext::getText).map(StringUtils::unquoteIdentifier).collect(Collectors.toList()));
    }

    private void fillRelevanceArgs(List<RelevanceArgContext> args, ImmutableList.Builder<UnresolvedExpression> builder) {
        // To support old syntax we must support argument keys as quoted strings.
        args.forEach(v -> builder.add(v.argName == null ? new UnresolvedArgument(v.relevanceArgName().getText().toLowerCase(Locale.ROOT), new Literal(StringUtils.unquoteText(v.relevanceArgValue().getText()), DataType.STRING)) : new UnresolvedArgument(StringUtils.unquoteText(v.argName.getText()).toLowerCase(Locale.ROOT), new Literal(StringUtils.unquoteText(v.argVal.getText()), DataType.STRING))));
    }

    private List<UnresolvedExpression> noFieldRelevanceArguments(NoFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(ctx.query.getText()), DataType.STRING)));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> singleFieldRelevanceArguments(SingleFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        builder.add(new UnresolvedArgument("field", new QualifiedName(StringUtils.unquoteText(ctx.field.getText()))));
        builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(ctx.query.getText()), DataType.STRING)));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> altSingleFieldRelevanceFunctionArguments(AltSingleFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        builder.add(new UnresolvedArgument("field", new QualifiedName(StringUtils.unquoteText(ctx.field.getText()))));
        builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(ctx.query.getText()), DataType.STRING)));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> multiFieldRelevanceArguments(MultiFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        var fields = new RelevanceFieldList(ctx.getRuleContexts(RelevanceFieldAndWeightContext.class).stream().collect(Collectors.toMap(f -> StringUtils.unquoteText(f.field.getText()), f -> (f.weight == null) ? 1F : Float.parseFloat(f.weight.getText()))));
        builder.add(new UnresolvedArgument("fields", fields));
        builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(ctx.query.getText()), DataType.STRING)));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> getFormatFunctionArguments(GetFormatFunctionCallContext ctx) {
        List<UnresolvedExpression> args = Arrays.asList(new Literal(ctx.getFormatFunction().getFormatType().getText(), DataType.STRING), visitFunctionArg(ctx.getFormatFunction().functionArg()));
        return args;
    }

    private List<UnresolvedExpression> timestampFunctionArguments(TimestampFunctionCallContext ctx) {
        List<UnresolvedExpression> args = Arrays.asList(new Literal(ctx.timestampFunction().simpleDateTimePart().getText(), DataType.STRING), visitFunctionArg(ctx.timestampFunction().firstArg), visitFunctionArg(ctx.timestampFunction().secondArg));
        return args;
    }

    /**
     * <pre>
     * Adds support for multi_match alternate syntax like
     * MULTI_MATCH('query'='Dale', 'fields'='*name').
     * </pre>
     *
     * @param ctx : Context for multi field relevance function.
     * @return : Returns list of all arguments for relevance function.
     */
    private List<UnresolvedExpression> alternateMultiMatchArguments(MultiFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        Map<String, Float> fieldAndWeightMap = new HashMap<>();
        String[] fieldAndWeights = StringUtils.unquoteText(ctx.getRuleContexts(AlternateMultiMatchFieldContext.class).stream().findFirst().get().argVal.getText()).split(",");
        for (var fieldAndWeight : fieldAndWeights) {
            String[] splitFieldAndWeights = fieldAndWeight.split("\\^");
            fieldAndWeightMap.put(splitFieldAndWeights[0], splitFieldAndWeights.length > 1 ? Float.parseFloat(splitFieldAndWeights[1]) : 1F);
        }
        builder.add(new UnresolvedArgument("fields", new RelevanceFieldList(fieldAndWeightMap)));
        ctx.getRuleContexts(AlternateMultiMatchQueryContext.class).stream().findFirst().ifPresent(arg -> builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(arg.argVal.getText()), DataType.STRING))));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> altMultiFieldRelevanceFunctionArguments(AltMultiFieldRelevanceFunctionContext ctx) {
        // all the arguments are defaulted to string values
        // to skip environment resolving and function signature resolving
        var map = new HashMap<String, Float>();
        map.put(ctx.field.getText(), 1F);
        ImmutableList.Builder<UnresolvedExpression> builder = ImmutableList.builder();
        var fields = new RelevanceFieldList(map);
        builder.add(new UnresolvedArgument("fields", fields));
        builder.add(new UnresolvedArgument("query", new Literal(StringUtils.unquoteText(ctx.query.getText()), DataType.STRING)));
        fillRelevanceArgs(ctx.relevanceArg(), builder);
        return builder.build();
    }

    private List<UnresolvedExpression> getExtractFunctionArguments(ExtractFunctionCallContext ctx) {
        List<UnresolvedExpression> args = Arrays.asList(new Literal(ctx.extractFunction().datetimePart().getText(), DataType.STRING), visitFunctionArg(ctx.extractFunction().functionArg()));
        return args;
    }

    @Override
    public UnresolvedExpression visitInSubqueryPredicate(InSubqueryPredicateContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedExpression visitExistsSubqueryExpressionAtom(ExistsSubqueryExpressionAtomContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
