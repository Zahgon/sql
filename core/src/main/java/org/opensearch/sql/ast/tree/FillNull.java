/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Optional;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.Node;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

/**
 * AST node represent FillNull operation.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
@ToString
public class FillNull extends UnresolvedPlan {

    public static FillNull ofVariousValue(List<Pair<Field, UnresolvedExpression>> replacements) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull ofSameValue(UnresolvedExpression replacement, List<Field> fieldList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FillNull ofSameValue(UnresolvedExpression replacement, List<Field> fieldList, boolean useValueSyntax) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Optional<UnresolvedExpression> replacementForAll = Optional.empty();

    private final List<Pair<Field, UnresolvedExpression>> replacementPairs;

    // Track if value= syntax was used (added in 3.4). Only needed to distinguish from with...in
    // since both apply same value to all fields. using syntax is detected by checking if all
    // replacement values are the same.
    private final boolean useValueSyntax;

    FillNull(List<Pair<Field, UnresolvedExpression>> replacementPairs, boolean useValueSyntax) {
        this.replacementPairs = replacementPairs;
        this.useValueSyntax = useValueSyntax;
    }

    private UnresolvedPlan child;

    public List<Field> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FillNull attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<? extends Node> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
