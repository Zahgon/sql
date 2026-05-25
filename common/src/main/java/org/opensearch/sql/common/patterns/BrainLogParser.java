/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.patterns;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalLong;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import lombok.Getter;

/**
 * Log parser Brain algorithm implementation. See: https://ieeexplore.ieee.org/document/10109145
 */
public class BrainLogParser {

    private static final String VARIABLE_DENOTER = "<*>";

    public static final Map<Pattern, String> DEFAULT_FILTER_PATTERN_VARIABLE_MAP = new LinkedHashMap<>();

    static {
        // IP
        DEFAULT_FILTER_PATTERN_VARIABLE_MAP.put(Pattern.compile("(/|)([0-9]+\\.){3}[0-9]+(:[0-9]+|)(:|)"), "<*IP*>");
        // Simple ISO date and time
        DEFAULT_FILTER_PATTERN_VARIABLE_MAP.put(Pattern.compile("(\\d{4}-\\d{2}-\\d{2})[T" + " ]?(\\d{2}:\\d{2}:\\d{2})(\\.\\d{3})?(Z|([+-]\\d{2}:?\\d{2}))?"), "<*DATETIME*>");
        // UUID
        DEFAULT_FILTER_PATTERN_VARIABLE_MAP.put(Pattern.compile("\\b[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}\\b"), "<*UUID*>");
        // Hex Decimal, letters followed by digits, float numbers
        DEFAULT_FILTER_PATTERN_VARIABLE_MAP.put(Pattern.compile("((0x|0X)[0-9a-fA-F]+)|[a-zA-Z]+\\d+|([+-]?(?!\\d{3}$)\\d{4,}(\\.\\d*)?|\\.\\d+)"), VARIABLE_DENOTER);
        // generic number surrounded by non-alphanumeric
        DEFAULT_FILTER_PATTERN_VARIABLE_MAP.put(Pattern.compile("(?<=[^A-Za-z0-9 ])(-?\\+?\\d+)(?=[^A-Za-z0-9])"), VARIABLE_DENOTER);
    }

    public static final List<String> DEFAULT_DELIMITERS = List.of(",", "+");

    // counting frequency will be grouped by composite of position and token string
    private static final String POSITIONED_TOKEN_KEY_FORMAT = "%d-%s";

    // Token set will be grouped by composite of tokens length per log message, word combination
    // candidate and token position.
    private static final String GROUP_TOKEN_SET_KEY_FORMAT = "%d-%s-%d";

    // By default, algorithm treats more than 2 different tokens in the group per position as variable
    // token
    public static final int DEFAULT_VARIABLE_COUNT_THRESHOLD = 5;

    /*
   * By default, algorithm treats the longest word combinations as the group root, no matter what its frequency is.
   * Otherwise, the longest word combination will be selected when frequency >= highest frequency of log * threshold percentage
   */
    public static final float DEFAULT_FREQUENCY_THRESHOLD_PERCENTAGE = 0.3f;

    /**
     * -- GETTER -- Get token histogram
     *
     * @return map of token per position key and its frequency
     */
    @Getter
    private final Map<String, Long> tokenFreqMap;

    /**
     * -- GETTER -- Get group per length per position to its token set map
     *
     * @return map of pattern group per length per position key and its token set
     */
    @Getter
    private final Map<String, Set<String>> groupTokenSetMap;

    /**
     * -- GETTER -- Get logId to its group candidate map
     *
     * @return map of logId and group candidate
     */
    @Getter
    private final Map<String, String> logIdGroupCandidateMap;

    @Getter
    private int variableCountThreshold;

    @Getter
    private float thresholdPercentage;

    private final Map<Pattern, String> filterPatternVariableMap;

    private final List<String> delimiters;

    /**
     * Creates new Brain log parser with default parameters
     */
    public BrainLogParser() {
        this(DEFAULT_VARIABLE_COUNT_THRESHOLD, DEFAULT_FREQUENCY_THRESHOLD_PERCENTAGE, DEFAULT_FILTER_PATTERN_VARIABLE_MAP, DEFAULT_DELIMITERS);
    }

    /**
     * Creates new Brain log parser with overridden variableCountThreshold and thresholdPercentage
     *
     * @param variableCountThreshold the threshold to decide whether low frequency token is variable
     * @param thresholdPercentage the threshold percentage to decide which frequency is representative
     *     frequency per log message
     */
    public BrainLogParser(int variableCountThreshold, float thresholdPercentage) {
        this(variableCountThreshold, thresholdPercentage, DEFAULT_FILTER_PATTERN_VARIABLE_MAP, DEFAULT_DELIMITERS);
    }

    /**
     * Creates new Brain log parser with overridden filter patterns and delimiters
     *
     * @param filterPatternVariableMap a map of regex patterns to variable denoter, with which the
     *     matched pattern will be replaced, recommend to use LinkedHashMap to make sure patterns in
     *     order
     * @param delimiters a list of delimiters to be replaced with empty string after regex replacement
     */
    public BrainLogParser(Map<Pattern, String> filterPatternVariableMap, List<String> delimiters) {
        this(DEFAULT_VARIABLE_COUNT_THRESHOLD, DEFAULT_FREQUENCY_THRESHOLD_PERCENTAGE, filterPatternVariableMap, delimiters);
    }

    /**
     * Creates new Brain log parser with overridden variableCountThreshold and thresholdPercentage and
     * overridden filter patterns and delimiters
     *
     * @param variableCountThreshold the threshold to decide whether low frequency token is variable
     * @param thresholdPercentage the threshold percentage to decide which frequency is representative
     *     frequency per log message
     * @param filterPatternVariableMap a map of regex patterns to variable denoter, with which the
     *     matched pattern will be replaced, recommend to use LinkedHashMap to make sure patterns in
     *     order
     * @param delimiters a list of delimiters to be replaced with empty string after regex replacement
     */
    public BrainLogParser(int variableCountThreshold, float thresholdPercentage, Map<Pattern, String> filterPatternVariableMap, List<String> delimiters) {
        if (thresholdPercentage < 0.0f || thresholdPercentage > 1.0f) {
            throw new IllegalArgumentException("Threshold percentage must be between 0.0 and 1.0");
        }
        this.tokenFreqMap = new HashMap<>();
        this.groupTokenSetMap = new HashMap<>();
        this.logIdGroupCandidateMap = new HashMap<>();
        this.variableCountThreshold = variableCountThreshold;
        this.thresholdPercentage = thresholdPercentage;
        this.filterPatternVariableMap = filterPatternVariableMap;
        this.delimiters = delimiters;
    }

    /**
     * Preprocess single line of log message with logId
     *
     * @param logMessage log message body per log
     * @param logId logId of the log
     * @return list of tokens by splitting preprocessed log message
     */
    public List<String> preprocess(String logMessage, String logId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> preprocess(String logMessage, Map<Pattern, String> filterPatternVariableMap, List<String> delimiters) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Count token frequency per position/index in the token list
     *
     * @param tokens list of tokens from preprocessed log message
     */
    public void processTokenHistogram(List<String> tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Preprocess all lines of log messages with logId list. Empty logId list is allowed as the index
     * within the list will be logId by default
     *
     * @param logMessages list of log messages
     * @return list of token lists
     */
    public List<List<String>> preprocessAllLogs(List<String> logMessages) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The second process step to calculate initial groups of tokens based on previous token
     * histogram. The group will be represented by the representative word combination of the log
     * message. The word combination usually selects the longest word combination with the same
     * frequency that should be above designed threshold.
     *
     * <p>Within initial group, new group level token set per position is counted for final log
     * pattern calculation
     *
     * @param preprocessedLogs preprocessed list of log messages
     */
    void calculateGroupTokenFreq(List<List<String>> preprocessedLogs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse single line of log pattern after preprocess - processTokenHistogram -
     * calculateGroupTokenFreq
     *
     * @param tokens list of tokens for a specific log message
     * @return parsed log pattern that is a list of string
     */
    public List<String> parseLogPattern(List<String> tokens) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> parseLogPattern(List<String> tokens, Map<String, Long> tokenFreqMap, Map<String, Set<String>> groupTokenSetMap, Map<String, String> logIdGroupCandidateMap, int variableCountThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse all lines of log messages to generate the log pattern map.
     *
     * @param logMessages all lines of log messages
     * @return log pattern map with log pattern string as key, grouped logIds as value
     */
    public Map<String, Map<String, Object>> parseAllLogPatterns(List<String> logMessages, int maxSampleCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static String collapseContinuousWildcards(String part) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<Long, Integer> getWordOccurrences(List<String> tokens) {
        Map<Long, Integer> occurrences = new HashMap<>();
        for (int i = 0; i < tokens.size() - 1; i++) {
            String tokenKey = String.format(Locale.ROOT, POSITIONED_TOKEN_KEY_FORMAT, i, tokens.get(i));
            Long tokenFreq = tokenFreqMap.get(tokenKey);
            occurrences.compute(tokenFreq, (k, v) -> v == null ? 1 : v + 1);
        }
        return occurrences;
    }

    private WordCombination findCandidate(List<WordCombination> sortedWordCombinations) {
        if (sortedWordCombinations.isEmpty()) {
            throw new IllegalArgumentException("Sorted word combinations must be non empty");
        }
        OptionalLong maxFreqOptional = sortedWordCombinations.stream().mapToLong(WordCombination::wordFreq).max();
        long maxFreq = maxFreqOptional.getAsLong();
        float threshold = maxFreq * this.thresholdPercentage;
        for (WordCombination wordCombination : sortedWordCombinations) {
            if (wordCombination.wordFreq() > threshold) {
                return wordCombination;
            }
        }
        return sortedWordCombinations.get(0);
    }

    private void updateGroupTokenFreqMap(List<String> tokens, String groupCandidateStr) {
        int tokensLen = tokens.size() - 1;
        for (int i = 0; i < tokensLen; i++) {
            String groupTokenFreqKey = String.format(Locale.ROOT, GROUP_TOKEN_SET_KEY_FORMAT, tokensLen, groupCandidateStr, i);
            this.groupTokenSetMap.computeIfAbsent(groupTokenFreqKey, k -> new HashSet<>()).add(tokens.get(i));
        }
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final class WordCombination implements Comparable<WordCombination> {

        private final Long wordFreq;

        private final Integer sameFreqCount;

        public WordCombination(Long wordFreq, Integer sameFreqCount) {
            this.wordFreq = wordFreq;
            this.sameFreqCount = sameFreqCount;
        }

        public Long wordFreq() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Integer sameFreqCount() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int compareTo(WordCombination other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean equals(Object obj) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
