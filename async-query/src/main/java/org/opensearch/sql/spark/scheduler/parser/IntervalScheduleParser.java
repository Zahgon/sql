/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.scheduler.parser;

import com.google.common.annotations.VisibleForTesting;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.opensearch.jobscheduler.spi.schedule.IntervalSchedule;
import org.opensearch.jobscheduler.spi.schedule.Schedule;

/**
 * Parse string raw schedule into job scheduler IntervalSchedule
 */
public class IntervalScheduleParser {

    private static final Pattern DURATION_PATTERN = Pattern.compile("^(\\d+)\\s*(years?|months?|weeks?|days?|hours?|minutes?|minute|mins?|seconds?|secs?|milliseconds?|millis?|microseconds?|microsecond|micros?|micros|nanoseconds?|nanos?)$", Pattern.CASE_INSENSITIVE);

    public static Schedule parse(Object schedule, Instant startTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    protected static long convertToSupportedUnit(long value, String unitStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
