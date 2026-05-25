/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.analysis;

import lombok.RequiredArgsConstructor;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.HighlightFunction;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.planner.logical.LogicalHighlight;
import org.opensearch.sql.planner.logical.LogicalPlan;

/**
 * Analyze the highlight in the {@link AnalysisContext} to construct the {@link LogicalPlan}.
 */
@RequiredArgsConstructor
public class HighlightAnalyzer extends AbstractNodeVisitor<LogicalPlan, AnalysisContext> {

    private final ExpressionAnalyzer expressionAnalyzer;

    private final LogicalPlan child;

    public LogicalPlan analyze(UnresolvedExpression projectItem, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAlias(Alias node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
