/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.data.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.common.collect.Iterators;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.OpenSearchParseException;
import org.opensearch.common.Numbers;
import org.opensearch.common.geo.GeoPoint;
import org.opensearch.common.geo.GeoUtils;
import org.opensearch.common.xcontent.json.JsonXContent;
import org.opensearch.core.xcontent.DeprecationHandler;
import org.opensearch.core.xcontent.NamedXContentRegistry;
import org.opensearch.core.xcontent.XContentParser;

/**
 * The Implementation of Content to represent {@link JsonNode}.
 */
@RequiredArgsConstructor
public class OpenSearchJsonContent implements Content {

    private static final Logger LOG = LogManager.getLogger();

    private final JsonNode value;

    @Override
    public Integer intValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Long longValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Short shortValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Byte byteValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Float floatValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Double doubleValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String stringValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Boolean booleanValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<Map.Entry<String, Content>> map() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Iterator<? extends Content> array() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isShort() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isByte() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isInt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isLong() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isFloat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDouble() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isBoolean() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Object objectValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Pair<Double, Double> geoValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Getter for value. If value is array the whole array is returned.
     */
    private JsonNode value() {
        return value;
    }

    /**
     * Parse long value from JsonNode.
     */
    private long parseLongValue(JsonNode node) {
        if (node.isNumber()) {
            return node.longValue();
        } else if (node.isTextual()) {
            if (node.textValue().isEmpty()) {
                return 0L;
            }
            return Numbers.toLong(node.textValue(), true);
        } else {
            if (LOG.isDebugEnabled()) {
                LOG.debug("node '{}' must be a number", node);
            }
            throw new OpenSearchParseException(String.format("node must be a number, found %s", node.getNodeType()));
        }
    }

    /**
     * Parse double value from JsonNode.
     */
    private double parseDoubleValue(JsonNode node) {
        if (node.isNumber()) {
            return node.doubleValue();
        } else if (node.isTextual()) {
            if (node.textValue().isEmpty()) {
                return 0.0;
            }
            return Double.parseDouble(node.textValue());
        } else {
            if (LOG.isDebugEnabled()) {
                LOG.debug("node '{}' must be a number", node);
            }
            throw new OpenSearchParseException(String.format("node must be a number, found %s", node.getNodeType()));
        }
    }

    /**
     * Parse boolean value from JsonNode.
     */
    private boolean parseBooleanValue(JsonNode node) {
        if (node.isBoolean()) {
            return node.booleanValue();
        } else if (node.isTextual()) {
            return Boolean.parseBoolean(node.textValue());
        } else if (node.isNumber()) {
            return node.intValue() != 0;
        } else {
            if (LOG.isDebugEnabled()) {
                LOG.debug("node '{}' must be a boolean", node);
            }
            throw new OpenSearchParseException(String.format("node must be a boolean, found %s", node.getNodeType()));
        }
    }
}
