/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ppl.parser;

import static org.opensearch.sql.executor.QueryType.PPL;
import com.google.common.collect.ImmutableList;
import lombok.Builder;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.ast.expression.AllFields;
import org.opensearch.sql.ast.statement.Explain;
import org.opensearch.sql.ast.statement.Query;
import org.opensearch.sql.ast.statement.Statement;
import org.opensearch.sql.ast.tree.Head;
import org.opensearch.sql.ast.tree.HighlightConfig;
import org.opensearch.sql.ast.tree.Project;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParser;
import org.opensearch.sql.ppl.antlr.parser.OpenSearchPPLParserBaseVisitor;

/**
 * Build {@link Statement} from PPL Query.
 */
@RequiredArgsConstructor
public class AstStatementBuilder extends OpenSearchPPLParserBaseVisitor<Statement> {

    private final AstBuilder astBuilder;

    private final StatementBuilderContext context;

    @Override
    public Statement visitPplStatement(OpenSearchPPLParser.PplStatementContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Statement aggregateResult(Statement aggregate, Statement nextResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Data
    @Builder
    public static class StatementBuilderContext {

        private final boolean isExplain;

        /**
         * Maximum number of results to return. 0 means use system default. Unlike SQL's fetch_size
         * which enables cursor-based pagination, PPL's fetch_size limits the response to N rows without
         * cursor support.
         */
        private final int fetchSize;

        /**
         * Highlight config from the API request.
         */
        private final HighlightConfig highlightConfig;

        private final String format;

        private final String explainMode;
    }

    private UnresolvedPlan addSelectAll(UnresolvedPlan plan) {
        if ((plan instanceof Project) && !((Project) plan).isExcluded()) {
            return plan;
        } else {
            return new Project(ImmutableList.of(AllFields.of())).attach(plan);
        }
    }
}
