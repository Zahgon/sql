/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.cluster;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasource.model.DataSourceStatus;
import org.opensearch.sql.datasources.exceptions.DataSourceNotFoundException;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.sql.spark.asyncquery.model.NullAsyncQueryRequestContext;
import org.opensearch.sql.spark.dispatcher.model.FlintIndexOptions;
import org.opensearch.sql.spark.flint.FlintIndexMetadata;
import org.opensearch.sql.spark.flint.FlintIndexMetadataService;
import org.opensearch.sql.spark.flint.operation.FlintIndexOpFactory;

/**
 * Cleaner task which alters the active streaming jobs of a disabled datasource.
 */
@RequiredArgsConstructor
public class FlintStreamingJobHouseKeeperTask implements Runnable {

    private final DataSourceService dataSourceService;

    private final FlintIndexMetadataService flintIndexMetadataService;

    private final FlintIndexOpFactory flintIndexOpFactory;

    private final NullAsyncQueryRequestContext nullAsyncQueryRequestContext = new NullAsyncQueryRequestContext();

    private static final Logger LOGGER = LogManager.getLogger(FlintStreamingJobHouseKeeperTask.class);

    protected static final AtomicBoolean isRunning = new AtomicBoolean(false);

    @Override
    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void dropAutoRefreshIndex(String autoRefreshIndex, FlintIndexMetadata flintIndexMetadata, String datasourceName) {
        // When the datasource is deleted. Possibly Replace with VACUUM Operation.
        LOGGER.info("Attempting to drop auto refresh index: {}", autoRefreshIndex);
        flintIndexOpFactory.getDrop(datasourceName).apply(flintIndexMetadata, nullAsyncQueryRequestContext);
        LOGGER.info("Successfully dropped index: {}", autoRefreshIndex);
    }

    private void alterAutoRefreshIndex(String autoRefreshIndex, FlintIndexMetadata flintIndexMetadata, String datasourceName) {
        LOGGER.info("Attempting to alter index: {}", autoRefreshIndex);
        FlintIndexOptions flintIndexOptions = new FlintIndexOptions();
        flintIndexOptions.setOption(FlintIndexOptions.AUTO_REFRESH, "false");
        flintIndexOpFactory.getAlter(flintIndexOptions, datasourceName).apply(flintIndexMetadata, nullAsyncQueryRequestContext);
        LOGGER.info("Successfully altered index: {}", autoRefreshIndex);
    }

    private String getDataSourceName(FlintIndexMetadata flintIndexMetadata) {
        String kind = flintIndexMetadata.getKind();
        switch(kind) {
            case "mv":
                return flintIndexMetadata.getName().split("\\.")[0];
            case "skipping":
            case "covering":
                return flintIndexMetadata.getSource().split("\\.")[0];
            default:
                throw new IllegalArgumentException(String.format("Unknown flint index kind: %s", kind));
        }
    }

    private Map<String, FlintIndexMetadata> getAllAutoRefreshIndices() {
        Map<String, FlintIndexMetadata> flintIndexMetadataHashMap = flintIndexMetadataService.getFlintIndexMetadata("flint_*", nullAsyncQueryRequestContext);
        return flintIndexMetadataHashMap.entrySet().stream().filter(entry -> entry.getValue().getFlintIndexOptions().autoRefresh()).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
