/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.expression.Argument;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

@ToString
@Getter
@EqualsAndHashCode(callSuper = false)
public class Join extends UnresolvedPlan {

    private UnresolvedPlan left;

    private final UnresolvedPlan right;

    private Optional<String> leftAlias;

    private Optional<String> rightAlias;

    private final JoinType joinType;

    private final Optional<UnresolvedExpression> joinCondition;

    private final JoinHint joinHint;

    private final Optional<List<Field>> joinFields;

    private final Argument.ArgumentMap argumentMap;

    public Join(UnresolvedPlan right, Optional<String> leftAlias, Optional<String> rightAlias, JoinType joinType, Optional<UnresolvedExpression> joinCondition, JoinHint joinHint, Optional<List<Field>> joinFields, Argument.ArgumentMap argumentMap) {
        this.right = right;
        this.leftAlias = leftAlias;
        this.rightAlias = rightAlias;
        this.joinType = joinType;
        this.joinCondition = joinCondition;
        this.joinHint = joinHint;
        this.joinFields = joinFields;
        this.argumentMap = argumentMap;
    }

    @Override
    public UnresolvedPlan attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<UnresolvedPlan> getChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum JoinType {

        INNER,
        LEFT,
        RIGHT,
        SEMI,
        ANTI,
        CROSS,
        FULL
    }

    /**
     * RIGHT, CROSS, FULL are performance sensitive join types
     */
    public static List<JoinType> highCostJoinTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Getter
    @RequiredArgsConstructor
    public static class JoinHint {

        private final Map<String, String> hints;

        public JoinHint() {
            this.hints = ImmutableMap.of();
        }
    }
}
