/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

/**
 * FIRST aggregation function - returns the first non-null value in natural document order. Returns
 * NULL if no records exist, or if all records have NULL values for the field.
 */
public class FirstAggFunction implements UserDefinedAggFunction<FirstAggFunction.FirstAccumulator> {

    @Override
    public FirstAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(FirstAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public FirstAccumulator add(FirstAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class FirstAccumulator implements Accumulator {

        private volatile Object first;

        private volatile boolean hasValue;

        public FirstAccumulator() {
            this.first = null;
            this.hasValue = false;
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
