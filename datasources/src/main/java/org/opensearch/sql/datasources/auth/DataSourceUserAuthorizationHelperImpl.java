/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.datasources.auth;

import static org.opensearch.sql.analysis.DataSourceSchemaIdentifierNameResolver.DEFAULT_DATASOURCE_NAME;
import java.util.List;
import lombok.AllArgsConstructor;
import org.opensearch.OpenSearchSecurityException;
import org.opensearch.commons.ConfigConstants;
import org.opensearch.commons.authuser.User;
import org.opensearch.core.rest.RestStatus;
import org.opensearch.sql.datasource.model.DataSourceMetadata;
import org.opensearch.transport.client.Client;

@AllArgsConstructor
public class DataSourceUserAuthorizationHelperImpl implements DataSourceUserAuthorizationHelper {

    private final Client client;

    private Boolean isAuthorizationRequired() {
        String userString = client.threadPool().getThreadContext().getTransient(ConfigConstants.OPENSEARCH_SECURITY_USER_INFO_THREAD_CONTEXT);
        return userString != null;
    }

    private List<String> getUserRoles() {
        String userString = client.threadPool().getThreadContext().getTransient(ConfigConstants.OPENSEARCH_SECURITY_USER_INFO_THREAD_CONTEXT);
        User user = User.parse(userString);
        return user.getRoles();
    }

    @Override
    public void authorizeDataSource(DataSourceMetadata dataSourceMetadata) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
