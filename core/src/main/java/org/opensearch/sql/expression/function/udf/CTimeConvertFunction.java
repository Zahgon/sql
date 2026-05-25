/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.calcite.utils.PPLReturnTypes;
import org.opensearch.sql.expression.datetime.StrftimeFormatterUtil;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * PPL ctime() conversion function. Converts UNIX epoch timestamps to human-readable time strings
 * using strftime format specifiers. Default format: {@code %m/%d/%Y %H:%M:%S}.
 */
public class CTimeConvertFunction extends ImplementorUDF {

    private static final String DEFAULT_FORMAT = "%m/%d/%Y %H:%M:%S";

    public CTimeConvertFunction() {
        super(new CTimeImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class CTimeImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static String convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertWithFormat(Object value, Object timeFormatObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double toEpochSeconds(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
