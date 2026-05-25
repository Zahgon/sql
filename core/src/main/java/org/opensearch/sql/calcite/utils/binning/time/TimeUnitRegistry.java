/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils.binning.time;

import java.util.HashMap;
import java.util.Map;

/**
 * Registry for time unit configurations and mappings.
 */
public class TimeUnitRegistry {

    private static final Map<String, TimeUnitConfig> UNIT_MAPPING = new HashMap<>();

    static {
        // Microseconds (case-sensitive, lowercase only)
        UNIT_MAPPING.put("us", TimeUnitConfig.MICROSECONDS);
        // Milliseconds
        UNIT_MAPPING.put("ms", TimeUnitConfig.MILLISECONDS);
        // Centiseconds (case-sensitive, lowercase only)
        UNIT_MAPPING.put("cs", TimeUnitConfig.CENTISECONDS);
        // Deciseconds (case-sensitive, lowercase only)
        UNIT_MAPPING.put("ds", TimeUnitConfig.DECISECONDS);
        // Seconds
        UNIT_MAPPING.put("s", TimeUnitConfig.SECONDS);
        UNIT_MAPPING.put("sec", TimeUnitConfig.SECONDS);
        UNIT_MAPPING.put("secs", TimeUnitConfig.SECONDS);
        UNIT_MAPPING.put("second", TimeUnitConfig.SECONDS);
        UNIT_MAPPING.put("seconds", TimeUnitConfig.SECONDS);
        // Minutes (case-sensitive lowercase 'm')
        UNIT_MAPPING.put("m", TimeUnitConfig.MINUTES);
        UNIT_MAPPING.put("min", TimeUnitConfig.MINUTES);
        UNIT_MAPPING.put("mins", TimeUnitConfig.MINUTES);
        UNIT_MAPPING.put("minute", TimeUnitConfig.MINUTES);
        UNIT_MAPPING.put("minutes", TimeUnitConfig.MINUTES);
        // Hours
        UNIT_MAPPING.put("h", TimeUnitConfig.HOURS);
        UNIT_MAPPING.put("hr", TimeUnitConfig.HOURS);
        UNIT_MAPPING.put("hrs", TimeUnitConfig.HOURS);
        UNIT_MAPPING.put("hour", TimeUnitConfig.HOURS);
        UNIT_MAPPING.put("hours", TimeUnitConfig.HOURS);
        // Days
        UNIT_MAPPING.put("d", TimeUnitConfig.DAYS);
        UNIT_MAPPING.put("day", TimeUnitConfig.DAYS);
        UNIT_MAPPING.put("days", TimeUnitConfig.DAYS);
        // Months (case-sensitive uppercase 'M')
        UNIT_MAPPING.put("M", TimeUnitConfig.MONTHS);
        UNIT_MAPPING.put("mon", TimeUnitConfig.MONTHS);
        UNIT_MAPPING.put("month", TimeUnitConfig.MONTHS);
        UNIT_MAPPING.put("months", TimeUnitConfig.MONTHS);
    }

    /**
     * Gets the time unit configuration for the given unit string.
     *
     * @param unit The unit string (e.g., "h", "hours", "M", "m")
     * @return The time unit configuration, or null if not found
     */
    public static TimeUnitConfig getConfig(String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Validates sub-second span constraints. When span is expressed using a sub-second unit, the span
     * value needs to be < 1 second, and 1 second must be evenly divisible by the span value.
     */
    public static void validateSubSecondSpan(TimeUnitConfig config, int intervalValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isSubSecondUnit(TimeUnitConfig config) {
        return config == TimeUnitConfig.MICROSECONDS || config == TimeUnitConfig.MILLISECONDS || config == TimeUnitConfig.CENTISECONDS || config == TimeUnitConfig.DECISECONDS;
    }
}
