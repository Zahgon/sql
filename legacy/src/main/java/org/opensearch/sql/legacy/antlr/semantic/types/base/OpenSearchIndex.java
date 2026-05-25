/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types.base;

import java.util.Objects;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Index type is not Enum because essentially each index is a brand new type.
 */
public class OpenSearchIndex implements BaseType {

    public enum IndexType {

        INDEX, NESTED_FIELD, INDEX_PATTERN
    }

    private final String indexName;

    private final IndexType indexType;

    public OpenSearchIndex(String indexName, IndexType indexType) {
        this.indexName = indexName;
        this.indexType = indexType;
    }

    public IndexType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCompatible(Type other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
