/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import static org.opensearch.sql.utils.QueryStringUtils.maskField;
import java.util.Arrays;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.utils.QueryStringUtils;

/**
 * Search expression for field comparisons.
 */
@Getter
@RequiredArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
public class SearchComparison extends SearchExpression {

    public enum Operator {

        EQUALS("="),
        NOT_EQUALS("!="),
        LESS_THAN("<"),
        LESS_OR_EQUAL("<="),
        GREATER_THAN(">"),
        GREATER_OR_EQUAL(">=");

        private final String symbol;

        Operator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final Field field;

    private final Operator operator;

    private final SearchLiteral value;

    @Override
    public String toQueryString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toAnonymizedString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<? extends UnresolvedExpression> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
