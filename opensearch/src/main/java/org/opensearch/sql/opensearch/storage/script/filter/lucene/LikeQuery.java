/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.filter.lucene;

import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.query.QueryBuilders;
import org.opensearch.index.query.WildcardQueryBuilder;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.LiteralExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.storage.script.StringUtils;
import org.opensearch.sql.opensearch.storage.script.filter.FilterQueryBuilder.ScriptQueryUnSupportedException;

public class LikeQuery extends LuceneQuery {

    @Override
    public QueryBuilder doBuild(String fieldName, ExprType fieldType, ExprValue literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public QueryBuilder doBuild(String fieldName, ExprType fieldType, ExprValue literal1, ExprValue literal2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Though WildcardQueryBuilder is required, LikeQuery needed its own class as it is not a
     * relevance function which wildcard_query is. The arguments in LIKE are of type
     * ReferenceExpression while wildcard_query are of type NamedArgumentExpression
     */
    protected WildcardQueryBuilder createBuilder(String field, String query, Boolean caseSensitive) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Verify if the function supports like/wildcard query. Prefer to run wildcard query for keyword
     * type field. For text type field, it doesn't support cross term match because OpenSearch
     * internally break text to multiple terms and apply wildcard matching one by one, which is not
     * same behavior with regular like function without pushdown.
     *
     * @param func function Input function expression
     * @return boolean
     */
    @Override
    public boolean canSupport(FunctionExpression func) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
