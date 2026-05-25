/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasource.client;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.common.inject.Inject;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasource.client.exceptions.DataSourceClientException;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasource.model.DataSourceType;
import org.opensearch.sql.prometheus.utils.PrometheusClientUtils;

/**
 * Factory for creating data source clients based on the data source type.
 *
 * @opensearch.experimental
 */
public class DataSourceClientFactory {

    private static final Logger LOG = LogManager.getLogger();

    private final Settings settings;

    private final DataSourceService dataSourceService;

    @Inject
    public DataSourceClientFactory(DataSourceService dataSourceService, Settings settings) {
        this.settings = settings;
        this.dataSourceService = dataSourceService;
    }

    /**
     * Creates a client for the specified data source with appropriate type.
     *
     * @param <T> The type of client to create, must implement DataSourceClient
     * @param dataSourceName The name of the data source
     * @return The appropriate client for the data source type
     * @throws DataSourceClientException If client creation fails
     */
    @SuppressWarnings("unchecked")
    public <T extends DataSourceClient> T createClient(String dataSourceName) throws DataSourceClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the data source type for a given data source name.
     *
     * @param dataSourceName The name of the data source
     * @return The type of the data source
     * @throws DataSourceClientException If the data source doesn't exist
     */
    public DataSourceType getDataSourceType(String dataSourceName) throws DataSourceClientException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private DataSourceClient createClientForType(String dataSourceType, DataSourceMetadata metadata) throws DataSourceClientException {
        switch(dataSourceType) {
            case "PROMETHEUS":
                return PrometheusClientUtils.createPrometheusClient(metadata, settings);
            default:
                throw new DataSourceClientException("Unsupported data source type: " + dataSourceType);
        }
    }
}
