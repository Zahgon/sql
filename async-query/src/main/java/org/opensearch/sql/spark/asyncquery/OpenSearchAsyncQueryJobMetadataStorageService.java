/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.asyncquery;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.spark.asyncquery.exceptions.AsyncQueryNotFoundException;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryJobMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.asyncquery.model.QueryState;
import org.opensearch.sql.spark.execution.statestore.OpenSearchStateStoreUtil;
import org.opensearch.sql.spark.execution.statestore.StateStore;
import org.opensearch.sql.spark.execution.xcontent.AsyncQueryJobMetadataXContentSerializer;
import org.opensearch.sql.spark.utils.IDUtils;

/**
 * OpenSearch implementation of {@link AsyncQueryJobMetadataStorageService}
 */
@RequiredArgsConstructor
public class OpenSearchAsyncQueryJobMetadataStorageService implements AsyncQueryJobMetadataStorageService {

    private final StateStore stateStore;

    private final AsyncQueryJobMetadataXContentSerializer asyncQueryJobMetadataXContentSerializer;

    private static final Logger LOGGER = LogManager.getLogger(OpenSearchAsyncQueryJobMetadataStorageService.class);

    @Override
    public void storeJobMetadata(AsyncQueryJobMetadata asyncQueryJobMetadata, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void updateState(AsyncQueryJobMetadata asyncQueryJobMetadata, QueryState newState, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String mapIdToDocumentId(String id) {
        return "qid" + id;
    }

    @Override
    public Optional<AsyncQueryJobMetadata> getJobMetadata(String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
