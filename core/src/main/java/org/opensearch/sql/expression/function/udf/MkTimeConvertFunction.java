/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.ReturnTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.expression.datetime.StrftimeFormatterUtil;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * PPL mktime() conversion function. Parses a human-readable time string into UNIX epoch seconds
 * using strftime format specifiers. Default format: {@code %m/%d/%Y %H:%M:%S}.
 */
public class MkTimeConvertFunction extends ImplementorUDF {

    public static final MkTimeConvertFunction INSTANCE = new MkTimeConvertFunction();

    private static final String DEFAULT_FORMAT = "%m/%d/%Y %H:%M:%S";

    public MkTimeConvertFunction() {
        super(new MkTimeImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MkTimeImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object convertWithFormat(Object value, Object timeFormatObj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object parseWithFormat(String dateStr, String strftimeFormat) {
        try {
            String javaPattern = StrftimeFormatterUtil.toJavaPattern(strftimeFormat);
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(javaPattern, Locale.ROOT);
            LocalDateTime dateTime = LocalDateTime.parse(dateStr, formatter);
            return (double) dateTime.toEpochSecond(ZoneOffset.UTC);
        } catch (DateTimeParseException | IllegalArgumentException e) {
            return null;
        }
    }
}
