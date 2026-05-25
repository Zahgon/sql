/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.request;

import java.util.Map;
import java.util.Optional;
import org.opensearch.sql.legacy.executor.Format;

/**
 * Utils class for parse the request params.
 */
public class SqlRequestParam {

    public static final String QUERY_PARAMS_FORMAT = "format";

    public static final String QUERY_PARAMS_PRETTY = "pretty";

    public static final String QUERY_PARAMS_ESCAPE = "escape";

    private static final String DEFAULT_RESPONSE_FORMAT = "jdbc";

    /**
     * Parse the pretty params to decide whether the response should be pretty formatted.
     *
     * @param requestParams request params.
     * @return return true if the response required pretty format, otherwise return false.
     */
    public static boolean isPrettyFormat(Map<String, String> requestParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Format getFormat(Map<String, String> requestParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse the request params and return the {@link Format} of the response
     *
     * @param requestParams request params
     * @return The response Format.
     */
    public static Format getFormat(Map<String, String> requestParams, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean getEscapeOption(Map<String, String> requestParams) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
