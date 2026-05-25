/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.api.spec.search;

import java.util.List;
import org.apache.calcite.sql.SqlNode;
import org.apache.calcite.sql.SqlOperatorTable;
import org.apache.calcite.sql.util.SqlVisitor;
import org.opensearch.sql.api.spec.LanguageSpec;
import org.opensearch.sql.api.spec.UnifiedFunctionSpec;

/**
 * Search Extension: relevance functions and named argument rewriting.
 */
public class SearchExtension implements LanguageSpec.LanguageExtension {

    @Override
    public SqlOperatorTable operators() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<SqlVisitor<SqlNode>> postParseRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
