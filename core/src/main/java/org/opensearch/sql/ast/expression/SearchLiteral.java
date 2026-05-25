/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import java.util.Collections;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.utils.QueryStringUtils;

/**
 * Search expression for standalone literals.
 */
@Getter
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
@ToString
public class SearchLiteral extends SearchExpression {

    private final UnresolvedExpression literal;

    private final boolean isPhrase;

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
