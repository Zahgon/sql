/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.physical;

import org.apache.calcite.adapter.enumerable.EnumerableConvention;
import org.apache.calcite.adapter.enumerable.EnumerableLimitSort;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptCost;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.metadata.RelMetadataQuery;
import org.apache.calcite.rex.RexNode;

/**
 * The different between this and {@link EnumerableLimitSort} is the cost.
 */
public class CalciteEnumerableTopK extends EnumerableLimitSort {

    public CalciteEnumerableTopK(RelOptCluster cluster, RelTraitSet traitSet, RelNode input, RelCollation collation, RexNode offset, RexNode fetch) {
        super(cluster, traitSet, input, collation, offset, fetch);
    }

    @Override
    public RelOptCost computeSelfCost(RelOptPlanner planner, RelMetadataQuery mq) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CalciteEnumerableTopK copy(RelTraitSet traitSet, RelNode newInput, RelCollation newCollation, RexNode offset, RexNode fetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CalciteEnumerableTopK create(RelNode input, RelCollation collation, RexNode offset, RexNode fetch) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
