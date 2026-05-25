/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.grok;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * {@code GrokUtils} contain set of useful tools or methods.
 *
 * @since 0.0.6
 */
public class GrokUtils {

    /**
     * Extract Grok patter like %{FOO} to FOO, Also Grok pattern with semantic.
     */
    public static final Pattern GROK_PATTERN = Pattern.compile("%\\{" + "(?<name>" + "(?<pattern>[a-zA-Z0-9_]+)" + "(?::(?<subname>[a-zA-Z0-9_:;,\\-\\/\\s\\.']+))?" + ")" + "(?:=(?<definition>" + "(?:" + "(?:[^{}]+|\\.+)+" + ")+" + ")" + ")?" + "\\}");

    public static final Pattern NAMED_REGEX = Pattern.compile("\\(\\?<([a-zA-Z][a-zA-Z0-9]*)>");

    /**
     * getNameGroups.
     */
    public static Set<String> getNameGroups(String regex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * namedGroups.
     */
    public static Map<String, String> namedGroups(Matcher matcher, Set<String> groupNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
