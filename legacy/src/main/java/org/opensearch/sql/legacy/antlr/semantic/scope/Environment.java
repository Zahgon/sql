/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.scope;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Environment for symbol and its attribute (type) in the current scope
 */
public class Environment {

    private final Environment parent;

    private final SymbolTable symbolTable;

    public Environment(Environment parent) {
        this.parent = parent;
        this.symbolTable = new SymbolTable();
    }

    /**
     * Define symbol with the type
     *
     * @param symbol symbol to define
     * @param type type
     */
    public void define(Symbol symbol, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve symbol in the environment
     *
     * @param symbol symbol to look up
     * @return type if exist
     */
    public Optional<Type> resolve(Symbol symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve symbol definitions by a prefix.
     *
     * @param prefix a prefix of symbol
     * @return all symbols with types that starts with the prefix
     */
    public Map<String, Type> resolveByPrefix(Symbol prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve all symbols in the namespace.
     *
     * @param namespace a namespace
     * @return all symbols in the namespace
     */
    public Map<String, Type> resolveAll(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Current environment is root and no any symbol defined
     */
    public boolean isEmpty(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Environment getParent() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
