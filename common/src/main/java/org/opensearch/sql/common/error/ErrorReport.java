/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.error;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lombok.Getter;

/**
 * Error report that wraps exceptions and accumulates contextual information as errors bubble up
 * through system layers.
 *
 * <p>Inspired by Rust's anyhow/eyre libraries, this class allows each layer to add context without
 * modifying the original exception message.
 *
 * <p>Example usage:
 *
 * <pre>
 * try {
 *   resolveField(fieldName);
 * } catch (IllegalArgumentException e) {
 *   throw ErrorReport.wrap(e)
 *     .code(ErrorCode.FIELD_NOT_FOUND)
 *     .stage(QueryProcessingStage.ANALYZING)
 *     .location("while resolving fields in the index mapping")
 *     .suggestion("Did you mean: '" + suggestedField + "'?")
 *     .context("index_pattern", indexPattern)
 *     .context("position", cursorPosition)
 *     .build();
 * }
 * </pre>
 */
public class ErrorReport extends RuntimeException {

    @Getter
    private final Exception cause;

    @Getter
    private final ErrorCode code;

    @Getter
    private final QueryProcessingStage stage;

    private final List<String> locationChain;

    private final Map<String, Object> context;

    @Getter
    private final String suggestion;

    @Getter
    private final String details;

    private ErrorReport(Builder builder) {
        super(builder.cause.getMessage(), builder.cause);
        this.cause = builder.cause;
        this.code = builder.code;
        this.stage = builder.stage;
        this.locationChain = new ArrayList<>(builder.locationChain);
        this.context = new LinkedHashMap<>(builder.context);
        this.suggestion = builder.suggestion;
        this.details = builder.details;
    }

    /**
     * Wraps an exception with an error report builder. If the exception is already an ErrorReport,
     * returns a builder initialized with the existing report's data.
     *
     * @param cause The underlying exception
     * @return A builder for constructing the error report
     */
    public static Builder wrap(Exception cause) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getLocationChain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the original exception type name.
     */
    public String getExceptionType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Format as a detailed message with all context information. This is suitable for logging or
     * detailed error displays.
     */
    public String toDetailedMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert to JSON-compatible map structure for REST API responses.
     *
     * @return Map containing error information in structured format
     */
    public Map<String, Object> toJsonMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for constructing error reports with contextual information.
     */
    public static class Builder {

        private final Exception cause;

        private ErrorCode code = ErrorCode.UNKNOWN;

        private QueryProcessingStage stage = null;

        private final List<String> locationChain = new ArrayList<>();

        private final Map<String, Object> context = new LinkedHashMap<>();

        private String suggestion = null;

        private String details = null;

        private Builder(Exception cause) {
            this.cause = cause;
            // Default details to the original exception message
            this.details = cause.getLocalizedMessage() != null ? cause.getLocalizedMessage() : cause.getMessage();
        }

        /**
         * Set the machine-readable error code.
         */
        public Builder code(ErrorCode code) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set the query processing stage where the error occurred.
         */
        public Builder stage(QueryProcessingStage stage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Add a location to the chain describing where the error occurred. Locations are added in order
         * from innermost to outermost layer.
         *
         * @param location Description like "while resolving fields in index mapping"
         */
        public Builder location(String location) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Add multiple locations from an existing chain.
         *
         * @param locations List of location descriptions
         */
        private Builder addLocationChain(List<String> locations) {
            this.locationChain.addAll(locations);
            return this;
        }

        /**
         * Add structured context data (index name, query, position, etc).
         *
         * @param key Context key
         * @param value Context value (will be converted to string for serialization)
         */
        public Builder context(String key, Object value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Add multiple context entries from an existing map.
         *
         * @param contextMap Map of context key-value pairs
         */
        private Builder addContext(Map<String, Object> contextMap) {
            this.context.putAll(contextMap);
            return this;
        }

        /**
         * Set a suggestion for how to fix the error.
         *
         * @param suggestion User-facing suggestion like "Did you mean: 'foo'?"
         */
        public Builder suggestion(String suggestion) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Override the default details message. By default, uses the wrapped exception's message.
         *
         * @param details Custom details message
         */
        public Builder details(String details) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Build and throw the error report as an exception.
         *
         * @return The constructed error report (can be thrown)
         */
        public ErrorReport build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
