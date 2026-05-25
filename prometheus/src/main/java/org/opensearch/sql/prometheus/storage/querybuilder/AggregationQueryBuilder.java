/*
 *
 *  * Copyright OpenSearch Contributors
 *  * SPDX-License-Identifier: Apache-2.0
 *
 */
package org.opensearch.sql.prometheus.storage.querybuilder;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.NoArgsConstructor;
import org.opensearch.sql.expression.NamedExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.expression.aggregation.NamedAggregator;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.span.SpanExpression;

/**
 * This class builds aggregation query for the given stats commands. In the generated query a
 * placeholder(%s) is added in place of metric selection query and later replaced by metric
 * selection query.
 */
@NoArgsConstructor
public class AggregationQueryBuilder {

    private static final Set<String> allowedStatsFunctions = Set.of(BuiltinFunctionName.MAX.getName().getFunctionName(), BuiltinFunctionName.MIN.getName().getFunctionName(), BuiltinFunctionName.COUNT.getName().getFunctionName(), BuiltinFunctionName.SUM.getName().getFunctionName(), BuiltinFunctionName.AVG.getName().getFunctionName());

    /**
     * Build Aggregation query from series selector query from expression.
     *
     * @return query string.
     */
    public static String build(List<NamedAggregator> namedAggregatorList, List<NamedExpression> groupByList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
