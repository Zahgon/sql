/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.planner.logical.LogicalFilter;
import org.opensearch.sql.planner.logical.LogicalHighlight;
import org.opensearch.sql.planner.logical.LogicalLimit;
import org.opensearch.sql.planner.logical.LogicalNested;
import org.opensearch.sql.planner.logical.LogicalPaginate;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalSort;

/**
 * Translates a logical query plan into OpenSearch DSL and an appropriate request.
 */
public interface PushDownQueryBuilder {

    default boolean pushDownFilter(LogicalFilter filter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownSort(LogicalSort sort) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownLimit(LogicalLimit limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownProject(LogicalProject project) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownHighlight(LogicalHighlight highlight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownPageSize(LogicalPaginate paginate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default boolean pushDownNested(LogicalNested nested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    OpenSearchRequestBuilder build();
}
