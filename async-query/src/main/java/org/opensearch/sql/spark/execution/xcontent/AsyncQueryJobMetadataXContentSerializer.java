/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.xcontent;

import static org.opensearch.core.xcontent.XContentParserUtils.ensureExpectedToken;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.ACCOUNT_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.APPLICATION_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.DATASOURCE_NAME;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.JOB_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.QUERY_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.TYPE;
import java.io.IOException;
import java.util.Locale;
import lombok.SneakyThrows;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.common.Strings;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.sql.spark.asyncquery.model.AsyncQueryJobMetadata;
import org.opensearch.sql.spark.dispatcher.model.JobType;

public class AsyncQueryJobMetadataXContentSerializer implements XContentSerializer<AsyncQueryJobMetadata> {

    public static final String TYPE_JOBMETA = "jobmeta";

    public static final String JOB_TYPE = "jobType";

    public static final String INDEX_NAME = "indexName";

    public static final String RESULT_INDEX = "resultIndex";

    public static final String SESSION_ID = "sessionId";

    @Override
    public XContentBuilder toXContent(AsyncQueryJobMetadata jobMetadata, ToXContent.Params params) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SneakyThrows
    public AsyncQueryJobMetadata fromXContent(XContentParser parser, long seqNo, long primaryTerm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
