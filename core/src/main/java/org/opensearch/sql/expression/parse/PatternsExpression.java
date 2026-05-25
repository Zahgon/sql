/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.parse;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.expression.Expression;

/**
 * PatternsExpression with regex filter.
 */
@EqualsAndHashCode(callSuper = true)
@ToString
public class PatternsExpression extends ParseExpression {

    /**
     * Default name of the derived field.
     */
    public static final String DEFAULT_NEW_FIELD = "patterns_field";

    private static final ImmutableSet<Character> DEFAULT_IGNORED_CHARS = ImmutableSet.copyOf("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".chars().mapToObj(c -> (char) c).toArray(Character[]::new));

    private final boolean useCustomPattern;

    @EqualsAndHashCode.Exclude
    private Pattern pattern;

    /**
     * PatternsExpression.
     *
     * @param sourceField source text field
     * @param pattern pattern used for parsing
     * @param identifier derived field
     */
    public PatternsExpression(Expression sourceField, Expression pattern, Expression identifier) {
        super("patterns", sourceField, pattern, identifier);
        String patternStr = pattern.valueOf().stringValue();
        useCustomPattern = !patternStr.isEmpty();
        if (useCustomPattern) {
            this.pattern = Pattern.compile(patternStr);
        }
    }

    @Override
    public ExprValue parseValue(ExprValue value) throws ExpressionEvaluationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get list of derived fields.
     *
     * @param identifier identifier used to generate the field name
     * @return list of names of the derived fields
     */
    public static List<String> getNamedGroupCandidates(String identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
