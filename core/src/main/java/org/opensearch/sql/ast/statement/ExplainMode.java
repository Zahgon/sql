/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.statement;

import java.util.Locale;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.sql.SqlExplainLevel;

@RequiredArgsConstructor
public enum ExplainMode {

    SIMPLE("simple"), STANDARD("standard"), EXTENDED("extended"), COST("cost");

    @Getter
    private final String modeName;

    public static ExplainMode of(String mode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert to Calcite SqlExplainLevel for RelOptUtil.toString().
     */
    public SqlExplainLevel toExplainLevel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
