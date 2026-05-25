/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.system;

import java.util.Iterator;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.apache.calcite.linq4j.Enumerator;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.exception.NonFallbackCalciteException;
import org.opensearch.sql.monitor.ResourceMonitor;
import org.opensearch.sql.opensearch.request.system.OpenSearchSystemRequest;

/**
 * Supports a simple iteration over a collection for OpenSearch system index
 */
public class OpenSearchSystemIndexEnumerator implements Enumerator<Object> {

    /**
     * How many moveNext() calls to perform resource check once.
     */
    private static final long NUMBER_OF_NEXT_CALL_TO_CHECK = 1000;

    private final List<String> fields;

    @EqualsAndHashCode.Include
    @ToString.Include
    private final OpenSearchSystemRequest request;

    private Iterator<ExprValue> iterator;

    private ExprValue current;

    /**
     * Number of rows returned.
     */
    private Integer queryCount;

    /**
     * ResourceMonitor.
     */
    private final ResourceMonitor monitor;

    public OpenSearchSystemIndexEnumerator(List<String> fields, OpenSearchSystemRequest request, ResourceMonitor monitor) {
        this.fields = fields;
        this.request = request;
        this.monitor = monitor;
        this.queryCount = 0;
        this.current = null;
        if (!this.monitor.isHealthy()) {
            throw new NonFallbackCalciteException("insufficient resources to run the query, quit.");
        }
        this.iterator = request.search().iterator();
    }

    @Override
    public Object current() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean moveNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
