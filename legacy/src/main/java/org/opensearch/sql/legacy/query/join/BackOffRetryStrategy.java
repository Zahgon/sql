/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.join;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.common.collect.Tuple;
import org.opensearch.sql.legacy.metrics.MetricName;
import org.opensearch.sql.legacy.metrics.Metrics;

public class BackOffRetryStrategy {

    private static final Logger LOG = LogManager.getLogger();

    /**
     * Interval (ms) between each retry
     */
    private static final long[] intervals = milliseconds(new double[] { 4, 8 + 4, 16 + 4 });

    /**
     * Delta to randomize interval (ms)
     */
    private static final long delta = 4 * 1000;

    private static final int threshold = 85;

    private static final IdentityHashMap<Object, Tuple<Long, Long>> memUse = new IdentityHashMap<>();

    private static final AtomicLong mem = new AtomicLong(0L);

    private static long lastTimeoutCleanTime = System.currentTimeMillis();

    private static final long RELTIMEOUT = 1000 * 60 * 30;

    private static final int MAXRETRIES = 999;

    private static final Object obj = new Object();

    public static final Supplier<Integer> GET_CB_STATE = () -> isMemoryHealthy() ? 0 : 1;

    private BackOffRetryStrategy() {
    }

    private static boolean isMemoryHealthy() {
        final long freeMemory = Runtime.getRuntime().freeMemory();
        final long totalMemory = Runtime.getRuntime().totalMemory();
        final int memoryUsage = (int) Math.round((double) (totalMemory - freeMemory + mem.get()) / (double) totalMemory * 100);
        LOG.debug("[MCB1] Memory total, free, allocate: {}, {}, {}", totalMemory, freeMemory, mem.get());
        LOG.debug("[MCB1] Memory usage and limit: {}%, {}%", memoryUsage, threshold);
        return memoryUsage < threshold;
    }

    public static boolean isHealthy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isMemoryHealthy(long allocateMemory, int idx, Object key) {
        long logMem = mem.get();
        releaseTimeoutMemory();
        if (idx == 0 && allocateMemory > 0) {
            logMem = mem.addAndGet(allocateMemory);
            synchronized (BackOffRetryStrategy.class) {
                if (memUse.containsKey(key)) {
                    memUse.put(key, Tuple.tuple(memUse.get(key).v1(), memUse.get(key).v2() + allocateMemory));
                } else {
                    memUse.put(key, Tuple.tuple(System.currentTimeMillis(), allocateMemory));
                }
            }
        }
        final long freeMemory = Runtime.getRuntime().freeMemory();
        final long totalMemory = Runtime.getRuntime().totalMemory();
        final int memoryUsage = (int) Math.round((double) (totalMemory - freeMemory + logMem) / (double) totalMemory * 100);
        LOG.debug("[MCB] Idx is {}", idx);
        LOG.debug("[MCB] Memory total, free, allocate: {}, {}, {}, {}", totalMemory, freeMemory, allocateMemory, logMem);
        LOG.debug("[MCB] Memory usage and limit: {}%, {}%", memoryUsage, threshold);
        return memoryUsage < threshold;
    }

    public static boolean isHealthy(long allocateMemory, Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void backOffSleep(long interval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate random interval in [interval-delta, interval+delta)
     */
    private static long randomize(long interval) {
        // Random number within range generator for JDK 7+
        return ThreadLocalRandom.current().nextLong(lowerBound(interval), upperBound(interval));
    }

    private static long lowerBound(long interval) {
        return Math.max(0, interval - delta);
    }

    private static long upperBound(long interval) {
        return interval + delta;
    }

    private static long[] milliseconds(double[] seconds) {
        return Arrays.stream(seconds).mapToLong((second) -> (long) (1000 * second)).toArray();
    }

    public static void releaseMem(Object key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void releaseTimeoutMemory() {
        long cur = System.currentTimeMillis();
        if (cur - lastTimeoutCleanTime < RELTIMEOUT) {
            return;
        }
        List<Long> bulks = new ArrayList<>();
        Predicate<Tuple<Long, Long>> isTimeout = t -> cur - t.v1() > RELTIMEOUT;
        synchronized (BackOffRetryStrategy.class) {
            memUse.values().stream().filter(isTimeout).forEach(v -> bulks.add(v.v2()));
            memUse.values().removeIf(isTimeout);
        }
        for (long v : bulks) {
            atomicMinusLowBoundZero(mem, v);
        }
        lastTimeoutCleanTime = cur;
    }

    private static void atomicMinusLowBoundZero(AtomicLong x, Long y) {
        long memRes = x.addAndGet(-y);
        if (memRes < 0) {
            x.compareAndSet(memRes, 0L);
        }
    }
}
