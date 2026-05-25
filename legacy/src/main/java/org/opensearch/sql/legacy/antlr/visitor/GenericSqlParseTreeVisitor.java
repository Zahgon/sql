/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.visitor;

import java.util.List;

/**
 * Generic parse tree visitor without dependency on concrete parse tree class.
 */
public interface GenericSqlParseTreeVisitor<T> {

    default void visitRoot() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void visitQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void endVisitQuery() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitSelect(List<T> items) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitSelectAllColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default void visitAs(String alias, T type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitIndexName(String indexName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitFieldName(String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitFunctionName(String funcName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitOperator(String opName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitString(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitInteger(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitFloat(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitBoolean(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitDate(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitNull() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T visitConvertedType(String text) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    default T defaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
