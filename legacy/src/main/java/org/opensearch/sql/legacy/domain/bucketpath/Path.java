/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain.bucketpath;

public class Path {

    private final String path;

    private final String separator;

    private final PathType type;

    private Path(String path, String separator, PathType type) {
        this.path = path;
        this.separator = separator;
        this.type = type;
    }

    public String getPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSeparator() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PathType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isMetricPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAggPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getAggPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path getMetricPath(String path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum PathType {

        AGG, METRIC
    }
}
