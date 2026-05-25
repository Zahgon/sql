/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.opensearch.action.search.SearchRequestBuilder;
import org.opensearch.action.support.IndicesOptions;
import org.opensearch.common.xcontent.LoggingDeprecationHandler;
import org.opensearch.common.xcontent.json.JsonXContent;
import org.opensearch.core.xcontent.NamedXContentRegistry;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.index.query.QueryBuilders;
import org.opensearch.search.collapse.CollapseBuilder;
import org.opensearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.opensearch.sql.legacy.domain.ColumnTypeProvider;
import org.opensearch.sql.legacy.domain.Query;
import org.opensearch.sql.legacy.domain.QueryStatement;
import org.opensearch.sql.legacy.domain.Select;
import org.opensearch.sql.legacy.domain.hints.Hint;
import org.opensearch.sql.legacy.domain.hints.HintType;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.executor.Format;
import org.opensearch.sql.legacy.request.SqlRequest;
import org.opensearch.transport.client.Client;

/**
 * Abstract class. used to transform Select object (Represents SQL query) to SearchRequestBuilder
 * (Represents OpenSearch query)
 */
public abstract class QueryAction {

    protected final Query query;

    protected final Client client;

    protected SqlRequest sqlRequest = SqlRequest.NULL;

    protected ColumnTypeProvider scriptColumnType;

    protected Format format;

    public QueryAction(Client client, Query query) {
        this.client = client;
        this.query = query;
    }

    public Client getClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryStatement getQueryStatement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSqlRequest(SqlRequest sqlRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColumnTypeProvider(ColumnTypeProvider scriptColumnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SqlRequest getSqlRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFormat(Format format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Format getFormat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ColumnTypeProvider getScriptColumnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return List of field names produced by the query
     */
    public Optional<List<String>> getFieldNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateRequestWithCollapse(Select select, SearchRequestBuilder request) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateRequestWithPostFilter(Select select, SearchRequestBuilder request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateRequestWithIndexAndRoutingOptions(Select select, SearchRequestBuilder request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateRequestWithHighlight(Select select, SearchRequestBuilder request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HighlightBuilder.Field parseHighlightField(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private char[] fromArrayListToCharArray(ArrayList arrayList) {
        char[] chars = new char[arrayList.size()];
        int i = 0;
        for (Object item : arrayList) {
            chars[i] = item.toString().charAt(0);
            i++;
        }
        return chars;
    }

    /**
     * Prepare the request, and return OpenSearch request.
     *
     * @return ActionRequestBuilder (OpenSearch request)
     * @throws SqlParseException
     */
    public abstract SqlElasticRequestBuilder explain() throws SqlParseException;
}
