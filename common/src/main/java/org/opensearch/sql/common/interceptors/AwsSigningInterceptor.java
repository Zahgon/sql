/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.common.interceptors;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.STSAssumeRoleSessionCredentialsProvider;
import com.babbel.mobile.android.commons.okhttpawssigner.OkHttpAwsV4Signer;
import java.io.IOException;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import lombok.NonNull;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AwsSigningInterceptor implements Interceptor {

    private final OkHttpAwsV4Signer okHttpAwsV4Signer;

    private final AWSCredentialsProvider awsCredentialsProvider;

    private static final Logger LOG = LogManager.getLogger();

    /**
     * AwsSigningInterceptor which intercepts http requests and adds required headers for sigv4
     * authentication.
     *
     * @param awsCredentialsProvider awsCredentialsProvider.
     * @param region region.
     * @param serviceName serviceName.
     */
    public AwsSigningInterceptor(@NonNull AWSCredentialsProvider awsCredentialsProvider, @NonNull String region, @NonNull String serviceName) {
        this.okHttpAwsV4Signer = new OkHttpAwsV4Signer(region, serviceName);
        this.awsCredentialsProvider = awsCredentialsProvider;
    }

    @Override
    public Response intercept(Interceptor.Chain chain) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
