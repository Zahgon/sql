/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.data.utils;

import java.util.Comparator;

/**
 * Comparator for mixed-type values.
 */
public class MixedTypeComparator implements Comparator<Object> {

    public static final MixedTypeComparator INSTANCE = new MixedTypeComparator();

    private MixedTypeComparator() {
    }

    @Override
    public int compare(Object a, Object b) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isNumeric(Object obj) {
        return obj instanceof Number;
    }
}
