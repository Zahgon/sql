/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import lombok.RequiredArgsConstructor;
import org.opensearch.script.AggregationScript;
import org.opensearch.script.FilterScript;
import org.opensearch.script.ScriptContext;
import org.opensearch.script.ScriptEngine;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.opensearch.storage.script.aggregation.ExpressionAggregationScriptFactory;
import org.opensearch.sql.opensearch.storage.script.filter.ExpressionFilterScriptFactory;
import org.opensearch.sql.opensearch.storage.serde.ExpressionSerializer;

/**
 * Custom expression script engine that supports using core engine expression code in DSL as a new
 * script language just like built-in Painless language.
 */
@RequiredArgsConstructor
public class ExpressionScriptEngine implements ScriptEngine {

    /**
     * Expression script language name.
     */
    public static final String EXPRESSION_LANG_NAME = "opensearch_query_expression";

    /**
     * All supported script contexts and function to create factory from expression.
     */
    private static final Map<ScriptContext<?>, Function<Expression, Object>> CONTEXTS = new ImmutableMap.Builder<ScriptContext<?>, Function<Expression, Object>>().put(FilterScript.CONTEXT, ExpressionFilterScriptFactory::new).put(AggregationScript.CONTEXT, ExpressionAggregationScriptFactory::new).build();

    /**
     * Expression serializer that (de-)serializes expression.
     */
    private final ExpressionSerializer serializer;

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T compile(String scriptName, String scriptCode, ScriptContext<T> context, Map<String, String> params) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ScriptContext<?>> getSupportedContexts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
