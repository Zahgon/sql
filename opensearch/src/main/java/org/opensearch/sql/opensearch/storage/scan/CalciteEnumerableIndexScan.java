/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import java.util.List;
import org.apache.calcite.adapter.enumerable.EnumerableRel;
import org.apache.calcite.adapter.enumerable.EnumerableRelImplementor;
import org.apache.calcite.adapter.enumerable.PhysType;
import org.apache.calcite.adapter.enumerable.PhysTypeImpl;
import org.apache.calcite.linq4j.AbstractEnumerable;
import org.apache.calcite.linq4j.Enumerable;
import org.apache.calcite.linq4j.Enumerator;
import org.apache.calcite.linq4j.tree.Blocks;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelOptRule;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.hint.RelHint;
import org.apache.calcite.rel.rules.CoreRules;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.calcite.plan.Scannable;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRules;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownContext;
import org.opensearch.sql.opensearch.util.OpenSearchRelOptUtil;

/**
 * The physical relational operator representing a scan of an OpenSearchIndex type.
 */
public class CalciteEnumerableIndexScan extends AbstractCalciteIndexScan implements Scannable, EnumerableRel {

    private static final Logger LOG = LogManager.getLogger(CalciteEnumerableIndexScan.class);

    /**
     * Creates an CalciteOpenSearchIndexScan.
     *
     * @param cluster Cluster
     * @param table Table
     * @param osIndex OpenSearch index
     */
    public CalciteEnumerableIndexScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext) {
        super(cluster, traitSet, hints, table, osIndex, schema, pushDownContext);
    }

    @Override
    protected AbstractCalciteIndexScan buildScan(RelOptCluster cluster, RelTraitSet traitSet, List<RelHint> hints, RelOptTable table, OpenSearchIndex osIndex, RelDataType schema, PushDownContext pushDownContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AbstractCalciteIndexScan copy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(RelOptPlanner planner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result implement(EnumerableRelImplementor implementor, Prefer pref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This Enumerator may be iterated for multiple times, so we need to create opensearch request for
     * each time to avoid reusing source builder. That's because the source builder has stats like PIT
     * or SearchAfter recorded during previous search.
     */
    @Override
    public Enumerable<@Nullable Object> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
