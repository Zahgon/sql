/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import java.util.Collections;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.operator.predicate.BinaryPredicateOperators;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * The Filter operator represents WHERE clause and uses the conditions to evaluate the input {@link
 * BindingTuple}. The Filter operator only returns the results that evaluated to true. The NULL and
 * MISSING are handled by the logic defined in {@link BinaryPredicateOperators}.
 */
@EqualsAndHashCode(callSuper = false)
@ToString
@RequiredArgsConstructor
public class FilterOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final Expression conditions;

    @ToString.Exclude
    private ExprValue next = null;

    @ToString.Exclude
    private boolean nextPrepared = false;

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

    private void prepareNext() {
        while (input.hasNext()) {
            ExprValue inputValue = input.next();
            ExprValue exprValue = conditions.valueOf(inputValue.bindingTuples());
            if (!(exprValue.isNull() || exprValue.isMissing()) && exprValue.booleanValue()) {
                next = inputValue;
                nextPrepared = true;
                return;
            }
        }
        next = null;
        nextPrepared = true;
    }
}
