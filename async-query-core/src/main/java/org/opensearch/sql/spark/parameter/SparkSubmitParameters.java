/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.parameter;

import static org.opensearch.sql.spark.data.constants.SparkConstants.DEFAULT_CLASS_NAME;
import java.util.LinkedHashMap;
import java.util.Map;
import lombok.Setter;

/**
 * Define Spark Submit Parameters.
 */
public class SparkSubmitParameters {

    public static final String SPACE = " ";

    public static final String EQUALS = "=";

    @Setter
    private String className = DEFAULT_CLASS_NAME;

    private final Map<String, String> config = new LinkedHashMap<>();

    /**
     * Extra parameters to append finally
     */
    @Setter
    private String extraParameters;

    public void setConfigItem(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void deleteConfigItem(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getConfigItem(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
