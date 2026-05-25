/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import java.time.temporal.TemporalAmount;
import java.time.temporal.TemporalUnit;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;

@RequiredArgsConstructor
public class ExprIntervalValue extends AbstractExprValue {

    private final TemporalAmount interval;

    @Override
    public TemporalAmount intervalValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equal(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TemporalAmount value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Util method to get temporal unit stored locally.
     */
    public TemporalUnit unit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
