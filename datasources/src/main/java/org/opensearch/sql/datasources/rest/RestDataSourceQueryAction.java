/*
 *
 *  * Copyright OpenSearch Contributors
 *  * SPDX-License-Identifier: Apache-2.0
 *
 */
package org.opensearch.sql.datasources.rest;

import static org.opensearch.core.rest.RestStatus.BAD_REQUEST;
import static org.opensearch.core.rest.RestStatus.INTERNAL_SERVER_ERROR;
import static org.opensearch.core.rest.RestStatus.NOT_FOUND;
import static org.opensearch.rest.RestRequest.Method.*;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.OpenSearchException;
import org.opensearch.OpenSearchSecurityException;
import org.opensearch.OpenSearchStatusException;
import org.opensearch.core.action.ActionListener;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.rest.BaseRestHandler;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestChannel;
import org.opensearch.rest.RestRequest;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasources.exceptions.DataSourceNotFoundException;
import org.opensearch.sql.datasources.exceptions.ErrorMessage;
import org.opensearch.sql.datasources.model.transport.*;
import org.opensearch.sql.datasources.transport.*;
import org.opensearch.sql.datasources.utils.Scheduler;
import org.opensearch.sql.datasources.utils.XContentParserUtils;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.utils.MetricUtils;
import org.opensearch.sql.opensearch.setting.OpenSearchSettings;
import org.opensearch.sql.opensearch.util.RestRequestUtil;
import org.opensearch.transport.client.node.NodeClient;

@RequiredArgsConstructor
public class RestDataSourceQueryAction extends BaseRestHandler {

    public static final String DATASOURCE_ACTIONS = "datasource_actions";

    public static final String BASE_DATASOURCE_ACTION_URL = "/_plugins/_query/_datasources";

    private static final Logger LOG = LogManager.getLogger(RestDataSourceQueryAction.class);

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

    private RestChannelConsumer executePostRequest(RestRequest restRequest, NodeClient nodeClient) throws IOException {
        MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_CREATION_REQ_COUNT);
        DataSourceMetadata dataSourceMetadata = XContentParserUtils.toDataSourceMetadata(restRequest.contentParser());
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportCreateDataSourceAction.ACTION_TYPE, new CreateDataSourceActionRequest(dataSourceMetadata), new ActionListener<>() {

            @Override
            public void onResponse(CreateDataSourceActionResponse createDataSourceActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private RestChannelConsumer executeGetRequest(RestRequest restRequest, NodeClient nodeClient) {
        MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_GET_REQ_COUNT);
        String dataSourceName = restRequest.param("dataSourceName");
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportGetDataSourceAction.ACTION_TYPE, new GetDataSourceActionRequest(dataSourceName), new ActionListener<>() {

            @Override
            public void onResponse(GetDataSourceActionResponse getDataSourceActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private RestChannelConsumer executeUpdateRequest(RestRequest restRequest, NodeClient nodeClient) throws IOException {
        MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_PUT_REQ_COUNT);
        DataSourceMetadata dataSourceMetadata = XContentParserUtils.toDataSourceMetadata(restRequest.contentParser());
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportUpdateDataSourceAction.ACTION_TYPE, new UpdateDataSourceActionRequest(dataSourceMetadata), new ActionListener<>() {

            @Override
            public void onResponse(UpdateDataSourceActionResponse updateDataSourceActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private RestChannelConsumer executePatchRequest(RestRequest restRequest, NodeClient nodeClient) throws IOException {
        MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_PATCH_REQ_COUNT);
        Map<String, Object> dataSourceData = XContentParserUtils.toMap(restRequest.contentParser());
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportPatchDataSourceAction.ACTION_TYPE, new PatchDataSourceActionRequest(dataSourceData), new ActionListener<>() {

            @Override
            public void onResponse(PatchDataSourceActionResponse patchDataSourceActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private RestChannelConsumer executeDeleteRequest(RestRequest restRequest, NodeClient nodeClient) {
        MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_DELETE_REQ_COUNT);
        String dataSourceName = restRequest.param("dataSourceName");
        return restChannel -> Scheduler.schedule(nodeClient, () -> nodeClient.execute(TransportDeleteDataSourceAction.ACTION_TYPE, new DeleteDataSourceActionRequest(dataSourceName), new ActionListener<>() {

            @Override
            public void onResponse(DeleteDataSourceActionResponse deleteDataSourceActionResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }));
    }

    private void handleException(Exception e, RestChannel restChannel) {
        if (e instanceof DataSourceNotFoundException) {
            MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_FAILED_REQ_COUNT_CUS);
            reportError(restChannel, e, NOT_FOUND);
        } else if (e instanceof OpenSearchSecurityException) {
            MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_FAILED_REQ_COUNT_CUS);
            OpenSearchSecurityException exception = (OpenSearchSecurityException) e;
            reportError(restChannel, exception, exception.status());
        } else if (e instanceof OpenSearchException) {
            MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_FAILED_REQ_COUNT_SYS);
            OpenSearchException exception = (OpenSearchException) e;
            reportError(restChannel, exception, exception.status());
        } else {
            LOG.error("Error happened during request handling", e);
            if (isClientError(e)) {
                MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_FAILED_REQ_COUNT_CUS);
                reportError(restChannel, e, BAD_REQUEST);
            } else {
                MetricUtils.incrementNumericalMetric(MetricName.DATASOURCE_FAILED_REQ_COUNT_SYS);
                reportError(restChannel, e, INTERNAL_SERVER_ERROR);
            }
        }
    }

    private void reportError(final RestChannel channel, final Exception e, final RestStatus status) {
        channel.sendResponse(new BytesRestResponse(status, new ErrorMessage(e, status.getStatus()).toString()));
    }

    private static boolean isClientError(Exception e) {
        return e instanceof NullPointerException || // NPE is hard to differentiate but more likely caused by bad query
        e instanceof IllegalArgumentException || e instanceof IllegalStateException;
    }

    private boolean enabled() {
        return settings.getSettingValue(Settings.Key.DATASOURCES_ENABLED);
    }

    private RestChannelConsumer disabledError(RestRequest request) {
        RestRequestUtil.consumeAllRequestParameters(request);
        return channel -> {
            reportError(channel, new OpenSearchStatusException(String.format("%s setting is false", Settings.Key.DATASOURCES_ENABLED.getKeyValue()), BAD_REQUEST), BAD_REQUEST);
        };
    }
}
