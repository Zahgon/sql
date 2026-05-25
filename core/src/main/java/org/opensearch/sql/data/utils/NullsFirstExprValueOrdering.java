/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.utils;

import com.google.common.collect.Ordering;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.model.ExprValue;

/**
 * Idea from guava {@link Ordering}. The only difference is the special logic to handle {@link
 * org.opensearch.sql.data.model.ExprNullValue} and {@link
 * org.opensearch.sql.data.model.ExprMissingValue}
 */
@RequiredArgsConstructor
public class NullsFirstExprValueOrdering extends ExprValueOrdering {

    private final ExprValueOrdering ordering;

    @Override
    public int compare(ExprValue left, ExprValue right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValueOrdering reverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValueOrdering nullsFirst() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValueOrdering nullsLast() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
