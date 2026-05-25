/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter.nestedfield;

import static com.alibaba.druid.sql.ast.statement.SQLJoinTableSource.JoinType;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Nested field information in current query being visited.
 */
class Scope {

    /**
     * Join Type as passed in the actual SQL subquery
     */
    private JoinType actualJoinType;

    /**
     * Alias of parent such as alias "t" of parent table "team" in "FROM team t, t.employees e"
     */
    private String parentAlias;

    /**
     * Mapping from nested field path alias to path full name in FROM. eg. e in {e => employees} in
     * "FROM t.employees e"
     */
    private final Map<String, String> aliasFullPaths = new HashMap<>();

    /**
     * Mapping from binary operation condition (in WHERE) to nested field tag (full path for nested,
     * EMPTY for non-nested field)
     */
    private final Map<SQLBinaryOpExpr, String> conditionTags = new IdentityHashMap<>();

    String getParentAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setParentAlias(String parentAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addAliasFullPath(String alias, String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getFullPath(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isAnyNestedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Set<String> getAliases() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    String getConditionTag(SQLBinaryOpExpr expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void addConditionTag(SQLBinaryOpExpr expr, String tag) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    JoinType getActualJoinType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void setActualJoinType(JoinType joinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
