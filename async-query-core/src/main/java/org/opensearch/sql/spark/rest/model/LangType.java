/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.rest.model;

/**
 * Language type accepted in async query apis.
 */
public enum LangType {

    SQL("sql"), PPL("ppl"), PROMQL("promql");

    private final String text;

    LangType(String text) {
        this.text = text;
    }

    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get LangType from text.
     *
     * @param text text.
     * @return LangType {@link LangType}.
     */
    public static LangType fromString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
