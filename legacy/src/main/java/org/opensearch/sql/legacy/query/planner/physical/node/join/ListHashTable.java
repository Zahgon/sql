/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.join;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opensearch.sql.legacy.query.planner.physical.Row;

/**
 * List implementation to avoid normal hash table degrading into linked list.
 */
public class ListHashTable<T> implements HashTable<T> {

    private final List<Row<T>> rows = new ArrayList<>();

    @Override
    public void add(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<Row<T>> match(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Map<String, Collection<Object>>[] rightFieldWithLeftValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
