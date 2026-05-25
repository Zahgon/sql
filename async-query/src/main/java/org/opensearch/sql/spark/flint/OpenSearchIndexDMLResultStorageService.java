/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.flint;

import lombok.RequiredArgsConstructor;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.dispatcher.model.IndexDMLResult;
import org.opensearch.sql.spark.execution.statestore.StateStore;

@RequiredArgsConstructor
public class OpenSearchIndexDMLResultStorageService implements IndexDMLResultStorageService {

    private final DataSourceService dataSourceService;

    private final StateStore stateStore;

    @Override
    public IndexDMLResult createIndexDMLResult(IndexDMLResult result, AsyncQueryRequestContext asyncQueryRequestContexts) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String mapIdToDocumentId(String id) {
        return "index" + id;
    }
}
