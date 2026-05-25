/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

/**
 * PPL rmunit() conversion function.
 */
public class RmunitConvertFunction extends BaseConversionUDF {

    private static final RmunitConvertFunction INSTANCE = new RmunitConvertFunction();

    public RmunitConvertFunction() {
        super(RmunitConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
