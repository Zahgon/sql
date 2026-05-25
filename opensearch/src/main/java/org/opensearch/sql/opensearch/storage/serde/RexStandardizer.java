/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.serde;

import com.google.common.collect.ImmutableList;
import java.math.BigDecimal;
import java.util.List;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.ConstantExpression;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeField;
import org.apache.calcite.rex.RexBiVisitorImpl;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexCorrelVariable;
import org.apache.calcite.rex.RexDynamicParam;
import org.apache.calcite.rex.RexFieldAccess;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLambda;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexLocalRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexNodeAndFieldIndex;
import org.apache.calcite.rex.RexNormalize;
import org.apache.calcite.rex.RexOver;
import org.apache.calcite.rex.RexPatternFieldRef;
import org.apache.calcite.rex.RexRangeRef;
import org.apache.calcite.rex.RexSubQuery;
import org.apache.calcite.rex.RexTableInputRef;
import org.apache.calcite.rex.RexUtil;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.type.BasicSqlType;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.apache.calcite.util.Pair;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.storage.script.CalciteScriptEngine.Source;

/**
 * This help standardizes the RexNode expression, the process including:
 *
 * <p>1. Replace RexInputRef with RexDynamicParam
 *
 * <p>2. Replace RexLiteral with RexDynamicParam
 *
 * <p>3. Replace RexCall with equivalent functions
 *
 * <p>4. Replace RelDataType with a wider type
 *
 * <p>TODO: 5. Do constant folding
 */
public class RexStandardizer extends RexBiVisitorImpl<RexNode, ScriptParameterHelper> {

    private static final RexStandardizer standardizer = new RexStandardizer(true);

    protected RexStandardizer(boolean deep) {
        super(deep);
    }

    @Override
    public RexNode visitCall(final RexCall call, ScriptParameterHelper helper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitInputRef(RexInputRef inputRef, ScriptParameterHelper helper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitLiteral(RexLiteral literal, ScriptParameterHelper helper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Override all below method to avoid returning null.
     */
    @Override
    public RexNode visitLocalRef(RexLocalRef localRef, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitOver(RexOver over, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitCorrelVariable(RexCorrelVariable correlVariable, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitDynamicParam(RexDynamicParam dynamicParam, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitRangeRef(RexRangeRef rangeRef, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitFieldAccess(RexFieldAccess fieldAccess, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitSubQuery(RexSubQuery subQuery, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitTableInputRef(RexTableInputRef ref, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitPatternFieldRef(RexPatternFieldRef fieldRef, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitLambda(RexLambda lambda, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode visitNodeAndFieldIndex(RexNodeAndFieldIndex nodeAndFieldIndex, ScriptParameterHelper arg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected List<RexNode> visitList(List<? extends RexNode> exprs, ScriptParameterHelper helper, boolean[] update) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Object translateLiteral(RexLiteral literal) {
        // OpenSearch doesn't accept big decimal value in its script.
        // So try to return its double value directly as we don't really support decimal literal.
        if (SqlTypeUtil.isDecimal(literal.getType()) && literal.getValue() instanceof BigDecimal) {
            // Note: Precision may be lost for values with > 15-17 significant digits
            return ((BigDecimal) literal.getValue()).doubleValue();
        }
        org.apache.calcite.linq4j.tree.Expression expression = RexToLixTranslator.translateLiteral(literal, literal.getType(), OpenSearchTypeFactory.TYPE_FACTORY, org.apache.calcite.adapter.enumerable.RexImpTable.NullAs.NOT_POSSIBLE);
        if (expression instanceof ConstantExpression constantExpression) {
            return constantExpression.value;
        }
        return null;
    }

    /**
     * Widen the input type to a wider and nullable type
     *
     * <p>1. TINYINT, SMALLINT, INTEGER, BIGINT -> BIGINT
     *
     * <p>2. FLOAT, REAL, DOUBLE, DECIMAL -> DOUBLE
     *
     * <p>3. CHAR(*), VARCHAR -> VARCHAR
     *
     * @param type input type
     * @param allowNumericTypeWiden whether allow numeric type widening
     * @return widened type
     */
    private static RelDataType widenType(RelDataType type, Boolean allowNumericTypeWiden) {
        if (type instanceof BasicSqlType) {
            // Downgrade decimal to double since we don't really have that type in core.
            // Using DECIMAL(38, 38) is another choice, but it will be less efficient and isolate the
            // shared cases of types.
            if ((allowNumericTypeWiden == null || allowNumericTypeWiden) && (SqlTypeUtil.isDecimal(type) || SqlTypeUtil.isApproximateNumeric(type))) {
                return OpenSearchTypeFactory.TYPE_FACTORY.createSqlType(SqlTypeName.DOUBLE, true);
            } else if ((allowNumericTypeWiden == null || allowNumericTypeWiden) && SqlTypeUtil.isExactNumeric(type)) {
                return OpenSearchTypeFactory.TYPE_FACTORY.createSqlType(SqlTypeName.BIGINT, true);
            } else if (SqlTypeUtil.isCharacter(type)) {
                return OpenSearchTypeFactory.TYPE_FACTORY.createSqlType(SqlTypeName.VARCHAR, true);
            }
        }
        return OpenSearchTypeFactory.TYPE_FACTORY.createTypeWithNullability(type, true);
    }

    public static RexNode standardizeRexNodeExpression(RexNode rexNode, ScriptParameterHelper helper) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
