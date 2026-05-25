/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.window.ranking;

import static java.util.Collections.emptyList;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.data.model.ExprIntegerValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.env.Environment;
import org.opensearch.sql.expression.function.FunctionName;
import org.opensearch.sql.expression.window.WindowDefinition;
import org.opensearch.sql.expression.window.WindowFunctionExpression;
import org.opensearch.sql.expression.window.frame.CurrentRowWindowFrame;
import org.opensearch.sql.expression.window.frame.WindowFrame;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * Ranking window function base class that captures same info across different ranking functions,
 * such as same return type (integer), same argument list (no arg).
 */
public abstract class RankingWindowFunction extends FunctionExpression implements WindowFunctionExpression {

    /**
     * Current rank number assigned.
     */
    protected int rank;

    public RankingWindowFunction(FunctionName functionName) {
        super(functionName, emptyList());
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public WindowFrame createWindowFrame(WindowDefinition definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue valueOf(Environment<Expression, ExprValue> valueEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Rank logic that sub-class needs to implement.
     *
     * @param frame window frame
     * @return rank number
     */
    protected abstract int rank(CurrentRowWindowFrame frame);

    /**
     * Check sort field to see if current value is different from previous.
     *
     * @param frame window frame
     * @return true if different, false if same or no sort list defined
     */
    protected boolean isSortFieldValueDifferent(CurrentRowWindowFrame frame) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSortItemsNotDefined(CurrentRowWindowFrame frame) {
        return frame.getWindowDefinition().getSortList().isEmpty();
    }

    private List<ExprValue> resolve(WindowFrame frame, List<Expression> expressions, ExprValue row) {
        BindingTuple valueEnv = row.bindingTuples();
        return expressions.stream().map(expr -> expr.valueOf(valueEnv)).collect(Collectors.toList());
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
