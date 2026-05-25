/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.cursor;

import static org.opensearch.core.rest.RestStatus.OK;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONException;
import org.opensearch.OpenSearchException;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestChannel;
import org.opensearch.sql.legacy.cursor.CursorType;
import org.opensearch.sql.legacy.cursor.DefaultCursor;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.sql.legacy.pit.PointInTimeHandler;
import org.opensearch.sql.legacy.pit.PointInTimeHandlerImpl;
import org.opensearch.sql.legacy.rewriter.matchtoterm.VerificationException;
import org.opensearch.transport.client.Client;

public class CursorCloseExecutor implements CursorRestExecutor {

    private static final Logger LOG = LogManager.getLogger(CursorCloseExecutor.class);

    private static final String SUCCEEDED_TRUE = "{\"succeeded\":true}";

    private static final String SUCCEEDED_FALSE = "{\"succeeded\":false}";

    private final String cursorId;

    public CursorCloseExecutor(String cursorId) {
        this.cursorId = cursorId;
    }

    public void execute(Client client, Map<String, String> params, RestChannel channel) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String execute(Client client, Map<String, String> params) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String handleDefaultCursorCloseRequest(Client client, DefaultCursor cursor) {
        String pitId = cursor.getPitId();
        PointInTimeHandler pit = new PointInTimeHandlerImpl(client, pitId);
        try {
            pit.delete();
            return SUCCEEDED_TRUE;
        } catch (RuntimeException e) {
            Metrics.getInstance().getNumericalMetric(MetricName.FAILED_REQ_COUNT_SYS).increment();
            return SUCCEEDED_FALSE;
        }
    }
}
