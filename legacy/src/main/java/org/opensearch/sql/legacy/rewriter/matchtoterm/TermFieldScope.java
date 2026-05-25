/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.matchtoterm;

import java.util.*;
import org.json.JSONObject;
import org.opensearch.sql.legacy.esdomain.mapping.FieldMappings;
import org.opensearch.sql.legacy.esdomain.mapping.IndexMappings;

/**
 * Index Mapping information in current query being visited.
 */
public class TermFieldScope {

    // mapper => index, type, field_name, FieldMappingMetaData
    private IndexMappings mapper;

    private FieldMappings finalMapping;

    private Map<String, String> aliases;

    public TermFieldScope() {
        this.mapper = IndexMappings.EMPTY;
        this.aliases = new HashMap<>();
    }

    public Map<String, String> getAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAliases(Map<String, String> aliases) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IndexMappings getMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMapper(IndexMappings mapper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<Map<String, Object>> resolveFieldMapping(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String pretty(Map<String, Object> mapping) {
        return new JSONObject(mapping).toString().replaceAll("\"", "");
    }
}
