/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.response.error;

import lombok.experimental.UtilityClass;
import org.opensearch.OpenSearchException;
import org.opensearch.sql.common.error.ErrorReport;

@UtilityClass
public class ErrorMessageFactory {

    /**
     * Create error message based on the exception type. Exceptions of OpenSearch exception type and
     * exceptions with wrapped OpenSearch exception causes should create {@link
     * OpenSearchErrorMessage}. ErrorReport exceptions preserve their context information.
     *
     * @param e exception to create error message
     * @param status exception status code
     * @return error message
     */
    public static ErrorMessage createErrorMessage(Throwable e, int status) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected static Throwable unwrapCause(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
