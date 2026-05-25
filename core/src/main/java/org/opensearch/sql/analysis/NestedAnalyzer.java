/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.analysis;

import static org.opensearch.sql.data.type.ExprCoreType.STRING;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.Alias;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.NestedAllTupleFields;
import org.opensearch.sql.ast.expression.QualifiedName;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.planner.logical.LogicalNested;
import org.opensearch.sql.planner.logical.LogicalPlan;

/**
 * Analyze the Nested Function in the {@link AnalysisContext} to construct the {@link LogicalPlan}.
 */
@RequiredArgsConstructor
public class NestedAnalyzer extends AbstractNodeVisitor<LogicalPlan, AnalysisContext> {

    private final List<NamedExpression> namedExpressions;

    private final ExpressionAnalyzer expressionAnalyzer;

    private final LogicalPlan child;

    public LogicalPlan analyze(UnresolvedExpression projectItem, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitAlias(Alias node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitNestedAllTupleFields(NestedAllTupleFields node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogicalPlan visitFunction(Function node, AnalysisContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * NestedAnalyzer visits all functions in SELECT clause, creates logical plans for each and merges
     * them. This is to avoid another merge rule in LogicalPlanOptimizer:create().
     *
     * @param args field and path params to add to logical plan.
     * @return child of logical nested with added args, or new LogicalNested.
     */
    private LogicalPlan mergeChildIfLogicalNested(List<Map<String, ReferenceExpression>> args) {
        if (child instanceof LogicalNested) {
            for (var arg : args) {
                ((LogicalNested) child).addFields(arg);
            }
            return child;
        }
        return new LogicalNested(child, args, namedExpressions);
    }

    /**
     * Validate each parameter used in nested function in SELECT clause. Any supplied parameter for a
     * nested function in a SELECT statement must be a valid qualified name, and the field parameter
     * must be nested at least one level.
     *
     * @param args : Arguments in nested function.
     */
    private void validateArgs(List<UnresolvedExpression> args) {
        if (args.size() < 1 || args.size() > 2) {
            throw new IllegalArgumentException("on nested object only allowed 2 parameters (field,path) or 1 parameter (field)");
        }
        for (int i = 0; i < args.size(); i++) {
            if (!(args.get(i) instanceof QualifiedName)) {
                throw new IllegalArgumentException(String.format("Illegal nested field name: %s", args.get(i).toString()));
            }
            if (i == 0 && ((QualifiedName) args.get(i)).getParts().size() < 2) {
                throw new IllegalArgumentException(String.format("Illegal nested field name: %s", args.get(i).toString()));
            }
        }
    }

    /**
     * Generate nested path dynamically. Assumes at least one level of nesting in supplied string.
     *
     * @param field : Nested field to generate path of.
     * @return : Path of field derived from last level of nesting.
     */
    public static ReferenceExpression generatePath(String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if supplied expression is a nested function.
     *
     * @param expr Expression checking if is nested function.
     * @return True if expression is a nested function.
     */
    public static Boolean isNestedFunction(Expression expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
