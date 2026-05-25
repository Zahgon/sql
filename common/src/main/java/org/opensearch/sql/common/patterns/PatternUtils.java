/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.patterns;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class PatternUtils {

    public static final String PATTERN = "pattern";

    public static final String PATTERN_COUNT = "pattern_count";

    public static final String SAMPLE_LOGS = "sample_logs";

    public static final String TOKENS = "tokens";

    public static final String WILDCARD_PREFIX = "<*";

    public static final Pattern WILDCARD_PATTERN = Pattern.compile("<\\*[^>]*>");

    public static final String TOKEN_PREFIX = "<token";

    public static final Pattern TOKEN_PATTERN = Pattern.compile("<token\\d+>");

    public static final List<String> VALID_BRAIN_PARAMETERS = ImmutableList.of("variable_count_threshold", "frequency_threshold_percentage");

    public static Map<String, Map<String, Object>> mergePatternGroups(Map<String, Map<String, Object>> left, Map<String, Map<String, Object>> right, int maxSampleCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void extractVariables(ParseResult parseResult, String original, Map<String, List<String>> result, String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class ParseResult {

        final List<String> parts;

        final List<Boolean> isToken;

        final List<String> tokenOrder;

        public ParseResult(List<String> parts, List<Boolean> isToken, List<String> tokenOrder) {
            this.parts = parts;
            this.isToken = isToken;
            this.tokenOrder = tokenOrder;
        }

        public String toTokenOrderString(String prefix) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /*
   *  Parse pattern string:
   *  1. Generates static parts and '<*>' like variable placeholders
   *  2. Generates new placeholder list called token orders in format <token{$order_number}>
   */
    public static ParseResult parsePattern(String pattern, Pattern compiledPattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void addToResult(Map<String, List<String>> result, String key, String value) {
        result.computeIfAbsent(key, k -> new ArrayList<>()).add(value);
    }
}
