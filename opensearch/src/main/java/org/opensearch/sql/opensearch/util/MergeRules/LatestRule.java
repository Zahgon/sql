/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.util.MergeRules;

import java.util.Map;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;

/**
 * The rule always keep the latest one.
 */
public class LatestRule implements MergeRule {

    @Override
    public boolean isMatch(OpenSearchDataType source, OpenSearchDataType target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void mergeInto(String key, OpenSearchDataType source, Map<String, OpenSearchDataType> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
