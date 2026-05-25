/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.core;

import org.opensearch.sql.legacy.query.planner.resource.blocksize.AdaptiveBlockSize;
import org.opensearch.sql.legacy.query.planner.resource.blocksize.BlockSize;
import org.opensearch.sql.legacy.query.planner.resource.blocksize.BlockSize.FixedBlockSize;

/**
 * Query planner configuration
 */
public class Config {

    public static final int DEFAULT_BLOCK_SIZE = 10000;

    public static final int DEFAULT_SCROLL_PAGE_SIZE = 10000;

    public static final int DEFAULT_CIRCUIT_BREAK_LIMIT = 85;

    public static final double[] DEFAULT_BACK_OFF_RETRY_INTERVALS = { 4, 8 + 4, 16 + 4 };

    public static final int DEFAULT_TIME_OUT = 60;

    /**
     * Block size for join algorithm
     */
    private BlockSize blockSize = new FixedBlockSize(DEFAULT_BLOCK_SIZE);

    /**
     * Page size for scroll on each index
     */
    private Integer[] scrollPageSizes = { DEFAULT_SCROLL_PAGE_SIZE, DEFAULT_SCROLL_PAGE_SIZE };

    /**
     * Circuit breaker trigger limit (percentage)
     */
    private Integer circuitBreakLimit = DEFAULT_CIRCUIT_BREAK_LIMIT;

    /**
     * Intervals for back off retry
     */
    private double[] backOffRetryIntervals = DEFAULT_BACK_OFF_RETRY_INTERVALS;

    /**
     * Total number of rows in final result specified by LIMIT
     */
    private int totalLimit;

    /**
     * Number of rows fetched from each table specified by JOIN_TABLES_LIMIT hint
     */
    private int tableLimit1;

    private int tableLimit2;

    /**
     * Push down column values in ON of first table to query against second table
     */
    private boolean isUseTermsFilterOptimization = false;

    /**
     * Total time out (seconds) for the execution
     */
    private int timeout = DEFAULT_TIME_OUT;

    public BlockSize blockSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureBlockSize(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer[] scrollPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureScrollPageSize(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int circuitBreakLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureCircuitBreakLimit(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double[] backOffRetryIntervals() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureBackOffRetryIntervals(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureLimit(Integer totalLimit, Integer tableLimit1, Integer tableLimit2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int totalLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int tableLimit1() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int tableLimit2() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureTermsFilterOptimization(boolean isUseTermFiltersOptimization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseTermsFilterOptimization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void configureTimeOut(Object[] params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int timeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
