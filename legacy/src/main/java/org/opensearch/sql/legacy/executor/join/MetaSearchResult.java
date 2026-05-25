/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.join;

/**
 * Created by Eliran on 4/9/2015.
 */
public class MetaSearchResult {

    private long tookImMilli;

    private int totalNumOfShards;

    private int successfulShards;

    private int failedShards;

    private boolean isTimedOut;

    public MetaSearchResult() {
        totalNumOfShards = 0;
        failedShards = 0;
        successfulShards = 0;
        isTimedOut = false;
    }

    public int getTotalNumOfShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getSuccessfulShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getFailedShards() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isTimedOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getTookImMilli() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTookImMilli(long tookImMilli) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFailedShards(int shards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSuccessfulShards(int shards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTotalNumOfShards(int shards) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void updateTimeOut(boolean isTimedOut) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
