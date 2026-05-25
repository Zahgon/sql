/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.math;

import java.math.BigDecimal;
import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.ReturnTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeTransforms;
import org.opensearch.sql.calcite.utils.MathUtils;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * <code>MOD(dividend, divisor)</code> returns the remainder of the division of dividend by divisor.
 */
public class ModFunction extends ImplementorUDF {

    public ModFunction() {
        super(new ModImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ModImplementor implements NotNullImplementor {

        /**
         * Implements a call with assumption that all the null-checking is implemented by caller.
         *
         * @param translator translator to implement the code
         * @param call call to implement
         * @param translatedOperands arguments of a call
         * @return expression that implements given call
         */
        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Number integralMod(Number dividend, Number divisor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Number floatingMod(Number dividend, Number divisor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
