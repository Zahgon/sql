/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.transport.model;

import lombok.Getter;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestValidationException;
import org.opensearch.core.common.io.stream.StreamInput;
import org.opensearch.core.common.io.stream.StreamOutput;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesRequest;
import java.io.IOException;
import java.util.Collections;

/*
 * @opensearch.experimental
 */
@Getter
public class WriteDirectQueryResourcesActionRequest extends ActionRequest {

    private final WriteDirectQueryResourcesRequest directQueryRequest;

    public WriteDirectQueryResourcesActionRequest(WriteDirectQueryResourcesRequest directQueryRequest) {
        super();
        this.directQueryRequest = directQueryRequest;
    }

    public WriteDirectQueryResourcesActionRequest(StreamInput in) throws IOException {
        WriteDirectQueryResourcesRequest request = new WriteDirectQueryResourcesRequest();
        request.setDataSource(in.readOptionalString());
        String resourceTypeStr = in.readOptionalString();
        if (resourceTypeStr != null) {
            request.setResourceTypeFromString(resourceTypeStr);
        }
        request.setResourceName(in.readOptionalString());
        request.setRequest(in.readOptionalString());
        request.setRequestOptions(in.readMap(StreamInput::readString, StreamInput::readString));
        request.setGroupName(in.readOptionalString());
        Boolean deleteValue = in.readOptionalBoolean();
        request.setDelete(deleteValue != null ? deleteValue : false);
        this.directQueryRequest = request;
    }

    @Override
    public void writeTo(StreamOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequestValidationException validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
