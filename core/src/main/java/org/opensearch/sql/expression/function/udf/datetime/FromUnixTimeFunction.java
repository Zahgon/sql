/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.datetime;

import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.NULLABLE_STRING;
import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.NULLABLE_TIMESTAMP_UDT;
import static org.opensearch.sql.expression.datetime.DateTimeFunctions.exprFromUnixTime;
import static org.opensearch.sql.expression.datetime.DateTimeFunctions.exprFromUnixTimeFormat;
import java.math.BigDecimal;
import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.data.model.ExprDoubleValue;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * Returns the timestamp representation of the given unix time. If second argument is provided, it
 * is used to format the result in the same way as the format string used for the DATE_FORMAT
 * function
 *
 * <p>Signatures:
 *
 * <ul>
 *   <li>DOUBLE -> TIMESTAMP
 *   <li>DOUBLE, STRING -> STRING
 * </ul>
 */
public class FromUnixTimeFunction extends ImplementorUDF {

    public FromUnixTimeFunction() {
        super(new FromUnixTimeImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class FromUnixTimeImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String fromUnixTime(double unixTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String fromUnixTime(BigDecimal unixTime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String fromUnixTime(double unixTime, String format) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
