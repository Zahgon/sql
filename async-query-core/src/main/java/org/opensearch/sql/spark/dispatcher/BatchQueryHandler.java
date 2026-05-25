/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.dispatcher;

import static org.opensearch.sql.spark.data.constants.SparkConstants.ERROR_FIELD;
import static org.opensearch.sql.spark.data.constants.SparkConstants.STATUS_FIELD;
import static org.opensearch.sql.spark.dispatcher.SparkQueryDispatcher.JOB_TYPE_TAG_KEY;
import static org.opensearch.sql.spark.metrics.EmrMetrics.EMR_BATCH_QUERY_JOBS_CREATION_COUNT;
import com.amazonaws.services.emrserverless.model.GetJobRunResult;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryJobMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.asyncquery.model.QueryState;
import org.opensearch.sql.spark.client.EMRServerlessClient;
import org.opensearch.sql.spark.client.StartJobRequest;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryContext;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryRequest;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryResponse;
import org.opensearch.sql.spark.dispatcher.model.JobType;
import org.opensearch.sql.spark.leasemanager.LeaseManager;
import org.opensearch.sql.spark.leasemanager.model.LeaseRequest;
import org.opensearch.sql.spark.metrics.MetricsService;
import org.opensearch.sql.spark.parameter.SparkSubmitParametersBuilderProvider;
import org.opensearch.sql.spark.response.JobExecutionResponseReader;

/**
 * The handler for batch query. With batch query, queries are executed as single batch. The queries
 * are sent along with job execution request ({@link StartJobRequest}) to spark.
 */
@RequiredArgsConstructor
public class BatchQueryHandler extends AsyncQueryHandler {

    protected final EMRServerlessClient emrServerlessClient;

    protected final JobExecutionResponseReader jobExecutionResponseReader;

    protected final LeaseManager leaseManager;

    protected final MetricsService metricsService;

    protected final SparkSubmitParametersBuilderProvider sparkSubmitParametersBuilderProvider;

    @Override
    protected JSONObject getResponseFromResultIndex(AsyncQueryJobMetadata asyncQueryJobMetadata, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected JSONObject getResponseFromExecutor(AsyncQueryJobMetadata asyncQueryJobMetadata, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String cancelJob(AsyncQueryJobMetadata asyncQueryJobMetadata, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method allows RefreshQueryHandler to override the job type when calling
     * leaseManager.borrow.
     */
    protected void borrow(String datasource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DispatchQueryResponse submit(DispatchQueryRequest dispatchQueryRequest, DispatchQueryContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String getIndexName(DispatchQueryContext context) {
        return context.getIndexQueryDetails() != null ? context.getIndexQueryDetails().openSearchIndexName() : null;
    }
}
