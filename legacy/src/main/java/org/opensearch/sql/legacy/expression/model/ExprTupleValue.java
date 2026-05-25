/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.expression.model;

import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.RequiredArgsConstructor;

@EqualsAndHashCode
@RequiredArgsConstructor
public class ExprTupleValue implements ExprValue {

    private final Map<String, ExprValue> valueMap;

    @Override
    public Object value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValueKind kind() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
