/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.executor.format;

import static org.opensearch.sql.legacy.executor.format.DateFieldFormatter.FORMAT_JDBC;
import com.google.common.annotations.VisibleForTesting;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.opensearch.sql.legacy.expression.domain.BindingTuple;
import org.opensearch.sql.legacy.expression.model.ExprValue;
import org.opensearch.sql.legacy.query.planner.core.ColumnNode;

/**
 * The definition of BindingTuple ResultSet.
 */
public class BindingTupleResultSet extends ResultSet {

    public BindingTupleResultSet(List<ColumnNode> columnNodes, List<BindingTuple> bindingTuples) {
        this.schema = buildSchema(columnNodes);
        this.dataRows = buildDataRows(columnNodes, bindingTuples);
    }

    @VisibleForTesting
    public static Schema buildSchema(List<ColumnNode> columnNodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    public static DataRows buildDataRows(List<ColumnNode> columnNodes, List<BindingTuple> bindingTuples) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
