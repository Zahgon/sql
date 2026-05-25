/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.esdomain.mapping;

import java.util.Collection;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Mappings interface to provide default implementation (minimal set of Map methods) for subclass in
 * hierarchy.
 *
 * @param <T> Type of nested mapping
 */
public interface Mappings<T> {

    default boolean has(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Collection<String> allNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T mapping(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T firstMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default Collection<T> allMappings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, T> data();

    /**
     * Build a map from an existing map by applying provided function to each value.
     */
    default <X, Y> Map<String, Y> buildMappings(Map<String, X> mappings, Function<X, Y> func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
