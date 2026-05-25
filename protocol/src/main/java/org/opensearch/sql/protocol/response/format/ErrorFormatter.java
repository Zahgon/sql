/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.protocol.response.format;

import com.google.gson.Gson;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.utils.SerializeUtils;

@UtilityClass
public class ErrorFormatter {

    private static final Gson PRETTY_PRINT_GSON = SerializeUtils.getGsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

    private static final Gson GSON = SerializeUtils.getGsonBuilder().disableHtmlEscaping().create();

    /**
     * Util method to format {@link Throwable} response to JSON string in compact printing.
     */
    public static String compactFormat(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Util method to format {@link Throwable} response to JSON string in pretty printing.
     */
    public static String prettyFormat(Throwable t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String compactJsonify(Object jsonObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String prettyJsonify(Object jsonObject) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequiredArgsConstructor
    @Getter
    public static class JsonError {

        private final String type;

        private final String reason;
    }
}
