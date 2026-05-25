/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.handlers;

import static org.apache.calcite.sql.SqlKind.LITERAL;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.opensearch.sql.ast.expression.Literal;
import org.opensearch.sql.ast.tree.Bin;
import org.opensearch.sql.ast.tree.MinSpanBin;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.CalciteRexNodeVisitor;
import org.opensearch.sql.calcite.utils.binning.BinFieldValidator;
import org.opensearch.sql.calcite.utils.binning.BinHandler;
import org.opensearch.sql.calcite.utils.binning.BinnableField;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.PPLFuncImpTable;

/**
 * Handler for minspan-based binning operations.
 */
public class MinSpanBinHandler implements BinHandler {

    @Override
    public RexNode createExpression(Bin node, RexNode fieldExpr, CalcitePlanContext context, CalciteRexNodeVisitor visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private RexNode convertParameter(org.opensearch.sql.ast.expression.UnresolvedExpression expr, CalcitePlanContext context) {
        if (expr == null) {
            // Sentinel value
            return context.relBuilder.literal(-1);
        }
        if (expr instanceof Literal) {
            Literal literal = (Literal) expr;
            Object value = literal.getValue();
            if (value instanceof Number) {
                return context.relBuilder.literal(((Number) value).doubleValue());
            } else {
                return context.relBuilder.literal(value);
            }
        }
        throw new IllegalArgumentException("Expected literal expression, got: " + expr.getClass());
    }
}
