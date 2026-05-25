/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.utils;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.lang.LangSpec;

/**
 * System Index Utils. Todo. Find the better name for this class.
 */
@UtilityClass
public class SystemIndexUtils {

    public static final String TABLE_NAME_FOR_TABLES_INFO = "tables";

    /**
     * The suffix of all the system tables.
     */
    private static final String SYS_TABLES_SUFFIX = "ODFE_SYS_TABLE";

    /**
     * The suffix of all the meta tables.
     */
    private static final String SYS_META_SUFFIX = "META_" + SYS_TABLES_SUFFIX;

    /**
     * The suffix of all the table mappings.
     */
    private static final String SYS_MAPPINGS_SUFFIX = "MAPPINGS_" + SYS_TABLES_SUFFIX;

    /**
     * The ALL.META_ODFE_SYS_TABLE contain all the table info.
     */
    public static final String TABLE_INFO = "ALL." + SYS_META_SUFFIX;

    public static final String DATASOURCES_TABLE_NAME = ".DATASOURCES";

    public static Boolean isSystemIndex(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compose system mapping table.
     *
     * @return system mapping table.
     */
    public static String mappingTable(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String mappingTable(String indexName, LangSpec langSpec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Encodes the language specification into a system mappings suffix.
     *
     * <p>The returned suffix is composed of the language name (e.g., "SQL" or "PPL") concatenated
     * with an underscore and the system mappings suffix constant. For example:
     * "SQL_MAPPINGS_ODFE_SYS_TABLE".
     *
     * @param spec the language specification.
     * @return the encoded system mappings suffix.
     */
    public static String encodeLangSpec(LangSpec spec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Extracts the language specification from a given system mappings suffix.
     *
     * <p>This method expects the suffix to start with the language name followed by an underscore.
     * For example, given "SQL_MAPPINGS_ODFE_SYS_TABLE", it extracts "SQL" and returns the
     * corresponding language specification via {@link LangSpec#fromLanguage(String)}. If the expected
     * format is not met, the default SQL specification is returned.
     *
     * @param systemMappingsSuffix the system mappings suffix.
     * @return the language specification extracted from the suffix, or {@link LangSpec#SQL_SPEC} if
     *     the format is invalid.
     */
    public static LangSpec extractLangSpec(String systemMappingsSuffix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build the {@link SystemTable}.
     *
     * @return {@link SystemTable}
     */
    public static SystemTable systemTable(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * System Table.
     */
    public interface SystemTable {

        String getTableName();

        default LangSpec getLangSpec() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default boolean isSystemInfoTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        default boolean isMetaInfoTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * System Info Table.
     */
    @Getter
    @RequiredArgsConstructor
    public static class SystemInfoTable implements SystemTable {

        private final String tableName;

        public boolean isSystemInfoTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * System Table.
     */
    @Getter
    @RequiredArgsConstructor
    public static class MetaInfoTable implements SystemTable {

        private final String tableName;

        private final LangSpec langSpec;

        public boolean isMetaInfoTable() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
