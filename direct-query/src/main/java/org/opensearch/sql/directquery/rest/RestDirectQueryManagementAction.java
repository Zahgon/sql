/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.rest;

import static org.opensearch.core.rest.RestStatus.BAD_REQUEST;
import static org.opensearch.core.rest.RestStatus.INTERNAL_SERVER_ERROR;
import static org.opensearch.rest.RestRequest.Method.POST;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.OpenSearchException;
import org.opensearch.common.annotation.ExperimentalApi;
import org.opensearch.core.action.ActionListener;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.rest.BaseRestHandler;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestChannel;
import org.opensearch.rest.RestRequest;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.client.exceptions.DataSourceClientException;
import org.opensearch.sql.datasources.exceptions.ErrorMessage;
import org.opensearch.sql.datasources.utils.Scheduler;
import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryRequest;
import org.opensearch.sql.directquery.transport.TransportExecuteDirectQueryRequestAction;
import org.opensearch.sql.directquery.transport.format.DirectQueryRequestConverter;
import org.opensearch.sql.directquery.transport.model.ExecuteDirectQueryActionRequest;
import org.opensearch.sql.directquery.transport.model.ExecuteDirectQueryActionResponse;
import org.opensearch.sql.directquery.validator.DirectQueryRequestValidator;
import org.opensearch.sql.opensearch.setting.OpenSearchSettings;
import org.opensearch.sql.opensearch.util.RestRequestUtil;
import org.opensearch.sql.protocol.response.format.JsonResponseFormatter;
import org.opensearch.transport.client.node.NodeClient;

/*
 * @opensearch.experimental
 */
@ExperimentalApi
@RequiredArgsConstructor
public class RestDirectQueryManagementAction extends BaseRestHandler {

    public static final String DIRECT_QUERY_ACTIONS = "direct_query_actions";

    public static final String BASE_DIRECT_QUERY_ACTION_URL = "/_plugins/_directquery/_query/{dataSources}";

    private static final Logger LOG = LogManager.getLogger(RestDirectQueryManagementAction.class);

    private final OpenSearchSettings settings;

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Route> routes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RestChannelConsumer prepareRequest(RestRequest restRequest, NodeClient nodeClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RestChannelConsumer executeDirectQueryRequest(RestRequest restRequest, NodeClient nodeClient, String dataSources) {
        return restChannel -> {
            try {
                ExecuteDirectQueryRequest directQueryRequest = DirectQueryRequestConverter.fromXContentParser(restRequest.contentParser());
                // If the datasource is not specified in the payload, use the path parameter
                if (directQueryRequest.getDataSources() == null) {
                    directQueryRequest.setDataSources(dataSources);
                }
                // Generate a session ID if one is not provided in the request
                if (directQueryRequest.getSessionId() == null) {
                    directQueryRequest.setSessionId(java.util.UUID.randomUUID().toString());
                }
                // Validate request using the dedicated validator
                DirectQueryRequestValidator.validateRequest(directQueryRequest);
                Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportExecuteDirectQueryRequestAction.ACTION_TYPE, new ExecuteDirectQueryActionRequest(directQueryRequest), new ActionListener<>() {

                    @Override
                    public void onResponse(ExecuteDirectQueryActionResponse response) {
                        throw new UnsupportedOperationException("STUB: not implemented");
                    }

                    @Override
                    public void onFailure(Exception e) {
                        throw new UnsupportedOperationException("STUB: not implemented");
                    }
                }));
            } catch (Exception e) {
                handleException(e, restChannel, restRequest.method());
            }
        };
    }

    /**
     * Format the direct query response using JsonResponseFormatter
     */
    private String formatDirectQueryResponse(ExecuteDirectQueryActionResponse response) {
        try {
            // Create a formatter that converts the response to a pretty JSON format
            return new JsonResponseFormatter<ExecuteDirectQueryActionResponse>(JsonResponseFormatter.Style.PRETTY) {

                @Override
                protected Object buildJsonObject(ExecuteDirectQueryActionResponse response) {
                    throw new UnsupportedOperationException("STUB: not implemented");
                }
            }.format(response);
        } catch (Exception e) {
            LOG.error("Error formatting direct query response", e);
            return "{\"error\": \"" + e.getMessage() + "\"}";
        }
    }

    /**
     * Simple class to represent the formatted response
     */
    @Getter
    private static class DirectQueryResult {

        private final String queryId;

        private final Map<String, Object> results;

        private final String sessionId;

        public DirectQueryResult(String queryId, Map<String, ?> results, String sessionId) {
            this.queryId = queryId;
            this.results = (Map<String, Object>) results;
            this.sessionId = sessionId;
        }
    }

    private void handleException(Exception e, RestChannel restChannel, RestRequest.Method requestMethod) {
        if (e instanceof OpenSearchException) {
            OpenSearchException exception = (OpenSearchException) e;
            reportError(restChannel, exception, exception.status());
        } else {
            LOG.error("Error happened during request handling", e);
            if (isClientError(e)) {
                reportError(restChannel, e, BAD_REQUEST);
            } else {
                reportError(restChannel, e, INTERNAL_SERVER_ERROR);
            }
        }
    }

    private void reportError(final RestChannel channel, final Exception e, final RestStatus status) {
        channel.sendResponse(new BytesRestResponse(status, new ErrorMessage(e, status.getStatus()).toString()));
    }

    private static boolean isClientError(Exception e) {
        return e instanceof IllegalArgumentException || e instanceof IllegalStateException || e instanceof DataSourceClientException || e instanceof IllegalAccessException;
    }

    private boolean dataSourcesEnabled() {
        return settings.getSettingValue(Settings.Key.DATASOURCES_ENABLED);
    }

    private RestChannelConsumer dataSourcesDisabledError(RestRequest request) {
        RestRequestUtil.consumeAllRequestParameters(request);
        return channel -> {
            reportError(channel, new IllegalAccessException(String.format("%s setting is false", Settings.Key.DATASOURCES_ENABLED.getKeyValue())), BAD_REQUEST);
        };
    }
}
