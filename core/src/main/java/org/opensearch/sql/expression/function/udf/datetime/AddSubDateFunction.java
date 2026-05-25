/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.datetime;

import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.NULLABLE_DATE_UDT;
import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.NULLABLE_TIMESTAMP_UDT;
import static org.opensearch.sql.utils.DateTimeUtils.extractTimestamp;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import java.util.List;
import java.util.Objects;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils;
import org.opensearch.sql.calcite.utils.datetime.DateTimeConversionUtils;
import org.opensearch.sql.data.model.ExprDateValue;
import org.opensearch.sql.data.model.ExprTimestampValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.function.FunctionProperties;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * Adds or sub an interval or a number of days to a date or time.
 *
 * <ul>
 *   <li><code>adddate(date, INTERVAL expr unit)</code>: Adds the specified interval to the date.
 *   <li><code>adddate(date, days)</code>: Adds the specified number of days to the date.
 * </ul>
 *
 * <p>Return types:
 *
 * <ul>
 *   <li><code>(DATE/TIMESTAMP/TIME, INTERVAL) -> TIMESTAMP</code>
 *   <li><code>(DATE, LONG) -> DATE</code>
 *   <li><code>(TIMESTAMP/TIME, LONG) -> TIMESTAMP</code>
 * </ul>
 */
public class AddSubDateFunction extends ImplementorUDF {

    public AddSubDateFunction(boolean isAdd) {
        super(new AddSubDateImplementor(isAdd), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequiredArgsConstructor
    public static class AddSubDateImplementor implements NotNullImplementor {

        private final boolean isAdd;

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateAddDaysOnDate(FunctionProperties ignored, ExprValue datetime, long days) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateSubDaysOnDate(FunctionProperties ignored, ExprValue datetime, long days) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateAddDaysOnTimestamp(FunctionProperties properties, ExprValue datetime, long days) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateSubDaysOnTimestamp(FunctionProperties properties, ExprValue datetime, long days) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateAddInterval(FunctionProperties properties, ExprValue datetime, TemporalAmount interval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String dateSubInterval(FunctionProperties properties, ExprValue datetime, TemporalAmount interval) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
