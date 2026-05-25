/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.transport.config;

import static org.opensearch.sql.spark.execution.statestore.StateStore.ALL_DATASOURCE;
import com.google.common.collect.ImmutableMap;
import lombok.RequiredArgsConstructor;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.common.inject.AbstractModule;
import org.opensearch.common.inject.Provides;
import org.opensearch.common.inject.Singleton;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasource.model.DataSourceType;
import org.opensearch.sql.legacy.metrics.GaugeMetric;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.sql.spark.asyncquery.AsyncQueryExecutorService;
import org.opensearch.sql.spark.asyncquery.AsyncQueryExecutorServiceImpl;
import org.opensearch.sql.spark.asyncquery.AsyncQueryJobMetadataStorageService;
import org.opensearch.sql.spark.asyncquery.OpenSearchAsyncQueryJobMetadataStorageService;
import org.opensearch.sql.spark.client.EMRServerlessClientFactory;
import org.opensearch.sql.spark.client.EMRServerlessClientFactoryImpl;
import org.opensearch.sql.spark.config.OpenSearchAsyncQuerySchedulerConfigComposer;
import org.opensearch.sql.spark.config.OpenSearchExtraParameterComposer;
import org.opensearch.sql.spark.config.SparkExecutionEngineConfigClusterSettingLoader;
import org.opensearch.sql.spark.config.SparkExecutionEngineConfigSupplier;
import org.opensearch.sql.spark.config.SparkExecutionEngineConfigSupplierImpl;
import org.opensearch.sql.spark.dispatcher.DatasourceEmbeddedQueryIdProvider;
import org.opensearch.sql.spark.dispatcher.QueryHandlerFactory;
import org.opensearch.sql.spark.dispatcher.QueryIdProvider;
import org.opensearch.sql.spark.dispatcher.SparkQueryDispatcher;
import org.opensearch.sql.spark.execution.session.DatasourceEmbeddedSessionIdProvider;
import org.opensearch.sql.spark.execution.session.OpenSearchSessionConfigSupplier;
import org.opensearch.sql.spark.execution.session.SessionConfigSupplier;
import org.opensearch.sql.spark.execution.session.SessionManager;
import org.opensearch.sql.spark.execution.statestore.OpenSearchSessionStorageService;
import org.opensearch.sql.spark.execution.statestore.OpenSearchStatementStorageService;
import org.opensearch.sql.spark.execution.statestore.SessionStorageService;
import org.opensearch.sql.spark.execution.statestore.StateStore;
import org.opensearch.sql.spark.execution.statestore.StatementStorageService;
import org.opensearch.sql.spark.execution.xcontent.AsyncQueryJobMetadataXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.FlintIndexStateModelXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.SessionModelXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.StatementModelXContentSerializer;
import org.opensearch.sql.spark.flint.FlintIndexClient;
import org.opensearch.sql.spark.flint.FlintIndexMetadataServiceImpl;
import org.opensearch.sql.spark.flint.FlintIndexStateModelService;
import org.opensearch.sql.spark.flint.IndexDMLResultStorageService;
import org.opensearch.sql.spark.flint.OpenSearchFlintIndexClient;
import org.opensearch.sql.spark.flint.OpenSearchFlintIndexStateModelService;
import org.opensearch.sql.spark.flint.OpenSearchIndexDMLResultStorageService;
import org.opensearch.sql.spark.flint.operation.FlintIndexOpFactory;
import org.opensearch.sql.spark.leasemanager.DefaultLeaseManager;
import org.opensearch.sql.spark.metrics.MetricsService;
import org.opensearch.sql.spark.metrics.OpenSearchMetricsService;
import org.opensearch.sql.spark.parameter.S3GlueDataSourceSparkParameterComposer;
import org.opensearch.sql.spark.parameter.SparkParameterComposerCollection;
import org.opensearch.sql.spark.parameter.SparkSubmitParametersBuilderProvider;
import org.opensearch.sql.spark.response.JobExecutionResponseReader;
import org.opensearch.sql.spark.response.OpenSearchJobExecutionResponseReader;
import org.opensearch.sql.spark.scheduler.AsyncQueryScheduler;
import org.opensearch.sql.spark.scheduler.OpenSearchAsyncQueryScheduler;
import org.opensearch.sql.spark.validator.DefaultGrammarElementValidator;
import org.opensearch.sql.spark.validator.GrammarElementValidatorProvider;
import org.opensearch.sql.spark.validator.PPLQueryValidator;
import org.opensearch.sql.spark.validator.S3GlueSQLGrammarElementValidator;
import org.opensearch.sql.spark.validator.SQLQueryValidator;
import org.opensearch.sql.spark.validator.SecurityLakeSQLGrammarElementValidator;
import org.opensearch.transport.client.node.NodeClient;

@RequiredArgsConstructor
public class AsyncExecutorServiceModule extends AbstractModule {

    @Override
    protected void configure() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public AsyncQueryExecutorService asyncQueryExecutorService(AsyncQueryJobMetadataStorageService asyncQueryJobMetadataStorageService, SparkQueryDispatcher sparkQueryDispatcher, SparkExecutionEngineConfigSupplier sparkExecutionEngineConfigSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public AsyncQueryJobMetadataStorageService asyncQueryJobMetadataStorageService(StateStore stateStore, AsyncQueryJobMetadataXContentSerializer serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public StateStore stateStore(NodeClient client, ClusterService clusterService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SparkQueryDispatcher sparkQueryDispatcher(DataSourceService dataSourceService, SessionManager sessionManager, QueryHandlerFactory queryHandlerFactory, QueryIdProvider queryIdProvider, SQLQueryValidator sqlQueryValidator, PPLQueryValidator pplQueryValidator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public QueryIdProvider queryIdProvider() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public QueryHandlerFactory queryhandlerFactory(JobExecutionResponseReader openSearchJobExecutionResponseReader, FlintIndexMetadataServiceImpl flintIndexMetadataReader, SessionManager sessionManager, DefaultLeaseManager defaultLeaseManager, IndexDMLResultStorageService indexDMLResultStorageService, FlintIndexOpFactory flintIndexOpFactory, EMRServerlessClientFactory emrServerlessClientFactory, MetricsService metricsService, SparkSubmitParametersBuilderProvider sparkSubmitParametersBuilderProvider) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public FlintIndexOpFactory flintIndexOpFactory(FlintIndexStateModelService flintIndexStateModelService, FlintIndexClient flintIndexClient, FlintIndexMetadataServiceImpl flintIndexMetadataService, EMRServerlessClientFactory emrServerlessClientFactory, AsyncQueryScheduler asyncQueryScheduler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public FlintIndexClient flintIndexClient(NodeClient nodeClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public FlintIndexStateModelService flintIndexStateModelService(StateStore stateStore, FlintIndexStateModelXContentSerializer serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SparkSubmitParametersBuilderProvider sparkSubmitParametersBuilderProvider(Settings settings, SparkExecutionEngineConfigClusterSettingLoader clusterSettingLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SQLQueryValidator sqlQueryValidator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public PPLQueryValidator pplQueryValidator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public IndexDMLResultStorageService indexDMLResultStorageService(DataSourceService dataSourceService, StateStore stateStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SessionManager sessionManager(SessionStorageService sessionStorageService, StatementStorageService statementStorageService, EMRServerlessClientFactory emrServerlessClientFactory, SessionConfigSupplier sessionConfigSupplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SessionStorageService sessionStorageService(StateStore stateStore, SessionModelXContentSerializer serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public StatementStorageService statementStorageService(StateStore stateStore, StatementModelXContentSerializer serializer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public DefaultLeaseManager defaultLeaseManager(Settings settings, StateStore stateStore) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public EMRServerlessClientFactory createEMRServerlessClientFactory(SparkExecutionEngineConfigSupplier sparkExecutionEngineConfigSupplier, MetricsService metricsService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public MetricsService metricsService() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SparkExecutionEngineConfigSupplier sparkExecutionEngineConfigSupplier(Settings settings, SparkExecutionEngineConfigClusterSettingLoader clusterSettingLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SparkExecutionEngineConfigClusterSettingLoader sparkExecutionEngineConfigClusterSettingLoader(Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public FlintIndexMetadataServiceImpl flintIndexMetadataReader(NodeClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public JobExecutionResponseReader jobExecutionResponseReader(NodeClient client) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    public SessionConfigSupplier sessionConfigSupplier(Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Provides
    @Singleton
    public AsyncQueryScheduler asyncQueryScheduler(NodeClient client, ClusterService clusterService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void registerStateStoreMetrics(StateStore stateStore) {
        GaugeMetric<Long> activeSessionMetric = new GaugeMetric<>("active_async_query_sessions_count", StateStore.activeSessionsCount(stateStore, ALL_DATASOURCE));
        GaugeMetric<Long> activeStatementMetric = new GaugeMetric<>("active_async_query_statements_count", StateStore.activeStatementsCount(stateStore, ALL_DATASOURCE));
        Metrics.getInstance().registerMetric(activeSessionMetric);
        Metrics.getInstance().registerMetric(activeStatementMetric);
    }
}
