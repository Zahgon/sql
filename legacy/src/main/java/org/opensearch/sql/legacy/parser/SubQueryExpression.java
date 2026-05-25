/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import org.opensearch.sql.legacy.domain.Select;

/**
 * Created by Eliran on 3/10/2015.
 */
public class SubQueryExpression {

    private Object[] values;

    private Select select;

    private final String returnField;

    public SubQueryExpression(Select innerSelect) {
        this.select = innerSelect;
        this.returnField = select.getFields().get(0).getName();
        values = null;
    }

    public Object[] getValues() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setValues(Object[] values) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Select getSelect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelect(Select select) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getReturnField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
