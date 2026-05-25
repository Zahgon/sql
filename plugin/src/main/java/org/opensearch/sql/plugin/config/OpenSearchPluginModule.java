/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.plugin.config;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.opensearch.common.inject.AbstractModule;
import org.opensearch.common.inject.Provides;
import org.opensearch.common.inject.Singleton;
import org.opensearch.sql.analysis.Analyzer;
import org.opensearch.sql.analysis.ExpressionAnalyzer;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.executor.DelegatingExecutionEngine;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.executor.QueryManager;
import org.opensearch.sql.executor.QueryService;
import org.opensearch.sql.executor.execution.QueryPlanFactory;
import org.opensearch.sql.executor.pagination.PlanSerializer;
import org.opensearch.sql.expression.function.BuiltinFunctionRepository;
import org.opensearch.sql.monitor.ResourceMonitor;
import org.opensearch.sql.opensearch.client.OpenSearchClient;
import org.opensearch.sql.opensearch.client.OpenSearchNodeClient;
import org.opensearch.sql.opensearch.executor.OpenSearchExecutionEngine;
import org.opensearch.sql.opensearch.executor.OpenSearchQueryManager;
import org.opensearch.sql.opensearch.executor.protector.ExecutionProtector;
import org.opensearch.sql.opensearch.executor.protector.OpenSearchExecutionProtector;
import org.opensearch.sql.opensearch.monitor.OpenSearchMemoryHealthy;
import org.opensearch.sql.opensearch.monitor.OpenSearchResourceMonitor;
import org.opensearch.sql.opensearch.storage.OpenSearchStorageEngine;
import org.opensearch.sql.planner.Planner;
import org.opensearch.sql.planner.optimizer.LogicalPlanOptimizer;
import org.opensearch.sql.ppl.PPLService;
import org.opensearch.sql.ppl.antlr.PPLSyntaxParser;
import org.opensearch.sql.sql.SQLService;
import org.opensearch.sql.sql.antlr.SQLSyntaxParser;
import org.opensearch.sql.storage.StorageEngine;
import org.opensearch.transport.client.node.NodeClient;

@RequiredArgsConstructor
public class OpenSearchPluginModule extends AbstractModule {

    private final List<ExecutionEngine> executionEngineExtensions;

    /**
     * Default constructor for when no engines are available.
     */
    public OpenSearchPluginModule() {
        this(List.of());
    }

    private final BuiltinFunctionRepository functionRepository = BuiltinFunctionRepository.getInstance();

    @Override
    protected void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public OpenSearchClient openSearchClient(NodeClient nodeClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public StorageEngine storageEngine(OpenSearchClient client, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public ExecutionEngine executionEngine(OpenSearchClient client, ExecutionProtector protector, PlanSerializer planSerializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public ResourceMonitor resourceMonitor(Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public ExecutionProtector protector(ResourceMonitor resourceMonitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public PlanSerializer planSerializer(StorageEngine storageEngine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public QueryManager queryManager(NodeClient nodeClient, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public PPLService pplService(QueryManager queryManager, QueryPlanFactory queryPlanFactory, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SQLService sqlService(QueryManager queryManager, QueryPlanFactory queryPlanFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@link QueryPlanFactory}.
     */
    @Provides
    public QueryPlanFactory queryPlanFactory(DataSourceService dataSourceService, ExecutionEngine executionEngine, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
