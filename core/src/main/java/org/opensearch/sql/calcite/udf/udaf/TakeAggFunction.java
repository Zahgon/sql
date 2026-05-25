/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import java.util.ArrayList;
import java.util.List;
import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

public class TakeAggFunction implements UserDefinedAggFunction<TakeAggFunction.TakeAccumulator> {

    @Override
    public TakeAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(TakeAccumulator accumulator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TakeAccumulator add(TakeAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class TakeAccumulator implements Accumulator {

        private List<Object> hits;

        public TakeAccumulator() {
            hits = new ArrayList<>();
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void add(Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
