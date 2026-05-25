/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.xcontent;

import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.ACCOUNT_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.APPLICATION_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.DATASOURCE_NAME;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.ERROR;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.JOB_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.LAST_UPDATE_TIME;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.STATE;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.TYPE;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.VERSION;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.VERSION_1_0;
import java.io.IOException;
import lombok.SneakyThrows;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.core.xcontent.XContentParserUtils;
import org.opensearch.sql.spark.flint.FlintIndexState;
import org.opensearch.sql.spark.flint.FlintIndexStateModel;

public class FlintIndexStateModelXContentSerializer implements XContentSerializer<FlintIndexStateModel> {

    public static final String FLINT_INDEX_DOC_TYPE = "flintindexstate";

    public static final String LATEST_ID = "latestId";

    @Override
    public XContentBuilder toXContent(FlintIndexStateModel flintIndexStateModel, ToXContent.Params params) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SneakyThrows
    public FlintIndexStateModel fromXContent(XContentParser parser, long seqNo, long primaryTerm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
