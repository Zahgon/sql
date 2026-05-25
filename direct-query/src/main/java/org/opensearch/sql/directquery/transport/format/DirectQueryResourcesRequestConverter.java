/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.transport.format;

import java.util.HashMap;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.opensearch.rest.RestRequest;
import org.opensearch.sql.directquery.rest.model.DirectQueryResourceType;
import org.opensearch.sql.directquery.rest.model.GetDirectQueryResourcesRequest;
import org.opensearch.sql.directquery.rest.model.WriteDirectQueryResourcesRequest;

/*
 * @opensearch.experimental
 */
@UtilityClass
public class DirectQueryResourcesRequestConverter {

    /**
     * Converts a RestRequest to a GetDirectQueryResourcesRequest.
     *
     * @param restRequest The REST request to convert
     * @return A configured GetDirectQueryResourcesRequest
     */
    public static GetDirectQueryResourcesRequest toGetDirectRestRequest(RestRequest restRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a RestRequest to a WriteDirectQueryResourcesRequest. Handles POST (create/update) and
     * DELETE operations.
     *
     * @param restRequest The REST request to convert
     * @return A configured WriteDirectQueryResourcesRequest
     */
    public static WriteDirectQueryResourcesRequest toWriteDirectRestRequest(RestRequest restRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
