/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.common.xcontent.XContentType;
import org.opensearch.core.common.Strings;
import org.opensearch.index.query.BoolQueryBuilder;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.search.SearchHit;
import org.opensearch.sql.legacy.domain.Where;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.query.join.TableInJoinRequestBuilder;
import org.opensearch.sql.legacy.query.maker.QueryMaker;
import org.opensearch.sql.legacy.query.planner.core.ExecuteParams;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.physical.estimation.Cost;
import org.opensearch.sql.legacy.query.planner.resource.ResourceManager;
import org.opensearch.transport.client.Client;

public abstract class Paginate extends BatchPhysicalOperator<SearchHit> {

    /**
     * Request to submit to OpenSearch to scan over
     */
    protected final TableInJoinRequestBuilder request;

    protected final int pageSize;

    protected Client client;

    protected SearchResponse searchResponse;

    protected Integer timeout;

    protected ResourceManager resourceMgr;

    public Paginate(TableInJoinRequestBuilder request, int pageSize) {
        this.request = request;
        this.pageSize = pageSize;
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Cost estimate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void open(ExecuteParams params) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Collection<Row<SearchHit>> prefetch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract void loadFirstBatch();

    protected abstract void loadNextBatch();

    /**
     * Extra filter pushed down from upstream. Re-parse WHERE clause with extra filter because
     * OpenSearch RequestBuilder doesn't allow QueryBuilder inside be changed after added.
     */
    protected QueryBuilder generateNewQueryWithExtraFilter(BoolQueryBuilder filter) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateMetaResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected Collection<Row<SearchHit>> wrapRowForCurrentBatch() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String describeTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ******************************************
     *           Getters for Explain
     * *******************************************
     */
    public String getRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
