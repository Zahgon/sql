/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * PPL mstime() conversion function. Converts {@code [MM:]SS.SSS} format to seconds The minutes
 * portion is optional.
 */
public class MsTimeConvertFunction extends BaseConversionUDF {

    public static final MsTimeConvertFunction INSTANCE = new MsTimeConvertFunction();

    // Matches optional MM: prefix, required SS, optional .SSS
    private static final Pattern MSTIME_PATTERN = Pattern.compile("^(?:(\\d{1,2}):)?(\\d{1,2})(?:\\.(\\d{1,3}))?$");

    public MsTimeConvertFunction() {
        super(MsTimeConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
