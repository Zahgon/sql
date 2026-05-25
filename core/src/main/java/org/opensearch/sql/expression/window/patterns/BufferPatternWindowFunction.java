/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.window.patterns;

import static org.opensearch.sql.utils.ExpressionUtils.format;
import java.util.List;
import java.util.Locale;
import lombok.EqualsAndHashCode;
import org.opensearch.sql.common.patterns.BrainLogParser;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.env.Environment;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.window.WindowDefinition;
import org.opensearch.sql.expression.window.WindowFunctionExpression;
import org.opensearch.sql.expression.window.frame.BufferPatternRowsWindowFrame;
import org.opensearch.sql.expression.window.frame.WindowFrame;
import org.opensearch.sql.utils.FunctionUtils;

@EqualsAndHashCode(callSuper = true)
public class BufferPatternWindowFunction extends FunctionExpression implements WindowFunctionExpression {

    public BufferPatternWindowFunction(List<Expression> arguments) {
        super(BuiltinFunctionName.BRAIN.getName(), arguments);
    }

    @Override
    public WindowFrame createWindowFrame(WindowDefinition definition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue valueOf(Environment<Expression, ExprValue> valueEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
