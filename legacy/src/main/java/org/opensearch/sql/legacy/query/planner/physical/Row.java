/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/**
 * Abstraction for access methods of data object, ex. SearchHit.
 *
 * @param <T> data object underlying
 */
public interface Row<T> {

    Row NULL = null;

    /**
     * Generate key to represent identity of the row.
     *
     * @param colNames column names as keys
     * @return row key
     */
    RowKey key(String[] colNames);

    /**
     * Combine current row and another row together to generate a new combined row.
     *
     * @param otherRow another row
     * @return combined row
     */
    Row<T> combine(Row<T> otherRow);

    /**
     * Retain columns specified and rename to alias if any.
     *
     * @param colNameAlias column names to alias mapping
     */
    void retain(Map<String, String> colNameAlias);

    /**
     * @return raw data of row wrapped inside
     */
    T data();

    /**
     * Key that help Row be sorted or hashed.
     */
    class RowKey implements Comparable<RowKey> {

        /**
         * Represent null key if any joined column value is NULL
         */
        public static final RowKey NULL = null;

        /**
         * Values of row key
         */
        private final Object[] keys;

        /**
         * Cached hash code since this class is intended to be used by hash table
         */
        private final int hashCode;

        public RowKey(Object... keys) {
            this.keys = keys;
            this.hashCode = Objects.hash(keys);
        }

        public Object[] keys() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("unchecked")
        @Override
        public int compareTo(RowKey other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
