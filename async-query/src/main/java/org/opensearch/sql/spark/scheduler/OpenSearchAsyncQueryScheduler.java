/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.scheduler;

import static org.opensearch.core.xcontent.ToXContent.EMPTY_PARAMS;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Strings;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.action.DocWriteRequest;
import org.opensearch.action.DocWriteResponse;
import org.opensearch.action.admin.indices.create.CreateIndexRequest;
import org.opensearch.action.admin.indices.create.CreateIndexResponse;
import org.opensearch.action.delete.DeleteRequest;
import org.opensearch.action.delete.DeleteResponse;
import org.opensearch.action.index.IndexRequest;
import org.opensearch.action.index.IndexResponse;
import org.opensearch.action.support.WriteRequest;
import org.opensearch.action.update.UpdateRequest;
import org.opensearch.action.update.UpdateResponse;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.common.action.ActionFuture;
import org.opensearch.common.xcontent.XContentType;
import org.opensearch.common.xcontent.json.JsonXContent;
import org.opensearch.index.engine.DocumentMissingException;
import org.opensearch.index.engine.VersionConflictEngineException;
import org.opensearch.jobscheduler.spi.ScheduledJobRunner;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.scheduler.job.ScheduledAsyncQueryJobRunner;
import org.opensearch.sql.spark.scheduler.model.AsyncQuerySchedulerRequest;
import org.opensearch.sql.spark.scheduler.model.ScheduledAsyncQueryJobRequest;
import org.opensearch.transport.client.Client;

/**
 * Scheduler class for managing asynchronous query jobs.
 */
@RequiredArgsConstructor
public class OpenSearchAsyncQueryScheduler implements AsyncQueryScheduler {

    public static final String SCHEDULER_INDEX_NAME = ".async-query-scheduler";

    public static final String SCHEDULER_PLUGIN_JOB_TYPE = "async-query-scheduler";

    private static final String SCHEDULER_INDEX_MAPPING_FILE_NAME = "async-query-scheduler-index-mapping.yml";

    private static final String SCHEDULER_INDEX_SETTINGS_FILE_NAME = "async-query-scheduler-index-settings.yml";

    private static final Logger LOG = LogManager.getLogger();

    private final Client client;

    private final ClusterService clusterService;

    @Override
    public /**
     * Schedules a new job by indexing it into the job index.
     */
    void scheduleJob(AsyncQuerySchedulerRequest asyncQuerySchedulerRequest, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unschedules a job by marking it as disabled and updating its last update time.
     */
    @Override
    public void unscheduleJob(String jobId, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Updates an existing job with new parameters.
     */
    @Override
    @SneakyThrows
    public void updateJob(AsyncQuerySchedulerRequest asyncQuerySchedulerRequest, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Removes a job by deleting its document from the index.
     */
    @Override
    public void removeJob(String jobId, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates the async query scheduler index with specified mappings and settings.
     */
    @VisibleForTesting
    void createAsyncQuerySchedulerIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void assertIndexExists() {
        if (!this.clusterService.state().routingTable().hasIndex(SCHEDULER_INDEX_NAME)) {
            throw new IllegalStateException("Job index does not exist.");
        }
    }

    /**
     * Returns the job runner instance for the scheduler.
     */
    public static ScheduledJobRunner getJobRunner() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
