/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.utils;

import com.google.common.base.Strings;
import java.util.IllegalFormatException;
import java.util.Locale;

public class StringUtils {

    /**
     * Unquote Identifier which has " or ' as mark. Strings quoted by ' or " with two of these quotes
     * appearing next to each other in the quote acts as an escape<br>
     * Example: 'Test''s' will result in 'Test's', similar with those single quotes being replaced
     * with double quote. Supports escaping quotes (single/double) and escape characters using the `\`
     * characters.
     *
     * @param text string
     * @return An unquoted string whose outer pair of (single/double) quotes have been removed
     */
    public static String unquoteText(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unquote Identifier which has ` as mark.
     *
     * @param identifier identifier that possibly enclosed by double quotes or back ticks
     * @return An unquoted string whose outer pair of (double/back-tick) quotes have been removed
     */
    public static String unquoteIdentifier(String identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a formatted string using the specified format string and arguments, as well as the
     * {@link Locale#ROOT} locale.
     *
     * @param format format string
     * @param args arguments referenced by the format specifiers in the format string
     * @return A formatted string
     * @throws IllegalFormatException If a format string contains an illegal syntax, a format
     *     specifier that is incompatible with the given arguments, insufficient arguments given the
     *     format string, or other illegal conditions.
     * @see java.lang.String#format(Locale, String, Object...)
     */
    public static String format(final String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isQuoted(String text, String mark) {
        return !Strings.isNullOrEmpty(text) && text.startsWith(mark) && text.endsWith(mark);
    }
}
