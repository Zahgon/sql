/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.dispatcher;

import static org.opensearch.sql.spark.data.constants.SparkConstants.ERROR_FIELD;
import static org.opensearch.sql.spark.data.constants.SparkConstants.FLINT_SESSION_CLASS_NAME;
import static org.opensearch.sql.spark.data.constants.SparkConstants.STATUS_FIELD;
import static org.opensearch.sql.spark.dispatcher.SparkQueryDispatcher.JOB_TYPE_TAG_KEY;
import java.util.Map;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryJobMetadata;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.asyncquery.model.QueryState;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryContext;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryRequest;
import org.opensearch.sql.spark.dispatcher.model.DispatchQueryResponse;
import org.opensearch.sql.spark.dispatcher.model.JobType;
import org.opensearch.sql.spark.execution.session.CreateSessionRequest;
import org.opensearch.sql.spark.execution.session.Session;
import org.opensearch.sql.spark.execution.session.SessionManager;
import org.opensearch.sql.spark.execution.statement.QueryRequest;
import org.opensearch.sql.spark.execution.statement.Statement;
import org.opensearch.sql.spark.execution.statement.StatementId;
import org.opensearch.sql.spark.execution.statement.StatementState;
import org.opensearch.sql.spark.leasemanager.LeaseManager;
import org.opensearch.sql.spark.leasemanager.model.LeaseRequest;
import org.opensearch.sql.spark.metrics.EmrMetrics;
import org.opensearch.sql.spark.metrics.MetricsService;
import org.opensearch.sql.spark.parameter.SparkSubmitParametersBuilderProvider;
import org.opensearch.sql.spark.response.JobExecutionResponseReader;

/**
 * The handler for interactive query. With interactive query, a session will be first established
 * and then the session will be reused for the following queries(statements). Session is an
 * abstraction of spark job, and once the job is started, the job will continuously poll the
 * statements and execute query specified in it.
 */
@RequiredArgsConstructor
public class InteractiveQueryHandler extends AsyncQueryHandler {

    private final SessionManager sessionManager;

    private final JobExecutionResponseReader jobExecutionResponseReader;

    private final LeaseManager leaseManager;

    private final MetricsService metricsService;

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

    @Override
    public DispatchQueryResponse submit(DispatchQueryRequest dispatchQueryRequest, DispatchQueryContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Statement getStatementByQueryId(String sessionId, String queryId, String datasourceName, AsyncQueryRequestContext asyncQueryRequestContext) {
        Optional<Session> session = sessionManager.getSession(sessionId, datasourceName);
        if (session.isPresent()) {
            // todo, statementId == jobId if statement running in session.
            StatementId statementId = new StatementId(queryId);
            Optional<Statement> statement = session.get().get(statementId, asyncQueryRequestContext);
            if (statement.isPresent()) {
                return statement.get();
            } else {
                throw new IllegalArgumentException("no statement found. " + statementId);
            }
        } else {
            throw new IllegalArgumentException("no session found. " + sessionId);
        }
    }
}
