/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.format;

import static java.util.Collections.unmodifiableList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.domain.IndexStatement;

public class Schema implements Iterable<Schema.Column> {

    private String indexName;

    private List<Column> columns;

    private static final Set<String> types;

    static {
        types = getTypes();
    }

    public Schema(String indexName, List<Column> columns) {
        this.indexName = indexName;
        this.columns = columns;
    }

    public Schema(IndexStatement statement, List<Column> columns) {
        this.indexName = statement.getIndexPattern();
        this.columns = columns;
    }

    public Schema(List<Column> columns) {
        this.columns = columns;
    }

    public String getIndexName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getHeaders() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Column> getColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Set<String> getTypes() {
        HashSet<String> types = new HashSet<>();
        for (Type type : Type.values()) {
            types.add(type.name());
        }
        return types;
    }

    // A method for efficiently checking if a Type exists
    public static boolean hasType(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Iterator method for Schema
    @Override
    public Iterator<Column> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Only core OpenSearch datatypes currently supported
    public enum Type {

        TEXT,
        KEYWORD,
        // String types
        IP,
        LONG,
        INTEGER,
        SHORT,
        BYTE,
        DOUBLE,
        FLOAT,
        HALF_FLOAT,
        // Numeric types
        SCALED_FLOAT,
        // Date types
        DATE,
        // Boolean types
        BOOLEAN,
        // Binary types
        BINARY,
        OBJECT,
        NESTED,
        INTEGER_RANGE,
        FLOAT_RANGE,
        LONG_RANGE,
        DOUBLE_RANGE,
        // Range types
        DATE_RANGE;

        public String nameLowerCase() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    // Inner class for Column object
    public static class Column {

        private final String name;

        private final String alias;

        private final Type type;

        private final boolean identifiedByAlias;

        public Column(String name, String alias, Type type, boolean identifiedByAlias) {
            this.name = name;
            this.alias = alias;
            this.type = type;
            this.identifiedByAlias = identifiedByAlias;
        }

        public Column(String name, String alias, Type type) {
            this(name, alias, type, false);
        }

        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /*
     * Some query types (like JOIN) label the data in SearchHit using alias instead of field name if it's given.
     *
     * This method returns the alias as the identifier if the identifiedByAlias flag is set for such cases so that
     * the correct identifier is used to access related data in DataRows.
     */
        public String getIdentifier() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Type getEnumType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
