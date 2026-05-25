/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite;

import java.util.ArrayList;
import java.util.List;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.tools.RelBuilder.AggCall;
import org.apache.logging.log4j.util.Strings;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.AggregateFunction;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

public class CalciteAggCallVisitor extends AbstractNodeVisitor<AggCall, CalcitePlanContext> {

    private final CalciteRexNodeVisitor rexNodeVisitor;

    public CalciteAggCallVisitor(CalciteRexNodeVisitor rexNodeVisitor) {
        this.rexNodeVisitor = rexNodeVisitor;
    }

    public AggCall analyze(UnresolvedExpression unresolved, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AggCall visitAlias(Alias node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public AggCall visitAggregateFunction(AggregateFunction node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Visit special UDAFs that are derived from command. For example, patterns command generates
    // brain function.
    @Override
    public AggCall visitFunction(Function node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
