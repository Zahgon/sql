/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.client;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.opensearch.OpenSearchSecurityException;
import org.opensearch.action.admin.indices.create.CreateIndexRequest;
import org.opensearch.action.admin.indices.exists.indices.IndicesExistsRequest;
import org.opensearch.action.admin.indices.exists.indices.IndicesExistsResponse;
import org.opensearch.action.admin.indices.get.GetIndexResponse;
import org.opensearch.action.admin.indices.mapping.get.GetMappingsResponse;
import org.opensearch.action.admin.indices.settings.get.GetSettingsResponse;
import org.opensearch.action.search.*;
import org.opensearch.cluster.metadata.AliasMetadata;
import org.opensearch.common.action.ActionFuture;
import org.opensearch.common.settings.Settings;
import org.opensearch.index.IndexNotFoundException;
import org.opensearch.index.IndexSettings;
import org.opensearch.sql.common.error.ErrorCode;
import org.opensearch.sql.common.error.ErrorReport;
import org.opensearch.sql.opensearch.mapping.IndexMapping;
import org.opensearch.sql.opensearch.request.OpenSearchRequest;
import org.opensearch.sql.opensearch.request.OpenSearchScrollRequest;
import org.opensearch.sql.opensearch.response.OpenSearchResponse;
import org.opensearch.transport.client.node.NodeClient;

/**
 * OpenSearch connection by node client.
 */
public class OpenSearchNodeClient implements OpenSearchClient {

    public static final Function<String, Predicate<String>> ALL_FIELDS = (anyIndex -> (anyField -> true));

    /**
     * Node client provided by OpenSearch container.
     */
    private final NodeClient client;

    /**
     * Constructor of OpenSearchNodeClient.
     */
    public OpenSearchNodeClient(NodeClient client) {
        this.client = client;
    }

    @Override
    public boolean exists(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createIndex(String indexName, Map<String, Object> mappings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get field mappings of index by an index expression. Majority is copied from legacy
     * LocalClusterState.
     *
     * <p>For simplicity, removed type (deprecated) and field filter in argument list. Also removed
     * mapping cache, cluster state listener (mainly for performance and debugging).
     *
     * @param indexExpression index name expression
     * @return index mapping(s) in our class to isolate OpenSearch API. IndexNotFoundException is
     *     thrown if no index matched.
     */
    @Override
    public Map<String, IndexMapping> getIndexMappings(String... indexExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Fetch index.max_result_window settings according to index expression given.
     *
     * @param indexExpression index expression
     * @return map from index name to its max result window
     */
    @Override
    public Map<String, Integer> getIndexMaxResultWindows(String... indexExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * TODO: Scroll doesn't work for aggregation. Support aggregation later.
     */
    @Override
    public OpenSearchResponse search(OpenSearchRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the combination of the indices and the alias.
     *
     * @return the combination of the indices and the alias
     */
    @Override
    public List<String> indices() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get meta info of the cluster.
     *
     * @return meta info of the cluster.
     */
    @Override
    public Map<String, String> meta() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void forceCleanup(OpenSearchRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void cleanup(OpenSearchRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void schedule(Runnable task) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<NodeClient> getNodeClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String createPit(CreatePitRequest createPitRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deletePit(DeletePitRequest deletePitRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
