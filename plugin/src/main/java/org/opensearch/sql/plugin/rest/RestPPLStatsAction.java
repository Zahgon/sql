/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.plugin.rest;

import static org.opensearch.core.rest.RestStatus.INTERNAL_SERVER_ERROR;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.common.settings.Settings;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.rest.BaseRestHandler;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestController;
import org.opensearch.rest.RestRequest;
import org.opensearch.sql.common.utils.QueryContext;
import org.opensearch.sql.datasources.utils.Scheduler;
import org.opensearch.sql.legacy.executor.format.ErrorMessageFactory;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.transport.client.node.NodeClient;

/**
 * PPL Node level status.
 */
public class RestPPLStatsAction extends BaseRestHandler {

    private static final Logger LOG = LogManager.getLogger(RestPPLStatsAction.class);

    /**
     * API endpoint path.
     */
    public static final String PPL_STATS_API_ENDPOINT = "/_plugins/_ppl/stats";

    public RestPPLStatsAction(Settings settings, RestController restController) {
        super();
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Route> routes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected RestChannelConsumer prepareRequest(RestRequest request, NodeClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Set<String> responseParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
