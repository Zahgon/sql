/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.dispatcher.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Model to store flint index options. Currently added fields which are required, and we can extend
 * this in the future.
 */
public class FlintIndexOptions {

    public static final String AUTO_REFRESH = "auto_refresh";

    public static final String INCREMENTAL_REFRESH = "incremental_refresh";

    public static final String CHECKPOINT_LOCATION = "checkpoint_location";

    public static final String WATERMARK_DELAY = "watermark_delay";

    public static final String SCHEDULER_MODE = "scheduler_mode";

    private final Map<String, String> options = new HashMap<>();

    public void setOption(String key, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getOption(String key) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean autoRefresh() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isExternalScheduler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getProvidedOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
