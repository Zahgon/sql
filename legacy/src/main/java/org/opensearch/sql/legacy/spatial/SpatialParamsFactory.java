/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.spatial;

import com.alibaba.druid.sql.ast.SQLExpr;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
 * Created by Eliran on 1/8/2015.
 */
public class SpatialParamsFactory {

    public static final Set<String> allowedMethods;

    static {
        allowedMethods = new HashSet<>();
        allowedMethods.add("GEO_INTERSECTS");
        allowedMethods.add("GEO_BOUNDING_BOX");
        allowedMethods.add("GEO_DISTANCE");
        allowedMethods.add("GEO_DISTANCE_RANGE");
        allowedMethods.add("GEO_POLYGON");
        allowedMethods.add("GEO_CELL");
    }

    public static boolean isAllowedMethod(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object generateSpatialParamsObject(String methodName, List<SQLExpr> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
