/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.monitor;

/**
 * The abstract interface of ResourceMonitor. When an fault is detected, the circuit breaker is
 * open.
 */
public abstract class ResourceMonitor {

    /**
     * Is the resource healthy.
     *
     * @return true for healthy, otherwise false.
     * @throws UnsupportedOperationException if the subclass doesn't override getStatus() or
     *     isHealthyImpl()
     */
    public boolean isHealthy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get detailed resource status including context for error messages. Subclasses should override
     * this method to provide rich status information.
     *
     * @return ResourceStatus with health state and detailed context
     * @throws UnsupportedOperationException if the subclass doesn't override getStatus() or
     *     isHealthyImpl()
     */
    public ResourceStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Internal implementation for health check. Subclasses that don't override getStatus() should
     * override this instead.
     *
     * @return true for healthy, otherwise false.
     */
    protected boolean isHealthyImpl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
