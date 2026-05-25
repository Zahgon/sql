/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.plan;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.tools.RelBuilder;

/**
 * Wrapper for TableScan to add alias fields by creating another project with alias upon on it. This
 * allows TableScan or Table to emit alias type fields in its schema, while it still supports
 * resolving these fields used in the query.
 */
public interface AliasFieldsWrappable {

    Map<String, String> getAliasMapping();

    default RelNode wrapProjectForAliasFields(RelBuilder relBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
