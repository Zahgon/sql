/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.utils;

import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import lombok.Getter;
import lombok.experimental.UtilityClass;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.common.antlr.CaseInsensitiveCharStream;
import org.opensearch.sql.common.antlr.SyntaxAnalysisErrorListener;
import org.opensearch.sql.common.antlr.SyntaxCheckException;
import org.opensearch.sql.spark.antlr.parser.FlintSparkSqlExtensionsBaseVisitor;
import org.opensearch.sql.spark.antlr.parser.FlintSparkSqlExtensionsLexer;
import org.opensearch.sql.spark.antlr.parser.FlintSparkSqlExtensionsParser;
import org.opensearch.sql.spark.antlr.parser.FlintSparkSqlExtensionsParser.MaterializedViewQueryContext;
import org.opensearch.sql.spark.antlr.parser.FlintSparkSqlExtensionsParser.RecoverIndexJobStatementContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseLexer;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.IdentifierReferenceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.StatementContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParserBaseVisitor;
import org.opensearch.sql.spark.dispatcher.model.FlintIndexOptions;
import org.opensearch.sql.spark.dispatcher.model.FullyQualifiedTableName;
import org.opensearch.sql.spark.dispatcher.model.IndexQueryActionType;
import org.opensearch.sql.spark.dispatcher.model.IndexQueryDetails;
import org.opensearch.sql.spark.flint.FlintIndexType;

/**
 * This util class parses spark sql query and provides util functions to identify indexName,
 * tableName and datasourceName.
 */
@UtilityClass
public class SQLQueryUtils {

    private static final Logger logger = LogManager.getLogger(SQLQueryUtils.class);

    public static List<FullyQualifiedTableName> extractFullyQualifiedTableNames(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static TableExtractionResult extractFullyQualifiedTableNamesWithMetadata(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IndexQueryDetails extractIndexDetails(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isFlintExtensionQuery(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SqlBaseParser getBaseParser(String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class SparkSqlTableNameVisitor extends SqlBaseParserBaseVisitor<Void> {

        @Getter
        private final List<FullyQualifiedTableName> fullyQualifiedTableNames = new LinkedList<>();

        @Getter
        private boolean isCreateTable = false;

        public SparkSqlTableNameVisitor() {
        }

        @Override
        public Void visitIdentifierReference(IdentifierReferenceContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDropTable(SqlBaseParser.DropTableContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDescribeRelation(SqlBaseParser.DescribeRelationContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // Extract table name for create Table Statement.
        @Override
        public Void visitCreateTableHeader(SqlBaseParser.CreateTableHeaderContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitCreateTable(SqlBaseParser.CreateTableContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class FlintSQLIndexDetailsVisitor extends FlintSparkSqlExtensionsBaseVisitor<Void> {

        @Getter
        private final IndexQueryDetails.IndexQueryDetailsBuilder indexQueryDetailsBuilder;

        public FlintSQLIndexDetailsVisitor() {
            this.indexQueryDetailsBuilder = new IndexQueryDetails.IndexQueryDetailsBuilder();
        }

        @Override
        public Void visitIndexName(FlintSparkSqlExtensionsParser.IndexNameContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitTableName(FlintSparkSqlExtensionsParser.TableNameContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitCreateSkippingIndexStatement(FlintSparkSqlExtensionsParser.CreateSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitCreateCoveringIndexStatement(FlintSparkSqlExtensionsParser.CreateCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitCreateMaterializedViewStatement(FlintSparkSqlExtensionsParser.CreateMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDropCoveringIndexStatement(FlintSparkSqlExtensionsParser.DropCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDropSkippingIndexStatement(FlintSparkSqlExtensionsParser.DropSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDropMaterializedViewStatement(FlintSparkSqlExtensionsParser.DropMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDescribeCoveringIndexStatement(FlintSparkSqlExtensionsParser.DescribeCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDescribeSkippingIndexStatement(FlintSparkSqlExtensionsParser.DescribeSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitDescribeMaterializedViewStatement(FlintSparkSqlExtensionsParser.DescribeMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitShowCoveringIndexStatement(FlintSparkSqlExtensionsParser.ShowCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitShowMaterializedViewStatement(FlintSparkSqlExtensionsParser.ShowMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitRefreshCoveringIndexStatement(FlintSparkSqlExtensionsParser.RefreshCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitRefreshSkippingIndexStatement(FlintSparkSqlExtensionsParser.RefreshSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitRefreshMaterializedViewStatement(FlintSparkSqlExtensionsParser.RefreshMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitPropertyList(FlintSparkSqlExtensionsParser.PropertyListContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitAlterCoveringIndexStatement(FlintSparkSqlExtensionsParser.AlterCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitAlterSkippingIndexStatement(FlintSparkSqlExtensionsParser.AlterSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitAlterMaterializedViewStatement(FlintSparkSqlExtensionsParser.AlterMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitVacuumCoveringIndexStatement(FlintSparkSqlExtensionsParser.VacuumCoveringIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitVacuumSkippingIndexStatement(FlintSparkSqlExtensionsParser.VacuumSkippingIndexStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitVacuumMaterializedViewStatement(FlintSparkSqlExtensionsParser.VacuumMaterializedViewStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitMaterializedViewQuery(MaterializedViewQueryContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Void visitRecoverIndexJobStatement(RecoverIndexJobStatementContext ctx) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private String propertyKey(FlintSparkSqlExtensionsParser.PropertyKeyContext key) {
            if (key.STRING() != null) {
                return key.STRING().getText();
            } else {
                return key.getText();
            }
        }

        private String propertyValue(FlintSparkSqlExtensionsParser.PropertyValueContext value) {
            if (value.STRING() != null) {
                return value.STRING().getText();
            } else if (value.booleanValue() != null) {
                return value.getText();
            } else {
                return value.getText();
            }
        }

        // TODO: Currently escaping is handled partially.
        // Full implementation should mirror this:
        // https://github.com/apache/spark/blob/v3.5.0/sql/api/src/main/scala/org/apache/spark/sql/catalyst/util/SparkParserUtils.scala#L35
        public String removeUnwantedQuotes(String input) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class TableExtractionResult {

        @Getter
        private final List<FullyQualifiedTableName> fullyQualifiedTableNames;

        @Getter
        private final boolean isCreateTableQuery;

        public TableExtractionResult(List<FullyQualifiedTableName> fullyQualifiedTableNames, boolean isCreateTableQuery) {
            this.fullyQualifiedTableNames = fullyQualifiedTableNames;
            this.isCreateTableQuery = isCreateTableQuery;
        }
    }
}
