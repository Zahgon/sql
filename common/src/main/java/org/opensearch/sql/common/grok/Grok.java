/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.grok;

import java.io.Serializable;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.opensearch.sql.common.grok.Converter.IConverter;

/**
 * {@code Grok} parse arbitrary text and structure it. <br>
 * {@code Grok} is simple API that allows you to easily parse logs and other files (single line).
 * With {@code Grok}, you can turn unstructured log and event data into structured data.
 *
 * @since 0.0.1
 */
public class Grok implements Serializable {

    /**
     * Named regex of the originalGrokPattern.
     */
    private final String namedRegex;

    /**
     * Map of the named regex of the originalGrokPattern with id = namedregexid and value =
     * namedregex.
     */
    private final Map<String, String> namedRegexCollection;

    /**
     * Original {@code Grok} pattern (expl: %{IP}).
     */
    private final String originalGrokPattern;

    /**
     * Pattern of the namedRegex.
     */
    private final Pattern compiledNamedRegex;

    /**
     * {@code Grok} patterns definition.
     */
    private final Map<String, String> grokPatternDefinition;

    public final Set<String> namedGroups;

    public final Map<String, Converter.Type> groupTypes;

    public final Map<String, IConverter<? extends Object>> converters;

    /**
     * only use in grok discovery.
     */
    private String savedPattern = "";

    /**
     * Grok.
     */
    public Grok(String pattern, String namedRegex, Map<String, String> namedRegexCollection, Map<String, String> patternDefinitions, ZoneId defaultTimeZone) {
        this.originalGrokPattern = pattern;
        this.namedRegex = namedRegex;
        this.compiledNamedRegex = Pattern.compile(namedRegex);
        this.namedRegexCollection = namedRegexCollection;
        this.namedGroups = GrokUtils.getNameGroups(namedRegex);
        this.groupTypes = Converter.getGroupTypes(namedRegexCollection.values());
        this.converters = Converter.getConverters(namedRegexCollection.values(), defaultTimeZone);
        this.grokPatternDefinition = patternDefinitions;
    }

    public String getSaved_pattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSaved_pattern(String savedpattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the current map of {@code Grok} pattern.
     *
     * @return Patterns (name, regular expression)
     */
    public Map<String, String> getPatterns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the named regex from the {@code Grok} pattern. <br>
     *
     * @return named regex
     */
    public String getNamedRegex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Original grok pattern used to compile to the named regex.
     *
     * @return String Original Grok pattern
     */
    public String getOriginalGrokPattern() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the named regex from the given id.
     *
     * @param id : named regex id
     * @return String of the named regex
     */
    public String getNamedRegexCollectionById(String id) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the full collection of the named regex.
     *
     * @return named RegexCollection
     */
    public Map<String, String> getNamedRegexCollection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Match the given <tt>log</tt> with the named regex. And return the json representation of the
     * matched element
     *
     * @param log : log to match
     * @return map containing matches
     */
    public Map<String, Object> capture(String log) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Match the given list of <tt>log</tt> with the named regex and return the list of json
     * representation of the matched elements.
     *
     * @param logs : list of log
     * @return list of maps containing matches
     */
    public ArrayList<Map<String, Object>> capture(List<String> logs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Match the given <tt>text</tt> with the named regex {@code Grok} will extract data from the
     * string and get an extence of {@link Match}.
     *
     * @param text : Single line of log
     * @return Grok Match
     */
    public Match match(CharSequence text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
