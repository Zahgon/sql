/*
 *
 *  * Copyright OpenSearch Contributors
 *  * SPDX-License-Identifier: Apache-2.0
 *
 */
package org.opensearch.sql.prometheus.storage.querybuilder;

import static org.opensearch.sql.prometheus.data.constants.PrometheusFieldConstants.TIMESTAMP;
import java.util.stream.Collectors;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.ExpressionNodeVisitor;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * This class builds metric selection query from the filter condition and metric name.
 */
@NoArgsConstructor
public class SeriesSelectionQueryBuilder {

    /**
     * Build Prometheus series selector query from expression.
     *
     * @param filterCondition expression.
     * @return query string
     */
    public static String build(String metricName, Expression filterCondition) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class SeriesSelectionExpressionNodeVisitor extends ExpressionNodeVisitor<String, Object> {

        @Override
        public String visitFunction(FunctionExpression func, Object context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
