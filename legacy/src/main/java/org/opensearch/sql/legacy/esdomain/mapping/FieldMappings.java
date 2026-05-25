/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.esdomain.mapping;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import org.json.JSONObject;
import org.opensearch.cluster.metadata.MappingMetadata;

/**
 * <pre>
 * Field mappings in a specific type.
 * <p>
 * Sample:
 * fieldMappings: {
 * 'properties': {
 * 'balance': {
 * 'type': long
 * },
 * 'age': {
 * 'type': integer
 * },
 * 'state': {
 * 'type': text
 * }
 * 'name': {
 * 'type': text
 * 'fields': {
 * 'keyword': {
 * 'type': keyword,
 * 'ignore_above': 256
 * }}}}}
 * </pre>
 */
@SuppressWarnings("unchecked")
public class FieldMappings implements Mappings<Map<String, Object>> {

    private static final String PROPERTIES = "properties";

    /**
     * Mapping from field name to its type
     */
    private final Map<String, Object> fieldMappings;

    public FieldMappings(MappingMetadata mappings) {
        fieldMappings = mappings.sourceAsMap();
    }

    public FieldMappings(Map<String, Map<String, Object>> mapping) {
        Map<String, Object> finalMapping = new HashMap<>();
        finalMapping.put(PROPERTIES, mapping);
        fieldMappings = finalMapping;
    }

    @Override
    public boolean has(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Different from default implementation that search mapping for path is required
     */
    @Override
    public Map<String, Object> mapping(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, Map<String, Object>> data() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flat(BiConsumer<String, String> func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private void flatMappings(Map<String, Map<String, Object>> mappings, Optional<String> path, BiConsumer<String, String> func) {
        mappings.forEach((fieldName, mapping) -> {
            String fullFieldName = path.map(s -> s + "." + fieldName).orElse(fieldName);
            String type = (String) mapping.getOrDefault("type", "object");
            func.accept(fullFieldName, type);
            if (mapping.containsKey("fields")) {
                ((Map<String, Map<String, Object>>) mapping.get("fields")).forEach((innerFieldName, innerMapping) -> func.accept(fullFieldName + "." + innerFieldName, (String) innerMapping.getOrDefault("type", "object")));
            }
            if (mapping.containsKey("properties")) {
                flatMappings((Map<String, Map<String, Object>>) mapping.get("properties"), Optional.of(fullFieldName), func);
            }
        });
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
