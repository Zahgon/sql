/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.rel.RelNode;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.logical.LogicalPlanNodeVisitor;
import org.opensearch.sql.planner.logical.LogicalRelation;
import org.opensearch.sql.planner.optimizer.LogicalPlanOptimizer;
import org.opensearch.sql.planner.physical.PhysicalPlan;
import org.opensearch.sql.storage.Table;
import org.opensearch.sql.storage.read.TableScanBuilder;

/**
 * Planner that plans and chooses the optimal physical plan.
 */
@RequiredArgsConstructor
public class Planner {

    private final LogicalPlanOptimizer logicalOptimizer;

    /**
     * Generate optimal physical plan for logical plan. If no table involved, translate logical plan
     * to physical by default implementor.<br>
     * TODO: for now just delegate entire logical plan to storage engine.
     *
     * @param plan logical plan
     * @return optimal physical plan
     */
    public PhysicalPlan plan(LogicalPlan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Walk the optimized plan and invoke {@link TableScanBuilder#validatePlan(LogicalPlan)} on every
     * scan builder, passing the fully optimized root so scan builders can inspect their ancestors.
     */
    private void validateScanBuilders(LogicalPlan optimized) {
        optimized.accept(new LogicalPlanNodeVisitor<Void, Object>() {

            @Override
            public Void visitNode(LogicalPlan node, Object context) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Void visitTableScanBuilder(TableScanBuilder node, Object context) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, null);
    }

    private Table findTable(LogicalPlan plan) {
        return plan.accept(new LogicalPlanNodeVisitor<Table, Object>() {

            @Override
            public Table visitNode(LogicalPlan node, Object context) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public Table visitRelation(LogicalRelation node, Object context) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }, null);
    }

    private LogicalPlan optimize(LogicalPlan plan) {
        return logicalOptimizer.optimize(plan);
    }

    public RelNode customOptimize(RelNode plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
