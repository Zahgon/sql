/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.rest;

import static org.opensearch.core.rest.RestStatus.BAD_REQUEST;
import static org.opensearch.core.rest.RestStatus.INTERNAL_SERVER_ERROR;
import static org.opensearch.core.rest.RestStatus.TOO_MANY_REQUESTS;
import static org.opensearch.rest.RestRequest.Method.DELETE;
import static org.opensearch.rest.RestRequest.Method.GET;
import static org.opensearch.rest.RestRequest.Method.POST;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.OpenSearchException;
import org.opensearch.core.action.ActionListener;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.rest.BaseRestHandler;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestChannel;
import org.opensearch.rest.RestRequest;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasources.exceptions.DataSourceClientException;
import org.opensearch.sql.datasources.exceptions.ErrorMessage;
import org.opensearch.sql.datasources.utils.Scheduler;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.utils.MetricUtils;
import org.opensearch.sql.opensearch.setting.OpenSearchSettings;
import org.opensearch.sql.opensearch.util.RestRequestUtil;
import org.opensearch.sql.spark.asyncquery.exceptions.AsyncQueryNotFoundException;
import org.opensearch.sql.spark.leasemanager.ConcurrencyLimitExceededException;
import org.opensearch.sql.spark.rest.model.CreateAsyncQueryRequest;
import org.opensearch.sql.spark.transport.TransportCancelAsyncQueryRequestAction;
import org.opensearch.sql.spark.transport.TransportCreateAsyncQueryRequestAction;
import org.opensearch.sql.spark.transport.TransportGetAsyncQueryResultAction;
import org.opensearch.sql.spark.transport.format.CreateAsyncQueryRequestConverter;
import org.opensearch.sql.spark.transport.model.CancelAsyncQueryActionRequest;
import org.opensearch.sql.spark.transport.model.CancelAsyncQueryActionResponse;
import org.opensearch.sql.spark.transport.model.CreateAsyncQueryActionRequest;
import org.opensearch.sql.spark.transport.model.CreateAsyncQueryActionResponse;
import org.opensearch.sql.spark.transport.model.GetAsyncQueryResultActionRequest;
import org.opensearch.sql.spark.transport.model.GetAsyncQueryResultActionResponse;
import org.opensearch.transport.client.node.NodeClient;

@RequiredArgsConstructor
public class RestAsyncQueryManagementAction extends BaseRestHandler {

    public static final String ASYNC_QUERY_ACTIONS = "async_query_actions";

    public static final String BASE_ASYNC_QUERY_ACTION_URL = "/_plugins/_async_query";

    private static final Logger LOG = LogManager.getLogger(RestAsyncQueryManagementAction.class);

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
    protected RestChannelConsumer prepareRequest(RestRequest restRequest, NodeClient nodeClient) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RestChannelConsumer executePostRequest(RestRequest restRequest, NodeClient nodeClient) {
        return restChannel -> {
            try {
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CREATE_API_REQUEST_COUNT);
                CreateAsyncQueryRequest submitJobRequest = CreateAsyncQueryRequestConverter.fromXContentParser(restRequest.contentParser());
                Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportCreateAsyncQueryRequestAction.ACTION_TYPE, new CreateAsyncQueryActionRequest(submitJobRequest), new ActionListener<>() {

                    @Override
                    public void onResponse(CreateAsyncQueryActionResponse createAsyncQueryActionResponse) {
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

    private RestChannelConsumer executeGetAsyncQueryResultRequest(RestRequest restRequest, NodeClient nodeClient) {
        MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_GET_API_REQUEST_COUNT);
        String queryId = restRequest.param("queryId");
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportGetAsyncQueryResultAction.ACTION_TYPE, new GetAsyncQueryResultActionRequest(queryId), new ActionListener<>() {

            @Override
            public void onResponse(GetAsyncQueryResultActionResponse getAsyncQueryResultActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private void handleException(Exception e, RestChannel restChannel, RestRequest.Method requestMethod) {
        if (e instanceof OpenSearchException) {
            OpenSearchException exception = (OpenSearchException) e;
            reportError(restChannel, exception, exception.status());
            addCustomerErrorMetric(requestMethod);
        } else if (e instanceof ConcurrencyLimitExceededException) {
            LOG.error("Too many request", e);
            reportError(restChannel, e, TOO_MANY_REQUESTS);
            addCustomerErrorMetric(requestMethod);
        } else {
            LOG.error("Error happened during request handling", e);
            if (isClientError(e)) {
                reportError(restChannel, e, BAD_REQUEST);
                addCustomerErrorMetric(requestMethod);
            } else {
                reportError(restChannel, e, INTERNAL_SERVER_ERROR);
                addSystemErrorMetric(requestMethod);
            }
        }
    }

    private RestChannelConsumer executeDeleteRequest(RestRequest restRequest, NodeClient nodeClient) {
        MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CANCEL_API_REQUEST_COUNT);
        String queryId = restRequest.param("queryId");
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportCancelAsyncQueryRequestAction.ACTION_TYPE, new CancelAsyncQueryActionRequest(queryId), new ActionListener<>() {

            @Override
            public void onResponse(CancelAsyncQueryActionResponse cancelAsyncQueryActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private void reportError(final RestChannel channel, final Exception e, final RestStatus status) {
        channel.sendResponse(new BytesRestResponse(status, new ErrorMessage(e, status.getStatus()).toString()));
    }

    private static boolean isClientError(Exception e) {
        return e instanceof IllegalArgumentException || e instanceof IllegalStateException || e instanceof DataSourceClientException || e instanceof AsyncQueryNotFoundException || e instanceof IllegalAccessException;
    }

    private void addSystemErrorMetric(RestRequest.Method requestMethod) {
        switch(requestMethod) {
            case POST:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CREATE_API_FAILED_REQ_COUNT_SYS);
                break;
            case GET:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_GET_API_FAILED_REQ_COUNT_SYS);
                break;
            case DELETE:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CANCEL_API_FAILED_REQ_COUNT_SYS);
                break;
        }
    }

    private void addCustomerErrorMetric(RestRequest.Method requestMethod) {
        switch(requestMethod) {
            case POST:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CREATE_API_FAILED_REQ_COUNT_CUS);
                break;
            case GET:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_GET_API_FAILED_REQ_COUNT_CUS);
                break;
            case DELETE:
                MetricUtils.incrementNumericalMetric(MetricName.ASYNC_QUERY_CANCEL_API_FAILED_REQ_COUNT_CUS);
                break;
        }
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
