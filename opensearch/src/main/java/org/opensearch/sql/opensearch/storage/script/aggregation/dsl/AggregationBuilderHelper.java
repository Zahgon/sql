/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script.aggregation.dsl;

import static java.util.Collections.emptyMap;
import static org.opensearch.script.Script.DEFAULT_SCRIPT_TYPE;
import static org.opensearch.sql.opensearch.storage.script.CompoundedScriptEngine.COMPOUNDED_LANG_NAME;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;
import org.opensearch.script.Script;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.LiteralExpression;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.opensearch.data.type.OpenSearchTextType;
import org.opensearch.sql.opensearch.storage.script.CompoundedScriptEngine.ScriptEngineType;
import org.opensearch.sql.opensearch.storage.serde.ExpressionSerializer;
import org.opensearch.sql.opensearch.storage.serde.SerializationWrapper;

/**
 * Abstract Aggregation Builder.
 */
@RequiredArgsConstructor
public class AggregationBuilderHelper {

    private final ExpressionSerializer serializer;

    /**
     * Build AggregationBuilder from Expression.
     *
     * @param expression Expression
     * @return AggregationBuilder
     */
    public <T> T build(Expression expression, Function<String, T> fieldBuilder, Function<Script, T> scriptBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
