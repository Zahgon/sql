/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents abstract query. every query has indexes, types, and where clause.
 */
public abstract class Query implements QueryStatement {

    private Where where = null;

    private final List<From> from = new ArrayList<>();

    public Where getWhere() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setWhere(Where where) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<From> getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the indexes the query refer to.
     *
     * @return list of strings, the indexes names
     */
    public String[] getIndexArr() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
