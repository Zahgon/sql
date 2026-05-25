/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.rest.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import org.opensearch.sql.directquery.model.DataSourceOptions;
import org.opensearch.sql.prometheus.model.PrometheusOptions;
import org.opensearch.sql.spark.rest.model.LangType;

/*
 * @opensearch.experimental
 */
@Data
@NoArgsConstructor
public class ExecuteDirectQueryRequest {

    // Required fields
    // Required: From URI path parameter or request body
    private String dataSources;

    // Required: String for Prometheus
    private String query;

    // Required: SQL, PPL, or PROMQL
    @Setter
    private LangType language;

    // Required: API version
    private String sourceVersion;

    // Optional fields
    // Optional: limit for Prometheus
    private Integer maxResults;

    // Optional: number of seconds
    private Integer timeout;

    // Optional: Source specific arguments
    private DataSourceOptions options;

    // For session management
    private String sessionId;

    /**
     * Helper method to get PrometheusOptions. If options is already PrometheusOptions, returns it.
     * Otherwise, returns a new empty PrometheusOptions.
     *
     * @return PrometheusOptions object
     */
    @NonNull
    public PrometheusOptions getPrometheusOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Set Prometheus options.
     *
     * @param prometheusOptions The Prometheus options
     */
    public void setPrometheusOptions(PrometheusOptions prometheusOptions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
