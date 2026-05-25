/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.config;

import static org.opensearch.sql.common.setting.Settings.Key.SPARK_EXECUTION_ENGINE_CONFIG;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.opensearch.sql.common.setting.Settings;

/**
 * Load SparkExecutionEngineConfigClusterSetting from settings with privilege check.
 */
@RequiredArgsConstructor
public class SparkExecutionEngineConfigClusterSettingLoader {

    private final Settings settings;

    public Optional<SparkExecutionEngineConfigClusterSetting> load() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
