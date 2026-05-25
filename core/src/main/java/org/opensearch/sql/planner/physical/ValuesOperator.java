/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprCollectionValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.LiteralExpression;

/**
 * Physical operator for Values.
 */
@ToString
@EqualsAndHashCode(callSuper = false, of = "values")
public class ValuesOperator extends PhysicalPlan {

    /**
     * Original values list for print and equality check.
     */
    @Getter
    private final List<List<LiteralExpression>> values;

    /**
     * Values iterator.
     */
    private final Iterator<List<LiteralExpression>> valuesIterator;

    public ValuesOperator(List<List<LiteralExpression>> values) {
        this.values = values;
        this.valuesIterator = values.iterator();
    }

    @Override
    public <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PhysicalPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
