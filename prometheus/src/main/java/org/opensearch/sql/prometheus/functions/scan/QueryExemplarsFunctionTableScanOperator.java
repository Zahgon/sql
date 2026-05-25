/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.functions.scan;

import java.io.IOException;
import java.util.Locale;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.prometheus.client.PrometheusClient;
import org.opensearch.sql.prometheus.functions.response.QueryExemplarsFunctionResponseHandle;
import org.opensearch.sql.prometheus.request.PrometheusQueryExemplarsRequest;
import org.opensearch.sql.storage.TableScanOperator;

/**
 * This class is for QueryExemplars function {@link TableScanOperator}. This takes care of getting
 * exemplar data from prometheus by making {@link PrometheusQueryExemplarsRequest}.
 */
@RequiredArgsConstructor
public class QueryExemplarsFunctionTableScanOperator extends TableScanOperator {

    private final PrometheusClient prometheusClient;

    @Getter
    private final PrometheusQueryExemplarsRequest request;

    private QueryExemplarsFunctionResponseHandle queryExemplarsFunctionResponseHandle;

    private static final Logger LOG = LogManager.getLogger();

    @Override
    public void open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExecutionEngine.Schema schema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
