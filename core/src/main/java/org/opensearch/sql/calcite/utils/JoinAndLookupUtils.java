/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.calcite.rel.core.JoinRelType;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.util.Pair;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Lookup;
import org.opensearch.sql.calcite.CalcitePlanContext;

public interface JoinAndLookupUtils {

    static JoinRelType translateJoinType(Join.JoinType joinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /* ------For Lookup------ */
    /**
     * Construct a duplicated field map: Key comes from providedFieldNames -> Value comes from
     * sourceFieldsNames. A provided field is detected to be duplicated if it has the same name with a
     * source field after alias mapping.
     */
    static Map<String, String> findDuplicatedFields(Lookup node, List<String> sourceFieldsNames, List<String> providedFieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For lookup table, if the output fields are specified, try to add a project list for it. Note,
     * join will fail if the mapping fields are excluded.
     */
    static void addProjectionIfNecessary(Lookup node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void addJoinForLookUp(Lookup node, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static RexNode analyzeFieldsForLookUp(String fieldName, boolean isSourceTable, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void renameToExpectedFields(List<String> expectedProvidedFieldNames, int sourceFieldsCountLeft, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
