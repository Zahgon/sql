/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.spatial;

/**
 * Created by Eliran on 1/8/2015.
 */
public class Point {

    private final double lon;

    private final double lat;

    public Point(double lon, double lat) {
        this.lon = lon;
        this.lat = lat;
    }

    public double getLon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public double getLat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
