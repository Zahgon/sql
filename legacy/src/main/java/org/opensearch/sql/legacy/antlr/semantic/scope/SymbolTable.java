/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.scope;

import static java.util.Collections.emptyMap;
import static java.util.Collections.emptyNavigableMap;
import java.util.EnumMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;

/**
 * Symbol table for symbol definition and resolution.
 */
public class SymbolTable {

    /**
     * Two-dimension hash table to manage symbols with type in different namespace
     */
    private final Map<Namespace, NavigableMap<String, TypeSupplier>> tableByNamespace = new EnumMap<>(Namespace.class);

    /**
     * Store symbol with the type. Create new map for namespace for the first time.
     *
     * @param symbol symbol to define
     * @param type symbol type
     */
    public void store(Symbol symbol, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up symbol in the namespace map.
     *
     * @param symbol symbol to look up
     * @return symbol type which is optional
     */
    public Optional<Type> lookup(Symbol symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up symbols by a prefix.
     *
     * @param prefix a symbol prefix
     * @return symbols starting with the prefix
     */
    public Map<String, Type> lookupByPrefix(Symbol prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up all symbols in the namespace.
     *
     * @param namespace a namespace
     * @return all symbols in the namespace map
     */
    public Map<String, Type> lookupAll(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if namespace map in empty (none definition)
     *
     * @param namespace a namespace
     * @return true for empty
     */
    public boolean isEmpty(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
