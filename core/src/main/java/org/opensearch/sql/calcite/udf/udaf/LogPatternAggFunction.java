/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.udf.udaf;

import com.google.common.collect.ImmutableMap;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.opensearch.sql.calcite.udf.UserDefinedAggFunction;
import org.opensearch.sql.calcite.udf.udaf.LogPatternAggFunction.LogParserAccumulator;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.common.patterns.BrainLogParser;
import org.opensearch.sql.common.patterns.PatternUtils;
import org.opensearch.sql.common.patterns.PatternUtils.ParseResult;

public class LogPatternAggFunction implements UserDefinedAggFunction<LogParserAccumulator> {

    private int bufferLimit = 100000;

    private int maxSampleCount = 10;

    private boolean showNumberedToken = false;

    private int variableCountThreshold = BrainLogParser.DEFAULT_VARIABLE_COUNT_THRESHOLD;

    private double thresholdPercentage = BrainLogParser.DEFAULT_FREQUENCY_THRESHOLD_PERCENTAGE;

    @Override
    public LogParserAccumulator init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object result(LogParserAccumulator acc) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LogParserAccumulator add(LogParserAccumulator acc, Object... values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogParserAccumulator add(LogParserAccumulator acc, String field, int maxSampleCount, int bufferLimit, boolean showNumberedToken, BigDecimal thresholdPercentage, int variableCountThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogParserAccumulator add(LogParserAccumulator acc, String field, int maxSampleCount, int bufferLimit, boolean showNumberedToken, double thresholdPercentage, int variableCountThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogParserAccumulator add(LogParserAccumulator acc, String field, int maxSampleCount, int bufferLimit, boolean showNumberedToken, int variableCountThreshold) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogParserAccumulator add(LogParserAccumulator acc, String field, int maxSampleCount, int bufferLimit, boolean showNumberedToken, BigDecimal thresholdPercentage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public LogParserAccumulator add(LogParserAccumulator acc, String field, int maxSampleCount, int bufferLimit, boolean showNumberedToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class LogParserAccumulator implements Accumulator {

        private final List<String> logMessages;

        public Map<String, Map<String, Object>> patternGroupMap = new HashMap<>();

        public int size() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int logSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public LogParserAccumulator() {
            this.logMessages = new ArrayList<>();
        }

        public void evaluate(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void clearBuffer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void partialMerge(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Object value(Object... argList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
