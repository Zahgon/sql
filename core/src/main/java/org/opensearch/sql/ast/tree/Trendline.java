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
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.Node;
import org.opensearch.sql.ast.expression.Field;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

@ToString
@Getter
@RequiredArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Trendline extends UnresolvedPlan {

    private UnresolvedPlan child;

    private final Optional<Field> sortByField;

    private final List<TrendlineComputation> computations;

    @Override
    public Trendline attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<? extends Node> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Getter
    public static class TrendlineComputation extends UnresolvedExpression {

        private final Integer numberOfDataPoints;

        private final Field dataField;

        private final String alias;

        private final TrendlineType computationType;

        public TrendlineComputation(Integer numberOfDataPoints, Field dataField, String alias, TrendlineType computationType) {
            this.numberOfDataPoints = numberOfDataPoints;
            this.dataField = dataField;
            this.alias = alias;
            this.computationType = computationType;
        }

        @Override
        public <R, C> R accept(AbstractNodeVisitor<R, C> nodeVisitor, C context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum TrendlineType {

        SMA, WMA
    }
}
