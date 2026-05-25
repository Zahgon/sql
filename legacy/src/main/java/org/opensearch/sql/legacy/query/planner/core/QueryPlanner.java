/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.core;

import static org.opensearch.sql.legacy.query.planner.core.ExecuteParams.ExecuteParamType.CLIENT;
import static org.opensearch.sql.legacy.query.planner.core.ExecuteParams.ExecuteParamType.RESOURCE_MANAGER;
import static org.opensearch.sql.legacy.query.planner.core.ExecuteParams.ExecuteParamType.TIMEOUT;
import java.util.List;
import org.opensearch.search.SearchHit;
import org.opensearch.sql.legacy.executor.join.MetaSearchResult;
import org.opensearch.sql.legacy.query.planner.explain.Explanation;
import org.opensearch.sql.legacy.query.planner.explain.JsonExplanationFormat;
import org.opensearch.sql.legacy.query.planner.logical.LogicalPlan;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalPlan;
import org.opensearch.sql.legacy.query.planner.resource.ResourceManager;
import org.opensearch.sql.legacy.query.planner.resource.Stats;
import org.opensearch.transport.client.Client;

/**
 * Query planner that driver the logical planning, physical planning, execute and explain.
 */
public class QueryPlanner {

    /**
     * Connection to ElasticSearch
     */
    private final Client client;

    /**
     * Query plan configuration
     */
    private final Config config;

    /**
     * Optimized logical plan
     */
    private final LogicalPlan logicalPlan;

    /**
     * Best physical plan to execute
     */
    private final PhysicalPlan physicalPlan;

    /**
     * Statistics collector
     */
    private Stats stats;

    /**
     * Resource monitor and statistics manager
     */
    private ResourceManager resourceMgr;

    public QueryPlanner(Client client, Config config, QueryParams params) {
        this.client = client;
        this.config = config;
        this.stats = new Stats(client);
        this.resourceMgr = new ResourceManager(stats, config);
        logicalPlan = new LogicalPlan(config, params);
        logicalPlan.optimize();
        physicalPlan = new PhysicalPlan(logicalPlan);
        physicalPlan.optimize();
    }

    /**
     * Execute query plan
     *
     * @return response of the execution
     */
    public List<SearchHit> execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Explain query plan
     *
     * @return explanation string of the plan
     */
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MetaSearchResult getMetaResult() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Setter for unit test
     */
    public void setStats(Stats stats) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
