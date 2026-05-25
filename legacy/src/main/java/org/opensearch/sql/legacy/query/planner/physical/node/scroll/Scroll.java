/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.scroll;

import static org.opensearch.sql.opensearch.storage.OpenSearchIndex.METADATA_FIELD_ID;
import org.opensearch.action.search.ClearScrollResponse;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.search.sort.FieldSortBuilder;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.legacy.query.join.TableInJoinRequestBuilder;
import org.opensearch.sql.legacy.query.planner.physical.node.Paginate;

/**
 * OpenSearch Scroll API as physical implementation of TableScan
 */
public class Scroll extends Paginate {

    public Scroll(TableInJoinRequestBuilder request, int pageSize) {
        super(request, pageSize);
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void loadFirstBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void loadNextBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
