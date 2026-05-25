/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.ExpressionNodeVisitor;

/**
 * NamedAggregator expression that represents expression with name. Please see more details in
 * associated unresolved expression operator<br>
 * {@link org.opensearch.sql.ast.expression.Alias}.
 */
@EqualsAndHashCode(callSuper = false)
public class NamedAggregator extends Aggregator<AggregationState> {

    /**
     * Aggregator name.
     */
    private final String name;

    /**
     * Aggregator that being named.
     */
    @Getter
    private final Aggregator<AggregationState> delegated;

    /**
     * NamedAggregator. The aggregator properties {@link #condition} and {@link #distinct} are
     * inherited by named aggregator to avoid errors introduced by the property inconsistency.
     *
     * @param name name
     * @param delegated delegated
     */
    public NamedAggregator(String name, Aggregator<AggregationState> delegated) {
        super(delegated.getFunctionName(), delegated.getArguments(), delegated.returnType);
        this.name = name;
        this.delegated = delegated;
        this.condition = delegated.condition;
        this.distinct = delegated.distinct;
    }

    @Override
    public AggregationState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected AggregationState iterate(ExprValue value, AggregationState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get expression name using name or its alias (if it's present).
     *
     * @return expression name
     */
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(ExpressionNodeVisitor<T, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
