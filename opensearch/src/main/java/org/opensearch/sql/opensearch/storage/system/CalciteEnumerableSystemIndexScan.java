/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.system;

import java.util.List;
import org.apache.calcite.adapter.enumerable.EnumerableConvention;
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
import org.apache.calcite.plan.DeriveMode;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.hint.RelHint;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.util.Pair;
import org.checkerframework.checker.nullness.qual.Nullable;

/**
 * The physical relational operator representing a scan of an OpenSearchSystemIndex type.
 */
public class CalciteEnumerableSystemIndexScan extends AbstractCalciteSystemIndexScan implements EnumerableRel {

    public CalciteEnumerableSystemIndexScan(RelOptCluster cluster, List<RelHint> hints, RelOptTable table, OpenSearchSystemIndex sysIndex, RelDataType schema) {
        super(cluster, cluster.traitSetOf(EnumerableConvention.INSTANCE), hints, table, sysIndex, schema);
    }

    @Override
    @Nullable
    public Pair<RelTraitSet, List<RelTraitSet>> passThroughTraits(RelTraitSet required) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Pair<RelTraitSet, List<RelTraitSet>> deriveTraits(RelTraitSet childTraits, int childId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DeriveMode getDeriveMode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Result implement(EnumerableRelImplementor implementor, Prefer pref) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Enumerable<@Nullable Object> scan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> getFieldPath() {
        return getRowType().getFieldNames().stream().toList();
    }
}
