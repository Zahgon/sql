/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.storage;

import java.io.IOException;
import java.util.Iterator;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONObject;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.prometheus.client.PrometheusClient;
import org.opensearch.sql.prometheus.request.PrometheusQueryRequest;
import org.opensearch.sql.prometheus.response.PrometheusResponse;
import org.opensearch.sql.prometheus.storage.model.PrometheusResponseFieldNames;
import org.opensearch.sql.storage.TableScanOperator;

/**
 * Prometheus metric scan operator.
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(onlyExplicitlyIncluded = true)
public class PrometheusMetricScan extends TableScanOperator {

    private final PrometheusClient prometheusClient;

    @EqualsAndHashCode.Include
    @Getter
    @Setter
    @ToString.Include
    private PrometheusQueryRequest request;

    private Iterator<ExprValue> iterator;

    @Setter
    private PrometheusResponseFieldNames prometheusResponseFieldNames;

    private static final Logger LOG = LogManager.getLogger();

    /**
     * Constructor.
     *
     * @param prometheusClient prometheusClient.
     */
    public PrometheusMetricScan(PrometheusClient prometheusClient) {
        this.prometheusClient = prometheusClient;
        this.request = new PrometheusQueryRequest();
        this.prometheusResponseFieldNames = new PrometheusResponseFieldNames();
    }

    @Override
    public void open() {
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
}
