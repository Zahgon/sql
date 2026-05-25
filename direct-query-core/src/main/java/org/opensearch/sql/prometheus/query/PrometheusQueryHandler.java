/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.query;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONObject;
import org.opensearch.sql.datasource.client.DataSourceClient;
import org.opensearch.sql.datasource.model.DataSourceType;
import org.opensearch.sql.datasource.query.QueryHandler;
import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryRequest;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesResponse;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesResponse;
import org.opensearch.sql.prometheus.client.PrometheusClient;
import org.opensearch.sql.prometheus.exception.PrometheusClientException;
import org.opensearch.sql.prometheus.model.MetricMetadata;
import org.opensearch.sql.prometheus.model.PrometheusOptions;
import org.opensearch.sql.prometheus.model.PrometheusQueryType;

/*
 * @opensearch.experimental
 */
public class PrometheusQueryHandler implements QueryHandler<PrometheusClient> {

    private static final Logger LOG = LogManager.getLogger(PrometheusQueryHandler.class);

    @Override
    public DataSourceType getSupportedDataSourceType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean canHandle(DataSourceClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Class<PrometheusClient> getClientClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String executeQuery(PrometheusClient client, ExecuteDirectQueryRequest request) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String createErrorJson(String message) {
        return new JSONObject().put("error", message).toString();
    }

    @Override
    public GetDirectQueryResourcesResponse<?> getResources(PrometheusClient client, GetDirectQueryResourcesRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WriteDirectQueryResourcesResponse<?> writeResources(PrometheusClient client, WriteDirectQueryResourcesRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private WriteDirectQueryResourcesResponse<?> deleteRules(PrometheusClient client, WriteDirectQueryResourcesRequest request) throws IOException {
        String result;
        if (request.getGroupName() != null && !request.getGroupName().isEmpty()) {
            result = client.deleteRuleGroup(request.getResourceName(), request.getGroupName());
        } else {
            result = client.deleteRuleNamespace(request.getResourceName());
        }
        return WriteDirectQueryResourcesResponse.withStringList(List.of(result));
    }
}
