/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.datetime;

import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.*;
import static org.opensearch.sql.calcite.utils.datetime.DateTimeConversionUtils.convertToTimestampValue;
import static org.opensearch.sql.expression.datetime.DateTimeFunctions.exprAddTime;
import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.opensearch.sql.calcite.utils.PPLReturnTypes;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.function.FunctionProperties;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * It constructs a timestamp based on the input datetime value. If a second argument is provided, it
 * adds the time of the second argument to the first datetime.
 *
 * <p>Signatures:
 *
 * <ul>
 *   <li>(STRING/DATE/TIME/TIMESTAMP) -> TIMESTAMP
 *   <li>(STRING/DATE/TIME/TIMESTAMP, STRING/DATE/TIME/TIMESTAMP) -> TIMESTAMP
 * </ul>
 */
public class TimestampFunction extends ImplementorUDF {

    public TimestampFunction() {
        super(new TimestampImplementor(), NullPolicy.ALL);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class TimestampImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator rexToLixTranslator, RexCall rexCall, List<Expression> list) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static String timestamp(FunctionProperties properties, ExprValue datetime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String timestamp(FunctionProperties properties, ExprValue datetime, ExprValue addTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
