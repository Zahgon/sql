/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import static org.opensearch.sql.data.type.ExprCoreType.BOOLEAN;
import java.util.List;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.NamedArgumentExpression;
import org.opensearch.sql.expression.env.Environment;

@UtilityClass
public class OpenSearchFunctions {

    /**
     * Add functions specific to OpenSearch to repository.
     */
    public void register(BuiltinFunctionRepository repository) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static FunctionResolver match_bool_prefix() {
        FunctionName name = BuiltinFunctionName.MATCH_BOOL_PREFIX.getName();
        return new RelevanceFunctionResolver(name);
    }

    private static FunctionResolver match(BuiltinFunctionName match) {
        FunctionName funcName = match.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver match_phrase_prefix() {
        FunctionName funcName = BuiltinFunctionName.MATCH_PHRASE_PREFIX.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver match_phrase(BuiltinFunctionName matchPhrase) {
        FunctionName funcName = matchPhrase.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver multi_match(BuiltinFunctionName multiMatchName) {
        return new RelevanceFunctionResolver(multiMatchName.getName());
    }

    private static FunctionResolver simple_query_string() {
        FunctionName funcName = BuiltinFunctionName.SIMPLE_QUERY_STRING.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver query() {
        FunctionName funcName = BuiltinFunctionName.QUERY.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver query_string() {
        FunctionName funcName = BuiltinFunctionName.QUERY_STRING.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver wildcard_query(BuiltinFunctionName wildcardQuery) {
        FunctionName funcName = wildcardQuery.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    private static FunctionResolver nested() {
        return new FunctionResolver() {

            @Override
            public Pair<FunctionSignature, FunctionBuilder> resolve(FunctionSignature unresolvedSignature) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            @Override
            public FunctionName getFunctionName() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        };
    }

    private static FunctionResolver score(BuiltinFunctionName score) {
        FunctionName funcName = score.getName();
        return new RelevanceFunctionResolver(funcName);
    }

    public static class OpenSearchFunction extends FunctionExpression {

        private final FunctionName functionName;

        private final List<Expression> arguments;

        @Getter
        @Setter
        private boolean isScoreTracked;

        /**
         * Required argument constructor.
         *
         * @param functionName name of the function
         * @param arguments a list of expressions
         */
        public OpenSearchFunction(FunctionName functionName, List<Expression> arguments) {
            super(functionName, arguments);
            this.functionName = functionName;
            this.arguments = arguments;
            this.isScoreTracked = false;
        }

        @Override
        public ExprValue valueOf(Environment<Expression, ExprValue> valueEnv) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprType type() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Static class to identify functional Expression which specifically designed for OpenSearch
     * storage runtime
     */
    public static class OpenSearchExecutableFunction extends FunctionExpression {

        private final FunctionName functionName;

        private final List<Expression> arguments;

        private final ExprType returnType;

        public OpenSearchExecutableFunction(FunctionName functionName, List<Expression> arguments, ExprType returnType) {
            super(functionName, arguments);
            this.functionName = functionName;
            this.arguments = arguments;
            this.returnType = returnType;
        }

        @Override
        public ExprValue valueOf(Environment<Expression, ExprValue> valueEnv) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ExprType type() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Util method to generate probe implementation with given list of argument types, with marker
         * class `OpenSearchFunction` to annotate this is an OpenSearch specific expression.
         *
         * @param returnType return type.
         * @return Binary Function Implementation.
         */
        public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> openSearchImpl(ExprType returnType, List<ExprType> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
