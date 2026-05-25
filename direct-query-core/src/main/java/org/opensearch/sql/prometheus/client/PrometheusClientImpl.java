/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.opensearch.secure_sm.AccessController;
import org.opensearch.sql.prometheus.exception.PrometheusClientException;
import org.opensearch.sql.prometheus.model.MetricMetadata;

/*
 * @opensearch.experimental
 */
public class PrometheusClientImpl implements PrometheusClient {

    private static final Logger logger = LogManager.getLogger(PrometheusClientImpl.class);

    private static final ObjectMapper YAML_MAPPER = new ObjectMapper(new YAMLFactory());

    private final OkHttpClient prometheusHttpClient;

    private final OkHttpClient alertmanagerHttpClient;

    private final URI prometheusUri;

    private final URI alertmanagerUri;

    // Ruler API may be on a different host (e.g. Cortex ruler vs query-frontend) but shares
    // the same authentication as prometheusHttpClient. All supported backends (Cortex, AMP)
    // use identical credentials for both query and ruler endpoints.
    private final URI rulerUri;

    public PrometheusClientImpl(OkHttpClient prometheusHttpClient, URI prometheusUri) {
        this(prometheusHttpClient, prometheusUri, prometheusHttpClient, URI.create(prometheusUri.toString().replaceAll("/$", "") + "/alertmanager"), prometheusUri);
    }

    public PrometheusClientImpl(OkHttpClient prometheusHttpClient, URI prometheusUri, OkHttpClient alertmanagerHttpClient, URI alertmanagerUri) {
        this(prometheusHttpClient, prometheusUri, alertmanagerHttpClient, alertmanagerUri, prometheusUri);
    }

    public PrometheusClientImpl(OkHttpClient prometheusHttpClient, URI prometheusUri, OkHttpClient alertmanagerHttpClient, URI alertmanagerUri, URI rulerUri) {
        this.prometheusHttpClient = prometheusHttpClient;
        this.prometheusUri = prometheusUri;
        this.alertmanagerHttpClient = alertmanagerHttpClient;
        this.alertmanagerUri = alertmanagerUri;
        this.rulerUri = rulerUri;
    }

    private String paramsToQueryString(Map<String, String> queryParams) {
        String queryString = queryParams.entrySet().stream().map(entry -> URLEncoder.encode(entry.getKey(), StandardCharsets.UTF_8) + "=" + URLEncoder.encode(entry.getValue(), StandardCharsets.UTF_8)).collect(Collectors.joining("&"));
        return queryString.isEmpty() ? "" : "?" + queryString;
    }

    @Override
    public JSONObject queryRange(String query, Long start, Long end, String step) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject queryRange(String query, Long start, Long end, String step, Integer limit, Integer timeout) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject query(String query, Long time, Integer limit, Integer timeout) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getLabels(String metricName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getLabels(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getLabel(String labelName, Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<MetricMetadata>> getAllMetrics(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, List<MetricMetadata>> getAllMetrics() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Map<String, String>> getSeries(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray queryExemplars(String query, Long start, Long end) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject getAlerts() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject getRules(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray getAlertmanagerAlerts(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray getAlertmanagerAlertGroups(Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray getAlertmanagerReceivers() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONArray getAlertmanagerSilences() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String createAlertmanagerSilences(String silenceJson) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String deleteAlertmanagerSilence(String silenceId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject getAlertmanagerStatus() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public JSONObject getRulesByNamespace(String namespace, Map<String, String> queryParams) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String createOrUpdateRuleGroup(String namespace, String yamlBody) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String deleteRuleNamespace(String namespace) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String deleteRuleGroup(String namespace, String groupName) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reads a Ruler API response, returning the body string on success or throwing on failure.
     * Consolidates the error-handling pattern shared by all Ruler methods.
     *
     * @param response The HTTP response
     * @param operationDescription Description for log messages (e.g., "GET all rules")
     * @return The response body as a string
     * @throws IOException If there is an issue reading the response
     */
    private String readRulerResponse(Response response, String operationDescription) throws IOException {
        if (response.isSuccessful()) {
            return Objects.requireNonNull(response.body(), "Ruler response body is null").string();
        } else {
            String errorBody = response.body() != null ? response.body().string() : "No response body";
            logger.error("Ruler {} request failed with code: {}, error body: {}", operationDescription, response.code(), errorBody);
            throw new PrometheusClientException(String.format("Ruler request failed with code: %s. Error details: %s", response.code(), errorBody));
        }
    }

    /**
     * Normalizes a raw rule response body into a consistent {"groups":[...]} JSONObject. Handles
     * three response formats:
     *
     * <ul>
     *   <li>Prometheus/AMP JSON: {"status":"success","data":{"groups":[...]}} - extracts data
     *   <li>Cortex/Thanos YAML (all rules): Map of namespace to list of rule groups
     *   <li>Cortex/Thanos YAML (single namespace): List of rule groups
     * </ul>
     *
     * @param body The raw response body string
     * @param namespace Optional namespace name used as the "file" field on groups from YAML
     *     single-namespace responses. When null, indicates the body may be a YAML map of namespaces.
     * @return JSONObject with {"groups":[...]} structure
     */
    @SuppressWarnings("unchecked")
    private JSONObject normalizeRulesResponse(String body, String namespace) {
        if (body.isEmpty()) {
            return new JSONObject().put("groups", new JSONArray());
        }
        // 1. Try Prometheus/AMP JSON format first
        try {
            JSONObject jsonObject = new JSONObject(body);
            if ("success".equals(jsonObject.optString("status")) && jsonObject.has("data")) {
                return jsonObject.getJSONObject("data");
            }
            if (jsonObject.has("groups")) {
                return jsonObject;
            }
        } catch (JSONException e) {
            // Not JSON — fall through to YAML parsing
        }
        // 2. Parse as YAML (Cortex/Thanos format).
        // Multi-namespace responses are Map<String, List<RuleGroup>>;
        // single-namespace responses are List<RuleGroup>.
        JSONArray groupsArray = new JSONArray();
        try {
            Map<String, Object> parsed = YAML_MAPPER.readValue(body, new TypeReference<Map<String, Object>>() {
            });
            addGroupsFromParsed(parsed, namespace, groupsArray);
            return new JSONObject().put("groups", groupsArray);
        } catch (Exception mapEx) {
            // Not a map — try as a bare list of rule groups
            try {
                List<Map<String, Object>> parsed = YAML_MAPPER.readValue(body, new TypeReference<List<Map<String, Object>>>() {
                });
                addGroupsFromList(parsed, namespace, groupsArray);
                return new JSONObject().put("groups", groupsArray);
            } catch (Exception listEx) {
                logger.warn("Failed to parse rules response body, returning empty groups: {}", listEx.getMessage());
                return new JSONObject().put("groups", new JSONArray());
            }
        }
    }

    @SuppressWarnings("unchecked")
    private void addGroupsFromParsed(Map<String, Object> namespacesMap, String namespace, JSONArray groupsArray) {
        for (Map.Entry<String, Object> entry : namespacesMap.entrySet()) {
            if (entry.getValue() instanceof List) {
                addGroupsFromList((List<Map<String, Object>>) entry.getValue(), entry.getKey(), groupsArray);
            }
        }
    }

    private void addGroupsFromList(List<Map<String, Object>> groups, String namespace, JSONArray groupsArray) {
        for (Map<String, Object> group : groups) {
            JSONObject groupObj = new JSONObject(group);
            if (namespace != null) {
                groupObj.put("file", namespace);
            }
            groupsArray.put(groupObj);
        }
    }

    /**
     * Reads and processes an Alertmanager API response.
     *
     * @param response The HTTP response from Alertmanager
     * @return A JSONArray with the processed response
     * @throws IOException If there's an error reading the response
     */
    private JSONArray readAlertmanagerResponse(Response response) throws IOException {
        if (response.isSuccessful()) {
            String bodyString = Objects.requireNonNull(response.body(), "Alertmanager response body is null").string();
            return new JSONArray(bodyString);
        } else {
            String errorBody = response.body() != null ? response.body().string() : "No response body";
            logger.error("Alertmanager request failed with code: {}, error body: {}", response.code(), errorBody);
            throw new PrometheusClientException(String.format("Alertmanager request failed with code: %s. Error details: %s", response.code(), errorBody));
        }
    }

    private List<String> toListOfLabels(JSONArray array) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            // __name__ is internal label in prometheus representing the metric name.
            // Exempting this from labels list as it is not required in any of the operations.
            if (!"__name__".equals(array.optString(i))) {
                result.add(array.optString(i));
            }
        }
        return result;
    }

    private List<Map<String, String>> toListOfSeries(JSONArray array) {
        List<Map<String, String>> result = new ArrayList<>();
        for (int i = 0; i < array.length(); i++) {
            JSONObject obj = array.getJSONObject(i);
            Map<String, String> map = new HashMap<>();
            for (String key : obj.keySet()) {
                map.put(key, obj.getString(key));
            }
            result.add(map);
        }
        return result;
    }

    private JSONObject readResponse(Response response) throws IOException {
        // Log the response information
        logger.debug("Prometheus response code: {}", response.code());
        String requestId = response.header("X-Request-ID");
        if (requestId != null) {
            logger.info("Prometheus request ID: {}", requestId);
        }
        if (response.isSuccessful()) {
            JSONObject jsonObject;
            try {
                String bodyString = Objects.requireNonNull(response.body()).string();
                logger.debug("Prometheus response body: {}", bodyString);
                jsonObject = new JSONObject(bodyString);
            } catch (JSONException jsonException) {
                logger.error("Failed to parse Prometheus response as JSON", jsonException);
                throw new PrometheusClientException("Prometheus returned unexpected body, " + "please verify your prometheus server setup.");
            }
            String status = jsonObject.getString("status");
            logger.debug("Prometheus response status: {}", status);
            if ("success".equals(status)) {
                return jsonObject;
            } else {
                String errorMessage = jsonObject.getString("error");
                logger.error("Prometheus returned error status: {}", errorMessage);
                throw new PrometheusClientException(errorMessage);
            }
        } else {
            String errorBody = response.body() != null ? response.body().string() : "No response body";
            logger.error("Prometheus request failed with code: {}, error body: {}", response.code(), errorBody);
            throw new PrometheusClientException(String.format("Request to Prometheus is Unsuccessful with code: %s. Error details: %s", response.code(), errorBody));
        }
    }

    private String buildQueryString(String query, Long start, Long end, String step, Integer limit, Integer timeout) {
        Map<String, String> params = new HashMap<>();
        params.put("query", query);
        params.put("start", start.toString());
        params.put("end", end.toString());
        params.put("step", step);
        if (limit != null) {
            params.put("limit", limit.toString());
        }
        if (timeout != null) {
            params.put("timeout", timeout.toString());
        }
        return this.paramsToQueryString(params);
    }
}
