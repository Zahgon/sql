/*
 *
 *  * Copyright OpenSearch Contributors
 *  * SPDX-License-Identifier: Apache-2.0
 *
 */
package org.opensearch.sql.prometheus.storage.querybuilder;

import static org.opensearch.sql.prometheus.data.constants.PrometheusFieldConstants.TIMESTAMP;
import java.util.Date;
import lombok.NoArgsConstructor;
import org.apache.commons.math3.util.Pair;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.ExpressionNodeVisitor;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

@NoArgsConstructor
public class TimeRangeParametersResolver extends ExpressionNodeVisitor<Void, Object> {

    private Long startTime;

    private Long endTime;

    /**
     * Build Range Query Parameters from filter expression. If the filter condition consists
     * of @timestamp, startTime and endTime are derived. or else it will be defaulted to now() and
     * now()-1hr. If one of starttime and endtime are provided, the other will be derived from them by
     * fixing the time range duration to 1hr.
     *
     * @param filterCondition expression.
     * @return query string
     */
    public Pair<Long, Long> resolve(Expression filterCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitFunction(FunctionExpression func, Object context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
