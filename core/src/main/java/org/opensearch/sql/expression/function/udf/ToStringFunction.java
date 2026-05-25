/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.function.Strict;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.runtime.SqlFunctions;
import org.apache.calcite.sql.*;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.calcite.utils.PPLReturnTypes;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * A custom implementation of number/boolean to string .
 *
 * <p>This operator is necessary because tostring has following requirements "binary" Converts a
 * number to a binary value. "hex" Converts the number to a hexadecimal value. "commas" Formats the
 * number with commas. If the number includes a decimal, the function rounds the number to nearest
 * two decimal places. "duration" Converts the value in seconds to the readable time format
 * HH:MM:SS. if not format parameter provided, then consider value as boolean
 */
public class ToStringFunction extends ImplementorUDF {

    public ToStringFunction() {
        super(new org.opensearch.sql.expression.function.udf.ToStringFunction.ToStringImplementor(), NullPolicy.ANY);
    }

    public static final String DURATION_FORMAT = "duration";

    public static final String DURATION_MILLIS_FORMAT = "duration_millis";

    public static final String HEX_FORMAT = "hex";

    public static final String COMMAS_FORMAT = "commas";

    public static final String BINARY_FORMAT = "binary";

    public static final SqlFunctions.DateFormatFunction dateTimeFormatter = new SqlFunctions.DateFormatFunction();

    public static final String FORMAT_24_HOUR = "%H:%M:%S";

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ToStringImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Strict
    public static String toString(BigDecimal num, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Strict
    public static String toString(double num, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Strict
    public static String toString(int num, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Strict
    public static String toString(String str, String format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
