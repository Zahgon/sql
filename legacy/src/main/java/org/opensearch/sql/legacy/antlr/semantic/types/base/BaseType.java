/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types.base;

import java.util.List;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Base type interface
 */
public interface BaseType extends Type {

    @Override
    default Type construct(List<Type> others) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default String usage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
