/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collections;
import java.util.Iterator;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.jetbrains.annotations.TestOnly;
import org.opensearch.OpenSearchTimeoutException;
import org.opensearch.common.io.stream.BytesStreamOutput;
import org.opensearch.core.common.io.stream.BytesStreamInput;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.exception.NoCursorException;
import org.opensearch.sql.executor.pagination.PlanSerializer;
import org.opensearch.sql.opensearch.client.OpenSearchClient;
import org.opensearch.sql.opensearch.request.OpenSearchQueryRequest;
import org.opensearch.sql.opensearch.request.OpenSearchRequest;
import org.opensearch.sql.opensearch.response.OpenSearchResponse;
import org.opensearch.sql.opensearch.storage.OpenSearchStorageEngine;
import org.opensearch.sql.planner.SerializablePlan;
import org.opensearch.sql.storage.TableScanOperator;

/**
 * OpenSearch index scan operator.
 */
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@ToString(onlyExplicitlyIncluded = true)
public class OpenSearchIndexScan extends TableScanOperator implements SerializablePlan {

    /**
     * OpenSearch client.
     */
    private OpenSearchClient client;

    /**
     * Search request.
     */
    @EqualsAndHashCode.Include
    @ToString.Include
    private OpenSearchRequest request;

    /**
     * Largest number of rows allowed in the response.
     */
    @EqualsAndHashCode.Include
    @ToString.Include
    private int maxResponseSize;

    /**
     * Number of rows returned.
     */
    private Integer queryCount;

    /**
     * Whether the cursor (including PIT) has been serialized for a subsequent page request. When
     * true, {@link #close()} must preserve the PIT because a future request will resume from it.
     */
    private boolean cursorSerialized = false;

    /**
     * Search response for current batch.
     */
    private Iterator<ExprValue> iterator;

    /**
     * Creates index scan based on a provided OpenSearchRequestBuilder.
     */
    public OpenSearchIndexScan(OpenSearchClient client, int maxResponseSize, OpenSearchRequest request) {
        this.maxResponseSize = maxResponseSize;
        this.client = client;
        this.request = request;
    }

    @TestOnly
    public OpenSearchIndexScan(OpenSearchClient client, OpenSearchRequest request) {
        this(client, Integer.MAX_VALUE, request);
    }

    @Override
    public void open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void fetchNextBatch() {
        OpenSearchResponse response = client.search(request);
        if (!response.isEmpty()) {
            iterator = response.iterator();
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Force cleanup of server-side resources (PIT) regardless of pagination state. Used by {@link
     * org.opensearch.sql.planner.physical.CursorCloseOperator} when the client explicitly closes a
     * cursor mid-pagination.
     */
    @Override
    public void forceClose() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * No-args constructor.
     *
     * @deprecated Exists only to satisfy Java serialization API.
     */
    @Deprecated(since = "introduction")
    public OpenSearchIndexScan() {
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
