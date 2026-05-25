package org.opensearch.sql.datasources.utils;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.common.utils.URIValidationUtils;

/**
 * Common Validation methods for all datasource connectors.
 */
@UtilityClass
public class DatasourceValidationUtils {

    public static final int MAX_LENGTH_FOR_CONFIG_PROPERTY = 1000;

    public static void validateHost(String uriString, List<String> denyHostList) throws URISyntaxException, UnknownHostException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateLengthAndRequiredFields(Map<String, String> config, Set<String> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
