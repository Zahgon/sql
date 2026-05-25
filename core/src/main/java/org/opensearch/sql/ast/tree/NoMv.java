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
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.DataType;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.Function;
import org.opensearch.sql.ast.expression.Let;
import org.opensearch.sql.ast.expression.Literal;

/**
 * AST node for the NOMV command. Converts multi-value fields to single-value fields by joining
 * array elements with newline delimiter.
 */
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = false)
public class NoMv extends UnresolvedPlan {

    private final Field field;

    @Nullable
    private UnresolvedPlan child;

    public NoMv(Field field) {
        this.field = field;
    }

    public NoMv attach(UnresolvedPlan child) {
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

    /**
     * Rewrites the nomv command as an eval command using mvjoin function with null filtering. nomv
     * <field> is rewritten to: eval <field> = coalesce(mvjoin(array_compact(<field>), "\n"), "")
     *
     * <p>The array_compact removes null elements from the array, and coalesce ensures empty arrays
     * return empty string instead of null.
     *
     * @return an Eval node representing the equivalent mvjoin operation with null filtering
     */
    public UnresolvedPlan rewriteAsEval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
