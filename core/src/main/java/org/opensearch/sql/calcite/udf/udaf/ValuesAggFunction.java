/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;
import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

/**
 * VALUES aggregate function implementation. Returns distinct values from a field in lexicographical
 * order as a multivalue field.
 *
 * <p>Behavior:
 *
 * <ul>
 *   <li>Returns unique values only (no duplicates)
 *   <li>Values are sorted in lexicographical order
 *   <li>Processes field values as strings (casts all inputs to strings)
 *   <li>Configurable limit via plugins.ppl.values.max.limit setting (0 = unlimited)
 *   <li>Supports only scalar data types (rejects STRUCT/ARRAY types)
 *   <li>Implementation uses TreeSet for automatic sorting and deduplication
 * </ul>
 */
public class ValuesAggFunction implements UserDefinedAggFunction<ValuesAggFunction.ValuesAccumulator> {

    @Override
    public ValuesAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(ValuesAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ValuesAccumulator add(ValuesAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ValuesAccumulator implements Accumulator {

        private final Set<String> values;

        public ValuesAccumulator() {
            // TreeSet maintains sorted order and uniqueness
            this.values = new TreeSet<>();
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void add(String value, int limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
