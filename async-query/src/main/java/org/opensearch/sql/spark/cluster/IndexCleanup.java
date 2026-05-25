/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.cluster;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.action.support.IndicesOptions;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.common.util.concurrent.ThreadContext;
import org.opensearch.core.action.ActionListener;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.reindex.DeleteByQueryAction;
import org.opensearch.index.reindex.DeleteByQueryRequest;
import org.opensearch.transport.client.Client;

/**
 * Clean up the old docs for indices.
 */
public class IndexCleanup {

    private static final Logger LOG = LogManager.getLogger(IndexCleanup.class);

    private final Client client;

    private final ClusterService clusterService;

    public IndexCleanup(Client client, ClusterService clusterService) {
        this.client = client;
        this.clusterService = clusterService;
    }

    /**
     * Delete docs based on query request
     *
     * @param indexName index name
     * @param queryForDeleteByQueryRequest query request
     * @param listener action listener
     */
    public void deleteDocsByQuery(String indexName, QueryBuilder queryForDeleteByQueryRequest, ActionListener<Long> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
