/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.resource.blocksize;

/**
 * Adaptive block size calculator based on resource usage dynamically.
 */
public class AdaptiveBlockSize implements BlockSize {

    private final int upperLimit;

    public AdaptiveBlockSize(int upperLimit) {
        this.upperLimit = upperLimit;
    }

    @Override
    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
