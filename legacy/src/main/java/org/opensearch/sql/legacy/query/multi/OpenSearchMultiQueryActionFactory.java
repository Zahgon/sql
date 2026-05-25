/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.multi;

import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.query.QueryAction;
import org.opensearch.transport.client.Client;

/**
 * Created by Eliran on 19/8/2016.
 */
public class OpenSearchMultiQueryActionFactory {

    public static QueryAction createMultiQueryAction(Client client, MultiQuerySelect multiSelect) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
