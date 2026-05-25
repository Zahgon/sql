/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import java.util.Iterator;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.planner.PlanNode;
import org.opensearch.sql.storage.split.Split;

/**
 * Physical plan.
 */
public abstract class PhysicalPlan implements PlanNode<PhysicalPlan>, Iterator<ExprValue>, AutoCloseable {

    /**
     * Accept the {@link PhysicalPlanNodeVisitor}.
     *
     * @param visitor visitor.
     * @param context visitor context.
     * @param <R> returned object type.
     * @param <C> context type.
     * @return returned object.
     */
    public abstract <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context);

    public void open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void add(Split split) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ExecutionEngine.Schema schema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
