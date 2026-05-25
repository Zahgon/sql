/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain.hints;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.opensearch.common.xcontent.LoggingDeprecationHandler;
import org.opensearch.common.xcontent.yaml.YamlXContent;
import org.opensearch.core.xcontent.NamedXContentRegistry;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.sql.legacy.exception.SqlParseException;

/**
 * Created by Eliran on 5/9/2015.
 */
public class HintFactory {

    private static final String PREFIX = "! ";

    public static Hint getHintFromString(String hintAsString) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Parse hints for hash join in new query planning framework. Only check syntax error here and
     * leave semantics interpret work for planner.
     */
    private static Hint parseHintForQueryPlanner(String hintStr) {
        if (hintStr.contains("(") && (hintStr.startsWith("! JOIN_ALGORITHM_BLOCK_SIZE") || hintStr.startsWith("! JOIN_SCROLL_PAGE_SIZE") || hintStr.startsWith("! JOIN_CIRCUIT_BREAK_LIMIT") || hintStr.startsWith("! JOIN_BACK_OFF_RETRY_INTERVALS") || hintStr.startsWith("! JOIN_TIME_OUT"))) {
            // Note that Trie tree is needed here if many hint options
            String hintName = hintStr.substring(PREFIX.length(), hintStr.indexOf('(')).trim();
            String hintPrefix = PREFIX + hintName;
            HintType hintType = HintType.valueOf(hintName);
            Integer[] params = parseParamsAsInts(hintStr, hintPrefix);
            if (params != null && params.length > 0) {
                return new Hint(hintType, params);
            }
        } else if (hintStr.startsWith("! JOIN_ALGORITHM_USE_LEGACY")) {
            return new Hint(HintType.JOIN_ALGORITHM_USE_LEGACY, new Object[0]);
        }
        return null;
    }

    private static String getParamFromHint(String hint, String prefix) {
        if (!hint.contains("(")) {
            return null;
        }
        return hint.replace(prefix, "").replaceAll("\\s*\\(\\s*", "").replaceAll("\\s*\\,\\s*", ",").replaceAll("\\s*\\)\\s*", "");
    }

    private static String[] getParamsFromHint(String hint, String prefix) {
        String param = getParamFromHint(hint, prefix);
        return param != null ? param.split(",") : null;
    }

    private static Integer[] parseParamsAsInts(String hintAsString, String startWith) {
        String[] number = getParamsFromHint(hintAsString, startWith);
        if (number == null) {
            return new Integer[0];
        }
        // todo: check if numbers etc..
        Integer[] params = new Integer[number.length];
        for (int i = 0; i < params.length; i++) {
            params[i] = Integer.parseInt(number[i]);
        }
        return params;
    }
}
