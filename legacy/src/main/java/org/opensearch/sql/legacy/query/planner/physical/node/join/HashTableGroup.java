/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.join;

import static org.opensearch.sql.legacy.query.planner.logical.node.Join.JoinCondition;
import com.google.common.collect.Sets;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.opensearch.sql.legacy.query.planner.physical.Row;

/**
 * Hash table group with each hash table per AND join condition.
 */
public class HashTableGroup<T> implements HashTable<T> {

    private final HashTable<T>[] hashTables;

    /**
     * Number of rows stored in the hash table (in other words, = block size)
     */
    private int numOfRows = 0;

    @SuppressWarnings("unchecked")
    public HashTableGroup(JoinCondition condition) {
        int groupSize = condition.groupSize();
        if (groupSize == 0) {
            // Create one hash table (degraded to list) for Cross Join
            hashTables = new HashTable[] { new ListHashTable() };
        } else {
            hashTables = new HashTable[groupSize];
            for (int i = 0; i < groupSize; i++) {
                hashTables[i] = new DefaultHashTable<>(condition.leftColumnNames(i), condition.rightColumnNames(i));
            }
        }
    }

    @Override
    public void add(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Collection<Row<T>> match(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public Map<String, Collection<Object>>[] rightFieldWithLeftValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
