/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.utils;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;

public interface Utils {

    static <I> List<Pair<I, Integer>> zipWithIndex(List<I> input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Resolve the nested path from the field name.
     *
     * @param path the field name
     * @param fieldTypes the field types
     * @return the nested path if exists, otherwise null
     */
    @Nullable
    static String resolveNestedPath(String path, Map<String, ExprType> fieldTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
