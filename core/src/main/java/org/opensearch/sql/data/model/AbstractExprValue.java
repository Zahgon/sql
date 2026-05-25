/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.model;

import org.opensearch.sql.exception.ExpressionEvaluationException;

/**
 * Abstract ExprValue.
 */
public abstract class AbstractExprValue implements ExprValue {

    /**
     * The customize compareTo logic.
     */
    @Override
    public int compareTo(ExprValue other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The customize equals logic.<br>
     * The table below list the NULL and MISSING handling logic.
     *
     * <table>
     *   <tr>
     *     <th>A</th>
     *     <th>B</th>
     *     <th>A == B</th>
     *   </tr>
     *   <tr>
     *     <td>NULL</td>
     *     <td>NULL</td>
     *     <td>TRUE</td>
     *   </tr>
     *   <tr>
     *     <td>NULL</td>
     *     <td>MISSING</td>
     *     <td>FALSE</td>
     *   </tr>
     *   <tr>
     *     <td>MISSING</td>
     *     <td>NULL</td>
     *     <td>FALSE</td>
     *   </tr>
     *   <tr>
     *     <td>MISSING</td>
     *     <td>MISSING</td>
     *     <td>TRUE</td>
     *   </tr>
     * </table>
     */
    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The expression value compare.
     */
    public abstract int compare(ExprValue other);

    /**
     * The expression value equal.
     */
    public abstract boolean equal(ExprValue other);

    @Override
    public Object valueForCalcite() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
