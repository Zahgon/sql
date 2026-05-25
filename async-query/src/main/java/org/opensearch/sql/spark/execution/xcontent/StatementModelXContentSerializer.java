/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.execution.xcontent;

import static org.opensearch.sql.spark.execution.xcontent.SessionModelXContentSerializer.SESSION_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.ACCOUNT_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.APPLICATION_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.DATASOURCE_NAME;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.ERROR;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.JOB_ID;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.STATE;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.TYPE;
import static org.opensearch.sql.spark.execution.xcontent.XContentCommonAttributes.VERSION;
import java.io.IOException;
import lombok.SneakyThrows;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.core.xcontent.XContentParserUtils;
import org.opensearch.sql.spark.execution.statement.StatementId;
import org.opensearch.sql.spark.execution.statement.StatementModel;
import org.opensearch.sql.spark.execution.statement.StatementState;
import org.opensearch.sql.spark.rest.model.LangType;

public class StatementModelXContentSerializer implements XContentSerializer<StatementModel> {

    public static final String STATEMENT_DOC_TYPE = "statement";

    public static final String STATEMENT_ID = "statementId";

    public static final String LANG = "lang";

    public static final String QUERY = "query";

    public static final String QUERY_ID = "queryId";

    public static final String SUBMIT_TIME = "submitTime";

    public static final String UNKNOWN = "";

    @Override
    public XContentBuilder toXContent(StatementModel statementModel, ToXContent.Params params) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @SneakyThrows
    public StatementModel fromXContent(XContentParser parser, long seqNo, long primaryTerm) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
