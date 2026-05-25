/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ppl.utils;

import static org.opensearch.sql.calcite.utils.PlanUtils.getRelation;
import static org.opensearch.sql.calcite.utils.PlanUtils.transformPlanToAttachChild;
import static org.opensearch.sql.utils.QueryStringUtils.MASK_COLUMN;
import static org.opensearch.sql.utils.QueryStringUtils.MASK_LITERAL;
import static org.opensearch.sql.utils.QueryStringUtils.MASK_TIMESTAMP_COLUMN;
import static org.opensearch.sql.utils.QueryStringUtils.maskField;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import lombok.Getter;
import org.apache.commons.lang3.NotImplementedException;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.Node;
import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.expression.AllFieldsExcludeMeta;
import org.opensearch.sql.ast.expression.And;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Argument.ArgumentMap;
import org.opensearch.sql.ast.expression.Between;
import org.opensearch.sql.ast.expression.Case;
import org.opensearch.sql.ast.expression.Cast;
import org.opensearch.sql.ast.expression.Compare;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.In;
import org.opensearch.sql.ast.expression.Interval;
import org.opensearch.sql.ast.expression.LambdaFunction;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Map;
import org.opensearch.sql.ast.expression.Not;
import org.opensearch.sql.ast.expression.Or;
import org.opensearch.sql.ast.expression.ParseMethod;
import org.opensearch.sql.ast.expression.Span;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.expression.When;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.expression.Xor;
import org.opensearch.sql.ast.expression.subquery.ExistsSubquery;
import org.opensearch.sql.ast.expression.subquery.InSubquery;
import org.opensearch.sql.ast.expression.subquery.ScalarSubquery;
import org.opensearch.sql.ast.statement.Explain;
import org.opensearch.sql.ast.statement.Query;
import org.opensearch.sql.ast.statement.Statement;
import org.opensearch.sql.ast.tree.AddColTotals;
import org.opensearch.sql.ast.tree.AddTotals;
import org.opensearch.sql.ast.tree.Aggregation;
import org.opensearch.sql.ast.tree.Append;
import org.opensearch.sql.ast.tree.AppendCol;
import org.opensearch.sql.ast.tree.AppendPipe;
import org.opensearch.sql.ast.tree.Bin;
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
import org.opensearch.sql.ast.tree.Head;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Lookup;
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
import org.opensearch.sql.ast.tree.Regex;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.Rename;
import org.opensearch.sql.ast.tree.Replace;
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
import org.opensearch.sql.ast.tree.Values;
import org.opensearch.sql.ast.tree.Window;
import org.opensearch.sql.calcite.plan.OpenSearchConstants;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.planner.logical.LogicalAggregation;
import org.opensearch.sql.planner.logical.LogicalDedupe;
import org.opensearch.sql.planner.logical.LogicalEval;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalRareTopN;
import org.opensearch.sql.planner.logical.LogicalRemove;
import org.opensearch.sql.planner.logical.LogicalRename;
import org.opensearch.sql.planner.logical.LogicalSort;

/**
 * Utility class to mask sensitive information in incoming PPL queries.
 */
public class PPLQueryDataAnonymizer extends AbstractNodeVisitor<String, String> {

    public static final String MASK_TABLE = "table";

    private final AnonymizerExpressionAnalyzer expressionAnalyzer;

    @Getter
    private final Settings settings;

    public PPLQueryDataAnonymizer(Settings settings) {
        this.expressionAnalyzer = new AnonymizerExpressionAnalyzer(this);
        this.settings = settings;
    }

    /**
     * This method is used to anonymize sensitive data in PPL query. Sensitive data includes user
     * data.
     *
     * @return ppl query string with all user data replace with "***"
     */
    public String anonymizeData(UnresolvedPlan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String anonymizeStatement(Statement plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Handle Query Statement.
     */
    @Override
    public String visitQuery(Query node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitExplain(Explain node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitRelation(Relation node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitJoin(Join node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitLookup(Lookup node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitGraphLookup(GraphLookup node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String formatFieldAlias(java.util.Map<String, String> fieldMap) {
        return fieldMap.entrySet().stream().map(entry -> Objects.equals(entry.getKey(), entry.getValue()) ? entry.getKey() : StringUtils.format("%s as %s", entry.getKey(), entry.getValue())).collect(Collectors.joining(", "));
    }

    @Override
    public String visitSubqueryAlias(SubqueryAlias node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitTableFunction(TableFunction node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitSearch(Search node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitFilter(Filter node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalRename}.
     */
    @Override
    public String visitRename(Rename node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitReplace(Replace node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalAggregation}.
     */
    @Override
    public String visitAggregation(Aggregation node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitBin(Bin node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitWindow(Window node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitStreamWindow(StreamWindow node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalRareTopN}.
     */
    @Override
    public String visitRareTopN(RareTopN node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalProject} or {@link LogicalRemove} from {@link Field}.
     */
    @Override
    public String visitProject(Project node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalEval}.
     */
    @Override
    public String visitEval(Eval node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitConvert(Convert node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitExpand(Expand node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitMvCombine(MvCombine node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitNoMv(NoMv node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitMvExpand(MvExpand node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalSort}.
     */
    @Override
    public String visitSort(Sort node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link LogicalDedupe}.
     */
    @Override
    public String visitDedupe(Dedupe node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitHead(Head node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitReverse(Reverse node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitChart(Chart node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isTimechartNode(Chart node) {
        // A Chart node represents a timechart if it has a rowSplit that's an alias containing
        // a span on the implicit timestamp field
        if (node.getRowSplit() instanceof Alias) {
            Alias alias = (Alias) node.getRowSplit();
            if (alias.getDelegated() instanceof Span) {
                Span span = (Span) alias.getDelegated();
                String timeFieldName = Optional.ofNullable(ArgumentMap.of(node.getArguments()).get("timefield")).map(Literal::toString).orElse(OpenSearchConstants.IMPLICIT_FIELD_TIMESTAMP);
                return span.getField() instanceof Field && timeFieldName.equals(((Field) span.getField()).getField().toString());
            }
        }
        return false;
    }

    public String visitRex(Rex node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitParse(Parse node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitRegex(Regex node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitFlatten(Flatten node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitTrendline(Trendline node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitTranspose(Transpose node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitAppendCol(AppendCol node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitAppend(Append node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitMultisearch(Multisearch node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitUnion(Union node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String anonymizeSubsearchCommand(String commandName, List<UnresolvedPlan> subsearches) {
        String keywords = "source|fields|where|stats|head|tail|sort|eval|rename|" + commandName + "|search|table|identifier|\\*\\*\\*";
        List<String> anonymizedSubsearches = new ArrayList<>();
        for (UnresolvedPlan subsearch : subsearches) {
            String anonymizedSubsearch = anonymizeData(subsearch);
            anonymizedSubsearch = "search " + anonymizedSubsearch;
            anonymizedSubsearch = anonymizedSubsearch.replaceAll("\\bsource=\\w+", "source=table").replaceAll("\\b(?!" + keywords + ")\\w+(?=\\s*[<>=!])", "identifier").replaceAll("\\b(?!" + keywords + ")\\w+(?=\\s*,)", "identifier").replaceAll("fields \\+\\s*\\b(?!" + keywords + ")\\w+", "fields + identifier").replaceAll("fields \\+\\s*identifier,\\s*\\b(?!" + keywords + ")\\w+", "fields + identifier,identifier");
            anonymizedSubsearches.add(StringUtils.format("[%s]", anonymizedSubsearch));
        }
        return StringUtils.format("| %s %s", commandName, String.join(" ", anonymizedSubsearches));
    }

    @Override
    public String visitValues(Values node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String visitFieldList(List<Field> fieldList) {
        return fieldList.stream().map(this::visitExpression).collect(Collectors.joining(","));
    }

    private String visitExpressionList(List<? extends UnresolvedExpression> expressionList) {
        return visitExpressionList(expressionList, ",");
    }

    private String visitExpressionList(List<? extends UnresolvedExpression> expressionList, String delimiter) {
        return expressionList.isEmpty() ? "" : expressionList.stream().map(this::visitExpression).collect(Collectors.joining(delimiter));
    }

    private String visitExpression(UnresolvedExpression expression) {
        return expressionAnalyzer.analyze(expression, null);
    }

    @Override
    public String visitAppendPipe(AppendPipe node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitFillNull(FillNull node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitSpath(SPath node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void appendAddTotalsOptionParameters(List<Field> fieldList, java.util.Map<String, Literal> options, StringBuilder builder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitAddTotals(AddTotals node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitAddColTotals(AddColTotals node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String visitPatterns(Patterns node, String context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String groupBy(String groupBy) {
        return Strings.isNullOrEmpty(groupBy) ? "" : StringUtils.format("by %s", groupBy);
    }

    /**
     * Expression Anonymizer.
     */
    private static class AnonymizerExpressionAnalyzer extends AbstractNodeVisitor<String, String> {

        private final PPLQueryDataAnonymizer queryAnonymizer;

        public AnonymizerExpressionAnalyzer(PPLQueryDataAnonymizer queryAnonymizer) {
            this.queryAnonymizer = queryAnonymizer;
        }

        public String analyze(UnresolvedExpression unresolved, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitLiteral(Literal node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitInterval(Interval node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitAnd(And node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitOr(Or node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitXor(Xor node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitNot(Not node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitAggregateFunction(AggregateFunction node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitSpan(Span node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitFunction(Function node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitLambdaFunction(LambdaFunction node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitWindowFunction(WindowFunction node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitCompare(Compare node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitBetween(Between node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitIn(In node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitField(Field node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitAllFields(AllFields node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitAllFieldsExcludeMeta(AllFieldsExcludeMeta node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitAlias(Alias node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitTrendlineComputation(Trendline.TrendlineComputation node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitInSubquery(InSubquery node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitScalarSubquery(ScalarSubquery node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitExistsSubquery(ExistsSubquery node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitCase(Case node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitCast(Cast node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String visitQualifiedName(org.opensearch.sql.ast.expression.QualifiedName node, String context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
