/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.join;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.opensearch.search.SearchHit;
import org.opensearch.sql.legacy.domain.Field;

/**
 * Created by Eliran on 2/11/2015.
 */
public class HashJoinComparisonStructure {

    private final HashMap<String, List<Map.Entry<Field, Field>>> comparisonIDtoComparisonFields;

    private final HashMap<String, HashMap<String, SearchHitsResult>> comparisonIDtoComparisonHash;

    public HashJoinComparisonStructure(List<List<Map.Entry<Field, Field>>> t1ToT2FieldsComparisons) {
        comparisonIDtoComparisonFields = new HashMap<>();
        comparisonIDtoComparisonHash = new HashMap<>();
        if (t1ToT2FieldsComparisons == null || t1ToT2FieldsComparisons.size() == 0) {
            String comparisonId = UUID.randomUUID().toString();
            this.comparisonIDtoComparisonFields.put(comparisonId, new ArrayList<Map.Entry<Field, Field>>());
            this.comparisonIDtoComparisonHash.put(comparisonId, new HashMap<String, SearchHitsResult>());
        }
        for (List<Map.Entry<Field, Field>> comparisonFields : t1ToT2FieldsComparisons) {
            String comparisonId = UUID.randomUUID().toString();
            // maby from field to List<IDS> ?
            this.comparisonIDtoComparisonFields.put(comparisonId, comparisonFields);
            this.comparisonIDtoComparisonHash.put(comparisonId, new HashMap<String, SearchHitsResult>());
        }
    }

    public HashMap<String, List<Map.Entry<Field, Field>>> getComparisons() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertIntoComparisonHash(String comparisonID, String comparisonKey, SearchHit hit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchHitsResult searchForMatchingSearchHits(String comparisonID, String comparisonKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SearchHitsResult> getAllSearchHits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
