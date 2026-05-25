/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.utils;

import com.google.common.base.Strings;
import com.google.common.primitives.Doubles;
import java.util.Locale;

/**
 * Helper class for wrapping locale-dependent methods
 * of {@link String} class in equivalent locale-independent
 * methods which always use {@link Locale#ROOT|.
 */
public class StringUtils {

    /**
     * Returns a formatted string using the specified format string and arguments, as well as the
     * {@link Locale#ROOT} locale.
     *
     * @param format format string
     * @param args arguments referenced by the format specifiers in the format string
     * @return A formatted string
     * @throws java.util.IllegalFormatException If a format string contains an illegal syntax, a
     *     format specifier that is incompatible with the given arguments, insufficient arguments
     *     given the format string, or other illegal conditions.
     * @see java.lang.String#format(Locale, String, Object...)
     */
    public static String format(final String format, Object... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts all of the characters in this {@code String} to lower case using the rules of the
     * {@link Locale#ROOT} locale. This is equivalent to calling {@link String#toLowerCase(Locale)}
     * with {@link Locale#ROOT}.
     *
     * @param input the input String
     * @return the {@code String}, converted to lowercase
     * @see java.lang.String#toLowerCase(Locale)
     */
    public static String toLower(final String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts all the characters in this {@code String} to upper case using the rules of the {@link
     * Locale#ROOT} locale. This is equivalent to calling {@link String#toUpperCase(Locale)} with
     * {@link Locale#ROOT}.
     *
     * @param input the input String
     * @return the {@code String}, converted to uppercase
     * @see java.lang.String#toUpperCase(Locale)
     */
    public static String toUpper(final String input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count how many occurrences of character in this input {@code Sequence}.
     *
     * @param input the input string
     * @param match char to be matched
     * @return number of occurrences
     */
    public static int countMatches(CharSequence input, char match) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param text string
     * @param quote
     * @return An unquoted string whose outer pair of back-ticks (if any) has been removed
     */
    public static String unquoteSingleField(String text, String quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String unquoteSingleField(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @param text
     * @return A string whose each dot-separated field has been unquoted from back-ticks (if any)
     */
    public static String unquoteFullColumn(String text, String quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String unquoteFullColumn(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isQuoted(String text, String quote) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isNumeric(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private StringUtils() {
        throw new AssertionError(getClass().getCanonicalName() + " is a utility class and must not be initialized");
    }
}
