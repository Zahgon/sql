/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.flint;

import static org.opensearch.sql.spark.flint.FlintIndexMetadata.APP_ID;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.ENV_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.KIND_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.LATEST_ID_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.META_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.NAME_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.OPTIONS_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.PROPERTIES_KEY;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.SERVERLESS_EMR_JOB_ID;
import static org.opensearch.sql.spark.flint.FlintIndexMetadata.SOURCE_KEY;
import java.util.HashMap;
import java.util.Map;
import lombok.AllArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.action.admin.indices.mapping.get.GetMappingsResponse;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.dispatcher.model.FlintIndexOptions;
import org.opensearch.transport.client.Client;

/**
 * Implementation of {@link FlintIndexMetadataService}
 */
@AllArgsConstructor
public class FlintIndexMetadataServiceImpl implements FlintIndexMetadataService {

    private static final Logger LOGGER = LogManager.getLogger(FlintIndexMetadataServiceImpl.class);

    private final Client client;

    @Override
    public Map<String, FlintIndexMetadata> getFlintIndexMetadata(String indexPattern, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateIndexToManualRefresh(String indexName, FlintIndexOptions flintIndexOptions, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FlintIndexMetadata fromMetadata(String indexName, Map<String, Object> metaMap) {
        FlintIndexMetadata.FlintIndexMetadataBuilder flintIndexMetadataBuilder = FlintIndexMetadata.builder();
        Map<String, Object> propertiesMap = (Map<String, Object>) metaMap.get(PROPERTIES_KEY);
        Map<String, Object> envMap = (Map<String, Object>) propertiesMap.get(ENV_KEY);
        Map<String, Object> options = (Map<String, Object>) metaMap.get(OPTIONS_KEY);
        FlintIndexOptions flintIndexOptions = new FlintIndexOptions();
        for (String key : options.keySet()) {
            flintIndexOptions.setOption(key, (String) options.get(key));
        }
        String jobId = (String) envMap.get(SERVERLESS_EMR_JOB_ID);
        String appId = (String) envMap.getOrDefault(APP_ID, null);
        String latestId = (String) metaMap.getOrDefault(LATEST_ID_KEY, null);
        String kind = (String) metaMap.getOrDefault(KIND_KEY, null);
        String name = (String) metaMap.getOrDefault(NAME_KEY, null);
        String source = (String) metaMap.getOrDefault(SOURCE_KEY, null);
        flintIndexMetadataBuilder.jobId(jobId);
        flintIndexMetadataBuilder.appId(appId);
        flintIndexMetadataBuilder.latestId(latestId);
        flintIndexMetadataBuilder.name(name);
        flintIndexMetadataBuilder.kind(kind);
        flintIndexMetadataBuilder.source(source);
        flintIndexMetadataBuilder.opensearchIndexName(indexName);
        flintIndexMetadataBuilder.flintIndexOptions(flintIndexOptions);
        return flintIndexMetadataBuilder.build();
    }
}
