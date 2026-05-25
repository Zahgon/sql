/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.grok;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Convert String argument to the right type.
 */
public class Converter {

    public enum Type {

        BYTE(Byte::valueOf),
        BOOLEAN(Boolean::valueOf),
        SHORT(Short::valueOf),
        INT(Integer::valueOf, "integer"),
        LONG(Long::valueOf),
        FLOAT(Float::valueOf),
        DOUBLE(Double::valueOf),
        DATETIME(new DateConverter(), "date"),
        STRING(v -> v, "text");

        public final IConverter<? extends Object> converter;

        public final List<String> aliases;

        Type(IConverter<? extends Object> converter, String... aliases) {
            this.converter = converter;
            this.aliases = Arrays.asList(aliases);
        }
    }

    private static final Pattern SPLITTER = Pattern.compile("[:;]");

    private static final Map<String, Type> TYPES = Arrays.stream(Type.values()).collect(Collectors.toMap(t -> t.name().toLowerCase(), t -> t));

    private static final Map<String, Type> TYPE_ALIASES = Arrays.stream(Type.values()).flatMap(type -> type.aliases.stream().map(alias -> new AbstractMap.SimpleEntry<>(alias, type))).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

    private static Type getType(String key) {
        key = key.toLowerCase();
        Type type = TYPES.getOrDefault(key, TYPE_ALIASES.get(key));
        if (type == null) {
            throw new IllegalArgumentException("Invalid data type :" + key);
        }
        return type;
    }

    /**
     * getConverters.
     */
    public static Map<String, IConverter<? extends Object>> getConverters(Collection<String> groupNames, Object... params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * getGroupTypes.
     */
    public static Map<String, Type> getGroupTypes(Collection<String> groupNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String extractKey(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean containsDelimiter(String string) {
        return string.indexOf(':') >= 0 || string.indexOf(';') >= 0;
    }

    private static String[] splitGrokPattern(String string) {
        return SPLITTER.split(string, 3);
    }

    interface IConverter<T> {

        T convert(String value);

        default IConverter<T> newConverter(String param, Object... params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class DateConverter implements IConverter<Instant> {

        private final DateTimeFormatter formatter;

        private final ZoneId timeZone;

        public DateConverter() {
            this.formatter = DateTimeFormatter.ISO_DATE_TIME;
            this.timeZone = ZoneOffset.UTC;
        }

        private DateConverter(DateTimeFormatter formatter, ZoneId timeZone) {
            this.formatter = formatter;
            this.timeZone = timeZone;
        }

        @Override
        public Instant convert(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DateConverter newConverter(String param, Object... params) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
