/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.rewriter;

import com.alibaba.druid.sql.ast.expr.SQLQueryExpr;
import java.sql.SQLFeatureNotSupportedException;
import java.util.ArrayList;
import java.util.List;

/**
 * Query RewriteRuleExecutor which will execute the {@link RewriteRule} with registered order.
 */
public class RewriteRuleExecutor<T extends SQLQueryExpr> {

    private final List<RewriteRule<T>> rewriteRules;

    public RewriteRuleExecutor(List<RewriteRule<T>> rewriteRules) {
        this.rewriteRules = rewriteRules;
    }

    /**
     * Execute the registered {@link RewriteRule} in order on the Query.
     */
    public void executeOn(T expr) throws SQLFeatureNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build {@link RewriteRuleExecutor}
     */
    public static <T extends SQLQueryExpr> BuilderOptimizer<T> builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder of {@link RewriteRuleExecutor}
     */
    public static class BuilderOptimizer<T extends SQLQueryExpr> {

        private List<RewriteRule<T>> rewriteRules;

        public BuilderOptimizer<T> withRule(RewriteRule<T> rule) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public RewriteRuleExecutor<T> build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
