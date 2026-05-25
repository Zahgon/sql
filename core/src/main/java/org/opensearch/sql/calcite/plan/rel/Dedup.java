/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan.rel;

import java.util.List;
import javax.annotation.Nullable;
import lombok.Getter;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.RelWriter;
import org.apache.calcite.rel.SingleRel;
import org.apache.calcite.rex.RexNode;
import org.opensearch.sql.exception.CalciteUnsupportedException;

/**
 * Relational expression representing a dedup command.
 */
@Getter
public abstract class Dedup extends SingleRel {

    final List<RexNode> dedupeFields;

    final Integer allowedDuplication;

    final Boolean keepEmpty;

    final Boolean consecutive;

    @Nullable
    final RelCollation inputCollation;

    /**
     * Field names of the row type that {@link #inputCollation} was captured against. Used as a
     * name-based anchor so callers can resolve the collation's stale indices after a planner rule has
     * narrowed or replaced the dedup's input (typically a scan absorbing a narrowing project).
     *
     * <p>Renames are handled by Calcite's own {@code Project.getMapping} propagation when a {@code
     * Project} sits between dedup's old and new input — see {@code Dedup.copy}. This name list is
     * only the fallback for cases where the replacement is not a {@code Project} (e.g. a scan that
     * swaps in a narrower row type without a {@code Project} RelNode). Scans don't rename, so name
     * equality is a stable identifier for that specific fallback.
     *
     * <p>{@code null} iff {@link #inputCollation} is {@code null}.
     */
    @Nullable
    final List<String> inputCollationFieldNames;

    protected Dedup(RelOptCluster cluster, RelTraitSet traitSet, RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive, @Nullable RelCollation inputCollation, @Nullable List<String> inputCollationFieldNames) {
        super(cluster, traitSet, input);
        if (allowedDuplication <= 0) {
            throw new IllegalArgumentException("Number of duplicate events must be greater than 0");
        }
        if (consecutive) {
            throw new CalciteUnsupportedException("Consecutive deduplication is unsupported in Calcite");
        }
        this.dedupeFields = dedupeFields;
        this.allowedDuplication = allowedDuplication;
        this.keepEmpty = keepEmpty;
        this.consecutive = consecutive;
        this.inputCollation = inputCollation;
        this.inputCollationFieldNames = inputCollationFieldNames;
    }

    @Override
    public final RelNode copy(RelTraitSet traitSet, List<RelNode> inputs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Dedup copy(RelTraitSet traitSet, RelNode input, List<RexNode> dedupeFields, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive, @Nullable RelCollation inputCollation, @Nullable List<String> inputCollationFieldNames);

    public Dedup copy(RelNode input, List<RexNode> dedupeFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelWriter explainTerms(RelWriter pw) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void register(RelOptPlanner planner) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
