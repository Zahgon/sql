/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan.context;

public record LimitDigest(int limit, int offset) {

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
