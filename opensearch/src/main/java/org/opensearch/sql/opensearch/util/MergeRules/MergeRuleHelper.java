/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.util.MergeRules;

import java.util.List;
import java.util.Map;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;

public class MergeRuleHelper {

    private static final List<MergeRule> RULES = List.of(// must come last
    new DeepMergeRule(), // must come last
    new TextKeywordConflictRule(), // must come last
    new LatestRule());

    public static MergeRule selectRule(OpenSearchDataType source, OpenSearchDataType target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void merge(Map<String, OpenSearchDataType> target, Map<String, OpenSearchDataType> source) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
