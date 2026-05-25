/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rel;

import static org.opensearch.sql.calcite.plan.rule.PPLDedupConvertRule.DEDUP_CONVERT_RULE;
import java.util.List;
import javax.annotation.Nullable;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rex.RexNode;

public class LogicalDedup extends Dedup {

    protected LogicalDedup(RelOptCluster cluster, RelTraitSet traitSet, RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive, @Nullable RelCollation inputCollation, @Nullable List<String> inputCollationFieldNames) {
        super(cluster, traitSet, input, dedupeFields, allowedDuplication, keepEmpty, consecutive, inputCollation, inputCollationFieldNames);
    }

    @Override
    public Dedup copy(RelTraitSet traitSet, RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive, @Nullable RelCollation inputCollation, @Nullable List<String> inputCollationFieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalDedup create(RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LogicalDedup create(RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive, @Nullable RelCollation inputCollation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(RelOptPlanner planner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
