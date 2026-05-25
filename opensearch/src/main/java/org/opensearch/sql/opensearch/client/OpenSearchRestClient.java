/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.client;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.RequiredArgsConstructor;
import org.opensearch.action.admin.cluster.settings.ClusterGetSettingsRequest;
import org.opensearch.action.admin.indices.settings.get.GetSettingsRequest;
import org.opensearch.action.admin.indices.settings.get.GetSettingsResponse;
import org.opensearch.action.search.*;
import org.opensearch.client.RequestOptions;
import org.opensearch.client.RestHighLevelClient;
import org.opensearch.client.indices.CreateIndexRequest;
import org.opensearch.client.indices.GetIndexRequest;
import org.opensearch.client.indices.GetIndexResponse;
import org.opensearch.client.indices.GetMappingsRequest;
import org.opensearch.client.indices.GetMappingsResponse;
import org.opensearch.cluster.metadata.AliasMetadata;
import org.opensearch.common.settings.Settings;
import org.opensearch.index.IndexNotFoundException;
import org.opensearch.sql.opensearch.mapping.IndexMapping;
import org.opensearch.sql.opensearch.request.OpenSearchRequest;
import org.opensearch.sql.opensearch.request.OpenSearchScrollRequest;
import org.opensearch.sql.opensearch.response.OpenSearchResponse;
import org.opensearch.transport.client.node.NodeClient;

/**
 * OpenSearch REST client to support standalone mode that runs entire engine from remote.
 *
 * <p>TODO: Support for authN and authZ with AWS Sigv4 or security plugin.
 */
@RequiredArgsConstructor
public class OpenSearchRestClient implements OpenSearchClient {

    /**
     * OpenSearch high level REST client.
     */
    private final RestHighLevelClient client;

    @Override
    public boolean exists(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createIndex(String indexName, Map<String, Object> mappings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, IndexMapping> getIndexMappings(String... indexExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Integer> getIndexMaxResultWindows(String... indexExpression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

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
