/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.data.type;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import lombok.Getter;
import org.opensearch.sql.data.type.ExprType;

/**
 * The type of alias. See <a
 * href="https://opensearch.org/docs/latest/opensearch/supported-field-types/alias/">doc</a>
 */
public class OpenSearchAliasType extends OpenSearchDataType {

    public static final String typeName = "alias";

    public static final String pathPropertyName = "path";

    public static final Set<MappingType> objectFieldTypes = Set.of(MappingType.Object, MappingType.Nested);

    private final String path;

    @Getter
    private final OpenSearchDataType originalType;

    public OpenSearchAliasType(String path, OpenSearchDataType type) {
        super(type.getExprCoreType());
        if (type instanceof OpenSearchAliasType) {
            throw new IllegalStateException(String.format("Alias field cannot refer to the path [%s] of alias type", path));
        } else if (objectFieldTypes.contains(type.getMappingType())) {
            throw new IllegalStateException(String.format("Alias field cannot refer to the path [%s] of object type", path));
        }
        this.path = path;
        this.originalType = type;
    }

    @Override
    public Optional<String> getOriginalPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType getOriginalExprType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType getExprType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public OpenSearchDataType cloneEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isCompatible(ExprType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<ExprType> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String typeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String legacyTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean shouldCast(ExprType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
