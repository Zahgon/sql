/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

/**
 * AST node represent RareTopN operation.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
public class RareTopN extends UnresolvedPlan {

    private UnresolvedPlan child;

    private final CommandType commandType;

    private final Integer noOfResults;

    private final List<Argument> arguments;

    private final List<Field> fields;

    private final List<UnresolvedExpression> groupExprList;

    @Override
    public RareTopN attach(UnresolvedPlan child) {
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

    public enum CommandType {

        TOP, RARE
    }

    public enum Option {

        countField, showCount, useNull
    }
}
