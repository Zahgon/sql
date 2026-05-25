/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.*;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.common.utils.StringUtils;

/**
 * AST node represent Transpose operation.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)
public class Transpose extends UnresolvedPlan {

    @NonNull
    private final java.util.Map<String, Argument> arguments;

    private UnresolvedPlan child;

    private static final int MAX_LIMIT_TRANSPOSE = 10000;

    private static final int DEFAULT_MAX_ROWS = 5;

    private static final String DEFAULT_COLUMN_NAME = "column";

    private final int maxRows;

    private final String columnName;

    public Transpose(java.util.Map<String, Argument> arguments) {
        this.arguments = arguments;
        int tempMaxRows = DEFAULT_MAX_ROWS;
        if (arguments.containsKey("number") && arguments.get("number").getValue() != null) {
            try {
                tempMaxRows = Integer.parseInt(arguments.get("number").getValue().toString());
            } catch (NumberFormatException e) {
                // log warning and use default
            }
        }
        maxRows = tempMaxRows;
        if (maxRows > MAX_LIMIT_TRANSPOSE) {
            throw new IllegalArgumentException(StringUtils.format("Maximum limit to transpose is %s", MAX_LIMIT_TRANSPOSE));
        }
        if (arguments.containsKey("columnName") && arguments.get("columnName").getValue() != null) {
            columnName = arguments.get("columnName").getValue().toString();
        } else {
            columnName = DEFAULT_COLUMN_NAME;
        }
    }

    @Override
    public Transpose attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
