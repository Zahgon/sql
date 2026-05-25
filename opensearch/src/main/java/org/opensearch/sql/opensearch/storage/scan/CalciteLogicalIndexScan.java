/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import lombok.Getter;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelOptRule;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.AbstractRelNode;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelCollations;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.core.Aggregate;
import org.apache.calcite.rel.core.Filter;
import org.apache.calcite.rel.core.Project;
import org.apache.calcite.rel.core.Sort;
import org.apache.calcite.rel.hint.RelHint;
import org.apache.calcite.rel.logical.LogicalSort;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rel.type.RelDataTypeField;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.search.aggregations.AggregationBuilder;
import org.opensearch.sql.ast.tree.HighlightConfig;
import org.opensearch.sql.calcite.plan.HighlightPushDown;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.PPLHintUtils;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.HighlightExpression;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.planner.rules.OpenSearchIndexRules;
import org.opensearch.sql.opensearch.request.AggregateAnalyzer;
import org.opensearch.sql.opensearch.request.PredicateAnalyzer;
import org.opensearch.sql.opensearch.request.PredicateAnalyzer.QueryExpression;
import org.opensearch.sql.opensearch.response.agg.OpenSearchAggregationResponseParser;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;
import org.opensearch.sql.opensearch.storage.scan.context.AbstractAction;
import org.opensearch.sql.opensearch.storage.scan.context.AggSpec;
import org.opensearch.sql.opensearch.storage.scan.context.FilterDigest;
import org.opensearch.sql.opensearch.storage.scan.context.LimitDigest;
import org.opensearch.sql.opensearch.storage.scan.context.OSRequestBuilderAction;
import org.opensearch.sql.opensearch.storage.scan.context.ProjectDigest;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownContext;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownType;
import org.opensearch.sql.opensearch.storage.scan.context.RareTopDigest;
import org.opensearch.sql.utils.Utils;

/**
 * The logical relational operator representing a scan of an OpenSearchIndex type.
 */
@Getter
public class CalciteLogicalIndexScan extends AbstractCalciteIndexScan implements HighlightPushDown {

    private static final Logger LOG = LogManager.getLogger(CalciteLogicalIndexScan.class);

    public CalciteLogicalIndexScan(RelOptCluster cluster, RelOptTable table, OpenSearchIndex osIndex) {
        this(cluster, cluster.traitSetOf(Convention.NONE), ImmutableList.of(), table, osIndex, table.getRowType(), new PushDownContext(osIndex));
    }

    public RelNode pushDownHighlight(HighlightConfig highlightConfig) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected CalciteLogicalIndexScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext) {
        super(cluster, traitSet, hints, table, osIndex, schema, pushDownContext);
    }

    @Override
    protected AbstractCalciteIndexScan buildScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CalciteLogicalIndexScan copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CalciteLogicalIndexScan copyWithNewSchema(RelDataType schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CalciteLogicalIndexScan copyWithNewTraitSet(RelTraitSet traitSet) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(RelOptPlanner planner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractRelNode pushDownFilter(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build schema for the current scan. Schema is the combination of all index fields and nested
     * fields in index fields.
     *
     * @return All current outputs fields plus nested paths.
     */
    private List<String> buildSchema() {
        List<String> schema = new ArrayList<>(this.getRowType().getFieldNames());
        // Add nested paths to schema if it has
        List<String> nestedPaths = schema.stream().map(field -> Utils.resolveNestedPath(field, this.osIndex.getAllFieldTypes())).filter(Objects::nonNull).distinct().toList();
        schema.addAll(nestedPaths);
        return schema;
    }

    private static RexNode constructCondition(List<RexNode> conditions, RexBuilder rexBuilder) {
        return conditions.size() > 1 ? rexBuilder.makeCall(SqlStdOperatorTable.AND, conditions) : conditions.get(0);
    }

    public CalciteLogicalIndexScan pushDownCollapse(Project finalOutput, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * When pushing down a project, we need to create a new CalciteLogicalIndexScan with the updated
     * schema since we cannot override getRowType() which is defined to be final.
     */
    public CalciteLogicalIndexScan pushDownProject(List<Integer> selectedColumns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RelTraitSet reIndexCollations(List<Integer> selectedColumns) {
        RelTraitSet newTraitSet;
        RelCollation relCollation = getTraitSet().getCollation();
        if (!Objects.isNull(relCollation) && !relCollation.getFieldCollations().isEmpty()) {
            List<RelFieldCollation> newCollations = relCollation.getFieldCollations().stream().filter(collation -> selectedColumns.contains(collation.getFieldIndex())).map(collation -> collation.withFieldIndex(selectedColumns.indexOf(collation.getFieldIndex()))).collect(Collectors.toList());
            newTraitSet = getTraitSet().plus(RelCollations.of(newCollations));
        } else {
            newTraitSet = getTraitSet();
        }
        return newTraitSet;
    }

    public CalciteLogicalIndexScan pushDownSortAggregateMeasure(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public CalciteLogicalIndexScan pushDownRareTop(Project project, RareTopDigest digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractRelNode pushDownAggregate(Aggregate aggregate, @Nullable Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public AbstractRelNode pushDownLimit(LogicalSort sort, Integer limit, Integer offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
