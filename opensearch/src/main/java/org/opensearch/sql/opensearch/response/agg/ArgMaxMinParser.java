/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.response.agg;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Value;
import org.opensearch.search.SearchHit;
import org.opensearch.search.aggregations.Aggregation;
import org.opensearch.search.aggregations.metrics.TopHits;

/**
 * {@link TopHits} metric parser for ARG_MAX/ARG_MIN aggregations.
 */
@Value
public class ArgMaxMinParser implements MetricParser {

    String name;

    @Override
    public List<Map<String, Object>> parse(Aggregation agg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
