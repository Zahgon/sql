/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ppl.parser;

import static java.util.Collections.emptyList;
import static java.util.Collections.emptyMap;
import static org.opensearch.sql.ast.dsl.AstDSL.qualifiedName;
import static org.opensearch.sql.calcite.utils.CalciteUtils.getOnlyForCalciteException;
import static org.opensearch.sql.lang.PPLLangSpec.PPL_SPEC;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.BinCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.DedupCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.DescribeCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.DynamicSourceClauseContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.EvalCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.FieldformatCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.FieldsCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.HeadCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.RenameCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.SearchFromContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.SortCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.StatsCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.TableCommandContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.TableFunctionContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.TableSourceClauseContext;
import static org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.WhereCommandContext;
import static org.opensearch.sql.utils.SystemIndexUtils.DATASOURCES_TABLE_NAME;
import static org.opensearch.sql.utils.SystemIndexUtils.mappingTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.EmptySourcePropagateVisitor;
import org.opensearch.sql.ast.dsl.AstDSL;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFieldsExcludeMeta;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Argument.ArgumentMap;
import org.opensearch.sql.ast.expression.DataType;
import org.opensearch.sql.ast.expression.EqualTo;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Map;
import org.opensearch.sql.ast.expression.ParseMethod;
import org.opensearch.sql.ast.expression.PatternMethod;
import org.opensearch.sql.ast.expression.PatternMode;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.SearchAnd;
import org.opensearch.sql.ast.expression.SearchExpression;
import org.opensearch.sql.ast.expression.SearchGroup;
import org.opensearch.sql.ast.expression.UnresolvedArgument;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.expression.WindowFrame;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.tree.AD;
import org.opensearch.sql.ast.tree.AddColTotals;
import org.opensearch.sql.ast.tree.AddTotals;
import org.opensearch.sql.ast.tree.Aggregation;
import org.opensearch.sql.ast.tree.Append;
import org.opensearch.sql.ast.tree.AppendCol;
import org.opensearch.sql.ast.tree.AppendPipe;
import org.opensearch.sql.ast.tree.Chart;
import org.opensearch.sql.ast.tree.Convert;
import org.opensearch.sql.ast.tree.CountBin;
import org.opensearch.sql.ast.tree.Dedupe;
import org.opensearch.sql.ast.tree.DefaultBin;
import org.opensearch.sql.ast.tree.DescribeRelation;
import org.opensearch.sql.ast.tree.Eval;
import org.opensearch.sql.ast.tree.Expand;
import org.opensearch.sql.ast.tree.FillNull;
import org.opensearch.sql.ast.tree.Filter;
import org.opensearch.sql.ast.tree.Flatten;
import org.opensearch.sql.ast.tree.GraphLookup;
import org.opensearch.sql.ast.tree.GraphLookup.Direction;
import org.opensearch.sql.ast.tree.Head;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Kmeans;
import org.opensearch.sql.ast.tree.Lookup;
import org.opensearch.sql.ast.tree.ML;
import org.opensearch.sql.ast.tree.MinSpanBin;
import org.opensearch.sql.ast.tree.Multisearch;
import org.opensearch.sql.ast.tree.MvCombine;
import org.opensearch.sql.ast.tree.MvExpand;
import org.opensearch.sql.ast.tree.NoMv;
import org.opensearch.sql.ast.tree.Parse;
import org.opensearch.sql.ast.tree.Patterns;
import org.opensearch.sql.ast.tree.Project;
import org.opensearch.sql.ast.tree.RangeBin;
import org.opensearch.sql.ast.tree.RareTopN;
import org.opensearch.sql.ast.tree.RareTopN.CommandType;
import org.opensearch.sql.ast.tree.Regex;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.Rename;
import org.opensearch.sql.ast.tree.Replace;
import org.opensearch.sql.ast.tree.ReplacePair;
import org.opensearch.sql.ast.tree.Reverse;
import org.opensearch.sql.ast.tree.Rex;
import org.opensearch.sql.ast.tree.SPath;
import org.opensearch.sql.ast.tree.Search;
import org.opensearch.sql.ast.tree.Sort;
import org.opensearch.sql.ast.tree.SpanBin;
import org.opensearch.sql.ast.tree.StreamWindow;
import org.opensearch.sql.ast.tree.SubqueryAlias;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.Transpose;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.ast.tree.Union;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ast.tree.Window;
import org.opensearch.sql.calcite.plan.OpenSearchConstants;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.common.setting.Settings.Key;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.AdCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.ByClauseContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.FieldListContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.IdentsAsQualifiedNameSeqContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.KmeansCommandContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.LookupPairContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser.StatsByClauseContext;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParserBaseVisitor;
import org.opensearch.sql.ppl.utils.ArgumentFactory;
import org.opensearch.sql.ppl.utils.UnresolvedPlanHelper;

/**
 * Class of building the AST. Refines the visit path and build the AST nodes
 */
public class AstBuilder extends OpenSearchPPLParserBaseVisitor<UnresolvedPlan> {

    private final AstExpressionBuilder expressionBuilder;

    private final Settings settings;

    /**
     * PPL query to get original token text. This is necessary because token.getText() returns text
     * without whitespaces or other characters discarded by lexer.
     */
    private final String query;

    public AstBuilder(String query) {
        this(query, null);
    }

    public AstBuilder(String query, Settings settings) {
        this.expressionBuilder = new AstExpressionBuilder(this);
        this.query = query;
        this.settings = settings;
    }

    public Settings getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitQueryStatement(OpenSearchPPLParser.QueryStatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitSubPipeline(OpenSearchPPLParser.SubPipelineContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitSubSearch(OpenSearchPPLParser.SubSearchContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Search command.
     */
    @Override
    public UnresolvedPlan visitSearchFrom(SearchFromContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <b>Describe command.</b><br>
     * Current logic separates table and metadata info about table by adding MAPPING_ODFE_SYS_TABLE as
     * suffix. Even with the introduction of datasource and schema name in fully qualified table name,
     * we do the same thing by appending MAPPING_ODFE_SYS_TABLE as syffix to the last part of
     * qualified name.
     */
    @Override
    public UnresolvedPlan visitDescribeCommand(DescribeCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Show command.
     */
    @Override
    public UnresolvedPlan visitShowDataSourcesCommand(OpenSearchPPLParser.ShowDataSourcesCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Where command.
     */
    @Override
    public UnresolvedPlan visitWhereCommand(WhereCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAppendPipeCommand(OpenSearchPPLParser.AppendPipeCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitJoinCommand(OpenSearchPPLParser.JoinCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Join.JoinHint getJoinHint(OpenSearchPPLParser.JoinHintListContext ctx) {
        Join.JoinHint joinHint;
        if (ctx == null) {
            joinHint = new Join.JoinHint();
        } else {
            joinHint = new Join.JoinHint(ctx.hintPair().stream().map(expressionBuilder::visit).filter(e -> e instanceof EqualTo).map(e -> (EqualTo) e).collect(Collectors.toMap(// always literal
            k -> k.getLeft().toString(), // always literal
            v -> v.getRight().toString(), (v1, v2) -> v2, LinkedHashMap::new)));
        }
        return joinHint;
    }

    private void validateJoinType(Join.JoinType joinType) {
        Object config = settings.getSettingValue(Key.CALCITE_SUPPORT_ALL_JOIN_TYPES);
        if (config != null && !((Boolean) config)) {
            if (Join.highCostJoinTypes().contains(joinType)) {
                throw new SemanticCheckException(String.format("Join type %s is performance sensitive. Set %s to true to enable it.", joinType.name(), Key.CALCITE_SUPPORT_ALL_JOIN_TYPES.getKeyValue()));
            }
        }
    }

    @Override
    public UnresolvedPlan visitFieldsCommand(FieldsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Table command as an alias for fields command.
     */
    @Override
    public UnresolvedPlan visitTableCommand(TableCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private UnresolvedPlan buildProjectCommand(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx, List<Argument> arguments) {
        List<UnresolvedExpression> fields = extractFieldExpressions(bodyCtx);
        // Check for enhanced field features when Calcite is explicitly disabled
        if (settings != null && Boolean.FALSE.equals(settings.getSettingValue(Key.CALCITE_ENGINE_ENABLED))) {
            if (hasEnhancedFieldFeatures(bodyCtx, fields)) {
                throw getOnlyForCalciteException("Enhanced fields feature");
            }
        }
        return new Project(fields, arguments);
    }

    private List<UnresolvedExpression> extractFieldExpressions(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx) {
        if (bodyCtx.wcFieldList() != null) {
            return processFieldExpressions(bodyCtx.wcFieldList().selectFieldExpression());
        }
        return Collections.emptyList();
    }

    private List<UnresolvedExpression> processFieldExpressions(List<OpenSearchPPLParser.SelectFieldExpressionContext> fieldExpressions) {
        var stream = fieldExpressions.stream().map(this::internalVisitExpression);
        if (settings != null && Boolean.TRUE.equals(settings.getSettingValue(Key.CALCITE_ENGINE_ENABLED))) {
            stream = stream.distinct();
        }
        return stream.collect(Collectors.toList());
    }

    /**
     * Rename command.
     */
    @Override
    public UnresolvedPlan visitRenameCommand(RenameCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Replace command.
     */
    @Override
    public UnresolvedPlan visitReplaceCommand(OpenSearchPPLParser.ReplaceCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build a ReplacePair from parse context.
     */
    private ReplacePair buildReplacePair(OpenSearchPPLParser.ReplacePairContext ctx) {
        Literal pattern = (Literal) internalVisitExpression(ctx.pattern);
        Literal replacement = (Literal) internalVisitExpression(ctx.replacement);
        return new ReplacePair(pattern, replacement);
    }

    /**
     * Stats command.
     */
    @Override
    public UnresolvedPlan visitStatsCommand(StatsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Eventstats command.
     */
    public UnresolvedPlan visitEventstatsCommand(OpenSearchPPLParser.EventstatsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Streamstats command.
     */
    public UnresolvedPlan visitStreamstatsCommand(OpenSearchPPLParser.StreamstatsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WindowFrame buildFrameFromArgs(boolean current, int window) {
        // Build the frame
        if (window > 0) {
            if (current) {
                // N-1 PRECEDING to CURRENT ROW
                return WindowFrame.of(WindowFrame.FrameType.ROWS, (window - 1) + " PRECEDING", "CURRENT ROW");
            } else {
                // N PRECEDING to 1 PRECEDING
                return WindowFrame.of(WindowFrame.FrameType.ROWS, window + " PRECEDING", "1 PRECEDING");
            }
        } else {
            // Default: running total
            if (current) {
                return WindowFrame.toCurrentRow();
            } else {
                // Default: running total excluding current row
                return WindowFrame.of(WindowFrame.FrameType.ROWS, "UNBOUNDED PRECEDING", "1 PRECEDING");
            }
        }
    }

    /**
     * Dedup command.
     */
    @Override
    public UnresolvedPlan visitDedupCommand(DedupCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Head command visitor.
     */
    @Override
    public UnresolvedPlan visitHeadCommand(HeadCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Bin command visitor.
     */
    @Override
    public UnresolvedPlan visitBinCommand(BinCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkParamDuplication(Set<String> seenParams, TerminalNode terminalNode, String errorFormat) {
        String paramName = terminalNode.getText();
        if (!seenParams.add(paramName)) {
            throw new IllegalArgumentException(StringUtils.format(errorFormat, paramName));
        }
    }

    /**
     * Sort command.
     */
    @Override
    public UnresolvedPlan visitSortCommand(SortCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateSortDirectionSyntax(List<OpenSearchPPLParser.SortFieldContext> sortFields) {
        boolean hasPrefix = sortFields.stream().anyMatch(sortField -> sortField instanceof OpenSearchPPLParser.PrefixSortFieldContext);
        boolean hasSuffix = sortFields.stream().anyMatch(sortField -> sortField instanceof OpenSearchPPLParser.SuffixSortFieldContext);
        if (hasPrefix && hasSuffix) {
            throw new SemanticCheckException("Cannot mix prefix (+/-) and suffix (asc/desc) sort direction syntax in the same" + " command.");
        }
    }

    /**
     * Reverse command.
     */
    @Override
    public UnresolvedPlan visitReverseCommand(OpenSearchPPLParser.ReverseCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Transpose command.
     */
    @Override
    public UnresolvedPlan visitTransposeCommand(OpenSearchPPLParser.TransposeCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Chart command.
     */
    @Override
    public UnresolvedPlan visitChartCommand(OpenSearchPPLParser.ChartCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<UnresolvedExpression> parseAggTerms(List<OpenSearchPPLParser.StatsAggTermContext> statsAggTermContexts) {
        ImmutableList.Builder<UnresolvedExpression> aggListBuilder = new ImmutableList.Builder<>();
        for (OpenSearchPPLParser.StatsAggTermContext aggCtx : statsAggTermContexts) {
            UnresolvedExpression aggExpression = internalVisitExpression(aggCtx.statsFunction());
            String name = aggCtx.alias == null ? getTextInQuery(aggCtx) : StringUtils.unquoteIdentifier(aggCtx.alias.getText());
            Alias alias = new Alias(name, aggExpression);
            aggListBuilder.add(alias);
        }
        return aggListBuilder.build();
    }

    /**
     * Timechart command.
     */
    @Override
    public UnresolvedPlan visitTimechartCommand(OpenSearchPPLParser.TimechartCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Eval command.
     */
    @Override
    public UnresolvedPlan visitEvalCommand(EvalCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitFieldformatCommand(FieldformatCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<UnresolvedExpression> getGroupByList(ByClauseContext ctx) {
        return ctx.fieldList().fieldExpression().stream().map(this::internalVisitExpression).collect(Collectors.toList());
    }

    private List<Field> getFieldList(FieldListContext ctx) {
        return ctx.fieldExpression().stream().map(field -> (Field) internalVisitExpression(field)).collect(Collectors.toList());
    }

    private Set<Field> getUniqueFieldSet(FieldListContext ctx) {
        List<Field> fields = ctx.fieldExpression().stream().map(field -> (Field) internalVisitExpression(field)).toList();
        Set<Field> uniqueFields = new java.util.LinkedHashSet<>(fields);
        if (uniqueFields.size() < fields.size()) {
            // Find duplicates for error message
            Set<String> seen = new HashSet<>();
            Set<String> duplicates = fields.stream().map(f -> f.getField().toString()).filter(name -> !seen.add(name)).collect(Collectors.toSet());
            throw new IllegalArgumentException(String.format("Duplicate fields [%s] in Replace command", String.join(", ", duplicates)));
        }
        return uniqueFields;
    }

    /**
     * Rare and Top commands.
     */
    @Override
    public UnresolvedPlan visitRareTopCommand(OpenSearchPPLParser.RareTopCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * expand command.
     */
    @Override
    public UnresolvedPlan visitExpandCommand(OpenSearchPPLParser.ExpandCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * mvcombine command.
     */
    @Override
    public UnresolvedPlan visitMvcombineCommand(OpenSearchPPLParser.MvcombineCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitNomvCommand(OpenSearchPPLParser.NomvCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitMvexpandCommand(OpenSearchPPLParser.MvexpandCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitGrokCommand(OpenSearchPPLParser.GrokCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitParseCommand(OpenSearchPPLParser.ParseCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitSpathCommand(OpenSearchPPLParser.SpathCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitPatternsCommand(OpenSearchPPLParser.PatternsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Lookup command
     */
    @Override
    public UnresolvedPlan visitLookupCommand(OpenSearchPPLParser.LookupCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private java.util.Map<String, String> buildFieldAliasMap(List<LookupPairContext> lookupPairContext) {
        return lookupPairContext.stream().collect(Collectors.toMap(pair -> pair.inputField.getText(), pair -> pair.AS() != null ? pair.outputField.getText() : pair.inputField.getText(), (x, y) -> y, LinkedHashMap::new));
    }

    @Override
    public UnresolvedPlan visitTableOrSubqueryClause(OpenSearchPPLParser.TableOrSubqueryClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitTableSourceClause(TableSourceClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitDynamicSourceClause(DynamicSourceClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitTableFunction(TableFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Navigate to & build AST expression.
     */
    private UnresolvedExpression internalVisitExpression(ParseTree tree) {
        return expressionBuilder.visit(tree);
    }

    /**
     * Simply return non-default value for now.
     */
    @Override
    protected UnresolvedPlan aggregateResult(UnresolvedPlan aggregate, UnresolvedPlan nextResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Kmeans command.
     */
    @Override
    public UnresolvedPlan visitKmeansCommand(KmeansCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * AD command.
     */
    @Override
    public UnresolvedPlan visitAdCommand(AdCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ml command.
     */
    @Override
    public UnresolvedPlan visitMlCommand(OpenSearchPPLParser.MlCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * fillnull command.
     */
    @Override
    public UnresolvedPlan visitFillNullWith(OpenSearchPPLParser.FillNullWithContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * fillnull command.
     */
    @Override
    public UnresolvedPlan visitFillNullUsing(OpenSearchPPLParser.FillNullUsingContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * fillnull command - value= syntax: fillnull value=<expr> field1 field2 ...
     */
    @Override
    public UnresolvedPlan visitFillNullValueWithFields(OpenSearchPPLParser.FillNullValueWithFieldsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * fillnull command - value= syntax: fillnull value=<expr>
     */
    @Override
    public UnresolvedPlan visitFillNullValueAllFields(OpenSearchPPLParser.FillNullValueAllFieldsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitConvertCommand(OpenSearchPPLParser.ConvertCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Supported PPL convert function names (case-insensitive).
     */
    private static final Set<String> SUPPORTED_CONVERSION_FUNCTIONS = Set.of("auto", "num", "rmcomma", "rmunit", "memk", "none", "ctime", "mktime", "dur2sec", "mstime");

    private Let buildConversion(OpenSearchPPLParser.ConvertFunctionContext funcCtx) {
        if (funcCtx.fieldExpression().isEmpty()) {
            throw new IllegalArgumentException("Convert function requires a field argument");
        }
        String functionName = funcCtx.functionName.getText();
        // Validate function name against supported conversion functions
        if (!SUPPORTED_CONVERSION_FUNCTIONS.contains(functionName.toLowerCase())) {
            throw new IllegalArgumentException(String.format("Unsupported conversion function '%s'. Supported functions are: %s", functionName, SUPPORTED_CONVERSION_FUNCTIONS));
        }
        UnresolvedExpression fieldArg = internalVisitExpression(funcCtx.fieldExpression(0));
        Field targetField = determineTargetField(funcCtx, fieldArg);
        if ("none".equalsIgnoreCase(functionName)) {
            return fieldArg.toString().equals(targetField.getField().toString()) ? null : new Let(targetField, fieldArg);
        }
        return new Let(targetField, AstDSL.function(functionName, fieldArg));
    }

    private Field determineTargetField(OpenSearchPPLParser.ConvertFunctionContext funcCtx, UnresolvedExpression fieldArg) {
        if (funcCtx.alias != null) {
            return AstDSL.field(StringUtils.unquoteIdentifier(funcCtx.alias.getText()));
        }
        return fieldArg instanceof Field ? (Field) fieldArg : AstDSL.field(fieldArg.toString());
    }

    @Override
    public UnresolvedPlan visitFlattenCommand(OpenSearchPPLParser.FlattenCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> getAliasList(IdentsAsQualifiedNameSeqContext ctx) {
        return ctx.qualifiedName().stream().map(this::internalVisitExpression).map(Object::toString).collect(Collectors.toList());
    }

    /**
     * trendline command.
     */
    @Override
    public UnresolvedPlan visitTrendlineCommand(OpenSearchPPLParser.TrendlineCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAppendcolCommand(OpenSearchPPLParser.AppendcolCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitRegexCommand(OpenSearchPPLParser.RegexCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAppendCommand(OpenSearchPPLParser.AppendCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitMultisearchCommand(OpenSearchPPLParser.MultisearchCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitUnionCommand(OpenSearchPPLParser.UnionCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitRexCommand(OpenSearchPPLParser.RexCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get original text in query.
     */
    private String getTextInQuery(ParserRuleContext ctx) {
        Token start = ctx.getStart();
        Token stop = ctx.getStop();
        return query.substring(start.getStartIndex(), stop.getStopIndex() + 1);
    }

    /**
     * Try to wrap the plan with a project node of this AllFields expression. Only wrap it if the plan
     * is not a project node or if the project is type of excluded.
     *
     * @param plan The input plan needs to be wrapped with a project
     * @return The wrapped plan of the input plan, i.e., project(plan)
     */
    private UnresolvedPlan projectExceptMeta(UnresolvedPlan plan) {
        if ((plan instanceof Project) && !((Project) plan).isExcluded()) {
            return plan;
        } else if (plan instanceof SubqueryAlias subqueryAlias) {
            // don't wrap subquery alias with project, wrap its child
            return new SubqueryAlias(subqueryAlias.getAlias(), new Project(ImmutableList.of(AllFieldsExcludeMeta.of())).attach(subqueryAlias.getChild().getFirst()));
        } else {
            return new Project(ImmutableList.of(AllFieldsExcludeMeta.of())).attach(plan);
        }
    }

    /**
     * Get partition by expression list or group by expression list.
     */
    private List<UnresolvedExpression> getPartitionExprList(StatsByClauseContext ctx) {
        ImmutableList.Builder<UnresolvedExpression> partExprListBuilder = new ImmutableList.Builder<>();
        Optional.ofNullable(ctx).map(OpenSearchPPLParser.StatsByClauseContext::bySpanClause).map(this::internalVisitExpression).ifPresent(partExprListBuilder::add);
        Optional.ofNullable(ctx).map(OpenSearchPPLParser.StatsByClauseContext::fieldList).map(expr -> expr.fieldExpression().stream().map(groupCtx -> (UnresolvedExpression) new Alias(StringUtils.unquoteIdentifier(getTextInQuery(groupCtx)), internalVisitExpression(groupCtx))).collect(Collectors.toList())).ifPresent(partExprListBuilder::addAll);
        return partExprListBuilder.build();
    }

    private boolean hasEnhancedFieldFeatures(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx, List<UnresolvedExpression> fields) {
        if (hasActualWildcards(bodyCtx)) {
            return true;
        }
        return hasSpaceDelimitedFields(bodyCtx);
    }

    private boolean hasSpaceDelimitedFields(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx) {
        if (bodyCtx.wcFieldList() == null) {
            return false;
        }
        String fieldsText = getTextInQuery(bodyCtx.wcFieldList());
        // If all fields are backtick-enclosed (like eval expressions), don't treat as enhanced
        if (isAllFieldsBacktickEnclosed(bodyCtx)) {
            return false;
        }
        if (bodyCtx.wcFieldList().selectFieldExpression().size() > 1 && !fieldsText.contains(",")) {
            return true;
        }
        if (fieldsText.contains(",") && hasSpacesBetweenFields(fieldsText)) {
            return true;
        }
        return false;
    }

    private boolean hasSpacesBetweenFields(String fieldsText) {
        String[] parts = fieldsText.split(",");
        for (String part : parts) {
            String trimmed = part.trim();
            if (trimmed.contains(" ") && trimmed.split("\\s+").length > 1) {
                // If the field is backtick-enclosed, it's likely an eval expression, not space-delimited
                if (!trimmed.startsWith("`") || !trimmed.endsWith("`")) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isAllFieldsBacktickEnclosed(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx) {
        for (var fieldExpr : bodyCtx.wcFieldList().selectFieldExpression()) {
            if (fieldExpr.wcQualifiedName() != null) {
                String originalText = getTextInQuery(fieldExpr.wcQualifiedName());
                if (!originalText.startsWith("`") || !originalText.endsWith("`")) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean hasActualWildcards(OpenSearchPPLParser.FieldsCommandBodyContext bodyCtx) {
        if (bodyCtx.wcFieldList() == null) {
            return false;
        }
        for (var fieldExpr : bodyCtx.wcFieldList().selectFieldExpression()) {
            if (fieldExpr.STAR() != null) {
                return true;
            }
            if (fieldExpr.wcQualifiedName() != null) {
                String originalText = getTextInQuery(fieldExpr.wcQualifiedName());
                if (originalText.contains("*") && !originalText.contains("`")) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public UnresolvedPlan visitAddtotalsCommand(OpenSearchPPLParser.AddtotalsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAddcoltotalsCommand(OpenSearchPPLParser.AddcoltotalsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitGraphLookupCommand(OpenSearchPPLParser.GraphLookupCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
