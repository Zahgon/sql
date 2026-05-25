/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.time;

import org.apache.calcite.rex.RexNode;
import org.opensearch.sql.calcite.CalcitePlanContext;

/**
 * Factory for creating time span expressions for bin command operations. Separated from aggregation
 * span functionality to avoid shared infrastructure.
 */
public class TimeSpanExpressionFactory {

    private final StandardTimeSpanHandler standardHandler = new StandardTimeSpanHandler();

    private final DaySpanHandler dayHandler = new DaySpanHandler();

    private final MonthSpanHandler monthHandler = new MonthSpanHandler();

    /**
     * Creates a bin-specific time span expression for SPL-compatible time binning.
     */
    public RexNode createTimeSpanExpression(RexNode fieldExpr, int intervalValue, String unit, long alignmentOffsetMillis, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates time span expression with time modifier alignment.
     */
    public RexNode createTimeSpanExpressionWithTimeModifier(RexNode fieldExpr, int intervalValue, String unit, String timeModifier, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
