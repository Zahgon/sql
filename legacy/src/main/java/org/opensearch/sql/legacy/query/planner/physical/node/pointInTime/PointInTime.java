/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.pointInTime;

import static org.opensearch.sql.opensearch.storage.OpenSearchIndex.METADATA_FIELD_ID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.search.SearchHit;
import org.opensearch.search.builder.PointInTimeBuilder;
import org.opensearch.search.sort.FieldSortBuilder;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.legacy.pit.PointInTimeHandlerImpl;
import org.opensearch.sql.legacy.query.join.TableInJoinRequestBuilder;
import org.opensearch.sql.legacy.query.planner.physical.node.Paginate;

/**
 * OpenSearch Search API with Point in time as physical implementation of TableScan
 */
public class PointInTime extends Paginate {

    private static final Logger LOG = LogManager.getLogger();

    private String pitId;

    private PointInTimeHandlerImpl pit;

    public PointInTime(TableInJoinRequestBuilder request, int pageSize) {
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
