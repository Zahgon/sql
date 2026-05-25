/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

/**
 * LAST aggregation function - returns the last non-null value in natural document order. Returns
 * NULL if no records exist, or if all records have NULL values for the field.
 */
public class LastAggFunction implements UserDefinedAggFunction<LastAggFunction.LastAccumulator> {

    @Override
    public LastAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(LastAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LastAccumulator add(LastAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class LastAccumulator implements Accumulator {

        private volatile Object last;

        public LastAccumulator() {
            this.last = null;
        }

        public synchronized void setValue(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
