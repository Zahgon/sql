/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.executor.streaming;

import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.SortedMap;
import java.util.TreeMap;
import org.apache.commons.lang3.tuple.Pair;

/**
 * In memory implementation of {@link MetadataLog}. Todo. Current implementation does not guarantee
 * thread safe. We will re-evaluate it when adding pipeline execution.
 *
 * @param <T> type of metadata type.
 */
public class DefaultMetadataLog<T> implements MetadataLog<T> {

    private static final long MIN_ACCEPTABLE_ID = 0L;

    private final SortedMap<Long, T> metadataMap = new TreeMap<>();

    @Override
    public boolean add(Long batchId, T metadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<T> get(Long batchId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<T> get(Optional<Long> startBatchId, Optional<Long> endBatchId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Optional<Pair<Long, T>> getLatest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void purge(Long batchId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
