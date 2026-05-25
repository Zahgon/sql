/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types.special;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Combination of multiple types, ex. function arguments
 */
public class Product implements Type {

    @Getter
    private final List<Type> types;

    public Product(List<Type> itemTypes) {
        types = Collections.unmodifiableList(itemTypes);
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
    public Type construct(List<Type> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Perform two-way compatibility check here which is different from normal type expression
     */
    private boolean isCompatibleEitherWay(Type type1, Type type2) {
        return type1.isCompatible(type2) || type2.isCompatible(type1);
    }
}
