/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.cursor;

/**
 * A placeholder Cursor implementation to work with non-paginated queries.
 */
public class NullCursor implements Cursor {

    private final CursorType type = CursorType.NULL;

    @Override
    public String generateCursorId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public CursorType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NullCursor from(String cursorId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
