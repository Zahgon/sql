/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.transport.format;

import static org.opensearch.core.xcontent.XContentParserUtils.ensureExpectedToken;
import lombok.experimental.UtilityClass;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.sql.spark.rest.model.CreateAsyncQueryRequest;
import org.opensearch.sql.spark.rest.model.LangType;

@UtilityClass
public class CreateAsyncQueryRequestConverter {

    public static CreateAsyncQueryRequest fromXContentParser(XContentParser parser) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
