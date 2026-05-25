/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.statement;

import static org.opensearch.sql.spark.execution.statement.StatementState.WAITING;
import com.google.common.collect.ImmutableMap;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.opensearch.sql.spark.execution.statestore.StateModel;
import org.opensearch.sql.spark.rest.model.LangType;

/**
 * Statement data in flint.ql.sessions index.
 */
@Data
@SuperBuilder
public class StatementModel extends StateModel {

    public static final String UNKNOWN = "";

    private final String version;

    private final StatementState statementState;

    private final StatementId statementId;

    private final String sessionId;

    // optional: accountId for EMRS cluster
    private final String accountId;

    private final String applicationId;

    private final String jobId;

    private final LangType langType;

    private final String datasourceName;

    private final String query;

    private final String queryId;

    private final long submitTime;

    private final String error;

    public static StatementModel copy(StatementModel copy, ImmutableMap<String, Object> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StatementModel copyWithState(StatementModel copy, StatementState state, ImmutableMap<String, Object> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static StatementModel submitStatement(String sessionId, String accountId, String applicationId, String jobId, StatementId statementId, LangType langType, String datasourceName, String query, String queryId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
