/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.time;

/**
 * Configuration for time units used in bin operations.
 */
public enum TimeUnitConfig {

    // Special case: multiply by 1000
    MICROSECONDS("us", 1, -1, true),
    MILLISECONDS("ms", 1, 1, true),
    CENTISECONDS("cs", 1, 10L, true),
    DECISECONDS("ds", 1, 100L, true),
    SECONDS("s", 1000, 1, true),
    MINUTES("m", 60000, 60, true),
    HOURS("h", 3600000, 3600, true),
    DAYS("d", 86400000, 1, false),
    // Special handling
    MONTHS("M", 0, 1, false);

    private final String unit;

    private final int multiplierMillis;

    private final long divisionFactor;

    private final boolean supportsAlignment;

    TimeUnitConfig(String unit, int multiplierMillis, long divisionFactor, boolean supportsAlignment) {
        this.unit = unit;
        this.multiplierMillis = multiplierMillis;
        this.divisionFactor = divisionFactor;
        this.supportsAlignment = supportsAlignment;
    }

    public String getUnit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getMultiplierMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long getDivisionFactor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean supportsAlignment() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts interval value to milliseconds.
     */
    public long toMilliseconds(int intervalValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts interval value to seconds.
     */
    public long toSeconds(int intervalValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
