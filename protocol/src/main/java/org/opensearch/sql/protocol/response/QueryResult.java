/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.protocol.response;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import lombok.Getter;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.executor.ExecutionEngine.Schema.Column;
import org.opensearch.sql.executor.pagination.Cursor;
import org.opensearch.sql.lang.LangSpec;

/**
 * Query response that encapsulates query results and isolate {@link ExprValue} related from
 * formatter implementation.
 */
public class QueryResult implements Iterable<Object[]> {

    @Getter
    private final ExecutionEngine.Schema schema;

    /**
     * Results which are collection of expression.
     */
    private final Collection<ExprValue> exprValues;

    @Getter
    private final Cursor cursor;

    private final LangSpec langSpec;

    public QueryResult(ExecutionEngine.Schema schema, Collection<ExprValue> exprValues) {
        this(schema, exprValues, Cursor.None, LangSpec.SQL_SPEC);
    }

    public QueryResult(ExecutionEngine.Schema schema, Collection<ExprValue> exprValues, Cursor cursor) {
        this(schema, exprValues, cursor, LangSpec.SQL_SPEC);
    }

    public QueryResult(ExecutionEngine.Schema schema, Collection<ExprValue> exprValues, Cursor cursor, LangSpec langSpec) {
        this.schema = schema;
        this.exprValues = exprValues;
        this.cursor = cursor;
        this.langSpec = langSpec;
    }

    /**
     * size of results.
     *
     * @return size of results
     */
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse column name from results.
     *
     * @return mapping from column names to its expression type. note that column name could be
     *     original name or its alias if any.
     */
    public Map<String, String> columnNameTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Object[]> iterator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getColumnName(Column column) {
        return (column.getAlias() != null) ? column.getAlias() : column.getName();
    }
}
