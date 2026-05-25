/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.datetime;

import static org.opensearch.sql.expression.datetime.DateTimeFunctions.exprTimestampDiff;
import static org.opensearch.sql.expression.datetime.DateTimeFunctions.exprTimestampDiffForTimeType;
import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.ReturnTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.function.FunctionProperties;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * Implementation for TIMESTAMPDIFF functions.
 *
 * <p>TIMESTAMPDIFF(interval, start, end) returns the difference between the start and end
 * date/times in interval units. If a TIME is provided as an argument, it will be converted to a
 * TIMESTAMP with the DATE portion filled in using the current date.
 *
 * <p>Signature:
 *
 * <ul>
 *   <li>(STRING, DATE/TIME/TIMESTAMP/STRING, DATE/TIME/TIMESTAMP/STRING) -> LONG
 * </ul>
 */
public class TimestampDiffFunction extends ImplementorUDF {

    public TimestampDiffFunction() {
        super(new DiffImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class DiffImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static long diff(ExprStringValue unit, ExprValue start, ExprValue end) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static long diffForTime(FunctionProperties functionProperties, ExprStringValue unit, ExprValue start, ExprValue end) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
