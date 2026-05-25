/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.format;

import org.json.JSONObject;
import org.opensearch.core.rest.RestStatus;

public class ErrorMessage<E extends Exception> {

    protected final E exception;

    private final int status;

    private final String type;

    private final String reason;

    private final String details;

    public ErrorMessage(E exception, int status) {
        this.exception = exception;
        this.status = status;
        this.type = fetchType();
        this.reason = fetchReason();
        this.details = fetchDetails();
    }

    private String fetchType() {
        return exception.getClass().getSimpleName();
    }

    protected String fetchReason() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String fetchDetails() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String emptyStringIfNull(String str) {
        return str != null ? str : "";
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JSONObject getErrorAsJson() {
        JSONObject errorJson = new JSONObject();
        errorJson.put("type", type);
        errorJson.put("reason", reason);
        errorJson.put("details", details);
        return errorJson;
    }
}
