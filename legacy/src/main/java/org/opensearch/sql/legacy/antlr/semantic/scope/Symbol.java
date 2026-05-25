/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.scope;

/**
 * Symbol in the scope
 */
public class Symbol {

    private final Namespace namespace;

    private final String name;

    public Symbol(Namespace namespace, String name) {
        this.namespace = namespace;
        this.name = name;
    }

    public Namespace getNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
