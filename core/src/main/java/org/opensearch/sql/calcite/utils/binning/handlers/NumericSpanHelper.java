/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.handlers;

import org.apache.calcite.rex.RexNode;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

/**
 * Helper for creating numeric span expressions.
 */
public class NumericSpanHelper {

    /**
     * Creates numeric span expression using SPAN_BUCKET semantic function.
     */
    public RexNode createNumericSpanExpression(RexNode fieldExpr, int span, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates numeric span expression for floating point spans.
     */
    public RexNode createNumericSpanExpression(RexNode fieldExpr, double span, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RexNode createExpression(RexNode fieldExpr, RexNode spanValue, CalcitePlanContext context) {
        // SPAN_BUCKET(field_value, span_value)
        return PPLFuncImpTable.INSTANCE.resolve(context.rexBuilder, BuiltinFunctionName.SPAN_BUCKET, fieldExpr, spanValue);
    }
}
