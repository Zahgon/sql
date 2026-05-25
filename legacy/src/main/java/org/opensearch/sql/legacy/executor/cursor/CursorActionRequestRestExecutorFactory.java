/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.cursor;

import org.opensearch.rest.RestRequest;
import org.opensearch.sql.legacy.executor.Format;

public class CursorActionRequestRestExecutorFactory {

    public static CursorAsyncRestExecutor createExecutor(RestRequest request, String cursorId, Format format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isCursorCloseRequest(final RestRequest request) {
        return request.path().endsWith("/_sql/close");
    }
}
