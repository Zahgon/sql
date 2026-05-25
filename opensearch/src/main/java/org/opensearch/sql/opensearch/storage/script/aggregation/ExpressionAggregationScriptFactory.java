/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.aggregation;

import java.util.Map;
import lombok.EqualsAndHashCode;
import org.opensearch.script.AggregationScript;
import org.opensearch.search.lookup.SearchLookup;
import org.opensearch.sql.expression.Expression;

/**
 * Aggregation Expression script factory that generates leaf factory.
 */
@EqualsAndHashCode
public class ExpressionAggregationScriptFactory implements AggregationScript.Factory {

    private final Expression expression;

    public ExpressionAggregationScriptFactory(Expression expression) {
        this.expression = expression;
    }

    @Override
    public boolean isResultDeterministic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AggregationScript.LeafFactory newFactory(Map<String, Object> params, SearchLookup lookup) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
