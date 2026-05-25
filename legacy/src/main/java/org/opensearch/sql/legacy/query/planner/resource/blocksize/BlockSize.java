/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.resource.blocksize;

/**
 * Block size calculating logic.
 */
public interface BlockSize {

    /**
     * Get block size configured or dynamically. Integer should be sufficient for single block size.
     *
     * @return block size.
     */
    int size();

    /**
     * Default implementation with fixed block size
     */
    class FixedBlockSize implements BlockSize {

        private final int blockSize;

        public FixedBlockSize(int blockSize) {
            this.blockSize = blockSize;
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
}
