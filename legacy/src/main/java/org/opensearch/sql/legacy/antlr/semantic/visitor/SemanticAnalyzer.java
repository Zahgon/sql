/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.visitor;

import static org.opensearch.sql.legacy.utils.StringUtils.unquoteFullColumn;
import static org.opensearch.sql.legacy.utils.StringUtils.unquoteSingleField;
import java.util.List;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;
import org.opensearch.sql.legacy.antlr.visitor.GenericSqlParseTreeVisitor;

/**
 * Main visitor implementation to drive the entire semantic analysis.
 */
public class SemanticAnalyzer implements GenericSqlParseTreeVisitor<Type> {

    private final OpenSearchMappingLoader mappingLoader;

    private final TypeChecker typeChecker;

    public SemanticAnalyzer(OpenSearchMappingLoader mappingLoader, TypeChecker typeChecker) {
        this.mappingLoader = mappingLoader;
        this.typeChecker = typeChecker;
    }

    @Override
    public void visitRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void endVisitQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitSelect(List<Type> itemTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitSelectAllColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void visitAs(String alias, Type type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitIndexName(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitFieldName(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitFunctionName(String funcName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitOperator(String opName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitInteger(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitFloat(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitBoolean(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitDate(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type visitConvertedType(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type defaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
