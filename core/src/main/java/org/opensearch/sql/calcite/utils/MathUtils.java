/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils;

import java.math.BigDecimal;

public class MathUtils {

    public static boolean isIntegral(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isDecimal(Number n) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a long value to the least restrictive integral type based on the types of two input
     * numbers.
     *
     * <p>This is useful when performing operations like division or modulo and you want to preserve
     * the most appropriate type (e.g., int vs long).
     *
     * @param a one operand involved in the operation
     * @param b another operand involved in the operation
     * @param value the result to convert to the least restrictive integral type
     * @return the value converted to Byte, Short, Integer, or Long
     */
    public static Number coerceToWidestIntegralType(Number a, Number b, long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a double value to the least restrictive floating type based on the types of two input
     *
     * @param a one operand involved in the operation
     * @param b another operand involved in the operation
     * @param value the result to convert to the least restrictive floating type
     * @return the value converted to Float or Double
     */
    public static Number coerceToWidestFloatingType(Number a, Number b, double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
