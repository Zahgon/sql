/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.esdomain.mapping;

import static java.util.Collections.emptyMap;
import java.util.Map;
import java.util.Objects;
import org.opensearch.cluster.metadata.MappingMetadata;
import org.opensearch.cluster.metadata.Metadata;

/**
 * <pre>
 * Index mappings in the cluster.
 * <p>
 * Sample:
 * indexMappings: {
 * 'accounts': typeMappings1,
 * 'logs':     typeMappings2
 * }
 * <p>
 * Difference between response of getMapping/clusterState and getFieldMapping:
 * <p>
 * 1) MappingMetadata:
 * ((Map) ((Map) (mapping.get("bank").get("account").sourceAsMap().get("properties"))).get("balance")).get("type")
 * <p>
 * 2) FieldMetadata:
 * ((Map) client.admin().indices().getFieldMappings(request).actionGet().mappings().get("bank")
 * .get("account").get("balance").sourceAsMap().get("balance")).get("type")
 * </pre>
 */
public class IndexMappings implements Mappings<FieldMappings> {

    public static final IndexMappings EMPTY = new IndexMappings();

    /**
     * Mapping from Index name to mappings of all fields in it
     */
    private final Map<String, FieldMappings> indexMappings;

    public IndexMappings() {
        this.indexMappings = emptyMap();
    }

    public IndexMappings(Metadata metaData) {
        this.indexMappings = buildMappings(metaData.indices(), indexMetaData -> new FieldMappings(indexMetaData.mapping()));
    }

    public IndexMappings(Map<String, MappingMetadata> mappings) {
        this.indexMappings = buildMappings(mappings, FieldMappings::new);
    }

    @Override
    public Map<String, FieldMappings> data() {
        throw new UnsupportedOperationException("STUB: not implemented");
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
