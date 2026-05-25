/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.response.error;

import lombok.Getter;
import org.json.JSONObject;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.sql.common.error.ErrorReport;

/**
 * Error Message.
 */
public class ErrorMessage {

    protected final Throwable exception;

    private final int status;

    @Getter
    private final String type;

    @Getter
    private final String reason;

    @Getter
    private final String details;

    /**
     * Error Message Constructor.
     */
    public ErrorMessage(Throwable exception, int status) {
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
        if (exception instanceof ErrorReport errorReport) {
            JSONObject errorJson = new JSONObject(errorReport.toJsonMap());
            // Add 'reason' field for backward compatibility with existing clients
            // Use the underlying exception message as 'reason' (broad error description)
            // while 'details' contains the more precise handwritten message
            if (!errorJson.has("reason")) {
                Exception cause = errorReport.getCause();
                String reasonMessage = cause.getLocalizedMessage() != null ? cause.getLocalizedMessage() : cause.getMessage();
                if (reasonMessage != null) {
                    errorJson.put("reason", reasonMessage);
                }
            }
            return errorJson;
        }
        JSONObject errorJson = new JSONObject();
        errorJson.put("type", type);
        errorJson.put("reason", reason);
        errorJson.put("details", details);
        return errorJson;
    }
}
