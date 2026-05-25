/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.interceptors;

import java.io.IOException;
import lombok.NonNull;
import okhttp3.Credentials;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class BasicAuthenticationInterceptor implements Interceptor {

    private final String credentials;

    public BasicAuthenticationInterceptor(@NonNull String username, @NonNull String password) {
        this.credentials = Credentials.basic(username, password);
    }

    @Override
    public Response intercept(Interceptor.Chain chain) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
