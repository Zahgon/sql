/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.session;

import static org.opensearch.sql.spark.execution.session.SessionModel.initInteractiveSession;
import static org.opensearch.sql.spark.execution.session.SessionState.DEAD;
import static org.opensearch.sql.spark.execution.session.SessionState.END_STATE;
import static org.opensearch.sql.spark.execution.session.SessionState.FAIL;
import static org.opensearch.sql.spark.execution.statement.StatementId.newStatementId;
import java.util.Optional;
import lombok.Builder;
import lombok.Getter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryRequestContext;
import org.opensearch.sql.spark.client.EMRServerlessClient;
import org.opensearch.sql.spark.client.StartJobRequest;
import org.opensearch.sql.spark.execution.statement.QueryRequest;
import org.opensearch.sql.spark.execution.statement.Statement;
import org.opensearch.sql.spark.execution.statement.StatementId;
import org.opensearch.sql.spark.execution.statestore.SessionStorageService;
import org.opensearch.sql.spark.execution.statestore.StatementStorageService;
import org.opensearch.sql.spark.utils.TimeProvider;

/**
 * Interactive session.
 *
 * <p>ENTRY_STATE: not_started
 */
@Getter
@Builder
public class InteractiveSession implements Session {

    private static final Logger LOG = LogManager.getLogger();

    public static final String SESSION_ID_TAG_KEY = "sid";

    private final String sessionId;

    private final SessionStorageService sessionStorageService;

    private final StatementStorageService statementStorageService;

    private final EMRServerlessClient serverlessClient;

    private SessionModel sessionModel;

    // the threshold of elapsed time in milliseconds before we say a session is stale
    private long sessionInactivityTimeoutMilli;

    private TimeProvider timeProvider;

    @Override
    public void open(CreateSessionRequest createSessionRequest, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * todo. StatementSweeper will delete doc.
     */
    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Submit statement. If submit successfully, Statement in waiting state.
     */
    public StatementId submit(QueryRequest request, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Statement> get(StatementId stID, AsyncQueryRequestContext asyncQueryRequestContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isOperationalForDataSource(String dataSourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
