/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasource.model;

/**
 * Enum for capturing the current datasource status.
 */
public enum DataSourceStatus {

    ACTIVE("active"), DISABLED("disabled");

    private final String text;

    DataSourceStatus(String text) {
        this.text = text;
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get DataSourceStatus from text.
     *
     * @param text text.
     * @return DataSourceStatus {@link DataSourceStatus}.
     */
    public static DataSourceStatus fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
