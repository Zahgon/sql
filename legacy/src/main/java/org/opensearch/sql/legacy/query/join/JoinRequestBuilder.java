/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.join;

import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import java.io.IOException;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestBuilder;
import org.opensearch.action.search.MultiSearchRequest;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.core.common.bytes.BytesReference;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;

/**
 * Created by Eliran on 15/9/2015.
 */
public class JoinRequestBuilder implements SqlElasticRequestBuilder {

    private MultiSearchRequest multi;

    private final TableInJoinRequestBuilder firstTable;

    private final TableInJoinRequestBuilder secondTable;

    private SQLJoinTableSource.JoinType joinType;

    private int totalLimit;

    public JoinRequestBuilder() {
        firstTable = new TableInJoinRequestBuilder();
        secondTable = new TableInJoinRequestBuilder();
    }

    @Override
    public ActionRequest request() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void buildMulti() {
        multi = new MultiSearchRequest();
        multi.add(firstTable.getRequestBuilder());
        multi.add(secondTable.getRequestBuilder());
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionResponse get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequestBuilder getBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MultiSearchRequest getMulti() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMulti(MultiSearchRequest multi) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLJoinTableSource.JoinType getJoinType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJoinType(SQLJoinTableSource.JoinType joinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableInJoinRequestBuilder getFirstTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableInJoinRequestBuilder getSecondTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotalLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalLimit(int totalLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
