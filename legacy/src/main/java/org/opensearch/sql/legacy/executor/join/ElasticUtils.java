/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.join;

import static org.opensearch.core.xcontent.ToXContent.EMPTY_PARAMS;
import static org.opensearch.sql.opensearch.storage.OpenSearchIndex.METADATA_FIELD_ID;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import org.apache.lucene.search.TotalHits.Relation;
import org.opensearch.action.search.SearchRequestBuilder;
import org.opensearch.action.search.SearchResponse;
import org.opensearch.common.io.stream.BytesStreamOutput;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.common.bytes.BytesReference;
import org.opensearch.core.xcontent.ToXContent.Params;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.search.SearchHit;
import org.opensearch.search.SearchHits;
import org.opensearch.search.sort.FieldSortBuilder;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.legacy.domain.Select;
import org.opensearch.sql.legacy.query.join.BackOffRetryStrategy;
import org.opensearch.transport.client.Client;

/**
 * Created by Eliran on 2/9/2016.
 */
public class ElasticUtils {

    public static SearchResponse scrollOneTimeWithHits(Client client, SearchRequestBuilder requestBuilder, Select originalSelect, int resultSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // use our deserializer instead of results toXcontent because the source field is different from
    // sourceAsMap.
    public static String hitsAsStringResult(SearchHits results, MetaSearchResult metaResults) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate string by serializing SearchHits in place without any new HashMap copy
     */
    public static XContentBuilder hitsAsStringResultZeroCopy(List<SearchHit> results, MetaSearchResult metaResults, ElasticJoinExecutor executor) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Code copy from SearchHits
     */
    private static void toXContent(XContentBuilder builder, Params params, List<SearchHit> hits, ElasticJoinExecutor executor) throws IOException {
        builder.startObject(SearchHits.Fields.HITS);
        builder.field(SearchHits.Fields.TOTAL, ImmutableMap.of("value", hits.size(), "relation", Relation.EQUAL_TO));
        builder.field(SearchHits.Fields.MAX_SCORE, 1.0f);
        builder.field(SearchHits.Fields.HITS);
        builder.startArray();
        for (int i = 0; i < hits.size(); i++) {
            if (i % 10000 == 0 && !BackOffRetryStrategy.isHealthy()) {
                throw new IllegalStateException("Memory circuit break when generating json builder");
            }
            toXContent(builder, params, hits.get(i));
        }
        builder.endArray();
        builder.endObject();
    }

    /**
     * Code copy from SearchHit but only keep fields interested and replace source by sourceMap
     */
    private static void toXContent(XContentBuilder builder, Params params, SearchHit hit) throws IOException {
        builder.startObject();
        if (hit.getId() != null) {
            builder.field("_id", hit.getId());
        }
        if (Float.isNaN(hit.getScore())) {
            builder.nullField("_score");
        } else {
            builder.field("_score", hit.getScore());
        }
        /*
     * Use sourceMap rather than binary source because source is out-of-date
     * and only used when creating a new instance of SearchHit
     */
        builder.field("_source", hit.getSourceAsMap());
        builder.endObject();
    }
}
