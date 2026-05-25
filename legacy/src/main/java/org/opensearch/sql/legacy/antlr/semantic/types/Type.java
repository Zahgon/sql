/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types;

import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.TYPE_ERROR;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.UNKNOWN;
import java.util.List;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.antlr.semantic.SemanticAnalysisException;
import org.opensearch.sql.legacy.antlr.visitor.Reducible;
import org.opensearch.sql.legacy.utils.StringUtils;

/**
 * Type interface which represents any type of symbol in the SQL.
 */
public interface Type extends Reducible {

    /**
     * Hide generic type ugliness and error check here in one place.
     */
    @SuppressWarnings("unchecked")
    @Override
    default <T extends Reducible> T reduce(List<T> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Type descriptive name
     *
     * @return name
     */
    String getName();

    /**
     * Check if current type is compatible with other of same type.
     *
     * @param other other type
     * @return true if compatible
     */
    default boolean isCompatible(Type other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Construct a new type by applying current constructor on other types. Constructor is a generic
     * conception that could be function, operator, join etc.
     *
     * @param others other types
     * @return a new type as result
     */
    Type construct(List<Type> others);

    /**
     * Return typical usage of current type
     *
     * @return usage string
     */
    String usage();
}
