/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.response.agg;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.opensearch.common.document.DocumentField;
import org.opensearch.search.SearchHit;
import org.opensearch.search.aggregations.Aggregation;
import org.opensearch.search.aggregations.metrics.TopHits;

/**
 * {@link TopHits} metric parser.
 */
@EqualsAndHashCode
public class TopHitsParser implements MetricParser {

    @Getter
    private final String name;

    private final boolean returnSingleValue;

    private final boolean returnMergeValue;

    public TopHitsParser(String name, boolean returnSingleValue, boolean returnMergeValue) {
        this.name = name;
        this.returnSingleValue = returnSingleValue;
        this.returnMergeValue = returnMergeValue;
    }

    @Override
    public List<Map<String, Object>> parse(Aggregation agg) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEmptyHits(SearchHit[] hits) {
        return isFieldsEmpty(hits) && isSourceEmpty(hits);
    }

    private boolean isFieldsEmpty(SearchHit[] hits) {
        return hits[0].getFields().isEmpty();
    }

    private boolean isSourceEmpty(SearchHit[] hits) {
        return hits[0].getSourceAsMap() == null || hits[0].getSourceAsMap().isEmpty();
    }

    private Object getLeafValue(Object object) {
        if (object instanceof Map map) {
            return getLeafValue(map.values().iterator().next());
        } else {
            return object;
        }
    }
}
