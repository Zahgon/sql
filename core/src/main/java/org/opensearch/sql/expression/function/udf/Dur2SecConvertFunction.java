/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * PPL dur2sec() conversion function. Converts duration format {@code [D+]HH:MM:SS} to seconds
 */
public class Dur2SecConvertFunction extends BaseConversionUDF {

    public static final Dur2SecConvertFunction INSTANCE = new Dur2SecConvertFunction();

    // Matches [D+]HH:MM:SS — optional days prefix with + separator
    private static final Pattern DURATION_PATTERN = Pattern.compile("^(?:(\\d+)\\+)?(\\d{1,2}):(\\d{1,2}):(\\d{1,2})$");

    public Dur2SecConvertFunction() {
        super(Dur2SecConvertFunction.class);
    }

    public static Object convert(Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object applyConversion(String preprocessedValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
