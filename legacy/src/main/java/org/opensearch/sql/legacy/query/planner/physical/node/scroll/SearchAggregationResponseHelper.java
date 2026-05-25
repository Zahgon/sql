/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.scroll;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.opensearch.search.aggregations.Aggregation;
import org.opensearch.search.aggregations.Aggregations;
import org.opensearch.search.aggregations.bucket.histogram.Histogram;
import org.opensearch.search.aggregations.bucket.terms.Terms;
import org.opensearch.search.aggregations.metrics.NumericMetricsAggregation;
import org.opensearch.search.aggregations.metrics.Percentile;
import org.opensearch.search.aggregations.metrics.Percentiles;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;

/**
 * The definition of Search {@link Aggregations} parser helper class.
 */
public class SearchAggregationResponseHelper {

    public static List<BindingTupleRow> populateSearchAggregationResponse(Aggregations aggs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static List<Map<String, Object>> flatten(Aggregations aggregations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void fillResultListWithInternalBucket(List<Map<String, Object>> resultList, List<Map<String, Object>> internalBucketList, String aggregationName, Object bucketKey) {
        if (internalBucketList.isEmpty()) {
            resultList.add(new HashMap<String, Object>() {

                {
                    put(aggregationName, bucketKey);
                }
            });
        } else {
            for (Map<String, Object> map : internalBucketList) {
                map.put(aggregationName, bucketKey);
            }
            resultList.addAll(internalBucketList);
        }
    }
}
