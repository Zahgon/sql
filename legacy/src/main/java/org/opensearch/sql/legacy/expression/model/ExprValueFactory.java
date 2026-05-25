/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.expression.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * The definition of {@link ExprValue} factory.
 */
public class ExprValueFactory {

    public static ExprValue booleanValue(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue integerValue(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue doubleValue(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue stringValue(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue longValue(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue tupleValue(Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue collectionValue(List<Object> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue from(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
