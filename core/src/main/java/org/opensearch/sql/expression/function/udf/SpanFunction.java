/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.util.List;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexImpTable;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.function.Parameter;
import org.apache.calcite.linq4j.function.Strict;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.linq4j.tree.Types;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.schema.impl.ScalarFunctionImpl;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.apache.calcite.util.BuiltInMethod;
import org.opensearch.sql.calcite.type.ExprSqlType;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;
import org.opensearch.sql.planner.physical.collector.Rounding;
import org.opensearch.sql.planner.physical.collector.Rounding.DateRounding;
import org.opensearch.sql.planner.physical.collector.Rounding.TimeRounding;
import org.opensearch.sql.planner.physical.collector.Rounding.TimestampRounding;

public class SpanFunction extends ImplementorUDF {

    public SpanFunction() {
        super(new SpanImplementor(), NullPolicy.ARG0);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class SpanImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Strict
    public static Object evalDate(@Parameter(name = "value") String value, @Parameter(name = "interval") int interval, @Parameter(name = "unit") String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Strict
    public static Object evalTime(@Parameter(name = "value") String value, @Parameter(name = "interval") int interval, @Parameter(name = "unit") String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Strict
    public static Object evalTimestamp(@Parameter(name = "value") String value, @Parameter(name = "interval") int interval, @Parameter(name = "unit") String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
