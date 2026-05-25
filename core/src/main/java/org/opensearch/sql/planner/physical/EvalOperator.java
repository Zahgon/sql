/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import static org.opensearch.sql.data.type.ExprCoreType.STRUCT;
import static org.opensearch.sql.expression.env.Environment.extendEnv;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.env.Environment;

/**
 * The eval operator evaluate the {@link EvalOperator#expressionList} and put the result into to
 * output. If the field name doesn't exist in the input, a new field will be append to the output.
 * If the field name exist in the input, a new value will be put into to output.
 *
 * <p>The {@link EvalOperator#expressionList} are evaluated from left to right. It means you can
 * reference previous evaluated field. e.g. fields velocity = distance/time, doubleVelocity = 2 *
 * velocity
 */
@ToString
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
public class EvalOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final List<Pair<ReferenceExpression, Expression>> expressionList;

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

    /**
     * Evaluate the expression in the {@link EvalOperator#expressionList} with {@link Environment}.
     *
     * @param env {@link Environment}
     * @return The mapping of reference and {@link ExprValue} for each expression.
     */
    protected Map<String, ExprValue> eval(Environment<Expression, ExprValue> env) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
