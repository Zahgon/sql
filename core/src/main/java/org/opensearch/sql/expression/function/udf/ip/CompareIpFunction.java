/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.ip;

import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.ConstantExpression;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.SqlIdentifier;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.SqlSyntax;
import org.apache.calcite.sql.parser.SqlParserPos;
import org.apache.calcite.sql.type.InferTypes;
import org.apache.calcite.sql.type.ReturnTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.validate.SqlUserDefinedFunction;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.data.model.ExprIpValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.PPLBuiltinOperators;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * {@code compare(ip1, ip2)} compares two IP addresses using a provided op.
 *
 * <p>Signature:
 *
 * <ul>
 *   <li>(IP, STRING) -> BOOLEAN
 *   <li>(STRING, IP) -> BOOLEAN
 *   <li>(IP, IP) -> BOOLEAN
 * </ul>
 */
public class CompareIpFunction extends ImplementorUDF {

    private final SqlKind kind;

    private CompareIpFunction(SqlKind kind) {
        super(new CompareImplementor(kind), NullPolicy.ANY);
        this.kind = kind;
    }

    public static CompareIpFunction less() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompareIpFunction greater() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompareIpFunction lessOrEquals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompareIpFunction greaterOrEquals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompareIpFunction equals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CompareIpFunction notEquals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlUserDefinedFunction toUDF(String functionName, boolean isDeterministic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class CompareImplementor implements NotNullImplementor {

        private final SqlKind compareType;

        public CompareImplementor(SqlKind compareType) {
            this.compareType = compareType;
        }

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static Expression evalCompareResult(Expression compareResult, SqlKind compareType) {
            final ConstantExpression zero = Expressions.constant(0);
            return switch(compareType) {
                case EQUALS ->
                    Expressions.equal(compareResult, zero);
                case NOT_EQUALS ->
                    Expressions.notEqual(compareResult, zero);
                case LESS_THAN ->
                    Expressions.lessThan(compareResult, zero);
                case LESS_THAN_OR_EQUAL ->
                    Expressions.lessThanOrEqual(compareResult, zero);
                case GREATER_THAN ->
                    Expressions.greaterThan(compareResult, zero);
                case GREATER_THAN_OR_EQUAL ->
                    Expressions.greaterThanOrEqual(compareResult, zero);
                default ->
                    throw new UnsupportedOperationException(String.format(Locale.ROOT, "Unsupported compare type: %s", compareType));
            };
        }

        public static int compareTo(Object obj1, Object obj2) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static ExprIpValue toExprIpValue(Object obj) {
            if (obj instanceof ExprIpValue) {
                return (ExprIpValue) obj;
            } else if (obj instanceof String) {
                return new ExprIpValue((String) obj);
            }
            throw new IllegalArgumentException("Invalid IP type: " + obj);
        }
    }
}
