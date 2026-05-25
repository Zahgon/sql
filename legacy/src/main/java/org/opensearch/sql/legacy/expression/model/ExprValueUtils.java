/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.expression.model;

import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.BOOLEAN_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.COLLECTION_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.STRING_VALUE;
import static org.opensearch.sql.legacy.expression.model.ExprValue.ExprValueKind.TUPLE_VALUE;
import com.google.common.annotations.VisibleForTesting;
import java.util.List;
import java.util.Map;

/**
 * The definition of ExprValue Utils.
 */
public class ExprValueUtils {

    public static Integer getIntegerValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Double getDoubleValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Long getLongValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Float getFloatValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getStringValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<ExprValue> getCollectionValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Map<String, ExprValue> getTupleValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getBooleanValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static Number getNumberValue(ExprValue exprValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static <T> T convert(ExprValue exprValue, ExprValue.ExprValueKind toType) {
        if (exprValue.kind() == toType) {
            return (T) exprValue.value();
        } else {
            throw new IllegalStateException(String.format("invalid to get %s from expr type of %s", toType, exprValue.kind()));
        }
    }
}
