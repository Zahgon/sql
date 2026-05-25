/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.time;

import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.utils.binning.BinConstants;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLBuiltinOperators;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

/**
 * Handler for day-based time spans.
 */
public class DaySpanHandler {

    public RexNode createExpression(RexNode fieldExpr, int intervalDays, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RexNode calculateBinStart(RexNode value, int interval, CalcitePlanContext context) {
        RexNode intervalLiteral = context.relBuilder.literal(interval);
        RexNode positionInCycle = context.relBuilder.call(SqlStdOperatorTable.MOD, value, intervalLiteral);
        return PPLFuncImpTable.INSTANCE.resolve(context.rexBuilder, BuiltinFunctionName.SUBTRACT, value, positionInCycle);
    }
}
