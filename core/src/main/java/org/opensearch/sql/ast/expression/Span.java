/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;

/**
 * Span expression node. Params include field expression and the span value.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
@ToString
public class Span extends UnresolvedExpression {

    private final UnresolvedExpression field;

    private final UnresolvedExpression value;

    private final SpanUnit unit;

    @Override
    public List<UnresolvedExpression> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, C> R accept(AbstractNodeVisitor<R, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
