/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasource.model;

import java.util.HashMap;
import java.util.Map;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@EqualsAndHashCode
public class DataSourceType {

    public static final DataSourceType PROMETHEUS = new DataSourceType("PROMETHEUS");

    public static final DataSourceType OPENSEARCH = new DataSourceType("OPENSEARCH");

    public static final DataSourceType S3GLUE = new DataSourceType("S3GLUE");

    public static final DataSourceType SECURITY_LAKE = new DataSourceType("SECURITY_LAKE");

    // Map from uppercase DataSourceType name to DataSourceType object
    private static final Map<String, DataSourceType> knownValues = new HashMap<>();

    static {
        register(PROMETHEUS, OPENSEARCH, S3GLUE, SECURITY_LAKE);
    }

    private final String name;

    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register DataSourceType to be used in fromString method
     */
    public static void register(DataSourceType... dataSourceTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static DataSourceType fromString(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
