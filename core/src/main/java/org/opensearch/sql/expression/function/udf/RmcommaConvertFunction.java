/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

/**
 * PPL rmcomma() conversion function.
 */
public class RmcommaConvertFunction extends BaseConversionUDF {

    private static final RmcommaConvertFunction INSTANCE = new RmcommaConvertFunction();

    public RmcommaConvertFunction() {
        super(RmcommaConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
