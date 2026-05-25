/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.CollectionUDF;

import static org.apache.calcite.sql.type.SqlTypeUtil.createArrayType;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.apache.calcite.adapter.enumerable.EnumUtils;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.linq4j.tree.Types;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.SqlOperatorBinding;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * MVAppend function that appends all elements from arguments to create an array. Always returns an
 * array or null for consistent type behavior.
 */
public class MVAppendFunctionImpl extends ImplementorUDF {

    public MVAppendFunctionImpl() {
        super(new MVAppendImplementor(), NullPolicy.ALL);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static RelDataType determineElementType(SqlOperatorBinding sqlOperatorBinding, RelDataTypeFactory typeFactory) {
        RelDataType mostGeneralType = null;
        for (int i = 0; i < sqlOperatorBinding.getOperandCount(); i++) {
            RelDataType operandType = getComponentType(sqlOperatorBinding.getOperandType(i));
            mostGeneralType = updateMostGeneralType(mostGeneralType, operandType, typeFactory);
        }
        return mostGeneralType != null ? mostGeneralType : typeFactory.createSqlType(SqlTypeName.NULL);
    }

    private static RelDataType getComponentType(RelDataType operandType) {
        if (!operandType.isStruct() && operandType.getComponentType() != null) {
            return operandType.getComponentType();
        }
        return operandType;
    }

    private static RelDataType updateMostGeneralType(RelDataType current, RelDataType candidate, RelDataTypeFactory typeFactory) {
        if (current == null) {
            return candidate;
        }
        if (current.equals(candidate)) {
            return current;
        }
        // Widen via Calcite's {@code leastRestrictive} — the same routine
        // {@code SqlLibraryOperators.ARRAY} uses for its return-type inference. For genuinely
        // incompatible operand types (INT + VARCHAR, …) it returns null; fall back to {@code ANY}
        // there to preserve the in-process Calcite engine's {@code Object[]} runtime semantics
        // that pre-existing tests rely on. Promote DECIMAL → DOUBLE on the way through: the row
        // codec on the analytics-engine route maps DECIMAL cells to {@code FloatingPoint(DOUBLE)}
        // anyway, and an explicit DECIMAL element type triggers Calcite's element coercion to
        // BigDecimal, which downstream Avatica array accessors and the JSON formatter render
        // inconsistently across paths.
        RelDataType least = typeFactory.leastRestrictive(java.util.List.of(current, candidate));
        if (least == null) {
            return typeFactory.createSqlType(SqlTypeName.ANY);
        }
        if (least.getSqlTypeName() == SqlTypeName.DECIMAL) {
            return typeFactory.createTypeWithNullability(typeFactory.createSqlType(SqlTypeName.DOUBLE), true);
        }
        return least;
    }

    public static class MVAppendImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Object mvappend(Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Class<?> boxedJavaClass(SqlTypeName sqlType) {
        return switch(sqlType) {
            case BOOLEAN ->
                Boolean.class;
            case TINYINT ->
                Byte.class;
            case SMALLINT ->
                Short.class;
            case INTEGER ->
                Integer.class;
            case BIGINT ->
                Long.class;
            case FLOAT, REAL ->
                Float.class;
            case DOUBLE ->
                Double.class;
            case DECIMAL ->
                BigDecimal.class;
            case CHAR, VARCHAR ->
                String.class;
            default ->
                Object.class;
        };
    }
}
