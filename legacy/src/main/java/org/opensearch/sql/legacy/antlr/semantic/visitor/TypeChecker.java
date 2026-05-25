/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.visitor;

import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.UNKNOWN;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.opensearch.sql.legacy.antlr.SimilarSymbols;
import org.opensearch.sql.legacy.antlr.semantic.SemanticAnalysisException;
import org.opensearch.sql.legacy.antlr.semantic.scope.Environment;
import org.opensearch.sql.legacy.antlr.semantic.scope.Namespace;
import org.opensearch.sql.legacy.antlr.semantic.scope.SemanticContext;
import org.opensearch.sql.legacy.antlr.semantic.scope.Symbol;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;
import org.opensearch.sql.legacy.antlr.semantic.types.TypeExpression;
import org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType;
import org.opensearch.sql.legacy.antlr.semantic.types.function.AggregateFunction;
import org.opensearch.sql.legacy.antlr.semantic.types.function.OpenSearchScalarFunction;
import org.opensearch.sql.legacy.antlr.semantic.types.function.ScalarFunction;
import org.opensearch.sql.legacy.antlr.semantic.types.operator.ComparisonOperator;
import org.opensearch.sql.legacy.antlr.semantic.types.operator.JoinOperator;
import org.opensearch.sql.legacy.antlr.semantic.types.operator.SetOperator;
import org.opensearch.sql.legacy.antlr.semantic.types.special.Product;
import org.opensearch.sql.legacy.antlr.visitor.GenericSqlParseTreeVisitor;
import org.opensearch.sql.legacy.utils.StringUtils;

/**
 * SQL semantic analyzer that determines if a syntactical correct query is meaningful.
 */
public class TypeChecker implements GenericSqlParseTreeVisitor<Type> {

    private static final Type NULL_TYPE = new Type() {

        @Override
        public String getName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean isCompatible(Type other) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Type construct(List<Type> others) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String usage() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    };

    /**
     * Semantic context for symbol scope management
     */
    private final SemanticContext context;

    /**
     * Should suggestion provided. Disabled by default for security concern.
     */
    private final boolean isSuggestEnabled;

    public TypeChecker(SemanticContext context) {
        this.context = context;
        this.isSuggestEnabled = false;
    }

    public TypeChecker(SemanticContext context, boolean isSuggestEnabled) {
        this.context = context;
        this.isSuggestEnabled = isSuggestEnabled;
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

    private void defineFieldName(String fieldName, Type type) {
        Symbol symbol = new Symbol(Namespace.FIELD_NAME, fieldName);
        if (!environment().resolve(symbol).isPresent()) {
            environment().define(symbol, type);
        }
    }

    private void defineFunctionNames(TypeExpression[] expressions) {
        for (TypeExpression expr : expressions) {
            environment().define(new Symbol(Namespace.FUNCTION_NAME, expr.getName()), expr);
        }
    }

    private void defineOperatorNames(Type[] expressions) {
        for (Type expr : expressions) {
            environment().define(new Symbol(Namespace.OPERATOR_NAME, expr.getName()), expr);
        }
    }

    private Type resolve(Symbol symbol) {
        Optional<Type> type = environment().resolve(symbol);
        if (type.isPresent()) {
            return type.get();
        }
        String errorMsg = StringUtils.format("%s cannot be found or used here.", symbol);
        if (isSuggestEnabled || symbol.getNamespace() != Namespace.FIELD_NAME) {
            Set<String> allSymbolsInScope = environment().resolveAll(symbol.getNamespace()).keySet();
            String suggestedWord = new SimilarSymbols(allSymbolsInScope).mostSimilarTo(symbol.getName());
            errorMsg += StringUtils.format(" Did you mean [%s]?", suggestedWord);
        }
        throw new SemanticAnalysisException(errorMsg);
    }

    private Type resolveAllColumn() {
        environment().resolveAll(Namespace.FIELD_NAME);
        return new Product(ImmutableList.of());
    }

    private Environment environment() {
        return context.peek();
    }
}
