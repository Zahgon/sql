/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.logical.node;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.legacy.domain.Field;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.logical.LogicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.physical.estimation.Cost;

/**
 * Projection expression
 */
public class Project<T> implements LogicalOperator, PhysicalOperator<T> {

    private static final Logger LOG = LogManager.getLogger();

    private final PlanNode next;

    /**
     * All columns being projected in SELECT in each table
     */
    private final Multimap<String, Field> tableAliasColumns;

    /**
     * All columns full name (tableAlias.colName) to alias mapping
     */
    private final Map<String, String> fullNameAlias;

    @SuppressWarnings("unchecked")
    public Project(PlanNode next) {
        this(next, HashMultimap.create());
    }

    @SuppressWarnings("unchecked")
    public Project(PlanNode next, Multimap<String, Field> tableAliasToColumns) {
        this.next = next;
        this.tableAliasColumns = tableAliasToColumns;
        this.fullNameAlias = fullNameAndAlias();
    }

    @Override
    public boolean isNoOp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U> PhysicalOperator[] toPhysical(Map<LogicalOperator, PhysicalOperator<U>> optimalOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cost estimate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Row<T> next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void project(String tableAlias, Collection<Field> columns) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void projectAll(String tableAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void forEach(BiConsumer<String, Collection<Field>> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushDown(String tableAlias, Project<?> pushedDownProj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return mapping from column full name ("e.age") and alias ("a" in "SELECT e.age AS a")
     */
    private Map<String, String> fullNameAndAlias() {
        Map<String, String> fullNamesAlias = new HashMap<>();
        forEach((tableAlias, fields) -> {
            for (Field field : fields) {
                fullNamesAlias.put(tableAlias + "." + field.getName(), field.getAlias());
            }
        });
        return fullNamesAlias;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
