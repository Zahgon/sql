/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.executor.execution;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.TimeUnit;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.common.response.ResponseListener;
import org.opensearch.sql.executor.ExecutionEngine;
import org.opensearch.sql.executor.QueryId;
import org.opensearch.sql.executor.QueryService;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.executor.streaming.DefaultMetadataLog;
import org.opensearch.sql.executor.streaming.MicroBatchStreamingExecution;
import org.opensearch.sql.executor.streaming.StreamingSource;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.logical.LogicalPlanNodeVisitor;
import org.opensearch.sql.planner.logical.LogicalRelation;

/**
 * Streaming Query Plan.
 */
public class StreamingQueryPlan extends QueryPlan {

    private static final Logger log = LogManager.getLogger(StreamingQueryPlan.class);

    private final ExecutionStrategy executionStrategy;

    private MicroBatchStreamingExecution streamingExecution;

    /**
     * constructor.
     */
    public StreamingQueryPlan(QueryId queryId, QueryType queryType, UnresolvedPlan plan, QueryService queryService, ResponseListener<ExecutionEngine.QueryResponse> listener, ExecutionStrategy executionStrategy) {
        super(queryId, queryType, plan, queryService, listener);
        this.executionStrategy = executionStrategy;
    }

    @Override
    public void execute() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    interface ExecutionStrategy {

        /**
         * execute task.
         */
        void execute(Runnable task) throws InterruptedException;
    }

    /**
     * execute task with fixed interval.<br>
     * if task run time < interval, trigger next task on next interval.<br>
     * if task run time >= interval, trigger next task immediately.
     */
    @RequiredArgsConstructor
    public static class IntervalTriggerExecution implements ExecutionStrategy {

        private final long intervalInSeconds;

        @Override
        public void execute(Runnable runnable) throws InterruptedException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private StreamingSource buildStreamingSource(LogicalPlan logicalPlan) {
        return logicalPlan.accept(new StreamingSourceBuilder(), null);
    }

    static class StreamingSourceBuilder extends LogicalPlanNodeVisitor<StreamingSource, Void> {

        @Override
        public StreamingSource visitNode(LogicalPlan plan, Void context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public StreamingSource visitRelation(LogicalRelation plan, Void context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
