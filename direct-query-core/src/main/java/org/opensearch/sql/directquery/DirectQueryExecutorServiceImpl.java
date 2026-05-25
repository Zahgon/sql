/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery;

import java.io.IOException;
import java.util.UUID;
import org.opensearch.common.inject.Inject;
import org.opensearch.sql.datasource.client.DataSourceClient;
import org.opensearch.sql.datasource.client.DataSourceClientFactory;
import org.opensearch.sql.datasource.client.exceptions.DataSourceClientException;
import org.opensearch.sql.datasource.query.QueryHandlerRegistry;
import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryRequest;
import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryResponse;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesResponse;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesResponse;

/*
 * @opensearch.experimental
 */
public class DirectQueryExecutorServiceImpl implements DirectQueryExecutorService {

    private final DataSourceClientFactory dataSourceClientFactory;

    private final QueryHandlerRegistry queryHandlerRegistry;

    @Inject
    public DirectQueryExecutorServiceImpl(DataSourceClientFactory dataSourceClientFactory, QueryHandlerRegistry queryHandlerRegistry) {
        this.dataSourceClientFactory = dataSourceClientFactory;
        this.queryHandlerRegistry = queryHandlerRegistry;
    }

    @Override
    public ExecuteDirectQueryResponse executeDirectQuery(ExecuteDirectQueryRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public GetDirectQueryResourcesResponse<?> getDirectQueryResources(GetDirectQueryResourcesRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WriteDirectQueryResourcesResponse<?> writeDirectQueryResources(WriteDirectQueryResourcesRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
