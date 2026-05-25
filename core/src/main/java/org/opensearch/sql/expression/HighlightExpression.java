/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import lombok.Getter;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.env.Environment;
import org.opensearch.sql.expression.function.BuiltinFunctionName;

/**
 * Highlight Expression.
 */
@Getter
public class HighlightExpression extends FunctionExpression {

    public static final String HIGHLIGHT_FIELD = "_highlight";

    private final Expression highlightField;

    private final ExprType type;

    /**
     * HighlightExpression Constructor.
     *
     * @param highlightField : Highlight field for expression.
     */
    public HighlightExpression(Expression highlightField) {
        super(BuiltinFunctionName.HIGHLIGHT.getName(), List.of(highlightField));
        this.highlightField = highlightField;
        this.type = this.highlightField.toString().contains("*") ? ExprCoreType.STRUCT : ExprCoreType.ARRAY;
    }

    /**
     * Return collection value matching highlight field.
     *
     * @param valueEnv : Dataset to parse value from.
     * @return : collection value of highlight fields.
     */
    @Override
    public ExprValue valueOf(Environment<Expression, ExprValue> valueEnv) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get type for HighlightExpression.
     *
     * @return : Expression type.
     */
    @Override
    public ExprType type() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(ExpressionNodeVisitor<T, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if field matches the wildcard pattern used in highlight query.
     *
     * @param field Highlight selected field for query
     * @param pattern Wildcard regex to match field against
     * @return True if field matches wildcard pattern
     */
    private boolean matchesHighlightRegex(String field, String pattern) {
        Pattern p = Pattern.compile(pattern.replace("*", ".*"));
        Matcher matcher = p.matcher(field);
        return matcher.matches();
    }
}
