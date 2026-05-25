/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.CollectionUDF;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.linq4j.tree.Types;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * MapAppend function that merges two maps. All the values will be converted to list for type
 * consistency.
 */
public class MapAppendFunctionImpl extends ImplementorUDF {

    public MapAppendFunctionImpl() {
        super(new MapAppendImplementor(), NullPolicy.ALL);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MapAppendImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static Object mapAppend(Object map1, Object map2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> verifyMap(Object map) {
        if (!(map instanceof Map)) {
            throw new IllegalArgumentException("MAP_APPEND function requires both arguments to be MAP type");
        }
        return (Map<String, Object>) map;
    }

    static Map<String, Object> mapAppendImpl(Map<String, Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static Map<String, Object> mapAppendImpl(Map<String, Object> firstMap, Map<String, Object> secondMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Set<String> mergeKeys(Map<String, Object> firstMap, Map<String, Object> secondMap) {
        Set<String> keys = new HashSet<>();
        keys.addAll(firstMap.keySet());
        keys.addAll(secondMap.keySet());
        return keys;
    }
}
