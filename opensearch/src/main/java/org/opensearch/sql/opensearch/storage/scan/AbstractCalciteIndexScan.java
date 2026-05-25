/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import static java.util.Objects.requireNonNull;
import static org.opensearch.sql.common.setting.Settings.Key.CALCITE_PUSHDOWN_ROWCOUNT_ESTIMATION_FACTOR;
import static org.opensearch.sql.opensearch.request.PredicateAnalyzer.ScriptQueryExpression.getScriptSortType;
import static org.opensearch.sql.opensearch.storage.serde.ScriptParameterHelper.MISSING_MAX;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Stream;
import lombok.Getter;
import org.apache.calcite.adapter.enumerable.EnumerableMergeJoin;
import org.apache.calcite.adapter.enumerable.EnumerableSort;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptCost;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelFieldCollation.Direction;
import org.apache.calcite.rel.RelFieldCollation.NullDirection;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.RelWriter;
import org.apache.calcite.rel.core.Aggregate;
import org.apache.calcite.rel.core.AggregateCall;
import org.apache.calcite.rel.core.TableScan;
import org.apache.calcite.rel.externalize.RelWriterImpl;
import org.apache.calcite.rel.hint.RelHint;
import org.apache.calcite.rel.logical.LogicalAggregate;
import org.apache.calcite.rel.metadata.RelMdUtil;
import org.apache.calcite.rel.metadata.RelMetadataQuery;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.util.NumberUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.opensearch.search.sort.ScoreSortBuilder;
import org.opensearch.search.sort.ScriptSortBuilder.ScriptSortType;
import org.opensearch.search.sort.SortBuilder;
import org.opensearch.search.sort.SortBuilders;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.ast.tree.HighlightConfig;
import org.opensearch.sql.calcite.plan.AliasFieldsWrappable;
import org.opensearch.sql.common.setting.Settings.Key;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.request.PredicateAnalyzer;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;
import org.opensearch.sql.opensearch.storage.scan.context.AbstractAction;
import org.opensearch.sql.opensearch.storage.scan.context.FilterDigest;
import org.opensearch.sql.opensearch.storage.scan.context.LimitDigest;
import org.opensearch.sql.opensearch.storage.scan.context.OSRequestBuilderAction;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownContext;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownOperation;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownType;
import org.opensearch.sql.opensearch.storage.scan.context.RareTopDigest;
import org.opensearch.sql.opensearch.storage.scan.context.SortExprDigest;

/**
 * An abstract relational operator representing a scan of an OpenSearchIndex type.
 */
@Getter
public abstract class AbstractCalciteIndexScan extends TableScan implements AliasFieldsWrappable {

    private static final Logger LOG = LogManager.getLogger(AbstractCalciteIndexScan.class);

    public final OpenSearchIndex osIndex;

    // The schema of this scan operator, it's initialized with the row type of the table, but may be
    // changed by push down operations.
    protected final RelDataType schema;

    // This context maintains all the push down actions, which will be applied to the requestBuilder
    // when it begins to scan data from OpenSearch.
    // Because OpenSearchRequestBuilder doesn't support deep copy while we want to keep the
    // requestBuilder independent among different plans produced in the optimization process,
    // so we cannot apply these actions right away.
    protected final PushDownContext pushDownContext;

    protected AbstractCalciteIndexScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext) {
        super(cluster, traitSet, hints, table);
        this.osIndex = requireNonNull(osIndex, "OpenSearch index");
        this.schema = schema;
        this.pushDownContext = pushDownContext;
    }

    @Override
    public RelDataType deriveRowType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelWriter explainTerms(RelWriter pw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Integer getQuerySizeLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the final row count of the scan operator with the given push down operations.
     *
     * <p>The calculation logic tries to follow the same logic in Calcite.
     */
    @Override
    public double estimateRowCount(RelMetadataQuery mq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute the cost of the scan operator with the given push down operations.
     *
     * <p>We compute the final cost of the scan operator by accumulating the cost of each push down
     * operation including aggregation, collapse, sort and script filter, and plus an external cost.
     * The calculation logic tries to follow the same logic in Calcite.
     *
     * <p>While the left operations like project, filter, limit will be ignored in the accumulation
     * process. But they will also affect the cost of cost-counted operations after them and the final
     * external cost, which is calculated by `rows count * fields count`.
     *
     * <p>In the end, we still need to multiply the total cost by a factor to make the cost cheaper
     * than non-pushdown operators.
     */
    @Override
    @Nullable
    public RelOptCost computeSelfCost(RelOptPlanner planner, RelMetadataQuery mq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * See source in {@link org.apache.calcite.rel.core.Aggregate::computeSelfCost}
     */
    private static float getAggMultiplier(PushDownOperation operation, PushDownContext pushDownContext) {
        // START CALCITE
        List<AggregateCall> aggCalls = ((Aggregate) operation.digest()).getAggCallList();
        float multiplier = 1f + (float) aggCalls.size() * 0.125f;
        for (AggregateCall aggCall : aggCalls) {
            if (aggCall.getAggregation().getName().equals("SUM")) {
                // Pretend that SUM costs a little bit more than $SUM0,
                // to make things deterministic.
                multiplier += 0.0125f;
            }
        }
        // END CALCITE
        // For script aggregation, we need to multiply the multiplier by 1.1 to make up the cost. As we
        // prefer to have non-script agg push down after optimized by {@link PPLAggregateConvertRule}
        long scriptCount = pushDownContext.getAggSpec() == null ? 0 : pushDownContext.getAggSpec().getScriptCount();
        multiplier *= (float) Math.pow(1.1f, scriptCount);
        return multiplier;
    }

    protected abstract AbstractCalciteIndexScan buildScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext);

    @Override
    public Map<String, String> getAliasMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract AbstractCalciteIndexScan copy();

    protected List<String> getCollationNames(List<RelFieldCollation> collations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if any sort-by collations is in aggregators that are pushed down. E.g. In `stats avg(age)
     * as avg_age by state | sort avg_age`, the sort clause has `avg_age` which is an aggregator. The
     * function will return true in this case.
     *
     * @param collations List of collation names to check against aggregators.
     * @return True if any collation name matches an aggregator output, false otherwise.
     */
    protected boolean isAnyCollationNameInAggregators(List<String> collations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isAnyCollationNameInAggregators(LogicalAggregate aggregate, List<String> collations) {
        List<String> fieldNames = aggregate.getRowType().getFieldNames();
        // The output fields of the aggregate are in the format of
        // [...grouping fields, ...aggregator fields], so we set an offset to skip
        // the grouping fields.
        int groupOffset = aggregate.getGroupSet().cardinality();
        List<String> fieldsWithoutGrouping = fieldNames.subList(groupOffset, fieldNames.size());
        return collations.stream().map(fieldsWithoutGrouping::contains).reduce(false, Boolean::logicalOr);
    }

    /**
     * The sort pushdown is not only applied in logical plan side, but also should be applied in
     * physical plan side. Because we could push down the {@link EnumerableSort} of {@link
     * EnumerableMergeJoin} to OpenSearch.
     */
    public AbstractCalciteIndexScan pushDownSort(List<RelFieldCollation> collations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Push down sort expressions to OpenSearch level. Supports mixed RexCall and field sort
     * expressions.
     *
     * @param sortExprDigests List of SortExprDigest with expressions and collation information
     * @return CalciteLogicalIndexScan with sort expressions pushed down, or null if pushdown fails
     */
    public AbstractCalciteIndexScan pushdownSortExpr(List<SortExprDigest> sortExprDigests) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * CalciteOpenSearchIndexScan doesn't allow push-down anymore (except Sort under some strict
     * condition) after Aggregate push-down.
     */
    public boolean noAggregatePushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isLimitPushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMetricsOrderPushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTopKPushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isScriptPushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isProjectPushed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static void applyHighlightPushDown(OpenSearchRequestBuilder requestBuilder, HighlightConfig highlightConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings(// values are trusted types from PPLQueryRequest.parsePerFieldOptions
    "unchecked")
    private static void applyPerFieldOptions(HighlightBuilder.Field field, Map<String, Object> options) {
        if (options == null || options.isEmpty()) {
            return;
        }
        if (options.containsKey("fragment_size")) {
            field.fragmentSize(((Number) options.get("fragment_size")).intValue());
        }
        if (options.containsKey("number_of_fragments")) {
            field.numOfFragments(((Number) options.get("number_of_fragments")).intValue());
        }
        if (options.containsKey("type")) {
            field.highlighterType((String) options.get("type"));
        }
        if (options.containsKey("pre_tags")) {
            field.preTags(((List<String>) options.get("pre_tags")).toArray(new String[0]));
        }
        if (options.containsKey("post_tags")) {
            field.postTags(((List<String>) options.get("post_tags")).toArray(new String[0]));
        }
        if (options.containsKey("require_field_match")) {
            field.requireFieldMatch((Boolean) options.get("require_field_match"));
        }
        if (options.containsKey("no_match_size")) {
            field.noMatchSize(((Number) options.get("no_match_size")).intValue());
        }
        if (options.containsKey("order")) {
            field.order((String) options.get("order"));
        }
    }
}
