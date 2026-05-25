/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
/*
 * This file contains code from the Apache Spark project (original license below).
 * It contains modifications, which are licensed as above:
 */
/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to you under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.opensearch.sql.opensearch.request;

import static com.google.common.base.Preconditions.checkArgument;
import static com.google.common.base.Preconditions.checkState;
import static java.lang.String.format;
import static java.util.Objects.requireNonNull;
import static org.opensearch.index.query.QueryBuilders.boolQuery;
import static org.opensearch.index.query.QueryBuilders.existsQuery;
import static org.opensearch.index.query.QueryBuilders.matchQuery;
import static org.opensearch.index.query.QueryBuilders.nestedQuery;
import static org.opensearch.index.query.QueryBuilders.rangeQuery;
import static org.opensearch.index.query.QueryBuilders.regexpQuery;
import static org.opensearch.index.query.QueryBuilders.termQuery;
import static org.opensearch.index.query.QueryBuilders.termsQuery;
import static org.opensearch.index.query.QueryBuilders.wildcardQuery;
import static org.opensearch.script.Script.DEFAULT_SCRIPT_TYPE;
import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.MULTI_FIELDS_RELEVANCE_FUNCTION_SET;
import static org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils.SINGLE_FIELD_RELEVANCE_FUNCTION_SET;
import static org.opensearch.sql.opensearch.storage.script.CompoundedScriptEngine.COMPOUNDED_LANG_NAME;
import com.google.common.base.Strings;
import com.google.common.collect.BoundType;
import com.google.common.collect.Range;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexUnknownAs;
import org.apache.calcite.rex.RexVisitorImpl;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.SqlSyntax;
import org.apache.calcite.sql.fun.SqlLikeOperator;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.type.ArraySqlType;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.util.NlsString;
import org.apache.calcite.util.RangeSets;
import org.apache.calcite.util.Sarg;
import org.apache.lucene.search.join.ScoreMode;
import org.opensearch.index.mapper.DateFieldMapper;
import org.opensearch.index.query.BoolQueryBuilder;
import org.opensearch.index.query.QueryBuilder;
import org.opensearch.index.query.QueryBuilders;
import org.opensearch.index.query.RangeQueryBuilder;
import org.opensearch.index.query.ScriptQueryBuilder;
import org.opensearch.script.Script;
import org.opensearch.search.sort.ScriptSortBuilder;
import org.opensearch.sql.calcite.plan.OpenSearchConstants;
import org.opensearch.sql.calcite.type.ExprIPType;
import org.opensearch.sql.calcite.type.ExprSqlType;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils;
import org.opensearch.sql.data.model.ExprIpValue;
import org.opensearch.sql.data.model.ExprTimestampValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.data.type.OpenSearchAliasType;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.storage.script.CalciteScriptEngine.UnsupportedScriptException;
import org.opensearch.sql.opensearch.storage.script.CompoundedScriptEngine.ScriptEngineType;
import org.opensearch.sql.opensearch.storage.script.StringUtils;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.MatchBoolPrefixQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.MatchPhrasePrefixQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.MatchPhraseQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.MatchQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.MultiMatchQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.QueryStringQuery;
import org.opensearch.sql.opensearch.storage.script.filter.lucene.relevance.SimpleQueryStringQuery;
import org.opensearch.sql.opensearch.storage.serde.RelJsonSerializer;
import org.opensearch.sql.opensearch.storage.serde.ScriptParameterHelper;
import org.opensearch.sql.opensearch.storage.serde.SerializationWrapper;
import org.opensearch.sql.utils.Utils;

/**
 * Query predicate analyzer. Uses visitor pattern to traverse existing expression and convert it to
 * {@link QueryBuilder}
 *
 * <p>Major part of this class have been copied from <a
 * href="https://calcite.apache.org/">calcite</a> ES adapter, but it has been changed to support the
 * OpenSearch QueryBuilder.
 *
 * <p>And that file was also sourced from <a href="https://www.dremio.com/">dremio</a> ES adapter
 * (thanks to their team for improving calcite-ES integration).
 */
public class PredicateAnalyzer {

    /**
     * Internal exception.
     */
    @SuppressWarnings("serial")
    public static final class PredicateAnalyzerException extends RuntimeException {

        PredicateAnalyzerException(String message) {
            super(message);
        }

        PredicateAnalyzerException(Throwable cause) {
            super(cause);
        }
    }

    /**
     * Exception that is thrown when a {@link RelNode} expression cannot be processed (or converted
     * into an OpenSearch query).
     */
    public static class ExpressionNotAnalyzableException extends Exception {

        ExpressionNotAnalyzableException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    private PredicateAnalyzer() {
    }

    /**
     * Walks the expression tree, attempting to convert the entire tree into an equivalent OpenSearch
     * query filter. If an error occurs, or if it is determined that the expression cannot be
     * converted, an exception is thrown and an error message logged.
     *
     * <p>Callers should catch ExpressionNotAnalyzableException and fall back to not using push-down
     * filters.
     *
     * @param expression expression to analyze
     * @param schema current schema of scan operator
     * @param fieldTypes mapping of OpenSearch field name to ExprType, nested fields are flattened
     * @return search query which can be used to query OS cluster
     * @throws ExpressionNotAnalyzableException when expression can't processed by this analyzer
     */
    public static QueryBuilder analyze(RexNode expression, List<String> schema, Map<String, ExprType> fieldTypes) throws ExpressionNotAnalyzableException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QueryBuilder analyze(RexNode expression, List<String> schema, Map<String, ExprType> fieldTypes, RelDataType rowType, RelOptCluster cluster) throws ExpressionNotAnalyzableException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Analyzes the expression and returns a {@link QueryExpression}.
     *
     * @param expression expression to analyze
     * @param schema current schema of scan operator
     * @param fieldTypes mapping of OpenSearch field name to ExprType, nested fields are flattened
     * @return search query which can be used to query OS cluster
     * @throws ExpressionNotAnalyzableException when expression can't processed by this analyzer
     */
    public static QueryExpression analyzeExpression(RexNode expression, List<String> schema, Map<String, ExprType> fieldTypes, RelDataType rowType, RelOptCluster cluster) throws ExpressionNotAnalyzableException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For test only, passing a customer Visitor
     */
    public static QueryExpression analyzeExpression(RexNode expression, List<String> schema, Map<String, ExprType> fieldTypes, RelDataType rowType, RelOptCluster cluster, Visitor visitor) throws ExpressionNotAnalyzableException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Traverses {@link RexNode} tree and builds OpenSearch query.
     */
    static class Visitor extends RexVisitorImpl<Expression> {

        List<String> schema;

        Map<String, ExprType> fieldTypes;

        RelDataType rowType;

        RelOptCluster cluster;

        Visitor(List<String> schema, Map<String, ExprType> fieldTypes, RelDataType rowType, RelOptCluster cluster) {
            super(true);
            this.schema = schema;
            this.fieldTypes = fieldTypes;
            this.rowType = rowType;
            this.cluster = cluster;
        }

        @Override
        public Expression visitInputRef(RexInputRef inputRef) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitLiteral(RexLiteral literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static boolean supportedRexCall(RexCall call) {
            final SqlSyntax syntax = call.getOperator().getSyntax();
            switch(syntax) {
                case BINARY:
                    switch(call.getKind()) {
                        case CONTAINS:
                        case AND:
                        case OR:
                        case LIKE:
                        case EQUALS:
                        case NOT_EQUALS:
                        case GREATER_THAN:
                        case GREATER_THAN_OR_EQUAL:
                        case LESS_THAN:
                        case LESS_THAN_OR_EQUAL:
                            return true;
                        default:
                            return false;
                    }
                case SPECIAL:
                    switch(call.getKind()) {
                        case CAST:
                        case LIKE:
                        case ITEM:
                        case OTHER_FUNCTION:
                            return true;
                        case CASE:
                        case SIMILAR:
                        default:
                            return false;
                    }
                case FUNCTION:
                    return true;
                case POSTFIX:
                    switch(call.getKind()) {
                        case IS_TRUE:
                        case IS_FALSE:
                        case IS_NOT_TRUE:
                        case IS_NOT_FALSE:
                        case IS_NOT_NULL:
                        case IS_NULL:
                            return true;
                        default:
                            return false;
                    }
                case // NOT()
                PREFIX:
                    switch(call.getKind()) {
                        case NOT:
                            return true;
                        default:
                            return false;
                    }
                case INTERNAL:
                    switch(call.getKind()) {
                        case SEARCH:
                            return true;
                        default:
                            return false;
                    }
                case FUNCTION_ID:
                case FUNCTION_STAR:
                default:
                    return false;
            }
        }

        static boolean isSearchWithPoints(RexCall search) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static boolean isSearchWithComplementedPoints(RexCall search) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static RexUnknownAs getNullAsForSearch(RexCall search) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Expression visitCall(RexCall call) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private QueryExpression visitRelevanceFunc(RexCall call) {
            String funcName = call.getOperator().getName().toLowerCase(Locale.ROOT);
            List<RexNode> ops = call.getOperands();
            // Validate minimum operand count based on function type
            if (SINGLE_FIELD_RELEVANCE_FUNCTION_SET.contains(funcName) && ops.size() < 2) {
                throw new PredicateAnalyzerException("Single field relevance query function should at least have 2 operands (field and" + " query)");
            } else if (MULTI_FIELDS_RELEVANCE_FUNCTION_SET.contains(funcName) && ops.size() < 1) {
                throw new PredicateAnalyzerException("Multi field relevance query function should at least have 1 operand (query)");
            }
            if (SINGLE_FIELD_RELEVANCE_FUNCTION_SET.contains(funcName)) {
                List<Expression> fieldQueryOperands = visitList(List.of(AliasPair.from(ops.get(0), funcName).value, AliasPair.from(ops.get(1), funcName).value));
                NamedFieldExpression namedFieldExpression = (NamedFieldExpression) fieldQueryOperands.get(0);
                String queryLiteralOperand = ((LiteralExpression) fieldQueryOperands.get(1)).stringValue();
                Map<String, String> optionalArguments = parseRelevanceFunctionOptionalArguments(ops, funcName);
                return SINGLE_FIELD_RELEVANCE_FUNCTION_HANDLERS.get(funcName).apply(namedFieldExpression, queryLiteralOperand, optionalArguments);
            } else if (MULTI_FIELDS_RELEVANCE_FUNCTION_SET.contains(funcName)) {
                // Handle both syntaxes:
                // 1. func([fieldExpressions], query, option) - fields are present
                // 2. func(query, optional) - fields are not present
                RexCall fieldsRexCall = null;
                String queryLiteralOperand;
                Map<String, String> optionalArguments;
                // Check if the first argument is fields or query by looking for "fields" key
                AliasPair firstPair = AliasPair.from(ops.get(0), funcName);
                String firstKey = ((RexLiteral) firstPair.alias).getValueAs(String.class);
                if ("fields".equals(firstKey)) {
                    // Syntax 1: func([fieldExpressions], query, option)
                    fieldsRexCall = (RexCall) firstPair.value;
                    queryLiteralOperand = ((LiteralExpression) visitList(List.of(AliasPair.from(ops.get(1), funcName).value)).get(0)).stringValue();
                    optionalArguments = parseRelevanceFunctionOptionalArguments(ops, funcName, 2);
                } else if ("query".equals(firstKey)) {
                    // Syntax 2: func(query, optional) - no fields parameter
                    queryLiteralOperand = ((LiteralExpression) visitList(List.of(firstPair.value)).get(0)).stringValue();
                    optionalArguments = parseRelevanceFunctionOptionalArguments(ops, funcName, 1);
                } else {
                    throw new PredicateAnalyzerException(format(Locale.ROOT, "Invalid first parameter for function [%s]: expected 'fields' or 'query', got" + " '%s'", funcName, firstKey));
                }
                return MULTI_FIELDS_RELEVANCE_FUNCTION_HANDLERS.get(funcName).apply(fieldsRexCall, queryLiteralOperand, optionalArguments);
            }
            throw new PredicateAnalyzerException(format(Locale.ROOT, "Unsupported search relevance function: [%s]", funcName));
        }

        private LiteralExpression visitIpFunction(RexCall call) {
            return new LiteralExpression((RexLiteral) call.getOperands().getFirst());
        }

        @FunctionalInterface
        private interface SingleFieldRelevanceFunctionHandler {

            QueryExpression apply(NamedFieldExpression field, String query, Map<String, String> opts);
        }

        @FunctionalInterface
        private interface MultiFieldsRelevanceFunctionHandler {

            QueryExpression apply(RexCall fields, String query, Map<String, String> opts);
        }

        private static final Map<String, SingleFieldRelevanceFunctionHandler> SINGLE_FIELD_RELEVANCE_FUNCTION_HANDLERS = Map.of("match", (f, q, o) -> QueryExpression.create(f).match(q, o), "match_phrase", (f, q, o) -> QueryExpression.create(f).matchPhrase(q, o), "match_bool_prefix", (f, q, o) -> QueryExpression.create(f).matchBoolPrefix(q, o), "match_phrase_prefix", (f, q, o) -> QueryExpression.create(f).matchPhrasePrefix(q, o));

        private static final Map<String, MultiFieldsRelevanceFunctionHandler> MULTI_FIELDS_RELEVANCE_FUNCTION_HANDLERS = Map.of("simple_query_string", (c, q, o) -> QueryExpression.create(new NamedFieldExpression()).simpleQueryString(c, q, o), "query_string", (c, q, o) -> QueryExpression.create(new NamedFieldExpression()).queryString(c, q, o), "multi_match", (c, q, o) -> QueryExpression.create(new NamedFieldExpression()).multiMatch(c, q, o));

        private Map<String, String> parseRelevanceFunctionOptionalArguments(List<RexNode> operands, String funcName) {
            return parseRelevanceFunctionOptionalArguments(operands, funcName, 2);
        }

        private Map<String, String> parseRelevanceFunctionOptionalArguments(List<RexNode> operands, String funcName, int startIndex) {
            Map<String, String> optionalArguments = new HashMap<>();
            for (int i = startIndex; i < operands.size(); i++) {
                AliasPair aliasPair = AliasPair.from(operands.get(i), funcName);
                String key = ((RexLiteral) aliasPair.alias).getValueAs(String.class);
                if (optionalArguments.containsKey(key)) {
                    throw new PredicateAnalyzerException(format(Locale.ROOT, "Parameter '%s' can only be specified once for function [%s].", key, funcName));
                }
                optionalArguments.put(key, ((RexLiteral) aliasPair.value).getValueAs(String.class));
            }
            return optionalArguments;
        }

        private static RexCall expectCall(RexNode node, SqlOperator op, String funcName) {
            if (!(node instanceof RexCall call) || call.getOperator() != op) {
                throw new IllegalArgumentException(format(Locale.ROOT, "Expect [%s] RexCall but get [%s] for function [%s]", op.getName(), node.toString(), funcName));
            }
            return call;
        }

        private static class AliasPair {

            final RexNode value;

            final RexNode alias;

            static AliasPair from(RexNode node, String funcName) {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            private AliasPair(RexNode value, RexNode alias) {
                this.value = value;
                this.alias = alias;
            }
        }

        private QueryExpression prefix(RexCall call) {
            checkArgument(call.getKind() == SqlKind.NOT, "Expected %s got %s", SqlKind.NOT, call.getKind());
            if (call.getOperands().size() != 1) {
                String message = format(Locale.ROOT, "Unsupported NOT operator: [%s]", call);
                throw new PredicateAnalyzerException(message);
            }
            RexNode innerOperand = call.getOperands().get(0);
            Expression operandExpr = innerOperand.accept(this);
            // Handle NOT(boolean_field) - Calcite simplifies "field = false" to NOT($field).
            // In PPL semantics, "field = false" should only match documents where the field is
            // explicitly false (not null or missing). This is achieved via term query {value: false}.
            // Note: This differs from SQL semantics where NOT(field) would match null/missing values.
            if (operandExpr instanceof NamedFieldExpression namedField && namedField.isBooleanType()) {
                return QueryExpression.create(namedField).isFalse();
            }
            QueryExpression expr = (QueryExpression) operandExpr;
            // For null-intolerant predicates (LIKE, comparisons, equality, etc.),
            // negation must also exclude documents where the field is NULL/missing.
            // Truth-test operators (IS_TRUE, IS_NULL, etc.) already encode null
            // semantics and must NOT get an additional exists filter.
            if (isNullIntolerantPredicate(innerOperand) && expr instanceof SimpleQueryExpression sqe) {
                return sqe.notWithExistsFilter();
            }
            return expr.not();
        }

        /**
         * Returns true if the given RexNode is a null-intolerant predicate (value comparison).
         */
        private static boolean isNullIntolerantPredicate(RexNode node) {
            if (!(node instanceof RexCall innerCall)) {
                return false;
            }
            return switch(innerCall.getKind()) {
                case LIKE, EQUALS, NOT_EQUALS, GREATER_THAN, GREATER_THAN_OR_EQUAL, LESS_THAN, LESS_THAN_OR_EQUAL, BETWEEN, SEARCH ->
                    true;
                default ->
                    false;
            };
        }

        private QueryExpression postfix(RexCall call) {
            checkArgument(call.getKind() == SqlKind.IS_TRUE || call.getKind() == SqlKind.IS_FALSE || call.getKind() == SqlKind.IS_NOT_TRUE || call.getKind() == SqlKind.IS_NOT_FALSE || call.getKind() == SqlKind.IS_NULL || call.getKind() == SqlKind.IS_NOT_NULL);
            if (call.getOperands().size() != 1) {
                String message = format(Locale.ROOT, "Unsupported operator: [%s]", call);
                throw new PredicateAnalyzerException(message);
            }
            // Handle boolean field operators: IS_TRUE, IS_FALSE, IS_NOT_TRUE, IS_NOT_FALSE
            // These generate term queries for exact boolean value matching or mustNot queries
            // for negated matching (which includes null/missing documents).
            Function<QueryExpression, QueryExpression> booleanOp = switch(call.getKind()) {
                case IS_TRUE ->
                    QueryExpression::isTrue;
                case IS_FALSE ->
                    QueryExpression::isFalse;
                case IS_NOT_TRUE ->
                    QueryExpression::isNotTrue;
                case IS_NOT_FALSE ->
                    QueryExpression::isNotFalse;
                default ->
                    null;
            };
            if (booleanOp != null) {
                Expression operand = call.getOperands().get(0).accept(this);
                if (operand instanceof NamedFieldExpression namedField && namedField.isBooleanType()) {
                    return booleanOp.apply(QueryExpression.create(namedField));
                }
                // Boolean operators on a predicate (already evaluated QueryExpression) are allowed
                if (operand instanceof QueryExpression qe) {
                    return booleanOp.apply(qe);
                }
                throw new PredicateAnalyzerException(call.getKind() + " can only be applied to boolean fields or predicates");
            }
            // Handle IS_NULL / IS_NOT_NULL
            // OpenSearch DSL does not handle IS_NULL / IS_NOT_NULL on nested fields correctly
            checkForNestedFieldOperands(call);
            Expression a = call.getOperands().get(0).accept(this);
            // OpenSearch does not want is null/is not null (exists query)
            // for _id and _index, although it supports for all other metadata column
            isColumn(a, call, OpenSearchConstants.METADATA_FIELD_ID, true);
            isColumn(a, call, OpenSearchConstants.METADATA_FIELD_INDEX, true);
            QueryExpression operand = QueryExpression.create((TerminalExpression) a);
            return call.getKind() == SqlKind.IS_NOT_NULL ? operand.exists() : operand.notExists();
        }

        /**
         * Process a call which is a binary operation, transforming into an equivalent query expression.
         * Note that the incoming call may be either a simple binary expression, such as {@code foo >
         * 5}, or it may be several simple expressions connected by {@code AND} or {@code OR} operators,
         * such as {@code foo > 5 AND bar = 'abc' AND 'rot' < 1}
         *
         * @param call existing call
         * @return evaluated expression
         */
        private QueryExpression binary(RexCall call) {
            // if AND/OR, do special handling
            if (call.getKind() == SqlKind.AND || call.getKind() == SqlKind.OR) {
                return andOr(call);
            }
            checkForIncompatibleDateTimeOperands(call);
            checkState(call.getOperands().size() == 2);
            final Expression a = call.getOperands().get(0).accept(this);
            final Expression b = call.getOperands().get(1).accept(this);
            final SwapResult pair = swap(a, b);
            final boolean swapped = pair.isSwapped();
            // For _id and _index columns, only equals/not_equals work!
            if (isColumn(pair.getKey(), call, OpenSearchConstants.METADATA_FIELD_ID, false) || isColumn(pair.getKey(), call, OpenSearchConstants.METADATA_FIELD_INDEX, false) || isColumn(pair.getKey(), call, OpenSearchConstants.METADATA_FIELD_UID, false)) {
                switch(call.getKind()) {
                    case EQUALS:
                    case NOT_EQUALS:
                        break;
                    default:
                        throw new PredicateAnalyzerException("Cannot handle " + call.getKind() + " expression for _id field, " + call);
                }
            }
            switch(call.getKind()) {
                case CONTAINS:
                    return QueryExpression.create(pair.getKey()).contains(pair.getValue());
                case EQUALS:
                    return QueryExpression.create(pair.getKey()).equals(pair.getValue());
                case NOT_EQUALS:
                    return QueryExpression.create(pair.getKey()).notEquals(pair.getValue());
                case GREATER_THAN:
                    if (swapped) {
                        return QueryExpression.create(pair.getKey()).lt(pair.getValue());
                    }
                    return QueryExpression.create(pair.getKey()).gt(pair.getValue());
                case GREATER_THAN_OR_EQUAL:
                    if (swapped) {
                        return QueryExpression.create(pair.getKey()).lte(pair.getValue());
                    }
                    return QueryExpression.create(pair.getKey()).gte(pair.getValue());
                case LESS_THAN:
                    if (swapped) {
                        return QueryExpression.create(pair.getKey()).gt(pair.getValue());
                    }
                    return QueryExpression.create(pair.getKey()).lt(pair.getValue());
                case LESS_THAN_OR_EQUAL:
                    if (swapped) {
                        return QueryExpression.create(pair.getKey()).gte(pair.getValue());
                    }
                    return QueryExpression.create(pair.getKey()).lte(pair.getValue());
                case SEARCH:
                    QueryExpression expression = constructQueryExpressionForSearch(call, pair);
                    RexUnknownAs nullAs = getNullAsForSearch(call);
                    QueryExpression finalExpression = switch(nullAs) {
                        // e.g. where isNotNull(a) and ( a = 1 or a = 2)
                        // For positive matches (IN), the expression naturally excludes nulls.
                        // For negations (NOT IN, ranges), we must add an exists check
                        // to ensure null values are filtered out.
                        case FALSE ->
                            isSearchWithPoints(call) ? expression : CompoundQueryExpression.and(false, expression, QueryExpression.create(pair.getKey()).exists());
                        // e.g. where isNull(a) or a = 1 or a = 2
                        case TRUE ->
                            CompoundQueryExpression.or(expression, QueryExpression.create(pair.getKey()).notExists());
                        // e.g. where a = 1 or a = 2
                        // For NOT IN (complemented points), SQL three-valued logic dictates
                        // NULL NOT IN (...) evaluates to UNKNOWN (not TRUE), so null rows
                        // must be excluded via an exists filter.
                        case UNKNOWN ->
                            isSearchWithComplementedPoints(call) ? CompoundQueryExpression.and(false, expression, QueryExpression.create(pair.getKey()).exists()) : expression;
                    };
                    finalExpression.updateAnalyzedNodes(call);
                    return finalExpression;
                default:
                    break;
            }
            String message = format(Locale.ROOT, "Unable to handle call: [%s]", call);
            throw new PredicateAnalyzerException(message);
        }

        private QueryExpression like(RexCall call) {
            // The third default escape is not used here. It's handled by
            // StringUtils.convertSqlWildcardToLucene
            checkState(call.getOperands().size() == 3);
            final Expression a = call.getOperands().get(0).accept(this);
            final Expression b = call.getOperands().get(1).accept(this);
            final SwapResult pair = swap(a, b);
            final boolean caseSensitive = ((SqlLikeOperator) call.getOperator()).isCaseSensitive();
            return QueryExpression.create(pair.getKey()).like(pair.getValue(), caseSensitive);
        }

        private static QueryExpression constructQueryExpressionForSearch(RexCall call, SwapResult pair) {
            if (isSearchWithComplementedPoints(call)) {
                return QueryExpression.create(pair.getKey()).notIn(pair.getValue());
            } else if (isSearchWithPoints(call)) {
                return QueryExpression.create(pair.getKey()).in(pair.getValue());
            } else {
                Sarg<?> sarg = pair.getValue().literal.getValueAs(Sarg.class);
                Set<? extends Range<?>> rangeSet = requireNonNull(sarg).rangeSet.asRanges();
                boolean isTimeStamp = (pair.getKey() instanceof NamedFieldExpression namedField) && namedField.isTimeStampType();
                List<QueryExpression> queryExpressions = rangeSet.stream().map(range -> RangeSets.isPoint(range) ? QueryExpression.create(pair.getKey()).equals(sargPointValue(range.lowerEndpoint()), isTimeStamp) : QueryExpression.create(pair.getKey()).between(range, isTimeStamp)).toList();
                if (queryExpressions.size() == 1) {
                    return queryExpressions.getFirst();
                } else {
                    return CompoundQueryExpression.or(queryExpressions.toArray(new QueryExpression[0]));
                }
            }
        }

        private QueryExpression andOr(RexCall call) {
            QueryExpression[] expressions = new QueryExpression[call.getOperands().size()];
            PredicateAnalyzerException firstError = null;
            boolean partial = false;
            int failedCount = 0;
            for (int i = 0; i < call.getOperands().size(); i++) {
                RexNode operand = call.getOperands().get(i);
                try {
                    Expression expr = tryAnalyzeOperand(operand);
                    if (expr instanceof QueryExpression) {
                        expressions[i] = (QueryExpression) expr;
                        partial |= expressions[i].isPartial();
                    }
                } catch (PredicateAnalyzerException e) {
                    if (firstError == null) {
                        firstError = e;
                    }
                    partial = true;
                    ++failedCount;
                    // If we cannot analyze the operand, wrap the RexNode with UnAnalyzableQueryExpression and
                    // record them in the array. We will reuse them later.
                    expressions[i] = new UnAnalyzableQueryExpression(operand);
                }
            }
            switch(call.getKind()) {
                case OR:
                    if (partial) {
                        if (firstError != null) {
                            throw firstError;
                        } else {
                            final String message = format(Locale.ROOT, "Unable to handle call: [%s]", call);
                            throw new PredicateAnalyzerException(message);
                        }
                    }
                    return CompoundQueryExpression.or(expressions);
                case AND:
                    if (failedCount == call.getOperands().size()) {
                        // If all operands failed, we cannot analyze the AND expression.
                        throw new PredicateAnalyzerException("All expressions in AND failed to analyze: " + call);
                    }
                    return CompoundQueryExpression.and(partial, expressions);
                default:
                    String message = format(Locale.ROOT, "Unable to handle call: [%s]", call);
                    throw new PredicateAnalyzerException(message);
            }
        }

        public Expression tryAnalyzeOperand(RexNode node) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Holder class for a pair of expressions. Used to convert {@code 1 = foo} into {@code foo = 1}
         */
        private static class SwapResult {

            final boolean swapped;

            final TerminalExpression terminal;

            final LiteralExpression literal;

            SwapResult(boolean swapped, TerminalExpression terminal, LiteralExpression literal) {
                super();
                this.swapped = swapped;
                this.terminal = terminal;
                this.literal = literal;
            }

            TerminalExpression getKey() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            LiteralExpression getValue() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            boolean isSwapped() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        /**
         * Swap order of operands such that the literal expression is always on the right.
         *
         * <p>NOTE: Some combinations of operands are implicitly not supported and will cause an
         * exception to be thrown. For example, we currently do not support comparing a literal to
         * another literal as convention {@code 5 = 5}. Nor do we support comparing named fields to
         * other named fields as convention {@code $0 = $1}.
         *
         * @param left left expression
         * @param right right expression
         */
        private static SwapResult swap(Expression left, Expression right) {
            TerminalExpression terminal;
            LiteralExpression literal = expressAsLiteral(left);
            boolean swapped = false;
            if (literal != null) {
                swapped = true;
                terminal = (TerminalExpression) right;
            } else {
                literal = expressAsLiteral(right);
                terminal = (TerminalExpression) left;
            }
            if (literal == null || terminal == null) {
                String message = format(Locale.ROOT, "Unexpected combination of expressions [left: %s] [right: %s]", left, right);
                throw new PredicateAnalyzerException(message);
            }
            if (CastExpression.isCastExpression(terminal)) {
                terminal = CastExpression.unpack(terminal);
            }
            return new SwapResult(swapped, terminal, literal);
        }

        private CastExpression toCastExpression(RexCall call) {
            TerminalExpression argument = (TerminalExpression) call.getOperands().get(0).accept(this);
            return new CastExpression(call.getType(), argument);
        }

        private static NamedFieldExpression toNamedField(RexLiteral literal) {
            return new NamedFieldExpression(literal);
        }

        /**
         * Try to convert a generic expression into a literal expression.
         */
        private static LiteralExpression expressAsLiteral(Expression exp) {
            if (exp instanceof LiteralExpression) {
                return (LiteralExpression) exp;
            }
            return null;
        }

        private static boolean isColumn(Expression exp, RexNode node, String columnName, boolean throwException) {
            if (!(exp instanceof NamedFieldExpression)) {
                return false;
            }
            final NamedFieldExpression termExp = (NamedFieldExpression) exp;
            if (columnName.equals(termExp.getRootName())) {
                if (throwException) {
                    throw new PredicateAnalyzerException("Cannot handle _id field in " + node);
                }
                return true;
            }
            return false;
        }
    }

    /**
     * Empty interface; exists only to define the type hierarchy.
     */
    interface Expression {
    }

    /**
     * Main expression operators (like {@code equals}, {@code gt}, {@code exists} etc.)
     */
    @Getter
    public abstract static class QueryExpression implements Expression {

        private int scriptCount;

        protected void accumulateScriptCount(int count) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public abstract QueryBuilder builder();

        public abstract List<RexNode> getAnalyzedNodes();

        public abstract void updateAnalyzedNodes(RexNode rexNode);

        public abstract List<RexNode> getUnAnalyzableNodes();

        public boolean isPartial() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Negate {@code this} QueryExpression (not the next one).
         */
        QueryExpression not() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression exists() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression notExists() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression contains(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression between(Range<?> literal, boolean isTimeStamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression like(LiteralExpression literal, boolean caseSensitive) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression notLike(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression equals(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression equals(Object point, boolean isTimeStamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression notEquals(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression gt(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression gte(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression lt(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression lte(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression match(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression matchPhrase(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression matchBoolPrefix(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression matchPhrasePrefix(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression simpleQueryString(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression queryString(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression multiMatch(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression isTrue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression isFalse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression isNotFalse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression isNotTrue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression in(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        QueryExpression notIn(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static QueryExpression create(TerminalExpression expression) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    @Getter
    static class UnAnalyzableQueryExpression extends QueryExpression {

        final RexNode unAnalyzableRexNode;

        public UnAnalyzableQueryExpression(RexNode rexNode) {
            this.unAnalyzableRexNode = requireNonNull(rexNode, "rexNode");
        }

        @Override
        public QueryBuilder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getUnAnalyzableNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getAnalyzedNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void updateAnalyzedNodes(RexNode rexNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Builds conjunctions / disjunctions based on existing expressions.
     */
    public static class CompoundQueryExpression extends QueryExpression {

        private final boolean partial;

        private final BoolQueryBuilder builder;

        @Getter
        private List<RexNode> analyzedNodes = new ArrayList<>();

        @Getter
        private final List<RexNode> unAnalyzableNodes = new ArrayList<>();

        public static CompoundQueryExpression or(QueryExpression... expressions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * If partial expression, we will need to complete it with a full filter.
         *
         * @param partial whether we partially converted a and for push down purposes
         * @param expressions list of expressions to join with {@code and} boolean
         * @return new instance of expression
         */
        public static CompoundQueryExpression and(boolean partial, QueryExpression... expressions) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private CompoundQueryExpression(boolean partial) {
            this(partial, boolQuery());
        }

        private CompoundQueryExpression(boolean partial, BoolQueryBuilder builder) {
            this.partial = partial;
            this.builder = requireNonNull(builder, "builder");
        }

        @Override
        public boolean isPartial() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryBuilder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void updateAnalyzedNodes(RexNode rexNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression not() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Usually basic expression of type {@code a = 'val'} or {@code b > 42}.
     */
    static class SimpleQueryExpression extends QueryExpression {

        private RexNode analyzedRexNode;

        private final NamedFieldExpression rel;

        private QueryBuilder builder;

        private String getFieldReference() {
            return rel.getReference();
        }

        private String getFieldReferenceForTermQuery() {
            String reference = rel.getReferenceForTermQuery();
            // Throw exception in advance of method builder() to trigger partial push down.
            if (reference == null) {
                throw new PredicateAnalyzerException("Field reference for term query cannot be null for " + rel.getRootName());
            }
            return reference;
        }

        private SimpleQueryExpression(NamedFieldExpression rel) {
            this.rel = rel;
        }

        public SimpleQueryExpression(QueryBuilder builder) {
            this.builder = builder;
            this.rel = null;
        }

        @Override
        public QueryBuilder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getUnAnalyzableNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getAnalyzedNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void updateAnalyzedNodes(RexNode rexNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression not() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Negate with an exists filter to exclude null/missing documents.
         */
        QueryExpression notWithExistsFilter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression exists() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression notExists() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /*
     * Prefer to run wildcard query for keyword type field. For text type field, it doesn't support
     * cross term match because OpenSearch internally break text to multiple terms and apply wildcard
     * matching one by one, which is not same behavior with regular like function without pushdown.
     */
        @Override
        public QueryExpression like(LiteralExpression literal, boolean caseSensitive) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression contains(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression notLike(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression equals(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression notEquals(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression gt(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression gte(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression lt(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression lte(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression match(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression matchPhrase(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression matchBoolPrefix(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression matchPhrasePrefix(String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression simpleQueryString(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression queryString(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression multiMatch(RexCall fieldsRexCall, String query, Map<String, String> optionalArguments) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression isTrue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression isFalse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression isNotFalse() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression isNotTrue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression in(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression notIn(LiteralExpression literal) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression equals(Object point, boolean isTimeStamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public QueryExpression between(Range<?> range, boolean isTimeStamp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Object convertEndpointValue(Object value, boolean isTimeStamp) {
            value = sargPointValue(value);
            return isTimeStamp ? timestampValueForPushDown(value.toString()) : value;
        }
    }

    private static String timestampValueForPushDown(String value) {
        ExprTimestampValue exprTimestampValue = new ExprTimestampValue(value);
        return DateFieldMapper.getDefaultDateTimeFormatter().format(exprTimestampValue.timestampValue());
        // https://github.com/opensearch-project/sql/pull/3442
    }

    private static String ipValueForPushDown(String value) {
        ExprIpValue exprIpValue = new ExprIpValue(value);
        return exprIpValue.value();
    }

    public static class ScriptQueryExpression extends QueryExpression {

        private RexNode analyzedNode;

        private final Supplier<String> codeGenerator;

        private String generatedCode;

        private final ScriptParameterHelper parameterHelper;

        private final Map<String, ExprType> fieldTypes;

        private final List<String> referredFields;

        public ScriptQueryExpression(RexNode rexNode, RelDataType rowType, Map<String, ExprType> fieldTypes, RelOptCluster cluster, Map<String, Object> params) {
            // We prevent is_null(nested_field) from being pushed down because pushed-down scripts can not
            // access nested fields for the time being
            if (rexNode instanceof RexCall && (rexNode.getKind().equals(SqlKind.IS_NULL) || rexNode.getKind().equals(SqlKind.IS_NOT_NULL))) {
                checkForNestedFieldOperands((RexCall) rexNode);
            }
            accumulateScriptCount(1);
            RelJsonSerializer serializer = new RelJsonSerializer(cluster);
            this.parameterHelper = new ScriptParameterHelper(rowType.getFieldList(), fieldTypes, params, cluster.getRexBuilder());
            this.codeGenerator = () -> SerializationWrapper.wrapWithLangType(ScriptEngineType.CALCITE, serializer.serialize(rexNode, parameterHelper));
            this.referredFields = PlanUtils.getInputRefs(rexNode).stream().map(RexInputRef::getIndex).map(rowType.getFieldNames()::get).toList();
            this.fieldTypes = fieldTypes;
        }

        // For filter script, this method will be called after planning phase;
        // For the agg-script, this will be called in planning phase to generate agg builder.
        // TODO: make agg-script lazy as well
        private String getOrCreateGeneratedCode() {
            if (generatedCode == null) {
                generatedCode = codeGenerator.get();
            }
            return generatedCode;
        }

        @Override
        public QueryBuilder builder() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Script getScript() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getAnalyzedNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void updateAnalyzedNodes(RexNode rexNode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RexNode> getUnAnalyzableNodes() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Determine the appropriate ScriptSortType based on the expression's return type.
         *
         * @param relDataType the return type of the expression
         * @return the appropriate ScriptSortType
         */
        public static ScriptSortBuilder.ScriptSortType getScriptSortType(RelDataType relDataType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * By default, range queries on date/time need use the format of the source to parse the literal.
     * So we need to specify that the literal has "date_time" format
     *
     * @param literal literal value
     * @param rangeQueryBuilder query builder to optionally add {@code format} expression
     * @return existing builder with possible {@code format} attribute
     */
    private static RangeQueryBuilder addFormatIfNecessary(LiteralExpression literal, RangeQueryBuilder rangeQueryBuilder) {
        if (literal.isDateTime()) {
            rangeQueryBuilder.format("date_time");
        }
        return rangeQueryBuilder;
    }

    /**
     * Empty interface; exists only to define the type hierarchy.
     */
    interface TerminalExpression extends Expression {
    }

    /**
     * SQL cast. For example, {@code cast(col as INTEGER)}.
     */
    static final class CastExpression implements TerminalExpression {

        @SuppressWarnings("unused")
        private final RelDataType type;

        private final TerminalExpression argument;

        private CastExpression(RelDataType type, TerminalExpression argument) {
            this.type = type;
            this.argument = argument;
        }

        public boolean isCastFromLiteral() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static TerminalExpression unpack(TerminalExpression exp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static boolean isCastExpression(Expression exp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Used for bind variables.
     */
    @RequiredArgsConstructor
    public static final class NamedFieldExpression implements TerminalExpression {

        private final String name;

        private final ExprType type;

        @Getter
        @Nullable
        private final String nestedPath;

        public NamedFieldExpression(int refIndex, List<String> schema, Map<String, ExprType> filedTypes) {
            this.name = refIndex >= schema.size() ? null : schema.get(refIndex);
            this.type = filedTypes.get(name);
            this.nestedPath = Utils.resolveNestedPath(name, filedTypes);
        }

        private NamedFieldExpression() {
            this(null, null, (String) null);
        }

        private NamedFieldExpression(RexInputRef ref, List<String> schema, Map<String, ExprType> filedTypes) {
            this.name = (ref == null || ref.getIndex() >= schema.size()) ? null : schema.get(ref.getIndex());
            this.type = filedTypes.get(name);
            this.nestedPath = Utils.resolveNestedPath(name, filedTypes);
        }

        private NamedFieldExpression(RexLiteral literal) {
            this(literal == null ? null : RexLiteral.stringValue(literal), null, null);
        }

        public String getRootName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        ExprType getExprType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isTimeStampType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isTextType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isBooleanType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isMetaField() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isStructField() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isAliasField() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String getReference() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String getReferenceForTermQuery() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Literal like {@code 'foo' or 42 or true} etc.
     */
    public static final class LiteralExpression implements TerminalExpression {

        final RexLiteral literal;

        public LiteralExpression(RexLiteral literal) {
            this.literal = literal;
        }

        Object value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isIntegral() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isFractional() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isDecimal() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean isBoolean() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isSarg() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isTimestamp() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isIp() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isDateTime() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        long longValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        double doubleValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        boolean booleanValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        String stringValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        List<Object> sargValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        Object rawValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * If the sarg point is a NlsString, we should get the value from it. For BigDecimal type, we
     * should get the double value from the literal. That's because there is no decimal type in
     * OpenSearch.
     */
    public static Object sargPointValue(Object point) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If one operand in a binary operator is a DateTime type, but the other isn't, we should not push
     * down the predicate.
     *
     * @param call Current node being evaluated
     */
    private static void checkForIncompatibleDateTimeOperands(RexCall call) {
        RelDataType op1 = call.getOperands().get(0).getType();
        RelDataType op2 = call.getOperands().get(1).getType();
        if ((SqlTypeFamily.DATETIME.contains(op1) && !SqlTypeFamily.DATETIME.contains(op2)) || (SqlTypeFamily.DATETIME.contains(op2) && !SqlTypeFamily.DATETIME.contains(op1)) || (SqlTypeFamily.DATE.contains(op1) && !SqlTypeFamily.DATE.contains(op2)) || (SqlTypeFamily.DATE.contains(op2) && !SqlTypeFamily.DATE.contains(op1)) || (SqlTypeFamily.TIMESTAMP.contains(op1) && !SqlTypeFamily.TIMESTAMP.contains(op2)) || (SqlTypeFamily.TIMESTAMP.contains(op2) && !SqlTypeFamily.TIMESTAMP.contains(op1)) || (SqlTypeFamily.TIME.contains(op1) && !SqlTypeFamily.TIME.contains(op2)) || (SqlTypeFamily.TIME.contains(op2) && !SqlTypeFamily.TIME.contains(op1))) {
            throw new PredicateAnalyzerException("Cannot handle " + call.getKind() + " expression for _id field, " + call);
        }
    }

    /**
     * Examines the operands of a RexCall to check for nested fields and throws an exception if any
     * are found.
     *
     * <p>This check prevents operations (IS_NULL, IS_NOT_NULL) that would produce incorrect results
     * in OpenSearch when pushed down as either DSL queries or scripts.
     *
     * @param call The RexCall to check for nested field operands
     * @throws PredicateAnalyzerException if any nested fields are detected in the operands
     */
    private static void checkForNestedFieldOperands(RexCall call) throws PredicateAnalyzerException {
        boolean conditionContainsNestedField = call.getOperands().stream().map(RexNode::getType).// Nested fields are of type ArraySqlType
        anyMatch(type -> type instanceof ArraySqlType);
        if (conditionContainsNestedField) {
            throw new PredicateAnalyzerException(format(Locale.ROOT, "OpenSearch DSL does not handle %s on nested fields correctly", call.getKind()));
        }
    }
}
