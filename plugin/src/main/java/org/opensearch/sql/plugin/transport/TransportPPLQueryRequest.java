/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.plugin.transport;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;
import org.json.JSONObject;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestValidationException;
import org.opensearch.core.common.io.stream.InputStreamStreamInput;
import org.opensearch.core.common.io.stream.OutputStreamStreamOutput;
import org.opensearch.core.common.io.stream.StreamInput;
import org.opensearch.core.common.io.stream.StreamOutput;
import org.opensearch.core.tasks.TaskId;
import org.opensearch.sql.ppl.domain.PPLQueryRequest;
import org.opensearch.sql.protocol.response.format.Format;
import org.opensearch.sql.protocol.response.format.JsonResponseFormatter;

@RequiredArgsConstructor
public class TransportPPLQueryRequest extends ActionRequest {

    public static final TransportPPLQueryRequest NULL = new TransportPPLQueryRequest("", null, "");

    private final String pplQuery;

    @Getter
    private final JSONObject jsonContent;

    @Getter
    private final String path;

    @Getter
    private String format = "";

    @Getter
    private String explainMode;

    @Setter
    @Getter
    @Accessors(fluent = true)
    private boolean sanitize = true;

    @Setter
    @Getter
    @Accessors(fluent = true)
    private JsonResponseFormatter.Style style = JsonResponseFormatter.Style.COMPACT;

    @Setter
    @Getter
    @Accessors(fluent = true)
    private boolean profile = false;

    @Setter
    @Getter
    @Accessors(fluent = true)
    private String queryId = null;

    /**
     * Constructor of TransportPPLQueryRequest from PPLQueryRequest.
     */
    public TransportPPLQueryRequest(PPLQueryRequest pplQueryRequest) {
        pplQuery = pplQueryRequest.getRequest();
        jsonContent = pplQueryRequest.getJsonContent();
        path = pplQueryRequest.getPath();
        format = pplQueryRequest.getFormat();
        sanitize = pplQueryRequest.sanitize();
        style = pplQueryRequest.style();
        profile = pplQueryRequest.profile();
        explainMode = pplQueryRequest.mode().getModeName();
        queryId = pplQueryRequest.queryId();
    }

    /**
     * Constructor of TransportPPLQueryRequest from StreamInput.
     */
    public TransportPPLQueryRequest(StreamInput in) throws IOException {
        super(in);
        pplQuery = in.readOptionalString();
        format = in.readOptionalString();
        explainMode = in.readOptionalString();
        String jsonContentString = in.readOptionalString();
        jsonContent = jsonContentString != null ? new JSONObject(jsonContentString) : null;
        path = in.readOptionalString();
        sanitize = in.readBoolean();
        style = in.readEnum(JsonResponseFormatter.Style.class);
        profile = in.readBoolean();
        queryId = in.readOptionalString();
    }

    /**
     * Re-create the object from the actionRequest.
     */
    public static TransportPPLQueryRequest fromActionRequest(final ActionRequest actionRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeTo(StreamOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if request is to explain rather than execute the query.
     *
     * @return true if it is an explain request
     */
    public boolean isExplainRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if request is for grammar metadata endpoint.
     *
     * @return true if it is a grammar metadata request
     */
    public boolean isGrammarRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Decide on the formatter by the requested format.
     */
    public Format format() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequestValidationException validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public PPLQueryTask createTask(long id, String type, String action, TaskId parentTaskId, Map<String, String> headers) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert to PPLQueryRequest.
     */
    public PPLQueryRequest toPPLQueryRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
