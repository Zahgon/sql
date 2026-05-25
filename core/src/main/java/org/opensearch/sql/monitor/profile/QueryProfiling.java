/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.monitor.profile;

import java.util.Objects;
import java.util.function.Supplier;

/**
 * Thread-local holder for query profiling contexts.
 *
 * <p>Callers can enable or disable profiling per-thread via {@link #activate(boolean)} and obtain
 * the active context with {@link #current()}.
 */
public final class QueryProfiling {

    private static final ThreadLocal<ProfileContext> CURRENT = new ThreadLocal<>();

    private QueryProfiling() {
    }

    /**
     * @return the profiling context bound to this thread, or a no-op context if not activated.
     */
    public static ProfileContext current() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create noop profiling for the current thread.
     *
     * @return newly activated profiling context
     */
    public static ProfileContext noop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Activate profiling for the current thread.
     *
     * @param profilingEnabled whether profiling should be enabled
     * @return newly activated profiling context
     */
    public static ProfileContext activate(boolean profilingEnabled) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Clear any profiling context bound to the current thread.
     */
    public static void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Run a supplier with the provided profiling context bound to the current thread.
     *
     * @param action supplier to execute
     * @return supplier result
     */
    public static <T> T withCurrentContext(ProfileContext ctx, Supplier<T> action) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
