/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.join;

import org.opensearch.sql.legacy.domain.JoinSelect;
import org.opensearch.sql.legacy.domain.Where;
import org.opensearch.sql.legacy.domain.hints.Hint;
import org.opensearch.sql.legacy.domain.hints.HintType;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.transport.client.Client;

/**
 * Created by Eliran on 15/9/2015.
 */
public class OpenSearchNestedLoopsQueryAction extends OpenSearchJoinQueryAction {

    public OpenSearchNestedLoopsQueryAction(Client client, JoinSelect joinSelect) {
        super(client, joinSelect);
    }

    @Override
    protected void fillSpecificRequestBuilder(JoinRequestBuilder requestBuilder) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected JoinRequestBuilder createSpecificBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void updateRequestWithHints(JoinRequestBuilder requestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String removeAlias(String field) {
        String alias = joinSelect.getFirstTable().getAlias();
        if (!field.startsWith(alias + ".")) {
            alias = joinSelect.getSecondTable().getAlias();
        }
        return field.replace(alias + ".", "");
    }
}
