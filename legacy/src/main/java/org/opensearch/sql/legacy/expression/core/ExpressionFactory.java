/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.expression.core;

import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ABS;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ACOS;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ADD;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ASIN;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ATAN;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.ATAN2;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.CBRT;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.CEIL;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.COS;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.COSH;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.DIVIDE;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.EXP;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.FLOOR;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.LN;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.LOG;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.LOG10;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.LOG2;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.MODULES;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.MULTIPLY;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.SUBTRACT;
import static org.opensearch.sql.legacy.expression.core.operator.ScalarOperation.TAN;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import org.opensearch.sql.legacy.expression.core.builder.ArithmeticFunctionFactory;
import org.opensearch.sql.legacy.expression.core.builder.ExpressionBuilder;
import org.opensearch.sql.legacy.expression.core.operator.ScalarOperation;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.expression.model.ExprValue;

/**
 * The definition of Expression factory.
 */
public class ExpressionFactory {

    private static final Map<ScalarOperation, ExpressionBuilder> operationExpressionBuilderMap = new ImmutableMap.Builder<ScalarOperation, ExpressionBuilder>().put(ADD, ArithmeticFunctionFactory.add()).put(SUBTRACT, ArithmeticFunctionFactory.subtract()).put(MULTIPLY, ArithmeticFunctionFactory.multiply()).put(DIVIDE, ArithmeticFunctionFactory.divide()).put(MODULES, ArithmeticFunctionFactory.modules()).put(ABS, ArithmeticFunctionFactory.abs()).put(ACOS, ArithmeticFunctionFactory.acos()).put(ASIN, ArithmeticFunctionFactory.asin()).put(ATAN, ArithmeticFunctionFactory.atan()).put(ATAN2, ArithmeticFunctionFactory.atan2()).put(TAN, ArithmeticFunctionFactory.tan()).put(CBRT, ArithmeticFunctionFactory.cbrt()).put(CEIL, ArithmeticFunctionFactory.ceil()).put(COS, ArithmeticFunctionFactory.cos()).put(COSH, ArithmeticFunctionFactory.cosh()).put(EXP, ArithmeticFunctionFactory.exp()).put(FLOOR, ArithmeticFunctionFactory.floor()).put(LN, ArithmeticFunctionFactory.ln()).put(LOG, ArithmeticFunctionFactory.log()).put(LOG2, ArithmeticFunctionFactory.log2()).put(LOG10, ArithmeticFunctionFactory.log10()).build();

    public static Expression of(ScalarOperation op, List<Expression> expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ref Expression. Define the binding name which could be resolved in {@link BindingTuple}
     */
    public static Expression ref(String bindingName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Literal Expression.
     */
    public static Expression literal(ExprValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cast Expression.
     */
    public static Expression cast(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
