/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasources.utils;

import static org.opensearch.core.xcontent.XContentParserUtils.ensureExpectedToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.StringUtils;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.common.xcontent.XContentType;
import org.opensearch.core.xcontent.DeprecationHandler;
import org.opensearch.core.xcontent.NamedXContentRegistry;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasource.model.DataSourceStatus;
import org.opensearch.sql.datasource.model.DataSourceType;

/**
 * Utitlity class to serialize and deserialize objects in XContent.
 */
@UtilityClass
public class XContentParserUtils {

    public static final String NAME_FIELD = "name";

    public static final String DESCRIPTION_FIELD = "description";

    public static final String CONNECTOR_FIELD = "connector";

    public static final String PROPERTIES_FIELD = "properties";

    public static final String ALLOWED_ROLES_FIELD = "allowedRoles";

    public static final String RESULT_INDEX_FIELD = "resultIndex";

    public static final String STATUS_FIELD = "status";

    /**
     * Convert xcontent parser to DataSourceMetadata.
     *
     * @param parser parser.
     * @return DataSourceMetadata {@link DataSourceMetadata}
     * @throws IOException IOException.
     */
    public static DataSourceMetadata toDataSourceMetadata(XContentParser parser) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, Object> toMap(XContentParser parser) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts json string to DataSourceMetadata.
     *
     * @param json jsonstring.
     * @return DataSourceMetadata {@link DataSourceMetadata}
     * @throws IOException IOException.
     */
    public static DataSourceMetadata toDataSourceMetadata(String json) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts json string to Map.
     *
     * @param json jsonstring.
     * @return DataSourceData
     * @throws IOException IOException.
     */
    public static Map<String, Object> toMap(String json) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts DataSourceMetadata to XContentBuilder.
     *
     * @param metadata metadata.
     * @return XContentBuilder {@link XContentBuilder}
     * @throws Exception Exception.
     */
    public static XContentBuilder convertToXContent(DataSourceMetadata metadata) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
