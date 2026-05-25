/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.validator;

import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryRequest;
import org.opensearch.sql.prometheus.model.PrometheusOptions;
import org.opensearch.sql.prometheus.model.PrometheusQueryType;
import org.opensearch.sql.spark.rest.model.LangType;

/*
 * @opensearch.experimental
 */
public class DirectQueryRequestValidator {

    private DirectQueryRequestValidator() {
    }

    public static void validateRequest(ExecuteDirectQueryRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
