/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage;

import static org.opensearch.sql.utils.SystemIndexUtils.isSystemIndex;
import java.util.Collection;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.DataSourceSchemaName;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.expression.function.FunctionResolver;
import org.opensearch.sql.opensearch.client.OpenSearchClient;
import org.opensearch.sql.opensearch.storage.system.OpenSearchSystemIndex;
import org.opensearch.sql.storage.StorageEngine;
import org.opensearch.sql.storage.Table;

/**
 * OpenSearch storage engine implementation.
 */
@RequiredArgsConstructor
public class OpenSearchStorageEngine implements StorageEngine {

    /**
     * OpenSearch client connection.
     */
    @Getter
    private final OpenSearchClient client;

    @Getter
    private final Settings settings;

    @Override
    public Collection<FunctionResolver> getFunctions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Table getTable(DataSourceSchemaName dataSourceSchemaName, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
