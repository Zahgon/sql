/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.datetime;

import com.google.common.collect.ImmutableMap;
import java.text.ParsePosition;
import java.time.Clock;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.opensearch.sql.data.model.ExprNullValue;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprTimestampValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.function.FunctionProperties;

/**
 * This class converts a SQL style DATE_FORMAT format specifier and converts it to a Java
 * SimpleDateTime format.
 */
public class DateTimeFormatterUtil {

    private static final int SUFFIX_SPECIAL_START_TH = 11;

    private static final int SUFFIX_SPECIAL_END_TH = 13;

    private static final String SUFFIX_SPECIAL_TH = "th";

    private static final String NANO_SEC_FORMAT = "'%06d'";

    private static final Map<Integer, String> SUFFIX_CONVERTER = ImmutableMap.<Integer, String>builder().put(1, "st").put(2, "nd").put(3, "rd").build();

    // The following have special cases that need handling outside of the format options provided
    // by the DateTimeFormatter class.
    interface DateTimeFormatHandler {

        String getFormat(LocalDateTime date);
    }

    public static final Map<String, DateTimeFormatHandler> DATE_HANDLERS = ImmutableMap.<String, DateTimeFormatHandler>builder().put("%a", // %a => EEE - Abbreviated weekday name (Sun..Sat)
    (date) -> "EEE").put("%b", // %b => LLL - Abbreviated month name (Jan..Dec)
    (date) -> "LLL").put("%c", // %c => MM - Month, numeric (0..12)
    (date) -> "MM").put("%d", // %d => dd - Day of the month, numeric (00..31)
    (date) -> "dd").put("%e", // %e => d - Day of the month, numeric (0..31)
    (date) -> "d").put("%H", // %H => HH - (00..23)
    (date) -> "HH").put("%h", // %h => hh - (01..12)
    (date) -> "hh").put("%I", // %I => hh - (01..12)
    (date) -> "hh").put("%i", // %i => mm - Minutes, numeric (00..59)
    (date) -> "mm").put("%j", // %j => DDD - (001..366)
    (date) -> "DDD").put("%k", // %k => H - (0..23)
    (date) -> "H").put("%l", // %l => h - (1..12)
    (date) -> "h").put("%p", // %p => a - AM or PM
    (date) -> "a").put("%M", // %M => LLLL - Month name (January..December)
    (date) -> "LLLL").put("%m", // %m => MM - Month, numeric (00..12)
    (date) -> "MM").put("%r", // %r => hh:mm:ss a - hh:mm:ss followed by AM or PM
    (date) -> "hh:mm:ss a").put("%S", // %S => ss - Seconds (00..59)
    (date) -> "ss").put("%s", // %s => ss - Seconds (00..59)
    (date) -> "ss").put("%T", // %T => HH:mm:ss
    (date) -> "HH:mm:ss").put("%W", // %W => EEEE - Weekday name (Sunday..Saturday)
    (date) -> "EEEE").put("%Y", // %Y => yyyy - Year, numeric, 4 digits
    (date) -> "yyyy").put("%y", // %y => yy - Year, numeric, 2 digits
    (date) -> "yy").// The following are not directly supported by DateTimeFormatter.
    put("%D", (// %w - Day of month with English suffix
    date) -> String.format(Locale.ROOT, "'%d%s'", date.getDayOfMonth(), getSuffix(date.getDayOfMonth()))).put("%f", (// %f - Microseconds
    date) -> String.format(Locale.ROOT, NANO_SEC_FORMAT, (date.getNano() / 1000))).put("%w", (// %w - Day of week (0 indexed)
    date) -> String.format(Locale.ROOT, "'%d'", date.getDayOfWeek().getValue())).put("%U", (// %U Week where Sunday is the first day - WEEK() mode 0
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getWeekNumber(0, date.toLocalDate()))).put("%u", (// %u Week where Monday is the first day - WEEK() mode 1
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getWeekNumber(1, date.toLocalDate()))).put("%V", (// %V Week where Sunday is the first day - WEEK() mode 2 used with %X
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getWeekNumber(2, date.toLocalDate()))).put("%v", (// %v Week where Monday is the first day - WEEK() mode 3 used with %x
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getWeekNumber(3, date.toLocalDate()))).put("%X", (// %X Year for week where Sunday is the first day, 4 digits used with %V
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getYearNumber(2, date.toLocalDate()))).put("%x", (// %x Year for week where Monday is the first day, 4 digits used with %v
    date) -> String.format(Locale.ROOT, "'%d'", CalendarLookup.getYearNumber(3, date.toLocalDate()))).build();

    // Handlers for the time_format function.
    // Some format specifiers return 0 or null to align with MySQL.
    // https://dev.mysql.com/doc/refman/8.0/en/date-and-time-functions.html#function_time-format
    private static final Map<String, DateTimeFormatHandler> TIME_HANDLERS = ImmutableMap.<String, DateTimeFormatHandler>builder().put("%a", (date) -> null).put("%b", (date) -> null).put("%c", (date) -> "0").put("%d", (date) -> "00").put("%e", (date) -> "0").put("%H", // %H => HH - (00..23)
    (date) -> "HH").put("%h", // %h => hh - (01..12)
    (date) -> "hh").put("%I", // %I => hh - (01..12)
    (date) -> "hh").put("%i", // %i => mm - Minutes, numeric (00..59)
    (date) -> "mm").put("%j", (date) -> null).put("%k", // %k => H - (0..23)
    (date) -> "H").put("%l", // %l => h - (1..12)
    (date) -> "h").put("%p", // %p => a - AM or PM
    (date) -> "a").put("%M", (date) -> null).put("%m", (date) -> "00").put("%r", // %r => hh:mm:ss a - hh:mm:ss followed by AM or PM
    (date) -> "hh:mm:ss a").put("%S", // %S => ss - Seconds (00..59)
    (date) -> "ss").put("%s", // %s => ss - Seconds (00..59)
    (date) -> "ss").put("%T", // %T => HH:mm:ss
    (date) -> "HH:mm:ss").put("%W", (date) -> null).put("%Y", (date) -> "0000").put("%y", (date) -> "00").put("%D", (date) -> null).// %f - Microseconds
    put("%f", (date) -> String.format(Locale.ROOT, NANO_SEC_FORMAT, (date.getNano() / 1000))).put("%w", (date) -> null).put("%U", (date) -> null).put("%u", (date) -> null).put("%V", (date) -> null).put("%v", (date) -> null).put("%X", (date) -> null).put("%x", (date) -> null).build();

    private static final Map<String, String> STR_TO_DATE_FORMATS = ImmutableMap.<String, String>builder().put("%a", // %a => EEE - Abbreviated weekday name (Sun..Sat)
    "EEE").put("%b", // %b => LLL - Abbreviated month name (Jan..Dec)
    "LLL").put("%c", // %c => MM - Month, numeric (0..12)
    "M").put("%d", // %d => dd - Day of the month, numeric (00..31)
    "d").put("%e", // %e => d - Day of the month, numeric (0..31)
    "d").put("%H", // %H => HH - (00..23)
    "H").put("%h", // %h => hh - (01..12)
    "H").put("%I", // %I => hh - (01..12)
    "h").put("%i", // %i => mm - Minutes, numeric (00..59)
    "m").put("%j", // %j => DDD - (001..366)
    "DDD").put("%k", // %k => H - (0..23)
    "H").put("%l", // %l => h - (1..12)
    "h").put("%p", // %p => a - AM or PM
    "a").put("%M", // %M => LLLL - Month name (January..December)
    "LLLL").put("%m", // %m => MM - Month, numeric (00..12)
    "M").put("%r", // %r => hh:mm:ss a - hh:mm:ss followed by AM or PM
    "hh:mm:ss a").put("%S", // %S => ss - Seconds (00..59)
    "s").put("%s", // %s => ss - Seconds (00..59)
    "s").put("%T", // %T => HH:mm:ss
    "HH:mm:ss").put("%W", // %W => EEEE - Weekday name (Sunday..Saturday)
    "EEEE").put("%Y", // %Y => yyyy - Year, numeric, 4 digits
    "u").put("%y", // %y => yy - Year, numeric, 2 digits
    "uu").put("%f", // %f => n - Nanoseconds
    "n").// The following have been implemented but cannot be aligned with
    // MySQL due to the limitations of the DatetimeFormatter
    put("%D", // %w - Day of month with English suffix
    "d").put("%w", // %w - Day of week (0 indexed)
    "e").put("%U", // %U Week where Sunday is the first day - WEEK() mode 0
    "w").put("%u", // %u Week where Monday is the first day - WEEK() mode 1
    "w").put("%V", // %V Week where Sunday is the first day - WEEK() mode 2
    "w").put("%v", // %v Week where Monday is the first day - WEEK() mode 3
    "w").put("%X", // %X Year for week where Sunday is the first day
    "u").put("%x", // %x Year for week where Monday is the first day
    "u").build();

    private static final Pattern pattern = Pattern.compile("%.");

    private static final Pattern CHARACTERS_WITH_NO_MOD_LITERAL_BEHIND_PATTERN = Pattern.compile("(?<!%)[a-zA-Z&&[^aydmshiHIMYDSEL]]+");

    private static final String MOD_LITERAL = "%";

    private DateTimeFormatterUtil() {
    }

    static StringBuffer getCleanFormat(ExprValue formatExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Cleans the given format string by wrapping characters that are not preceded by a '%' and are
     * not part of the allowed date/time format specifiers in single quotes. This ensures that these
     * characters are treated as literals in the date/time format.
     *
     * @param formatStr the format string to be cleaned
     * @return a StringBuffer containing the cleaned format string
     */
    public static StringBuffer getCleanFormat(String formatStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Helper function to format a DATETIME according to a provided handler and matcher.
     *
     * @param formatExpr ExprValue containing the format expression
     * @param handler Map of character patterns to their associated datetime format
     * @param datetime The datetime argument being formatted
     * @return A formatted string expression
     */
    public static ExprValue getFormattedString(ExprValue formatExpr, Map<String, DateTimeFormatHandler> handler, LocalDateTime datetime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Format the datetime using the date format String.
     *
     * @param datetime the datetime to be formated
     * @param formatStr the format of String type.
     * @return Date formatted using format and returned as a String.
     */
    public static String getFormattedDatetime(LocalDateTime datetime, String formatStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Format the date using the date format String.
     *
     * @param dateExpr the date ExprValue of Date/Timestamp/String type.
     * @param formatExpr the format ExprValue of String type.
     * @return Date formatted using format and returned as a String.
     */
    public static ExprValue getFormattedDate(ExprValue dateExpr, ExprValue formatExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue getFormattedDateOfToday(ExprValue formatExpr, ExprValue time, Clock current) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Format the date using the date format String.
     *
     * @param timeExpr the date ExprValue of Date/Datetime/Timestamp/String type.
     * @param formatExpr the format ExprValue of String type.
     * @return Date formatted using format and returned as a String.
     */
    public static ExprValue getFormattedTime(ExprValue timeExpr, ExprValue formatExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean canGetDate(TemporalAccessor ta) {
        return (ta.isSupported(ChronoField.YEAR) && ta.isSupported(ChronoField.MONTH_OF_YEAR) && ta.isSupported(ChronoField.DAY_OF_MONTH));
    }

    private static boolean canGetTime(TemporalAccessor ta) {
        return (ta.isSupported(ChronoField.HOUR_OF_DAY) && ta.isSupported(ChronoField.MINUTE_OF_HOUR) && ta.isSupported(ChronoField.SECOND_OF_MINUTE));
    }

    static ExprValue parseStringWithDateOrTime(FunctionProperties fp, ExprValue datetimeStringExpr, ExprValue formatExpr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns English suffix of incoming value.
     *
     * @param val Incoming value.
     * @return English suffix as String (st, nd, rd, th)
     */
    private static String getSuffix(int val) {
        // The numbers 11, 12, and 13 do not follow general suffix rules.
        if ((SUFFIX_SPECIAL_START_TH <= val) && (val <= SUFFIX_SPECIAL_END_TH)) {
            return SUFFIX_SPECIAL_TH;
        }
        return SUFFIX_CONVERTER.getOrDefault(val % 10, SUFFIX_SPECIAL_TH);
    }
}
