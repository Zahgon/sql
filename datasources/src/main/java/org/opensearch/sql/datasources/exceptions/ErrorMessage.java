/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasources.exceptions;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import lombok.Getter;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.sql.utils.SerializeUtils;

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

    private JsonObject getErrorAsJson() {
        JsonObject errorJson = new JsonObject();
        errorJson.addProperty("type", type);
        errorJson.addProperty("reason", reason);
        errorJson.addProperty("details", details);
        return errorJson;
    }
}
