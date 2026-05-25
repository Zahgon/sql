/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.directquery.transport.format;

import static org.opensearch.core.xcontent.XContentParserUtils.ensureExpectedToken;
import java.util.Map;
import lombok.experimental.UtilityClass;
import org.opensearch.core.xcontent.XContentParser;
import org.opensearch.sql.directquery.rest.model.ExecuteDirectQueryRequest;
import org.opensearch.sql.prometheus.model.PrometheusOptions;
import org.opensearch.sql.prometheus.model.PrometheusQueryType;
import org.opensearch.sql.spark.rest.model.LangType;

/*
 * @opensearch.experimental
 */
@UtilityClass
public class DirectQueryRequestConverter {

    public static ExecuteDirectQueryRequest fromXContentParser(XContentParser parser) throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates and configures a PrometheusOptions object from the provided options map.
     *
     * @param options Map containing Prometheus specific options
     * @return Configured PrometheusOptions object
     */
    private static PrometheusOptions createPrometheusOptions(Map<String, Object> options) {
        PrometheusOptions prometheusOptions = new PrometheusOptions();
        if (options != null) {
            if (options.containsKey("queryType")) {
                prometheusOptions.setQueryType(PrometheusQueryType.fromString((String) options.get("queryType")));
            }
            if (options.containsKey("step")) {
                prometheusOptions.setStep((String) options.get("step"));
            }
            if (options.containsKey("time")) {
                prometheusOptions.setTime((String) options.get("time"));
            }
            if (options.containsKey("start")) {
                prometheusOptions.setStart((String) options.get("start"));
            }
            if (options.containsKey("end")) {
                prometheusOptions.setEnd((String) options.get("end"));
            }
        }
        return prometheusOptions;
    }
}
