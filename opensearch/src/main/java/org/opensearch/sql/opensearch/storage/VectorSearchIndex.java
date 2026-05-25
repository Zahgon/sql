/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage;

import java.util.Map;
import java.util.function.Function;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.query.WrapperQueryBuilder;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.opensearch.client.OpenSearchClient;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.storage.capability.KnnPluginCapability;
import org.opensearch.sql.opensearch.storage.scan.OpenSearchIndexScan;
import org.opensearch.sql.opensearch.storage.scan.VectorSearchIndexScan;
import org.opensearch.sql.opensearch.storage.scan.VectorSearchIndexScanBuilder;
import org.opensearch.sql.opensearch.storage.scan.VectorSearchQueryBuilder;
import org.opensearch.sql.storage.read.TableScanBuilder;

/**
 * Vector-search-aware OpenSearch index. Seeds the scan with a knn query and enables score tracking.
 */
public class VectorSearchIndex extends OpenSearchIndex {

    private final String field;

    private final float[] vector;

    private final Map<String, String> options;

    // null means default (EFFICIENT)
    private final FilterType filterType;

    // Nullable for back-compat with existing tests and the non-vector-search constructor. When
    // present, the scan defers a lazy k-NN plugin probe to open() so execution fails fast with a
    // clear SQL error if the plugin is missing.
    private final KnnPluginCapability knnCapability;

    public VectorSearchIndex(OpenSearchClient client, Settings settings, String indexName, String field, float[] vector, Map<String, String> options, FilterType filterType, KnnPluginCapability knnCapability) {
        super(client, settings, indexName);
        this.field = field;
        this.vector = vector;
        this.options = options;
        this.filterType = filterType;
        this.knnCapability = knnCapability;
    }

    public VectorSearchIndex(OpenSearchClient client, Settings settings, String indexName, String field, float[] vector, Map<String, String> options, FilterType filterType) {
        this(client, settings, indexName, field, vector, options, filterType, null);
    }

    /**
     * Default constructor — preserves existing call sites; uses no explicit filter type, so the scan
     * falls back to the default placement ({@link FilterType#EFFICIENT}).
     */
    public VectorSearchIndex(OpenSearchClient client, Settings settings, String indexName, String field, float[] vector, Map<String, String> options) {
        this(client, settings, indexName, field, vector, options, null, null);
    }

    @Override
    public TableScanBuilder createScanBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private QueryBuilder buildKnnQuery() {
        return new WrapperQueryBuilder(buildKnnQueryJson());
    }

    // Package-private for testing
    String buildKnnQueryJson() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds knn query JSON, optionally embedding a filter clause for efficient filtering.
     *
     * @param filterJson serialized filter JSON to embed in knn.field.filter, or null for no filter
     */
    String buildKnnQueryJson(String filterJson) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
