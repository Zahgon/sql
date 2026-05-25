/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.aggregation;

import static org.opensearch.sql.data.model.ExprValueUtils.doubleValue;
import static org.opensearch.sql.utils.ExpressionUtils.format;
import com.tdunning.math.stats.MergingDigest;
import java.util.List;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * Aggregator to calculate approximate percentile.
 */
public class PercentileApproximateAggregator extends Aggregator<PercentileApproximateAggregator.PercentileApproximateState> {

    public static Aggregator percentileApprox(List<Expression> arguments, ExprCoreType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PercentileApproximateAggregator(List<Expression> arguments, ExprCoreType returnType) {
        super(BuiltinFunctionName.PERCENTILE_APPROX.getName(), arguments, returnType);
        if (!ExprCoreType.numberTypes().contains(returnType)) {
            throw new IllegalArgumentException(String.format("percentile aggregation over %s type is not supported", returnType));
        }
    }

    @Override
    public PercentileApproximateState create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected PercentileApproximateState iterate(ExprValue value, PercentileApproximateState state) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * PercentileApproximateState is used to store the MergingDigest state for percentile estimation.
     */
    protected static class PercentileApproximateState extends MergingDigest implements AggregationState {

        // The compression level for the MergingDigest, keep the same default value as OpenSearch core.
        public static final double DEFAULT_COMPRESSION = 100.0;

        private final double percent;

        PercentileApproximateState(double percent) {
            super(DEFAULT_COMPRESSION);
            if (percent < 0.0 || percent > 100.0) {
                throw new IllegalArgumentException("out of bounds percent value, must be in [0, 100]");
            }
            this.percent = percent / 100.0;
        }

        /**
         * Constructor for specifying both percent and compression level.
         *
         * @param percent the percent to compute, must be in [0, 100]
         * @param compression the compression factor of the t-digest sketches used
         */
        PercentileApproximateState(double percent, double compression) {
            super(compression);
            if (percent < 0.0 || percent > 100.0) {
                throw new IllegalArgumentException("out of bounds percent value, must be in [0, 100]");
            }
            this.percent = percent / 100.0;
        }

        public void evaluate(ExprValue value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprValue result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
