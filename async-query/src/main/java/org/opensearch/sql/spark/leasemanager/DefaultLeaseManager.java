/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.leasemanager;

import static org.opensearch.sql.common.setting.Settings.Key.SPARK_EXECUTION_REFRESH_JOB_LIMIT;
import static org.opensearch.sql.common.setting.Settings.Key.SPARK_EXECUTION_SESSION_LIMIT;
import static org.opensearch.sql.spark.execution.statestore.StateStore.ALL_DATASOURCE;
import static org.opensearch.sql.spark.execution.statestore.StateStore.activeRefreshJobCount;
import static org.opensearch.sql.spark.execution.statestore.StateStore.activeSessionsCount;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.spark.dispatcher.model.JobType;
import org.opensearch.sql.spark.execution.statestore.StateStore;
import org.opensearch.sql.spark.leasemanager.model.LeaseRequest;

/**
 * Default Lease Manager
 * <li>QueryHandler borrow lease before execute the query.
 * <li>LeaseManagerService check request against domain level concurrent limit.
 * <li>LeaseManagerService running on data node and check limit based on cluster settings.
 */
public class DefaultLeaseManager implements LeaseManager {

    private final List<Rule<LeaseRequest>> concurrentLimitRules;

    private final Settings settings;

    private final StateStore stateStore;

    public DefaultLeaseManager(Settings settings, StateStore stateStore) {
        this.settings = settings;
        this.stateStore = stateStore;
        this.concurrentLimitRules = Arrays.asList(new ConcurrentSessionRule(settings, stateStore), new ConcurrentRefreshJobRule(settings, stateStore));
    }

    @Override
    public void borrow(LeaseRequest request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface Rule<T> extends Predicate<T> {

        String description();
    }

    @RequiredArgsConstructor
    public static class ConcurrentSessionRule implements Rule<LeaseRequest> {

        private final Settings settings;

        private final StateStore stateStore;

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean test(LeaseRequest leaseRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int sessionMaxLimit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @RequiredArgsConstructor
    public static class ConcurrentRefreshJobRule implements Rule<LeaseRequest> {

        private final Settings settings;

        private final StateStore stateStore;

        @Override
        public String description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean test(LeaseRequest leaseRequest) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int refreshJobLimit() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
