/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.join;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;
import org.apache.lucene.search.TotalHits;
import org.apache.lucene.search.TotalHits.Relation;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.common.document.DocumentField;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.index.mapper.MapperService;
import org.opensearch.rest.BytesRestResponse;
import org.opensearch.rest.RestChannel;
import org.opensearch.search.SearchHit;
import org.opensearch.search.SearchHits;
import org.opensearch.sql.legacy.domain.Field;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.executor.ElasticHitsExecutor;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.metrics.Metrics;
import org.opensearch.sql.legacy.pit.PointInTimeHandlerImpl;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;
import org.opensearch.sql.legacy.query.join.HashJoinElasticRequestBuilder;
import org.opensearch.sql.legacy.query.join.JoinRequestBuilder;
import org.opensearch.sql.legacy.query.join.NestedLoopsElasticRequestBuilder;
import org.opensearch.sql.legacy.query.join.TableInJoinRequestBuilder;
import org.opensearch.sql.legacy.query.planner.HashJoinQueryPlanRequestBuilder;
import org.opensearch.transport.client.Client;

/**
 * Created by Eliran on 15/9/2015.
 */
public abstract class ElasticJoinExecutor extends ElasticHitsExecutor {

    // Keep list to avoid copy to new array in SearchHits
    protected List<SearchHit> results;

    protected final MetaSearchResult metaResults;

    protected final int MAX_RESULTS_ON_ONE_FETCH = 10000;

    private final Set<String> aliasesOnReturn;

    private final boolean allFieldsReturn;

    protected final String[] indices;

    protected ElasticJoinExecutor(Client client, JoinRequestBuilder requestBuilder) {
        metaResults = new MetaSearchResult();
        aliasesOnReturn = new HashSet<>();
        List<Field> firstTableReturnedField = requestBuilder.getFirstTable().getReturnedFields();
        List<Field> secondTableReturnedField = requestBuilder.getSecondTable().getReturnedFields();
        allFieldsReturn = (firstTableReturnedField == null || firstTableReturnedField.size() == 0) && (secondTableReturnedField == null || secondTableReturnedField.size() == 0);
        indices = getIndices(requestBuilder);
        this.client = client;
    }

    public void sendResponse(RestChannel channel) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run() throws IOException, SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract List<SearchHit> innerRun() throws IOException, SqlParseException;

    public SearchHits getHits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ElasticJoinExecutor createJoinExecutor(Client client, SqlElasticRequestBuilder requestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void mergeSourceAndAddAliases(Map<String, Object> secondTableHitSource, SearchHit searchHit, String t1Alias, String t2Alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> mapWithAliases(Map<String, Object> source, String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void onlyReturnedFields(Map<String, Object> fieldsMap, List<Field> required, boolean allRequired) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Object deepSearchInMap(Map<String, Object> fieldsMap, String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUnmatchedResults(List<SearchHit> combinedResults, Collection<SearchHitsResult> firstTableSearchHits, List<Field> secondTableReturnedFields, int currentNumOfIds, int totalLimit, String t1Alias, String t2Alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected SearchHit createUnmachedResult(List<Field> secondTableReturnedFields, int docId, String t1Alias, String t2Alias, SearchHit hit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Map<String, Object> createNullsSource(List<Field> secondTableReturnedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void updateMetaSearchResults(SearchResponse searchResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchResponse getResponseWithHits(TableInJoinRequestBuilder tableRequest, int size, SearchResponse previousResponse) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String[] getIndices(JoinRequestBuilder joinRequestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
