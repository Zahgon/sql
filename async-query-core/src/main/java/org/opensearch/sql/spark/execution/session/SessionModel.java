/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.session;

import static org.opensearch.sql.spark.execution.session.SessionState.NOT_STARTED;
import static org.opensearch.sql.spark.execution.session.SessionType.INTERACTIVE;
import com.google.common.collect.ImmutableMap;
import lombok.Data;
import lombok.experimental.SuperBuilder;
import org.opensearch.sql.spark.execution.statestore.StateModel;

/**
 * Session data in flint.ql.sessions index.
 */
@Data
@SuperBuilder
public class SessionModel extends StateModel {

    public static final String UNKNOWN = "unknown";

    private final String version;

    private final SessionType sessionType;

    private final String sessionId;

    private final SessionState sessionState;

    // optional: accountId for EMRS cluster
    private final String accountId;

    private final String applicationId;

    private final String jobId;

    private final String datasourceName;

    private final String error;

    private final long lastUpdateTime;

    public static SessionModel of(SessionModel copy, ImmutableMap<String, Object> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SessionModel copyWithState(SessionModel copy, SessionState state, ImmutableMap<String, Object> metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SessionModel initInteractiveSession(String accountId, String applicationId, String jobId, String sessionId, String datasourceName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
