/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query;

import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestBuilder;
import org.opensearch.core.action.ActionResponse;

/**
 * Created by Eliran on 19/8/2015.
 */
public class SqlOpenSearchRequestBuilder implements SqlElasticRequestBuilder {

    final ActionRequestBuilder requestBuilder;

    public SqlOpenSearchRequestBuilder(ActionRequestBuilder requestBuilder) {
        this.requestBuilder = requestBuilder;
    }

    @Override
    public ActionRequest request() {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
