/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.sql.legacy.query.join.HashJoinElasticRequestBuilder;
import org.opensearch.sql.legacy.query.planner.core.Config;
import org.opensearch.sql.legacy.query.planner.core.QueryParams;
import org.opensearch.sql.legacy.query.planner.core.QueryPlanner;
import org.opensearch.sql.legacy.request.SqlRequest;
import org.opensearch.transport.client.Client;

/**
 * QueryPlanner builder for Hash Join query. In the future, different queries could have its own
 * builders to generate QueryPlanner. QueryPlanner would run all stages in its pipeline no matter
 * how it is assembled.
 */
public class HashJoinQueryPlanRequestBuilder extends HashJoinElasticRequestBuilder {

    private static final Logger LOG = LogManager.getLogger();

    /**
     * Client connection to OpenSearch cluster
     */
    private final Client client;

    /**
     * Query request
     */
    private final SqlRequest request;

    /**
     * Query planner configuration
     */
    private final Config config;

    public HashJoinQueryPlanRequestBuilder(Client client, SqlRequest request) {
        this.client = client;
        this.request = request;
        this.config = new Config();
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Planning for the query and create planner for explain/execute later.
     *
     * @return query planner
     */
    public QueryPlanner plan() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Config getConfig() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
