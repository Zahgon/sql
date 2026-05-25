/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.filter.lucene;

import lombok.RequiredArgsConstructor;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.query.QueryBuilders;
import org.opensearch.index.query.RangeQueryBuilder;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprType;

/**
 * Lucene query that builds range query for non-quality comparison.
 */
@RequiredArgsConstructor
public class RangeQuery extends LuceneQuery {

    public enum Comparison {

        LT, GT, LTE, GTE, BETWEEN
    }

    /**
     * Comparison that range query build for.
     */
    private final Comparison comparison;

    @Override
    protected QueryBuilder doBuild(String fieldName, ExprType fieldType, ExprValue literal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
