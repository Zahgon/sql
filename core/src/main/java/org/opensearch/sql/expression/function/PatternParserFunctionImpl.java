/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import com.google.common.collect.ImmutableMap;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexImpTable;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.function.Parameter;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Types;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.schema.impl.ScalarFunctionImpl;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.ReturnTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.logging.log4j.util.Strings;
import org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils;
import org.opensearch.sql.common.patterns.BrainLogParser;
import org.opensearch.sql.common.patterns.PatternUtils;
import org.opensearch.sql.common.patterns.PatternUtils.ParseResult;

public class PatternParserFunctionImpl extends ImplementorUDF {

    private static final Map<String, Object> EMPTY_RESULT = ImmutableMap.of(PatternUtils.PATTERN, "", PatternUtils.TOKENS, Collections.emptyMap());

    protected PatternParserFunctionImpl() {
        super(new PatternParserImplementor(), NullPolicy.NONE);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class PatternParserImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private Method resolveEvaluationMethod(RelDataType inputType) {
            if (inputType.getSqlTypeName() == SqlTypeName.VARCHAR) {
                return getMethod(String.class, "evalField");
            }
            RelDataType componentType = inputType.getComponentType();
            return (componentType.getSqlTypeName() == SqlTypeName.MAP) ? Types.lookupMethod(PatternParserFunctionImpl.class, "evalAgg", String.class, Objects.class, Boolean.class) : getMethod(List.class, "evalSamples");
        }

        private Method getMethod(Class<?> paramType, String methodName) {
            return Types.lookupMethod(PatternParserFunctionImpl.class, methodName, String.class, paramType);
        }
    }

    /*
   * A simple and general label pattern algorithm given aggregated patterns, which is adopted from
   * Drain algorithm(see https://ieeexplore.ieee.org/document/8029742).
   */
    public static Object evalAgg(@Parameter(name = "field") String field, @Parameter(name = "aggObject") Object aggObject, @Parameter(name = "showNumberedToken") Boolean showNumberedToken) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object evalField(@Parameter(name = "pattern") String pattern, @Parameter(name = "field") String field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Object evalSamples(@Parameter(name = "pattern") String pattern, @Parameter(name = "sample_logs") List<String> sampleLogs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static List<String> findBestCandidate(List<List<String>> candidates, List<String> tokens) {
        return candidates.stream().max(Comparator.comparingDouble(candidate -> calculateScore(tokens, candidate))).orElse(null);
    }

    private static float calculateScore(List<String> tokens, List<String> candidate) {
        int score = 0;
        for (int i = 0; i < tokens.size(); i++) {
            String preprocessedToken = tokens.get(i);
            String candidateToken = candidate.get(i);
            if (Objects.equals(preprocessedToken, candidateToken)) {
                score += 1;
            } else if (preprocessedToken.startsWith("<*") && candidateToken.startsWith("<token")) {
                score += 1;
            }
        }
        return (float) score / tokens.size();
    }
}
