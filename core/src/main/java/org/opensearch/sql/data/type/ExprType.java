/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.type;

import static org.opensearch.sql.data.type.ExprCoreType.UNKNOWN;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;

/**
 * The Type of {@link Expression} and {@link ExprValue}.
 */
public interface ExprType {

    /**
     * Is compatible with other types.
     */
    default boolean isCompatible(ExprType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Should cast this type to other type or not. By default, cast is always required if the given
     * type is different from this type.
     *
     * @param other other data type
     * @return true if cast is required, otherwise false
     */
    default boolean shouldCast(ExprType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the parent type.
     */
    default List<ExprType> getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the type name.
     */
    String typeName();

    /**
     * Get the legacy type name for old engine.
     */
    default String legacyTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the original path. Types like alias type will set the actual path in field property.
     */
    default Optional<String> getOriginalPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the original expr path. Types like alias type should be derived from the type of the
     * original field.
     */
    default ExprType getOriginalExprType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the original data type. Types like alias type should be derived from the type of the
     * original field.
     */
    default ExprType getOriginalType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
