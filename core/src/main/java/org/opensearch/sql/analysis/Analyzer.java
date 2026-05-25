/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.analysis;

import static org.opensearch.sql.analysis.DataSourceSchemaIdentifierNameResolver.DEFAULT_DATASOURCE_NAME;
import static org.opensearch.sql.ast.tree.Sort.NullOrder.NULL_FIRST;
import static org.opensearch.sql.ast.tree.Sort.NullOrder.NULL_LAST;
import static org.opensearch.sql.ast.tree.Sort.SortOrder.ASC;
import static org.opensearch.sql.ast.tree.Sort.SortOrder.DESC;
import static org.opensearch.sql.calcite.utils.CalciteUtils.getOnlyForCalciteException;
import static org.opensearch.sql.data.type.ExprCoreType.DATE;
import static org.opensearch.sql.data.type.ExprCoreType.STRUCT;
import static org.opensearch.sql.data.type.ExprCoreType.TIME;
import static org.opensearch.sql.data.type.ExprCoreType.TIMESTAMP;
import static org.opensearch.sql.utils.MLCommonsConstants.RCF_ANOMALOUS;
import static org.opensearch.sql.utils.MLCommonsConstants.RCF_ANOMALY_GRADE;
import static org.opensearch.sql.utils.MLCommonsConstants.RCF_SCORE;
import static org.opensearch.sql.utils.MLCommonsConstants.TIME_FIELD;
import static org.opensearch.sql.utils.SystemIndexUtils.DATASOURCES_TABLE_NAME;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.DataSourceSchemaName;
import org.opensearch.sql.analysis.symbol.Namespace;
import org.opensearch.sql.analysis.symbol.Symbol;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.dsl.AstDSL;
import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Map;
import org.opensearch.sql.ast.expression.ParseMethod;
import org.opensearch.sql.ast.expression.PatternMethod;
import org.opensearch.sql.ast.expression.PatternMode;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.tree.AD;
import org.opensearch.sql.ast.tree.AddColTotals;
import org.opensearch.sql.ast.tree.AddTotals;
import org.opensearch.sql.ast.tree.Aggregation;
import org.opensearch.sql.ast.tree.Append;
import org.opensearch.sql.ast.tree.AppendCol;
import org.opensearch.sql.ast.tree.AppendPipe;
import org.opensearch.sql.ast.tree.Bin;
import org.opensearch.sql.ast.tree.Chart;
import org.opensearch.sql.ast.tree.CloseCursor;
import org.opensearch.sql.ast.tree.Convert;
import org.opensearch.sql.ast.tree.Dedupe;
import org.opensearch.sql.ast.tree.Eval;
import org.opensearch.sql.ast.tree.Expand;
import org.opensearch.sql.ast.tree.FetchCursor;
import org.opensearch.sql.ast.tree.FillNull;
import org.opensearch.sql.ast.tree.Filter;
import org.opensearch.sql.ast.tree.Flatten;
import org.opensearch.sql.ast.tree.GraphLookup;
import org.opensearch.sql.ast.tree.Head;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Kmeans;
import org.opensearch.sql.ast.tree.Limit;
import org.opensearch.sql.ast.tree.Lookup;
import org.opensearch.sql.ast.tree.ML;
import org.opensearch.sql.ast.tree.Multisearch;
import org.opensearch.sql.ast.tree.MvCombine;
import org.opensearch.sql.ast.tree.MvExpand;
import org.opensearch.sql.ast.tree.NoMv;
import org.opensearch.sql.ast.tree.Paginate;
import org.opensearch.sql.ast.tree.Parse;
import org.opensearch.sql.ast.tree.Patterns;
import org.opensearch.sql.ast.tree.Project;
import org.opensearch.sql.ast.tree.RareTopN;
import org.opensearch.sql.ast.tree.Regex;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.RelationSubquery;
import org.opensearch.sql.ast.tree.Rename;
import org.opensearch.sql.ast.tree.Replace;
import org.opensearch.sql.ast.tree.Reverse;
import org.opensearch.sql.ast.tree.Rex;
import org.opensearch.sql.ast.tree.SPath;
import org.opensearch.sql.ast.tree.Search;
import org.opensearch.sql.ast.tree.Sort;
import org.opensearch.sql.ast.tree.Sort.SortOption;
import org.opensearch.sql.ast.tree.StreamWindow;
import org.opensearch.sql.ast.tree.SubqueryAlias;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.Transpose;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.ast.tree.Union;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ast.tree.Values;
import org.opensearch.sql.ast.tree.Window;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.data.model.ExprMissingValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.DSL;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.LiteralExpression;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.aggregation.Aggregator;
import org.opensearch.sql.expression.aggregation.NamedAggregator;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.BuiltinFunctionRepository;
import org.opensearch.sql.expression.function.FunctionName;
import org.opensearch.sql.expression.function.TableFunctionImplementation;
import org.opensearch.sql.expression.parse.ParseExpression;
import org.opensearch.sql.planner.logical.LogicalAD;
import org.opensearch.sql.planner.logical.LogicalAggregation;
import org.opensearch.sql.planner.logical.LogicalCloseCursor;
import org.opensearch.sql.planner.logical.LogicalDedupe;
import org.opensearch.sql.planner.logical.LogicalEval;
import org.opensearch.sql.planner.logical.LogicalFetchCursor;
import org.opensearch.sql.planner.logical.LogicalFilter;
import org.opensearch.sql.planner.logical.LogicalLimit;
import org.opensearch.sql.planner.logical.LogicalML;
import org.opensearch.sql.planner.logical.LogicalMLCommons;
import org.opensearch.sql.planner.logical.LogicalPaginate;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalRareTopN;
import org.opensearch.sql.planner.logical.LogicalRelation;
import org.opensearch.sql.planner.logical.LogicalRemove;
import org.opensearch.sql.planner.logical.LogicalRename;
import org.opensearch.sql.planner.logical.LogicalSort;
import org.opensearch.sql.planner.logical.LogicalTrendline;
import org.opensearch.sql.planner.logical.LogicalValues;
import org.opensearch.sql.planner.logical.LogicalWindow;
import org.opensearch.sql.planner.physical.datasource.DataSourceTable;
import org.opensearch.sql.storage.Table;
import org.opensearch.sql.utils.ParseUtils;

/**
 * Analyze the {@link UnresolvedPlan} in the {@link AnalysisContext} to construct the {@link
 * LogicalPlan}.
 */
public class Analyzer extends AbstractNodeVisitor<LogicalPlan, AnalysisContext> {

    private final ExpressionAnalyzer expressionAnalyzer;

    private final SelectExpressionAnalyzer selectExpressionAnalyzer;

    private final NamedExpressionAnalyzer namedExpressionAnalyzer;

    private final DataSourceService dataSourceService;

    private final BuiltinFunctionRepository repository;

    /**
     * Constructor.
     */
    public Analyzer(ExpressionAnalyzer expressionAnalyzer, DataSourceService dataSourceService, BuiltinFunctionRepository repository) {
        this.expressionAnalyzer = expressionAnalyzer;
        this.dataSourceService = dataSourceService;
        this.selectExpressionAnalyzer = new SelectExpressionAnalyzer(expressionAnalyzer);
        this.namedExpressionAnalyzer = new NamedExpressionAnalyzer(expressionAnalyzer);
        this.repository = repository;
    }

    public LogicalPlan analyze(UnresolvedPlan unresolved, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitSubqueryAlias(SubqueryAlias node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitRelation(Relation node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitRelationSubquery(RelationSubquery node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitTableFunction(TableFunction node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitLimit(Limit node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitSearch(Search node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitFilter(Filter node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void verifySupportsCondition(Expression condition) {
        if (condition instanceof FunctionExpression) {
            if (((FunctionExpression) condition).getFunctionName().getFunctionName().equalsIgnoreCase(BuiltinFunctionName.NESTED.name())) {
                throw new SyntaxCheckException("Falling back to legacy engine. Nested function is not supported in WHERE," + " GROUP BY, and HAVING clauses.");
            }
            ((FunctionExpression) condition).getArguments().stream().forEach(e -> verifySupportsCondition(e));
        }
    }

    /**
     * Build {@link LogicalRename}.
     */
    @Override
    public LogicalPlan visitRename(Rename node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalAggregation}.
     */
    @Override
    public LogicalPlan visitAggregation(Aggregation node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalRareTopN}.
     */
    @Override
    public LogicalPlan visitRareTopN(RareTopN node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalProject} or {@link LogicalRemove} from {@link Field}.
     *
     * <p>Todo, the include/exclude fields should change the env definition. The cons of current
     * implementation is even the query contain the field reference which has been excluded from
     * fields command. There is no {@link SemanticCheckException} will be thrown. Instead, the during
     * runtime evaluation, the not exist field will be resolve to {@link ExprMissingValue} which will
     * not impact the correctness.
     *
     * <p>Postpone the implementation when finding more use case.
     */
    @Override
    public LogicalPlan visitProject(Project node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isExcludeMode(Project node) {
        if (!node.hasArgument()) {
            return false;
        }
        try {
            Argument argument = node.getArgExprList().get(0);
            Object value = argument.getValue().getValue();
            return Boolean.TRUE.equals(value);
        } catch (IndexOutOfBoundsException | NullPointerException e) {
            return false;
        }
    }

    private LogicalRemove buildLogicalRemove(Project node, LogicalPlan child, AnalysisContext context) {
        TypeEnvironment curEnv = context.peek();
        List<ReferenceExpression> referenceExpressions = collectExclusionFields(node.getProjectList(), context);
        Set<String> allFields = curEnv.lookupAllFields(Namespace.FIELD_NAME).keySet();
        Set<String> fieldsToExclude = referenceExpressions.stream().map(ReferenceExpression::getAttr).collect(Collectors.toSet());
        if (allFields.equals(fieldsToExclude)) {
            throw new IllegalArgumentException("Invalid field exclusion: operation would exclude all fields from the result set");
        }
        referenceExpressions.forEach(curEnv::remove);
        return new LogicalRemove(child, ImmutableSet.copyOf(referenceExpressions));
    }

    private LogicalPlan processWindowExpressions(List<UnresolvedExpression> projectList, LogicalPlan child, AnalysisContext context) {
        for (UnresolvedExpression expr : projectList) {
            child = new WindowExpressionAnalyzer(expressionAnalyzer, child).analyze(expr, context);
        }
        return child;
    }

    private LogicalPlan processHighlightExpressions(List<UnresolvedExpression> projectList, LogicalPlan child, AnalysisContext context) {
        for (UnresolvedExpression expr : projectList) {
            child = new HighlightAnalyzer(expressionAnalyzer, child).analyze(expr, context);
        }
        return child;
    }

    private List<NamedExpression> resolveFieldExpressions(List<UnresolvedExpression> projectList, LogicalPlan child, AnalysisContext context) {
        return selectExpressionAnalyzer.analyze(projectList, context, new ExpressionReferenceOptimizer(expressionAnalyzer.getRepository(), child));
    }

    private LogicalPlan processNestedAnalysis(List<UnresolvedExpression> projectList, List<NamedExpression> namedExpressions, LogicalPlan child, AnalysisContext context) {
        for (UnresolvedExpression expr : projectList) {
            child = new NestedAnalyzer(namedExpressions, expressionAnalyzer, child).analyze(expr, context);
        }
        return child;
    }

    private List<ReferenceExpression> collectExclusionFields(List<UnresolvedExpression> projectList, AnalysisContext context) {
        List<NamedExpression> namedExpressions = projectList.stream().map(expr -> expressionAnalyzer.analyze(expr, context)).map(DSL::named).collect(Collectors.toList());
        return namedExpressions.stream().map(field -> (ReferenceExpression) field.getDelegated()).collect(Collectors.toList());
    }

    /**
     * Build {@link LogicalEval}.
     */
    @Override
    public LogicalPlan visitEval(Eval node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalEval}.
     */
    @Override
    public LogicalPlan visitFieldFormat(Eval node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitConvert(Convert node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAddTotals(AddTotals node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAddColTotals(AddColTotals node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitMvCombine(MvCombine node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitNoMv(NoMv node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitMvExpand(MvExpand node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitGraphLookup(GraphLookup node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link ParseExpression} to context and skip to child nodes.
     */
    @Override
    public LogicalPlan visitParse(Parse node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: We may need to align output structure with Calcite's output structure
    @Override
    public LogicalPlan visitPatterns(Patterns node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalSort}.
     */
    @Override
    public LogicalPlan visitSort(Sort node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalDedupe}.
     */
    @Override
    public LogicalPlan visitDedupe(Dedupe node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical head is identical to {@link LogicalLimit}.
     */
    public LogicalPlan visitHead(Head node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitValues(Values node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalMLCommons} for Kmeans command.
     */
    @Override
    public LogicalPlan visitKmeans(Kmeans node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalAD} for AD command.
     */
    @Override
    public LogicalPlan visitAD(AD node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalEval} for fillnull command.
     */
    @Override
    public LogicalPlan visitFillNull(final FillNull node, final AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalML} for ml command.
     */
    @Override
    public LogicalPlan visitML(ML node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitTranspose(Transpose node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitBin(Bin node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitExpand(Expand expand, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalTrendline} for Trendline command.
     */
    @Override
    public LogicalPlan visitTrendline(Trendline node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitStreamWindow(StreamWindow node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitFlatten(Flatten node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitReverse(Reverse node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitSpath(SPath node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitChart(Chart node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitWindow(Window node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitRegex(Regex node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitRex(Rex node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitPaginate(Paginate paginate, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitFetchCursor(FetchCursor cursor, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitCloseCursor(CloseCursor closeCursor, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitReplace(Replace node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitJoin(Join node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitLookup(Lookup node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAppendCol(AppendCol node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAppendPipe(AppendPipe node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAppend(Append node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitMultisearch(Multisearch node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitUnion(Union node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private LogicalSort buildSort(LogicalPlan child, AnalysisContext context, Integer count, List<Field> sortFields) {
        ExpressionReferenceOptimizer optimizer = new ExpressionReferenceOptimizer(expressionAnalyzer.getRepository(), child);
        List<Pair<SortOption, Expression>> sortList = sortFields.stream().map(sortField -> {
            var analyzed = expressionAnalyzer.analyze(sortField.getField(), context);
            if (analyzed == null) {
                throw new UnsupportedOperationException(String.format("Invalid use of expression %s", sortField.getField()));
            }
            Expression expression = optimizer.optimize(analyzed, context);
            return ImmutablePair.of(analyzeSortOption(sortField.getFieldArgs()), expression);
        }).collect(Collectors.toList());
        return new LogicalSort(child, count, sortList);
    }

    private SortOption analyzeSortOption(List<Argument> fieldArgs) {
        Boolean asc = (Boolean) fieldArgs.get(0).getValue().getValue();
        Optional<Argument> nullFirst = fieldArgs.stream().filter(option -> "nullFirst".equals(option.getArgName())).findFirst();
        if (nullFirst.isPresent()) {
            Boolean isNullFirst = (Boolean) nullFirst.get().getValue().getValue();
            return new SortOption((asc ? ASC : DESC), (isNullFirst ? NULL_FIRST : NULL_LAST));
        }
        return asc ? SortOption.DEFAULT_ASC : SortOption.DEFAULT_DESC;
    }

    private void analyzeParseNode(Parse node, AnalysisContext context) {
        Expression sourceField = expressionAnalyzer.analyze(node.getSourceField(), context);
        ParseMethod parseMethod = node.getParseMethod();
        java.util.Map<String, Literal> arguments = node.getArguments();
        String pattern = (String) node.getPattern().getValue();
        Expression patternExpression = DSL.literal(pattern);
        TypeEnvironment curEnv = context.peek();
        ParseUtils.getNamedGroupCandidates(parseMethod, pattern, arguments).forEach(group -> {
            ParseExpression expr = ParseUtils.createParseExpression(parseMethod, sourceField, patternExpression, DSL.literal(group));
            curEnv.define(new Symbol(Namespace.FIELD_NAME, group), expr.type());
            context.getNamedParseExpressions().add(new NamedExpression(group, expr));
        });
    }

    private LogicalAggregation analyzeAggregation(Aggregation node, LogicalPlan child, AnalysisContext context) {
        ImmutableList.Builder<NamedAggregator> aggregatorBuilder = new ImmutableList.Builder<>();
        for (UnresolvedExpression expr : node.getAggExprList()) {
            NamedExpression aggExpr = namedExpressionAnalyzer.analyze(expr, context);
            aggregatorBuilder.add(new NamedAggregator(aggExpr.getNameOrAlias(), (Aggregator) aggExpr.getDelegated()));
        }
        ImmutableList.Builder<NamedExpression> groupbyBuilder = new ImmutableList.Builder<>();
        // Span should be first expression if exist.
        if (node.getSpan() != null) {
            groupbyBuilder.add(namedExpressionAnalyzer.analyze(node.getSpan(), context));
        }
        for (UnresolvedExpression expr : node.getGroupExprList()) {
            NamedExpression resolvedExpr = namedExpressionAnalyzer.analyze(expr, context);
            verifySupportsCondition(resolvedExpr.getDelegated());
            groupbyBuilder.add(resolvedExpr);
        }
        ImmutableList<NamedExpression> groupBys = groupbyBuilder.build();
        ImmutableList<NamedAggregator> aggregators = aggregatorBuilder.build();
        // new context
        context.push();
        TypeEnvironment newEnv = context.peek();
        aggregators.forEach(aggregator -> newEnv.define(new Symbol(Namespace.FIELD_NAME, aggregator.getName()), aggregator.type()));
        groupBys.forEach(group -> newEnv.define(new Symbol(Namespace.FIELD_NAME, group.getNameOrAlias()), group.type()));
        Argument.ArgumentMap statsArgs = Argument.ArgumentMap.of(node.getArgExprList());
        boolean bucketNullable = (Boolean) statsArgs.getOrDefault(Argument.BUCKET_NULLABLE, Literal.TRUE).getValue();
        return new LogicalAggregation(child, aggregators, groupBys, bucketNullable);
    }

    private Aggregation analyzePatternsAgg(Patterns node) {
        UnresolvedExpression patternsField = AstDSL.alias(node.getAlias(), AstDSL.field(node.getAlias()));
        List<UnresolvedExpression> aggExprs = Stream.of(new Alias("pattern_count", new AggregateFunction(BuiltinFunctionName.COUNT.name(), AllFields.of())), new Alias("sample_logs", new AggregateFunction(BuiltinFunctionName.TAKE.name(), node.getSourceField(), ImmutableList.of(node.getPatternMaxSampleCount())))).map(alias -> (UnresolvedExpression) alias).toList();
        List<UnresolvedExpression> groupByList = new ArrayList<>();
        groupByList.add(patternsField);
        groupByList.addAll(node.getPartitionByList());
        return new Aggregation(aggExprs, ImmutableList.of(), groupByList);
    }
}
