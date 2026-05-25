/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.join;

import static java.util.Collections.emptyList;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.physical.Row.RowKey;

/**
 * Hash table implementation. In the case of no join condition, hash table degrades to linked list
 * with all rows in block paired to RowKey.NULL
 *
 * @param <T> Row data type
 */
public class DefaultHashTable<T> implements HashTable<T> {

    private static final Logger LOG = LogManager.getLogger();

    /**
     * Hash table implementation
     */
    private final Multimap<RowKey, Row<T>> table = ArrayListMultimap.create();

    /**
     * Left join conditions to generate key to build hash table by left rows from block
     */
    private final String[] leftJoinFields;

    /**
     * Right join conditions to generate key to probe hash table by right rows
     */
    private final String[] rightJoinFields;

    public DefaultHashTable(String[] leftJoinFields, String[] rightJoinFields) {
        this.leftJoinFields = leftJoinFields;
        this.rightJoinFields = rightJoinFields;
    }

    /**
     * Add row in block to hash table by left conditions in ON. For the duplicate key, append them to
     * the list in value (MultiMap)
     */
    @Override
    public void add(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Probe hash table to match right rows by values of right conditions
     */
    @Override
    public Collection<Row<T>> match(Row<T> row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Right joined field name with according column value list to push down
     */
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

    private Object lowercaseIfStr(Object key) {
        return key instanceof String ? ((String) key).toLowerCase() : key;
    }
}
