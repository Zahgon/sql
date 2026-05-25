/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.expression.core.operator;

import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.DOUBLE_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.FLOAT_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.INTEGER_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.LONG_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValueUtils.getDoubleValue;
import static org.opensearch.sql.legacy.expression.model.ExprValueUtils.getFloatValue;
import static org.opensearch.sql.legacy.expression.model.ExprValueUtils.getIntegerValue;
import static org.opensearch.sql.legacy.expression.model.ExprValueUtils.getLongValue;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.legacy.expression.model.ExprValue;
import org.opensearch.sql.legacy.expression.model.ExprValueFactory;

/**
 * Binary Scalar Operator take two {@link ExprValue} as arguments ans return one {@link ExprValue}
 * as result.
 */
@RequiredArgsConstructor
public class BinaryScalarOperator implements ScalarOperator {

    private static final Map<ExprValue.ExprValueKind, Integer> numberTypeOrder = new ImmutableMap.Builder<ExprValue.ExprValueKind, Integer>().put(INTEGER_VALUE, 0).put(LONG_VALUE, 1).put(DOUBLE_VALUE, 2).put(FLOAT_VALUE, 3).build();

    private final ScalarOperation op;

    private final BiFunction<Integer, Integer, Integer> integerFunc;

    private final BiFunction<Long, Long, Long> longFunc;

    private final BiFunction<Double, Double, Double> doubleFunc;

    private final BiFunction<Float, Float, Float> floatFunc;

    @Override
    public ExprValue apply(List<ExprValue> valueList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String name() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
