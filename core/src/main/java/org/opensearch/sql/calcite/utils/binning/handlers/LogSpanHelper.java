/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.handlers;

import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.utils.binning.BinConstants;
import org.opensearch.sql.calcite.utils.binning.RangeFormatter;
import org.opensearch.sql.calcite.utils.binning.SpanInfo;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

/**
 * Helper for creating logarithmic span expressions.
 */
public class LogSpanHelper {

    /**
     * Creates logarithmic span expression.
     */
    public RexNode createLogSpanExpression(RexNode fieldExpr, SpanInfo spanInfo, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
