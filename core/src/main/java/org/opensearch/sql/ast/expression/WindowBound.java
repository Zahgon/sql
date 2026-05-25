/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import lombok.Getter;

public abstract class WindowBound {

    private WindowBound() {
    }

    @Getter
    public static class OffSetWindowBound extends WindowBound {

        private final long offset;

        private final boolean isPreceding;

        OffSetWindowBound(long offset, boolean isPreceding) {
            this.offset = offset;
            this.isPreceding = isPreceding;
        }

        public boolean isPreceding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class CurrentRowWindowBound extends WindowBound {

        CurrentRowWindowBound() {
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class UnboundedWindowBound extends WindowBound {

        private final boolean isPreceding;

        UnboundedWindowBound(boolean isPreceding) {
            this.isPreceding = isPreceding;
        }

        public boolean isPreceding() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object o) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
