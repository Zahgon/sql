/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import java.util.ArrayList;
import java.util.List;
import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

/**
 * List aggregation function that collects values into an array preserving duplicates.
 *
 * <p>Behavior:
 *
 * <ul>
 *   <li>Collects up to 100 values (additional values are ignored)
 *   <li>Filters out null values
 *   <li>Preserves duplicate values
 *   <li>Order of values in the result is non-deterministic
 * </ul>
 *
 * <p>LIST does not guarantee any specific order of values in the result array. The order may vary
 * between executions and depends on the underlying query execution plan and optimizations.
 */
public class ListAggFunction implements UserDefinedAggFunction<ListAggFunction.ListAccumulator> {

    private static final int DEFAULT_LIMIT = 100;

    @Override
    public ListAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(ListAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ListAccumulator add(ListAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ListAccumulator implements Accumulator {

        private final List<String> values;

        public ListAccumulator() {
            this.values = new ArrayList<>();
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void add(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
