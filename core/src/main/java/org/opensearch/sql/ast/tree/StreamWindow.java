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
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

@Getter
@ToString
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
public class StreamWindow extends UnresolvedPlan {

    private final List<UnresolvedExpression> windowFunctionList;

    private final List<UnresolvedExpression> groupList;

    private final boolean current;

    private final int window;

    private final boolean global;

    private final boolean bucketNullable;

    private final UnresolvedExpression resetBefore;

    private final UnresolvedExpression resetAfter;

    @ToString.Exclude
    private UnresolvedPlan child;

    @Override
    public StreamWindow attach(UnresolvedPlan child) {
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
