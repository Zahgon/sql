/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.parameter;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasource.model.DataSourceType;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryRequest;

/**
 * Stores Spark parameter composers and dispatch compose request to each composer. Composers should
 * be registered during initialization such as in Guice Module.
 */
public class SparkParameterComposerCollection {

    private final Collection<GeneralSparkParameterComposer> generalComposers = new ArrayList<>();

    private final Map<DataSourceType, Collection<DataSourceSparkParameterComposer>> datasourceComposers = new HashMap<>();

    /**
     * Register composers for specific DataSourceType. The registered composer is called only if the
     * request is for the dataSourceType.
     */
    public void register(DataSourceType dataSourceType, DataSourceSparkParameterComposer composer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register general composer. The composer is called when spark parameter is generated regardless
     * of datasource type.
     */
    public void register(GeneralSparkParameterComposer composer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute composers associated with the datasource type
     */
    public void composeByDataSource(DataSourceMetadata dataSourceMetadata, SparkSubmitParameters sparkSubmitParameters, DispatchQueryRequest dispatchQueryRequest, AsyncQueryRequestContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Execute all the registered generic composers
     */
    public void compose(SparkSubmitParameters sparkSubmitParameters, DispatchQueryRequest dispatchQueryRequest, AsyncQueryRequestContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Collection<DataSourceSparkParameterComposer> getComposersFor(DataSourceType type) {
        return datasourceComposers.getOrDefault(type, ImmutableList.of());
    }

    public boolean isComposerRegistered(DataSourceType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
