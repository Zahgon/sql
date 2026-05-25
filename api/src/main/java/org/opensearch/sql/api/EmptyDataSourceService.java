/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.api;

import java.util.Map;
import java.util.Set;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasource.RequestContext;
import org.opensearch.sql.datasource.model.DataSource;
import org.opensearch.sql.datasource.model.DataSourceMetadata;

/**
 * A DataSourceService that assumes no access to data sources
 */
public class EmptyDataSourceService implements DataSourceService {

    public EmptyDataSourceService() {
    }

    @Override
    public DataSource getDataSource(String dataSourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<DataSourceMetadata> getDataSourceMetadata(boolean isDefaultDataSourceRequired) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataSourceMetadata getDataSourceMetadata(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void createDataSource(DataSourceMetadata metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateDataSource(DataSourceMetadata dataSourceMetadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void patchDataSource(Map<String, Object> dataSourceData) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void deleteDataSource(String dataSourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean dataSourceExists(String dataSourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DataSourceMetadata verifyDataSourceAccessAndGetRawMetadata(String dataSourceName, RequestContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
