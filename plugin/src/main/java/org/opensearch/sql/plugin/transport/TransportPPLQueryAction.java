/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.plugin.transport;

import static org.opensearch.rest.BaseRestHandler.MULTI_ALLOW_EXPLICIT_INDEX;
import static org.opensearch.sql.executor.ExecutionEngine.ExplainResponse.normalizeLf;
import static org.opensearch.sql.lang.PPLLangSpec.PPL_SPEC;
import static org.opensearch.sql.protocol.response.format.JsonResponseFormatter.Style.PRETTY;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;
import org.apache.calcite.rel.RelNode;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.support.ActionFilters;
import org.opensearch.action.support.HandledTransportAction;
import org.opensearch.analytics.exec.QueryPlanExecutor;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.common.inject.Guice;
import org.opensearch.common.inject.Inject;
import org.opensearch.common.inject.Injector;
import org.opensearch.common.inject.ModulesBuilder;
import org.opensearch.core.action.ActionListener;
import org.opensearch.sql.common.response.ResponseListener;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.common.utils.QueryContext;
import org.opensearch.sql.datasource.DataSourceService;
import org.opensearch.sql.datasources.service.DataSourceServiceImpl;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.sql.monitor.profile.QueryProfiling;
import org.opensearch.sql.opensearch.executor.OpenSearchQueryManager;
import org.opensearch.sql.opensearch.setting.OpenSearchSettings;
import org.opensearch.sql.plugin.config.EngineExtensionsHolder;
import org.opensearch.sql.plugin.config.OpenSearchPluginModule;
import org.opensearch.sql.plugin.rest.AnalyticsExecutorHolder;
import org.opensearch.sql.plugin.rest.RestUnifiedQueryAction;
import org.opensearch.sql.ppl.PPLService;
import org.opensearch.sql.ppl.domain.PPLQueryRequest;
import org.opensearch.sql.protocol.response.QueryResult;
import org.opensearch.sql.protocol.response.format.CsvResponseFormatter;
import org.opensearch.sql.protocol.response.format.Format;
import org.opensearch.sql.protocol.response.format.JsonResponseFormatter;
import org.opensearch.sql.protocol.response.format.RawResponseFormatter;
import org.opensearch.sql.protocol.response.format.ResponseFormatter;
import org.opensearch.sql.protocol.response.format.SimpleJsonResponseFormatter;
import org.opensearch.sql.protocol.response.format.VisualizationResponseFormatter;
import org.opensearch.sql.protocol.response.format.YamlResponseFormatter;
import org.opensearch.tasks.Task;
import org.opensearch.transport.TransportService;
import org.opensearch.transport.client.node.NodeClient;

/**
 * Send PPL query transport action.
 */
public class TransportPPLQueryAction extends HandledTransportAction<ActionRequest, TransportPPLQueryResponse> {

    private final Injector injector;

    private final Supplier<Boolean> pplEnabled;

    /**
     * Null when analytics-engine plugin is absent; set via {@link #setQueryPlanExecutor}.
     */
    private volatile RestUnifiedQueryAction unifiedQueryHandler;

    private final NodeClient clientRef;

    private final ClusterService clusterServiceRef;

    private final org.opensearch.sql.common.setting.Settings pluginSettingsRef;

    @Inject
    public TransportPPLQueryAction(TransportService transportService, ActionFilters actionFilters, NodeClient client, ClusterService clusterService, DataSourceServiceImpl dataSourceService, org.opensearch.common.settings.Settings clusterSettings, EngineExtensionsHolder extensionsHolder) {
        super(PPLQueryAction.NAME, transportService, actionFilters, TransportPPLQueryRequest::new);
        this.clientRef = client;
        this.clusterServiceRef = clusterService;
        ModulesBuilder modules = new ModulesBuilder();
        modules.add(new OpenSearchPluginModule(extensionsHolder.engines()));
        org.opensearch.sql.common.setting.Settings pluginSettings = new OpenSearchSettings(clusterService.getClusterSettings());
        this.pluginSettingsRef = pluginSettings;
        modules.add(b -> {
            b.bind(NodeClient.class).toInstance(client);
            b.bind(org.opensearch.sql.common.setting.Settings.class).toInstance(pluginSettings);
            b.bind(DataSourceService.class).toInstance(dataSourceService);
        });
        this.injector = Guice.createInjector(modules);
        this.pplEnabled = () -> MULTI_ALLOW_EXPLICIT_INDEX.get(clusterSettings) && (Boolean) injector.getInstance(org.opensearch.sql.common.setting.Settings.class).getSettingValue(Settings.Key.PPL_ENABLED);
    }

    /**
     * Invoked by Guice iff analytics-engine bound {@code QueryPlanExecutor}.
     */
    @Inject(optional = true)
    public void setQueryPlanExecutor(QueryPlanExecutor<RelNode, Iterable<Object[]>> queryPlanExecutor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@inheritDoc} Transform the request and call super.doExecute() to support call from other
     * plugins.
     */
    @Override
    protected void doExecute(Task task, ActionRequest request, ActionListener<TransportPPLQueryResponse> listener) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * TODO: need to extract an interface for both SQL and PPL action handler and move these common
     * methods to the interface. This is not easy to do now because SQL action handler is still in
     * legacy module.
     */
    private ResponseListener<ExecutionEngine.ExplainResponse> createExplainResponseListener(PPLQueryRequest request, ActionListener<TransportPPLQueryResponse> listener) {
        return new ResponseListener<ExecutionEngine.ExplainResponse>() {

            @Override
            public void onResponse(ExecutionEngine.ExplainResponse response) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    private ResponseListener<ExecutionEngine.QueryResponse> createListener(PPLQueryRequest pplRequest, ActionListener<TransportPPLQueryResponse> listener) {
        Format format = format(pplRequest);
        ResponseFormatter<QueryResult> formatter;
        if (format.equals(Format.CSV)) {
            formatter = new CsvResponseFormatter(pplRequest.sanitize());
        } else if (format.equals(Format.RAW)) {
            formatter = new RawResponseFormatter();
        } else if (format.equals(Format.VIZ)) {
            formatter = new VisualizationResponseFormatter(pplRequest.style());
        } else {
            formatter = new SimpleJsonResponseFormatter(JsonResponseFormatter.Style.PRETTY);
        }
        return new ResponseListener<ExecutionEngine.QueryResponse>() {

            @Override
            public void onResponse(ExecutionEngine.QueryResponse response) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    private Format format(PPLQueryRequest pplRequest) {
        String format = pplRequest.getFormat();
        Optional<Format> optionalFormat = Format.of(format);
        if (optionalFormat.isPresent()) {
            return optionalFormat.get();
        } else {
            throw new IllegalArgumentException(String.format(Locale.ROOT, "response in %s format is not supported.", format));
        }
    }

    private ActionListener<TransportPPLQueryResponse> wrapWithProfilingClear(ActionListener<TransportPPLQueryResponse> delegate) {
        return new ActionListener<>() {

            @Override
            public void onResponse(TransportPPLQueryResponse transportPPLQueryResponse) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public void onFailure(Exception e) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }
}
