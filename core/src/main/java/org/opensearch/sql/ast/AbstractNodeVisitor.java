/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast;

import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.expression.AllFieldsExcludeMeta;
import org.opensearch.sql.ast.expression.And;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.AttributeList;
import org.opensearch.sql.ast.expression.Between;
import org.opensearch.sql.ast.expression.Case;
import org.opensearch.sql.ast.expression.Cast;
import org.opensearch.sql.ast.expression.Compare;
import org.opensearch.sql.ast.expression.EqualTo;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.HighlightFunction;
import org.opensearch.sql.ast.expression.In;
import org.opensearch.sql.ast.expression.Interval;
import org.opensearch.sql.ast.expression.LambdaFunction;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.expression.Map;
import org.opensearch.sql.ast.expression.NestedAllTupleFields;
import org.opensearch.sql.ast.expression.Not;
import org.opensearch.sql.ast.expression.Or;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.RelevanceFieldList;
import org.opensearch.sql.ast.expression.ScoreFunction;
import org.opensearch.sql.ast.expression.Span;
import org.opensearch.sql.ast.expression.UnresolvedArgument;
import org.opensearch.sql.ast.expression.UnresolvedAttribute;
import org.opensearch.sql.ast.expression.When;
import org.opensearch.sql.ast.expression.WindowFunction;
import org.opensearch.sql.ast.expression.Xor;
import org.opensearch.sql.ast.expression.subquery.ExistsSubquery;
import org.opensearch.sql.ast.expression.subquery.InSubquery;
import org.opensearch.sql.ast.expression.subquery.ScalarSubquery;
import org.opensearch.sql.ast.statement.Explain;
import org.opensearch.sql.ast.statement.Query;
import org.opensearch.sql.ast.statement.Statement;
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
import org.opensearch.sql.ast.tree.StreamWindow;
import org.opensearch.sql.ast.tree.SubqueryAlias;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.Transpose;
import org.opensearch.sql.ast.tree.Trendline;
import org.opensearch.sql.ast.tree.Union;
import org.opensearch.sql.ast.tree.Values;
import org.opensearch.sql.ast.tree.Window;

/**
 * AST nodes visitor Defines the traverse path.
 */
public abstract class AbstractNodeVisitor<T, C> {

    public T visit(Node node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Visit child node.
     *
     * @param node {@link Node}
     * @param context Context
     * @return Return Type.
     */
    public T visitChildren(Node node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private T defaultResult() {
        return null;
    }

    private T aggregateResult(T aggregate, T nextResult) {
        return nextResult;
    }

    public T visitRelation(Relation node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRelationSubquery(RelationSubquery node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitExpand(Expand expand, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitTableFunction(TableFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitSearch(Search node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAppendPipe(AppendPipe node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFilter(Filter node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFlatten(Flatten node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitTrendline(Trendline node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitTrendlineComputation(Trendline.TrendlineComputation node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitProject(Project node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAggregation(Aggregation node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitEqualTo(EqualTo node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitLiteral(Literal node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRelevanceFieldList(RelevanceFieldList node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitUnresolvedAttribute(UnresolvedAttribute node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAttributeList(AttributeList node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitMap(Map node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitNot(Not node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitOr(Or node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAnd(And node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitXor(Xor node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAggregateFunction(AggregateFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFunction(Function node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitWindowFunction(WindowFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitIn(In node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitCompare(Compare node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitBetween(Between node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitBin(Bin node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitArgument(Argument node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitField(Field node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitQualifiedName(QualifiedName node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRename(Rename node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitReplace(Replace node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitEval(Eval node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFieldFormat(Eval node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitParse(Parse node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitSpath(SPath node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitLet(Let node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitSort(Sort node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitReverse(Reverse node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitTranspose(Transpose node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitChart(Chart node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRegex(Regex node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRex(Rex node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitLambdaFunction(LambdaFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitDedupe(Dedupe node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitHead(Head node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitRareTopN(RareTopN node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitValues(Values node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAlias(Alias node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAllFields(AllFields node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAllFieldsExcludeMeta(AllFieldsExcludeMeta node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitNestedAllTupleFields(NestedAllTupleFields node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitInterval(Interval node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitCase(Case node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitWhen(When node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitCast(Cast node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitUnresolvedArgument(UnresolvedArgument node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitLimit(Limit node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitSpan(Span node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitKmeans(Kmeans node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAD(AD node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitML(ML node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitHighlightFunction(HighlightFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitScoreFunction(ScoreFunction node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitStatement(Statement node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitQuery(Query node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitExplain(Explain node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitInSubquery(InSubquery node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitPaginate(Paginate paginate, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFetchCursor(FetchCursor cursor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitCloseCursor(CloseCursor closeCursor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitFillNull(FillNull fillNull, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitConvert(Convert node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitPatterns(Patterns patterns, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitWindow(Window window, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitStreamWindow(StreamWindow node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitJoin(Join node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitLookup(Lookup node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitSubqueryAlias(SubqueryAlias node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitScalarSubquery(ScalarSubquery node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitExistsSubquery(ExistsSubquery node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAppendCol(AppendCol node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAppend(Append node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitMultisearch(Multisearch node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitUnion(Union node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAddTotals(AddTotals node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitAddColTotals(AddColTotals node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitMvCombine(MvCombine node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitNoMv(NoMv node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitMvExpand(MvExpand node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public T visitGraphLookup(GraphLookup node, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
