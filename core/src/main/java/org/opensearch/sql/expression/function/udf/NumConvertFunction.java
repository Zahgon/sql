/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

/**
 * PPL num() conversion function.
 */
public class NumConvertFunction extends BaseConversionUDF {

    static final NumConvertFunction INSTANCE = new NumConvertFunction();

    public NumConvertFunction() {
        super(NumConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
