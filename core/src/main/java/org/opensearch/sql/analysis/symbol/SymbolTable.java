/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.analysis.symbol;

import static java.util.Collections.emptyMap;
import static java.util.Collections.emptyNavigableMap;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.TreeMap;
import org.opensearch.sql.data.type.ExprType;

/**
 * Symbol table for symbol definition and resolution.
 */
public class SymbolTable {

    /**
     * Two-dimension hash table to manage symbols with type in different namespace.
     */
    private final Map<Namespace, NavigableMap<String, ExprType>> tableByNamespace = new EnumMap<>(Namespace.class);

    /**
     * Two-dimension hash table to manage symbols with type in different namespace. Comparing with
     * tableByNamespace, orderedTable use the LinkedHashMap to keep the order of symbol.
     */
    private final Map<Namespace, LinkedHashMap<String, ExprType>> orderedTable = new EnumMap<>(Namespace.class);

    /**
     * Store symbol with the type. Create new map for namespace for the first time.
     *
     * @param symbol symbol to define
     * @param type symbol type
     */
    public void store(Symbol symbol, ExprType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Remove a symbol from SymbolTable.
     */
    public void remove(Symbol symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up symbol in the namespace map.
     *
     * @param symbol symbol to look up
     * @return symbol type which is optional
     */
    public Optional<ExprType> lookup(Symbol symbol) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up symbols by a prefix.
     *
     * @param prefix a symbol prefix
     * @return symbols starting with the prefix
     */
    public Map<String, ExprType> lookupByPrefix(Symbol prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up all top level symbols in the namespace. this function is mainly used by SELECT * use
     * case to get the top level fields Todo. currently, the top level fields is the field which
     * doesn't include "." in the name or the prefix doesn't exist in the symbol table. e.g. The
     * symbol table includes person, person.name, person/2.0. person, is the top level field
     * person.name, isn't the top level field, because the prefix (person) in symbol table person/2.0,
     * is the top level field, because the prefix (person/2) isn't in symbol table
     *
     * @param namespace a namespace
     * @return all symbols in the namespace map
     */
    public Map<String, ExprType> lookupAllFields(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Look up all top level symbols in the namespace.
     *
     * @param namespace a namespace
     * @return all symbols in the namespace map
     */
    public Map<String, ExprType> lookupAllTupleFields(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if namespace map in empty (none definition).
     *
     * @param namespace a namespace
     * @return true for empty
     */
    public boolean isEmpty(Namespace namespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
