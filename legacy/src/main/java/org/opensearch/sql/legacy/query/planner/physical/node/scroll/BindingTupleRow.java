/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.scroll;

import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.query.planner.physical.Row;

@RequiredArgsConstructor
public class BindingTupleRow implements Row<BindingTuple> {

    private final BindingTuple bindingTuple;

    @Override
    public RowKey key(String[] colNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Row<BindingTuple> combine(Row<BindingTuple> otherRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void retain(Map<String, String> colNameAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public BindingTuple data() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
