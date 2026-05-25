/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.storage.TableScanOperator;

/**
 * A plan node which blocks issuing a request in {@link #open} and getting results in {@link
 * #hasNext}, but doesn't block releasing resources in {@link #close}. Designed to be on top of the
 * deserialized tree.
 */
@RequiredArgsConstructor
public class CursorCloseOperator extends PhysicalPlan {

    // Entire deserialized from cursor plan tree
    private final PhysicalPlan input;

    @Override
    public <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PhysicalPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Provides an empty schema, because this plan node is always located on the top of the tree.
     */
    @Override
    public ExecutionEngine.Schema schema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Force cleanup of server-side resources. When a cursor is explicitly closed, any underlying
     * table scan must release its resources (e.g. PIT) unconditionally, even if pagination is not
     * complete.
     */
    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void forceCloseChildren(PhysicalPlan node) {
        if (node instanceof TableScanOperator scan) {
            scan.forceClose();
        } else {
            node.getChild().forEach(this::forceCloseChildren);
        }
    }
}
