/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLAggregateOption;
import java.util.Objects;
import org.opensearch.sql.legacy.parser.ChildrenType;
import org.opensearch.sql.legacy.parser.NestedType;

/**
 * @author ansj
 */
public class Field implements Cloneable {

    /**
     * Constant for '*' field in SELECT
     */
    public static final Field STAR = new Field("*", "");

    protected String name;

    protected SQLAggregateOption option;

    private String alias;

    private NestedType nested;

    private ChildrenType children;

    private SQLExpr expression;

    public Field(String name, String alias) {
        this.name = name;
        this.alias = alias;
        this.nested = null;
        this.children = null;
        this.option = null;
    }

    public Field(String name, String alias, NestedType nested, ChildrenType children) {
        this.name = name;
        this.alias = alias;
        this.nested = nested;
        this.children = children;
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlias(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReverseNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNested(NestedType nested) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getNestedPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setChildren(ChildrenType children) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getChildType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAggregationOption(SQLAggregateOption option) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLAggregateOption getOption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if the field is script field.
     */
    public boolean isScriptField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExpression(SQLExpr expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLExpr getExpression() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
