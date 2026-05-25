/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.statestore;

import com.google.common.annotations.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.action.DocWriteResponse;
import org.opensearch.action.admin.indices.create.CreateIndexRequest;
import org.opensearch.action.admin.indices.create.CreateIndexResponse;
import org.opensearch.action.delete.DeleteRequest;
import org.opensearch.action.delete.DeleteResponse;
import org.opensearch.action.get.GetRequest;
import org.opensearch.action.get.GetResponse;
import org.opensearch.action.index.IndexRequest;
import org.opensearch.action.index.IndexResponse;
import org.opensearch.action.search.SearchRequest;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.action.support.WriteRequest;
import org.opensearch.action.update.UpdateRequest;
import org.opensearch.action.update.UpdateResponse;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.common.action.ActionFuture;
import org.opensearch.common.util.concurrent.ThreadContext;
import org.opensearch.common.xcontent.LoggingDeprecationHandler;
import org.opensearch.common.xcontent.XContentType;
import org.opensearch.core.xcontent.NamedXContentRegistry;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.query.QueryBuilders;
import org.opensearch.index.seqno.SequenceNumbers;
import org.opensearch.search.builder.SearchSourceBuilder;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryJobMetadata;
import org.opensearch.sql.spark.dispatcher.model.IndexDMLResult;
import org.opensearch.sql.spark.execution.session.SessionModel;
import org.opensearch.sql.spark.execution.session.SessionState;
import org.opensearch.sql.spark.execution.session.SessionType;
import org.opensearch.sql.spark.execution.statement.StatementModel;
import org.opensearch.sql.spark.execution.statement.StatementState;
import org.opensearch.sql.spark.execution.xcontent.AsyncQueryJobMetadataXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.FlintIndexStateModelXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.IndexDMLResultXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.SessionModelXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.StatementModelXContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes;
import org.opensearch.sql.spark.execution.xcontent.XContentSerializer;
import org.opensearch.sql.spark.execution.xcontent.XContentSerializerUtil;
import org.opensearch.sql.spark.flint.FlintIndexState;
import org.opensearch.sql.spark.flint.FlintIndexStateModel;
import org.opensearch.transport.client.Client;

/**
 * State Store maintain the state of Session and Statement. State State create/update/get doc on
 * index regardless user FGAC permissions.
 */
@RequiredArgsConstructor
public class StateStore {

    public static final String SETTINGS_FILE_NAME = "query_execution_request_settings.yml";

    public static final String MAPPING_FILE_NAME = "query_execution_request_mapping.yml";

    public static final String ALL_DATASOURCE = "*";

    private static final Logger LOG = LogManager.getLogger();

    private final Client client;

    private final ClusterService clusterService;

    @VisibleForTesting
    public <T extends StateModel> T create(String docId, T st, CopyBuilder<T> builder, String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public <T extends StateModel> Optional<T> get(String sid, FromXContent<T> builder, String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public <T extends StateModel, S> T updateState(T st, S state, StateCopyBuilder<T, S> builder, String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private long getSeqNo(StateModel model) {
        return model.getMetadataItem("seqNo", Long.class).orElse(SequenceNumbers.UNASSIGNED_SEQ_NO);
    }

    private long getPrimaryTerm(StateModel model) {
        return model.getMetadataItem("primaryTerm", Long.class).orElse(SequenceNumbers.UNASSIGNED_PRIMARY_TERM);
    }

    /**
     * Delete the index state document with the given ID.
     *
     * @param sid index state doc ID
     * @param indexName index store index name
     * @return true if deleted, otherwise false
     */
    @VisibleForTesting
    public boolean delete(String sid, String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void createIndex(String indexName) {
        try {
            CreateIndexRequest createIndexRequest = new CreateIndexRequest(indexName);
            createIndexRequest.mapping(loadConfigFromResource(MAPPING_FILE_NAME), XContentType.YAML).settings(loadConfigFromResource(SETTINGS_FILE_NAME), XContentType.YAML);
            ActionFuture<CreateIndexResponse> createIndexResponseActionFuture;
            try (ThreadContext.StoredContext ignored = client.threadPool().getThreadContext().stashContext()) {
                createIndexResponseActionFuture = client.admin().indices().create(createIndexRequest);
            }
            CreateIndexResponse createIndexResponse = createIndexResponseActionFuture.actionGet();
            if (createIndexResponse.isAcknowledged()) {
                LOG.info("Index: {} creation Acknowledged", indexName);
            } else {
                throw new RuntimeException("Index creation is not acknowledged.");
            }
        } catch (Throwable e) {
            throw new RuntimeException("Internal server error while creating" + indexName + " index:: " + e.getMessage());
        }
    }

    @VisibleForTesting
    public long count(String indexName, QueryBuilder query) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String loadConfigFromResource(String fileName) throws IOException {
        InputStream fileStream = StateStore.class.getClassLoader().getResourceAsStream(fileName);
        return IOUtils.toString(fileStream, StandardCharsets.UTF_8);
    }

    public static Supplier<Long> activeSessionsCount(StateStore stateStore, String datasourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier<Long> activeRefreshJobCount(StateStore stateStore, String datasourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Supplier<Long> activeStatementsCount(StateStore stateStore, String datasourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private <T extends StateModel> XContentSerializer<T> getXContentSerializer(T st) {
        if (st instanceof StatementModel) {
            return (XContentSerializer<T>) new StatementModelXContentSerializer();
        } else if (st instanceof SessionModel) {
            return (XContentSerializer<T>) new SessionModelXContentSerializer();
        } else if (st instanceof FlintIndexStateModel) {
            return (XContentSerializer<T>) new FlintIndexStateModelXContentSerializer();
        } else if (st instanceof AsyncQueryJobMetadata) {
            return (XContentSerializer<T>) new AsyncQueryJobMetadataXContentSerializer();
        } else if (st instanceof IndexDMLResult) {
            return (XContentSerializer<T>) new IndexDMLResultXContentSerializer();
        } else {
            throw new IllegalArgumentException("Unsupported StateModel subclass: " + st.getClass().getSimpleName());
        }
    }
}
