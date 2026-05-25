/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types;

import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.TYPE_ERROR;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.UNKNOWN;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.antlr.semantic.types.special.Generic;
import org.opensearch.sql.legacy.utils.StringUtils;

/**
 * Type expression representing specification(s) of constructor such as function, operator etc. Type
 * expression has to be an interface with default methods because most subclass needs to be Enum.
 */
public interface TypeExpression extends Type {

    @Override
    default Type construct(List<Type> actualArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Each type expression may be overloaded and include multiple specifications.
     *
     * @return all valid specifications or empty which means not implemented yet
     */
    TypeExpressionSpec[] specifications();

    /**
     * A specification is combination of a construct function and arg types for a type expression
     * (represent a constructor)
     */
    class TypeExpressionSpec {

        Type[] argTypes;

        Function<Type[], Type> constructFunc;

        public TypeExpressionSpec map(Type... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TypeExpressionSpec to(Function<Type[], Type> constructFunc) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Return a base type no matter what's the arg types Mostly this is used for empty arg types
         */
        public TypeExpressionSpec to(Type returnType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isCompatible(TypeExpressionSpec otherSpec) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
