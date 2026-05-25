/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.scheduler.job;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.cluster.service.ClusterService;
import org.opensearch.jobscheduler.spi.JobExecutionContext;
import org.opensearch.jobscheduler.spi.ScheduledJobParameter;
import org.opensearch.jobscheduler.spi.ScheduledJobRunner;
import org.opensearch.plugins.Plugin;
import org.opensearch.sql.spark.asyncquery.AsyncQueryExecutorService;
import org.opensearch.sql.spark.asyncquery.model.NullAsyncQueryRequestContext;
import org.opensearch.sql.spark.rest.model.CreateAsyncQueryRequest;
import org.opensearch.sql.spark.rest.model.CreateAsyncQueryResponse;
import org.opensearch.sql.spark.scheduler.model.ScheduledAsyncQueryJobRequest;
import org.opensearch.threadpool.ThreadPool;
import org.opensearch.transport.client.Client;
import static org.opensearch.sql.opensearch.executor.OpenSearchQueryManager.SQL_WORKER_THREAD_POOL_NAME;

/**
 * The job runner class for scheduling async query.
 *
 * <p>The job runner should be a singleton class if it uses OpenSearch client or other objects
 * passed from OpenSearch. Because when registering the job runner to JobScheduler plugin,
 * OpenSearch has not invoked plugins' createComponents() method. That is saying the plugin is not
 * completely initialized, and the OpenSearch {@link org.opensearch.transport.client.Client}, {@link
 * ClusterService} and other objects are not available to plugin and this job runner.
 *
 * <p>So we have to move this job runner initialization to {@link Plugin} createComponents() method,
 * and using singleton job runner to ensure we register a usable job runner instance to JobScheduler
 * plugin.
 */
public class ScheduledAsyncQueryJobRunner implements ScheduledJobRunner {

    // Share SQL plugin thread pool
    private static final String ASYNC_QUERY_THREAD_POOL_NAME = SQL_WORKER_THREAD_POOL_NAME;

    private static final Logger LOGGER = LogManager.getLogger(ScheduledAsyncQueryJobRunner.class);

    private static final ScheduledAsyncQueryJobRunner INSTANCE = new ScheduledAsyncQueryJobRunner();

    public static ScheduledAsyncQueryJobRunner getJobRunnerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private ClusterService clusterService;

    private ThreadPool threadPool;

    private Client client;

    private AsyncQueryExecutorService asyncQueryExecutorService;

    private ScheduledAsyncQueryJobRunner() {
        // Singleton class, use getJobRunnerInstance method instead of constructor
    }

    /**
     * Loads job resources, setting up required services and job runner instance.
     */
    public void loadJobResource(Client client, ClusterService clusterService, ThreadPool threadPool, AsyncQueryExecutorService asyncQueryExecutorService) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void runJob(ScheduledJobParameter jobParameter, JobExecutionContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void doRefresh(ScheduledAsyncQueryJobRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
