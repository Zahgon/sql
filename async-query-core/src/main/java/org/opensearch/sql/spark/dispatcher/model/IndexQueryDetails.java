/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.dispatcher.model;

import static org.apache.commons.lang3.StringUtils.strip;
import java.util.Set;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;
import org.opensearch.sql.spark.flint.FlintIndexType;

/**
 * Index details in an async query.
 */
@Getter
@EqualsAndHashCode
public class IndexQueryDetails {

    public static final String STRIP_CHARS = "`";

    private static final Set<Character> INVALID_INDEX_NAME_CHARS = Set.of(' ', ',', ':', '"', '+', '/', '\\', '|', '?', '#', '>', '<');

    private String indexName;

    private FullyQualifiedTableName fullyQualifiedTableName;

    // by default, auto_refresh = false;
    private IndexQueryActionType indexQueryActionType;

    private FlintIndexOptions flintIndexOptions;

    // materialized view special case where
    // table name and mv name are combined.
    private String mvName;

    private String mvQuery;

    private FlintIndexType indexType;

    private IndexQueryDetails() {
    }

    public static IndexQueryDetailsBuilder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Builder class
    public static class IndexQueryDetailsBuilder {

        private final IndexQueryDetails indexQueryDetails;

        public IndexQueryDetailsBuilder() {
            indexQueryDetails = new IndexQueryDetails();
        }

        public IndexQueryDetailsBuilder indexName(String indexName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder fullyQualifiedTableName(FullyQualifiedTableName tableName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder indexQueryActionType(IndexQueryActionType indexQueryActionType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder indexOptions(FlintIndexOptions flintIndexOptions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder mvName(String mvName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder mvQuery(String mvQuery) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetailsBuilder indexType(FlintIndexType indexType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public IndexQueryDetails build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public String openSearchIndexName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * Percent-encode invalid OpenSearch index name characters.
   */
    private String percentEncode(String indexName) {
        StringBuilder builder = new StringBuilder(indexName.length());
        for (char ch : indexName.toCharArray()) {
            if (INVALID_INDEX_NAME_CHARS.contains(ch)) {
                builder.append(String.format("%%%02X", (int) ch));
            } else {
                builder.append(ch);
            }
        }
        return builder.toString();
    }
}
