/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import com.tdunning.math.stats.MergingDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;

/**
 * We write by ourselves since it's an approximate algorithm
 */
public class PercentileApproxFunction implements UserDefinedAggFunction<PercentileApproxFunction.PencentileApproAccumulator> {

    SqlTypeName returnType;

    private double compression;

    double percentile;

    @Override
    public PencentileApproAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Add values to the accumulator
    @Override
    public PencentileApproAccumulator add(PencentileApproAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Calculate the percentile
    @Override
    public Object result(PencentileApproAccumulator acc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class PencentileApproAccumulator implements Accumulator {

        private List<Number> candidate;

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public PencentileApproAccumulator() {
            candidate = new ArrayList<>();
        }

        public void evaluate(double value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
