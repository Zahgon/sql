/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.handlers;

import org.apache.calcite.rex.RexNode;
import org.opensearch.sql.ast.tree.Bin;
import org.opensearch.sql.ast.tree.RangeBin;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.CalciteRexNodeVisitor;
import org.opensearch.sql.calcite.utils.binning.BinFieldValidator;
import org.opensearch.sql.calcite.utils.binning.BinHandler;
import org.opensearch.sql.calcite.utils.binning.BinnableField;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

/**
 * Handler for range-based binning (start/end parameters only).
 */
public class RangeBinHandler implements BinHandler {

    @Override
    public RexNode createExpression(Bin node, RexNode fieldExpr, CalcitePlanContext context, CalciteRexNodeVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RexNode convertParameter(org.opensearch.sql.ast.expression.UnresolvedExpression expr, CalcitePlanContext context, CalciteRexNodeVisitor visitor) {
        if (expr == null) {
            return context.relBuilder.literal(null);
        }
        return visitor.analyze(expr, context);
    }
}
