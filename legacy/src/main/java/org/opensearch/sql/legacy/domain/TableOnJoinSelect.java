/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import java.util.List;

/**
 * Created by Eliran on 28/8/2015.
 */
public class TableOnJoinSelect extends Select {

    private List<Field> connectedFields;

    private List<Field> selectedFields;

    private String alias;

    public TableOnJoinSelect() {
    }

    public List<Field> getConnectedFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectedFields(List<Field> connectedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Field> getSelectedFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectedFields(List<Field> selectedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlias(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
