/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.logical;

import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.core.PlanNode.Visitor;
import org.opensearch.sql.legacy.query.planner.logical.node.Filter;
import org.opensearch.sql.legacy.query.planner.logical.node.Group;
import org.opensearch.sql.legacy.query.planner.logical.node.Join;
import org.opensearch.sql.legacy.query.planner.logical.node.Project;
import org.opensearch.sql.legacy.query.planner.logical.node.Sort;
import org.opensearch.sql.legacy.query.planner.logical.node.TableScan;
import org.opensearch.sql.legacy.query.planner.logical.node.Top;

/**
 * Transformation rule for logical plan tree optimization implemented by standard Visitor pattern.
 */
public interface LogicalPlanVisitor extends Visitor {

    @Override
    default boolean visit(PlanNode op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void endVisit(PlanNode op) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Project project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Filter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Join join) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Join join) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Group group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Group group) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(TableScan scan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(TableScan scan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Top top) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Top top) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean visit(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisit(Sort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
