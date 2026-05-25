/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

/**
 * Represents the from clause. Contains index and type which the query refer to.
 */
public class From {

    private String index;

    private String alias;

    /**
     * Extract index and type from the 'from' string
     *
     * @param from The part after the FROM keyword.
     */
    public From(String from) {
        index = from;
    }

    public From(String from, String alias) {
        this(from);
        this.alias = alias;
    }

    public String getIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIndex(String index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlias(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
