/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.script;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import java.util.Map;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.volcano.VolcanoPlanner;
import org.apache.calcite.rex.RexBuilder;
import org.opensearch.script.AggregationScript;
import org.opensearch.script.FilterScript;
import org.opensearch.script.ScriptContext;
import org.opensearch.script.ScriptEngine;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.opensearch.storage.serde.DefaultExpressionSerializer;
import org.opensearch.sql.opensearch.storage.serde.SerializationWrapper;
import org.opensearch.sql.opensearch.storage.serde.SerializationWrapper.LangScriptWrapper;

/**
 * Custom expression script engine that supports using core engine expression code in DSL as a new
 * script language just like built-in Painless language.
 */
@RequiredArgsConstructor
public class CompoundedScriptEngine implements ScriptEngine {

    /**
     * Expression script language name.
     */
    public static final String COMPOUNDED_LANG_NAME = "opensearch_compounded_script";

    private static final ExpressionScriptEngine v2ExpressionScriptEngine = new ExpressionScriptEngine(new DefaultExpressionSerializer());

    private final CalciteScriptEngine calciteScriptEngine;

    public CompoundedScriptEngine() {
        RexBuilder rexBuilder = new RexBuilder(OpenSearchTypeFactory.TYPE_FACTORY);
        RelOptCluster cluster = RelOptCluster.create(new VolcanoPlanner(), rexBuilder);
        this.calciteScriptEngine = new CalciteScriptEngine(cluster);
    }

    @Override
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> T compile(String scriptName, String scriptCode, ScriptContext<T> context, Map<String, String> options) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<ScriptContext<?>> getSupportedContexts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public enum ScriptEngineType {

        V2("v2"), CALCITE("calcite");

        private final String type;

        ScriptEngineType(String type) {
            this.type = type;
        }

        public static ScriptEngineType fromString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonCreator
        public static ScriptEngineType fromJson(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonValue
        public String toJson() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
