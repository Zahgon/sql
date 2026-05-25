/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.utils;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.SQLObject;
import com.alibaba.druid.sql.ast.expr.SQLAllColumnExpr;
import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLIntegerExpr;
import com.alibaba.druid.sql.ast.expr.SQLNullExpr;
import com.alibaba.druid.sql.ast.expr.SQLNumericLiteralExpr;
import com.alibaba.druid.sql.ast.expr.SQLPropertyExpr;
import com.alibaba.druid.sql.ast.expr.SQLTextLiteralExpr;
import com.alibaba.druid.sql.ast.expr.SQLValuableExpr;
import com.alibaba.druid.sql.ast.expr.SQLVariantRefExpr;
import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import com.alibaba.druid.sql.ast.statement.SQLSelectQueryBlock;
import com.alibaba.druid.sql.ast.statement.SQLTableSource;
import com.alibaba.druid.sql.ast.statement.SQLUnionQuery;
import com.alibaba.druid.sql.parser.ParserException;
import com.alibaba.druid.sql.parser.SQLExprParser;
import com.alibaba.druid.sql.parser.Token;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.opensearch.action.admin.indices.get.GetIndexRequest;
import org.opensearch.action.admin.indices.get.GetIndexRequestBuilder;
import org.opensearch.sql.legacy.domain.IndexStatement;
import org.opensearch.sql.legacy.domain.KVValue;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.parser.ElasticSqlExprParser;
import org.opensearch.transport.client.Client;

public class Util {

    public static final String NESTED_JOIN_TYPE = "NestedJoinType";

    public static final String JOIN_AGGREGATION_ERROR_PREFIX = "JOIN queries do not support aggregations on the joined result.";

    public static final String DOC_REDIRECT_MESSAGE = " For more information, see ";

    public static final String OPENSEARCH_DOC_BASE_URL = "https://docs.opensearch.org/";

    public static final String LIMITATION_DOC_PATH = "/search-plugins/sql/limitation/";

    public static String joiner(List<KVValue> lists, String oper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object removeTableAilasFromField(Object expr, String tableAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object expr2Object(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object expr2Object(SQLExpr expr, String charWithQuote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getScriptValue(SQLExpr expr) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object getScriptValueWithQuote(SQLExpr expr, String quote) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFromJoinOrUnionTable(SQLExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static double[] KV2DoubleArr(List<KVValue> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String extendedToString(SQLExpr sqlExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String[] concatStringsArrays(String[] a1, String[] a2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object searchPathInMap(Map<String, Object> fieldsMap, String[] path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object deepSearchInMap(Map<String, Object> fieldsMap, String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean clearEmptyPaths(Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GetIndexRequestBuilder prepareIndexRequestBuilder(Client client, IndexStatement statement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SQLExpr toSqlExpr(String sql) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the OpenSearch major.minor version for documentation links. Converts "x.y.z" format to
     * "x.y".
     *
     * @param clazz The class to get package implementation version from
     * @return The major.minor version string, or "latest" if version cannot be determined
     */
    public static String getDocumentationVersion(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builds a complete OpenSearch documentation URL for JOIN aggregation limitation.
     *
     * @param clazz The class to get package implementation version from
     * @return Complete documentation URL with version
     */
    public static String getJoinAggregationDocumentationUrl(Class<?> clazz) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
