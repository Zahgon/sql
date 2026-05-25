/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.join;

import java.util.ArrayList;
import java.util.List;
import org.opensearch.search.SearchHit;

/**
 * Created by Eliran on 28/8/2015.
 */
public class SearchHitsResult {

    private List<SearchHit> searchHits;

    private boolean matchedWithOtherTable;

    public SearchHitsResult() {
        searchHits = new ArrayList<>();
    }

    public SearchHitsResult(List<SearchHit> searchHits, boolean matchedWithOtherTable) {
        this.searchHits = searchHits;
        this.matchedWithOtherTable = matchedWithOtherTable;
    }

    public List<SearchHit> getSearchHits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSearchHits(List<SearchHit> searchHits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMatchedWithOtherTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMatchedWithOtherTable(boolean matchedWithOtherTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
