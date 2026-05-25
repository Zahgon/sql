/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.plugin.transport;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import lombok.Getter;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.core.common.io.stream.InputStreamStreamInput;
import org.opensearch.core.common.io.stream.OutputStreamStreamOutput;
import org.opensearch.core.common.io.stream.StreamInput;
import org.opensearch.core.common.io.stream.StreamOutput;

public class TransportPPLQueryResponse extends ActionResponse {

    @Getter
    private final String result;

    @Getter
    private final String contentType;

    public TransportPPLQueryResponse(String result) {
        this.result = result;
        this.contentType = "application/json; charset=UTF-8";
    }

    public TransportPPLQueryResponse(String result, String contentType) {
        this.result = result;
        this.contentType = contentType;
    }

    public TransportPPLQueryResponse(StreamInput in) throws IOException {
        super(in);
        result = in.readString();
        contentType = in.readString();
    }

    @Override
    public void writeTo(StreamOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TransportPPLQueryResponse fromActionResponse(ActionResponse actionResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
