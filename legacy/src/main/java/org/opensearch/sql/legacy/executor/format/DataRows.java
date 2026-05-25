/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.format;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class DataRows implements Iterable<DataRows.Row> {

    private final long size;

    private final long totalHits;

    private final List<Row> rows;

    public DataRows(long size, long totalHits, List<Row> rows) {
        this.size = size;
        this.totalHits = totalHits;
        this.rows = rows;
    }

    public DataRows(List<Row> rows) {
        this.size = rows.size();
        this.totalHits = rows.size();
        this.rows = rows;
    }

    public long getSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTotalHits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Iterator method for DataRows
    @Override
    public Iterator<Row> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Inner class for Row object
    public static class Row {

        private final Map<String, Object> data;

        public Row(Map<String, Object> data) {
            this.data = data;
        }

        public Map<String, Object> getContents() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean hasField(String field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getData(String field) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Object getDataOrDefault(String field, Object defaultValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
