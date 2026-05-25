/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.prometheus.utils;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.opensearch.sql.common.interceptors.AwsSigningInterceptor;
import org.opensearch.sql.common.interceptors.BasicAuthenticationInterceptor;
import org.opensearch.sql.common.interceptors.URIValidatorInterceptor;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.datasource.client.exceptions.DataSourceClientException;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.sql.datasources.auth.AuthenticationType;
import org.opensearch.sql.prometheus.client.PrometheusClient;
import org.opensearch.sql.prometheus.client.PrometheusClientImpl;

/*
 * @opensearch.experimental
 */
public class PrometheusClientUtils {

    private PrometheusClientUtils() {
    }

    // Prometheus auth constants
    public static final String AUTH_TYPE = "prometheus.auth.type";

    public static final String USERNAME = "prometheus.auth.username";

    public static final String PASSWORD = "prometheus.auth.password";

    public static final String REGION = "prometheus.auth.region";

    public static final String ACCESS_KEY = "prometheus.auth.access_key";

    public static final String SECRET_KEY = "prometheus.auth.secret_key";

    // Prometheus URI constants
    public static final String PROMETHEUS_URI = "prometheus.uri";

    public static final String RULER_URI = "prometheus.ruler.uri";

    // AlertManager constants
    public static final String ALERTMANAGER_URI = "alertmanager.uri";

    public static final String ALERTMANAGER_AUTH_TYPE = "alertmanager.auth.type";

    public static final String ALERTMANAGER_USERNAME = "alertmanager.auth.username";

    public static final String ALERTMANAGER_PASSWORD = "alertmanager.auth.password";

    public static final String ALERTMANAGER_REGION = "alertmanager.auth.region";

    public static final String ALERTMANAGER_ACCESS_KEY = "alertmanager.auth.access_key";

    public static final String ALERTMANAGER_SECRET_KEY = "alertmanager.auth.secret_key";

    public static OkHttpClient getHttpClient(Map<String, String> config, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a properties map for Alertmanager authentication based on the data source properties.
     *
     * @param properties The data source properties
     * @return A map containing Alertmanager authentication properties
     */
    public static Map<String, String> createAlertmanagerProperties(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if AlertManager configuration is present in the properties.
     *
     * @param properties The data source properties
     * @return true if Alertmanager URI is present, false otherwise
     */
    public static boolean hasAlertmanagerConfig(Map<String, String> properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a PrometheusClient instance based on the provided data source metadata and settings. If
     * alertmanager settings are present, it creates an alertmanager client as well. Otherwise, it
     * reuses the prometheus http client for alertmanager calls with URI to be
     * {prometheus.url}/alertmanager.
     *
     * @param metadata The data source metadata
     * @param settings The application settings
     * @return A PrometheusClient instance
     * @throws DataSourceClientException if the host is not provided
     */
    public static PrometheusClient createPrometheusClient(DataSourceMetadata metadata, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
