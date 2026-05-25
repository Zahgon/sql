/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.data.value;

import java.util.Objects;
import lombok.Data;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Point;
import org.opensearch.sql.data.model.AbstractExprValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.data.type.OpenSearchGeoPointType;
import org.opensearch.sql.opensearch.data.utils.GeometryUtils;

/**
 * OpenSearch GeoPointValue.<br>
 * Todo, add this to avoid the unknown value type exception, the implementation will be changed.
 */
public class OpenSearchExprGeoPointValue extends AbstractExprValue {

    private final GeoPoint geoPoint;

    public OpenSearchExprGeoPointValue(Double lat, Double lon) {
        this.geoPoint = new GeoPoint(lat, lon);
    }

    @Override
    public Object value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Point valueForCalcite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compare(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equal(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    public static class GeoPoint {

        private final Double lat;

        private final Double lon;
    }
}
