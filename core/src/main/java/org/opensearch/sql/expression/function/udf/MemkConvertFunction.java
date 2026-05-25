/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

/**
 * PPL memk() conversion function.
 */
public class MemkConvertFunction extends BaseConversionUDF {

    private static final MemkConvertFunction INSTANCE = new MemkConvertFunction();

    public MemkConvertFunction() {
        super(MemkConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
