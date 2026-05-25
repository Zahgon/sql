/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.validator;

import lombok.AllArgsConstructor;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AddTableColumnsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AddTablePartitionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AlterTableAlterColumnContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AlterViewQueryContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AnalyzeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.AnalyzeTablesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CacheTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ClearCacheContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CreateNamespaceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CreateTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CreateTableLikeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CreateViewContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.CtesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DescribeFunctionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DescribeNamespaceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DescribeQueryContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DescribeRelationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropFunctionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropNamespaceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropTableColumnsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropTablePartitionsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.DropViewContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ErrorCapturingIdentifierContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ErrorCapturingIdentifierExtraContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ExplainContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.FunctionNameContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.HintContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.HiveReplaceColumnsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InlineTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InsertIntoReplaceWhereContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InsertIntoTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InsertOverwriteDirContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InsertOverwriteHiveDirContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.InsertOverwriteTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.JoinRelationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.JoinTypeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.LateralViewContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.LiteralTypeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.LoadDataContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ManageResourceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.QueryOrganizationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RecoverPartitionsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RefreshFunctionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RefreshResourceContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RefreshTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RelationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RenameTableColumnContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RenameTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RenameTablePartitionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.RepairTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ReplaceTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ResetConfigurationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ResetQuotedConfigurationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SampleContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SetConfigurationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SetNamespaceLocationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SetNamespacePropertiesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SetTableLocationContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.SetTableSerDeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowColumnsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowCreateTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowFunctionsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowNamespacesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowPartitionsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowTableExtendedContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowTablesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowTblPropertiesContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.ShowViewsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.TableNameContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.TableValuedFunctionContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.TransformClauseContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.TruncateTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.TypeContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.UncacheTableContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParser.UnsupportedHiveNativeCommandsContext;
import org.opensearch.sql.spark.antlr.parser.SqlBaseParserBaseVisitor;

/**
 * This visitor validate grammar using GrammarElementValidator
 */
@AllArgsConstructor
public class SQLQueryValidationVisitor extends SqlBaseParserBaseVisitor<Void> {

    private final GrammarElementValidator grammarElementValidator;

    @Override
    public Void visitCreateFunction(SqlBaseParser.CreateFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSetNamespaceProperties(SetNamespacePropertiesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAddTableColumns(AddTableColumnsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAddTablePartition(AddTablePartitionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRenameTableColumn(RenameTableColumnContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropTableColumns(DropTableColumnsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAlterTableAlterColumn(AlterTableAlterColumnContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitHiveReplaceColumns(HiveReplaceColumnsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSetTableSerDe(SetTableSerDeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRenameTablePartition(RenameTablePartitionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropTablePartitions(DropTablePartitionsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSetTableLocation(SetTableLocationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRecoverPartitions(RecoverPartitionsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSetNamespaceLocation(SetNamespaceLocationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAlterViewQuery(AlterViewQueryContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRenameTable(RenameTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCreateNamespace(CreateNamespaceContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCreateTable(CreateTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCreateTableLike(CreateTableLikeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitReplaceTable(ReplaceTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropNamespace(DropNamespaceContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropTable(DropTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCreateView(CreateViewContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropView(DropViewContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDropFunction(DropFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRepairTable(RepairTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitTruncateTable(TruncateTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInsertOverwriteTable(InsertOverwriteTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInsertIntoReplaceWhere(InsertIntoReplaceWhereContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInsertIntoTable(InsertIntoTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInsertOverwriteDir(InsertOverwriteDirContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInsertOverwriteHiveDir(InsertOverwriteHiveDirContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitLoadData(LoadDataContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitExplain(ExplainContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitTableName(TableNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final String FILE_REFERENCE_PATTERN = "^[a-zA-Z]+\\.`[^`]+`$";

    private boolean isFileReference(String reference) {
        return reference.matches(FILE_REFERENCE_PATTERN);
    }

    @Override
    public Void visitCtes(CtesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitQueryOrganization(QueryOrganizationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitHint(HintContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitInlineTable(InlineTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitJoinType(JoinTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSample(SampleContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitTableValuedFunction(TableValuedFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitLateralView(LateralViewContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRelation(RelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitJoinRelation(JoinRelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitTransformClause(TransformClauseContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitManageResource(ManageResourceContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAnalyze(AnalyzeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitAnalyzeTables(AnalyzeTablesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCacheTable(CacheTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitClearCache(ClearCacheContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDescribeNamespace(DescribeNamespaceContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDescribeFunction(DescribeFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDescribeRelation(DescribeRelationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDescribeQuery(DescribeQueryContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRefreshResource(RefreshResourceContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRefreshTable(RefreshTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitRefreshFunction(RefreshFunctionContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitResetConfiguration(ResetConfigurationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitResetQuotedConfiguration(ResetQuotedConfigurationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSetConfiguration(SetConfigurationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowColumns(ShowColumnsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowCreateTable(ShowCreateTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowNamespaces(ShowNamespacesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowFunctions(ShowFunctionsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowPartitions(ShowPartitionsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowTableExtended(ShowTableExtendedContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowTables(ShowTablesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowTblProperties(ShowTblPropertiesContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitShowViews(ShowViewsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitUncacheTable(UncacheTableContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitFunctionName(FunctionNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateFunctionAllowed(String functionName) {
        String lowerCaseFunctionName = functionName.toLowerCase();
        FunctionType type = FunctionType.fromFunctionName(lowerCaseFunctionName);
        switch(type) {
            case MAP:
                validateAllowed(SQLGrammarElement.MAP_FUNCTIONS, lowerCaseFunctionName);
                break;
            case BITWISE:
                validateAllowed(SQLGrammarElement.BITWISE_FUNCTIONS, lowerCaseFunctionName);
                break;
            case CSV:
                validateAllowed(SQLGrammarElement.CSV_FUNCTIONS, lowerCaseFunctionName);
                break;
            case MISC:
                validateAllowed(SQLGrammarElement.MISC_FUNCTIONS, lowerCaseFunctionName);
                break;
            case GENERATOR:
                validateAllowed(SQLGrammarElement.GENERATOR_FUNCTIONS, lowerCaseFunctionName);
                break;
            case OTHER:
                validateAllowed(SQLGrammarElement.OTHER_FUNCTIONS, lowerCaseFunctionName);
                break;
            case UDF:
                validateAllowed(SQLGrammarElement.UDF, lowerCaseFunctionName);
                break;
        }
    }

    private void validateAllowed(SQLGrammarElement element) {
        if (!grammarElementValidator.isValid(element)) {
            throw new IllegalArgumentException(element + " is not allowed.");
        }
    }

    private void validateAllowed(SQLGrammarElement element, String detail) {
        if (!grammarElementValidator.isValid(element)) {
            throw new IllegalArgumentException(String.format("%s (%s) is not allowed.", element, detail));
        }
    }

    @Override
    public Void visitErrorCapturingIdentifier(ErrorCapturingIdentifierContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitLiteralType(LiteralTypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitType(TypeContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitUnsupportedHiveNativeCommands(UnsupportedHiveNativeCommandsContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
