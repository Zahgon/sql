/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.dispatcher.model;

public enum JobType {

    INTERACTIVE("interactive"), STREAMING("streaming"), REFRESH("refresh"), BATCH("batch");

    private final String text;

    JobType(String text) {
        this.text = text;
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get JobType from text.
     *
     * @param text text.
     * @return JobType {@link JobType}.
     */
    public static JobType fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
