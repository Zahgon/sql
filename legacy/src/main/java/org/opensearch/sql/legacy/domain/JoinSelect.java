/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import com.alibaba.druid.sql.ast.statement.SQLJoinTableSource;
import java.util.List;
import org.opensearch.sql.legacy.domain.hints.Hint;

/**
 * Created by Eliran on 20/8/2015.
 */
public class JoinSelect extends Query {

    private final TableOnJoinSelect firstTable;

    private final TableOnJoinSelect secondTable;

    private Where connectedWhere;

    private List<Hint> hints;

    private List<Condition> connectedConditions;

    private int totalLimit;

    private final int DEAFULT_NUM_OF_RESULTS = 200;

    private SQLJoinTableSource.JoinType joinType;

    public JoinSelect() {
        firstTable = new TableOnJoinSelect();
        secondTable = new TableOnJoinSelect();
        totalLimit = DEAFULT_NUM_OF_RESULTS;
    }

    public Where getConnectedWhere() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectedWhere(Where connectedWhere) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableOnJoinSelect getFirstTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TableOnJoinSelect getSecondTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLJoinTableSource.JoinType getJoinType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJoinType(SQLJoinTableSource.JoinType joinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Hint> getHints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHints(List<Hint> hints) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getTotalLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Condition> getConnectedConditions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConnectedConditions(List<Condition> connectedConditions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTotalLimit(int totalLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
