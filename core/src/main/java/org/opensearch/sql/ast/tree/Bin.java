/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import java.util.List;
import javax.annotation.Nullable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

/**
 * Abstract AST node representing Bin operations with type-safe derived classes.
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)
public abstract class Bin extends UnresolvedPlan {

    private UnresolvedPlan child;

    protected final UnresolvedExpression field;

    @Nullable
    protected final String alias;

    protected Bin(UnresolvedExpression field, @Nullable String alias) {
        this.field = field;
        this.alias = alias;
    }

    /**
     * Validates the parameters specific to this bin type. Each subclass implements its own validation
     * logic.
     */
    public abstract void validate();

    @Override
    public Bin attach(UnresolvedPlan child) {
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
