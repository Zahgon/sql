/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.flint;

import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.execution.statestore.OpenSearchStateStoreUtil;
import org.opensearch.sql.spark.execution.statestore.StateStore;
import org.opensearch.sql.spark.execution.xcontent.FlintIndexStateModelXContentSerializer;

@RequiredArgsConstructor
public class OpenSearchFlintIndexStateModelService implements FlintIndexStateModelService {

    private final StateStore stateStore;

    private final FlintIndexStateModelXContentSerializer serializer;

    @Override
    public FlintIndexStateModel updateFlintIndexState(FlintIndexStateModel flintIndexStateModel, FlintIndexState flintIndexState, String datasourceName, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<FlintIndexStateModel> getFlintIndexStateModel(String id, String datasourceName, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FlintIndexStateModel createFlintIndexStateModel(FlintIndexStateModel flintIndexStateModel, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean deleteFlintIndexStateModel(String id, String datasourceName, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
