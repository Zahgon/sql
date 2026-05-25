/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.syntax;

import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.misc.Interval;

/**
 * Custom stream to convert character to upper case for case insensitive grammar before sending to
 * lexer.
 */
public class CaseInsensitiveCharStream implements CharStream {

    /**
     * Character stream
     */
    private final CharStream charStream;

    public CaseInsensitiveCharStream(String sql) {
        this.charStream = CharStreams.fromString(sql);
    }

    @Override
    public String getText(Interval interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void consume() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int LA(int i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int mark() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void release(int marker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int index() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void seek(int index) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSourceName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
