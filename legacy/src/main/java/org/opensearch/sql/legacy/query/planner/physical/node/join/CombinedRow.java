/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.join;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.opensearch.sql.legacy.query.planner.physical.Row;

/**
 * Combined row to store matched relation from single right row to N left rows.
 *
 * @param <T> data object underlying, ex. SearchHit
 */
public class CombinedRow<T> {

    private final Row<T> rightRow;

    private final Collection<Row<T>> leftRows;

    public CombinedRow(Row<T> rightRow, Collection<Row<T>> leftRows) {
        this.rightRow = rightRow;
        this.leftRows = leftRows;
    }

    public List<Row<T>> combine() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<Row<T>> leftMatchedRows() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
