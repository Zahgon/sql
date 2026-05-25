/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import static com.alibaba.druid.sql.ast.statement.SQLJoinTableSource.JoinType;
import static org.opensearch.sql.legacy.domain.Field.STAR;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.opensearch.sql.legacy.domain.hints.Hint;
import org.opensearch.sql.legacy.parser.SubQueryExpression;

/**
 * sql select
 *
 * @author ansj
 */
public class Select extends Query {

    /**
     * Using this functions will cause query to execute as aggregation.
     */
    private static final Set<String> AGGREGATE_FUNCTIONS = ImmutableSet.of("SUM", "MAX", "MIN", "AVG", "TOPHITS", "COUNT", "STATS", "EXTENDED_STATS", "PERCENTILES", "SCRIPTED_METRIC");

    private final List<Hint> hints = new ArrayList<>();

    private final List<Field> fields = new ArrayList<>();

    private final List<List<Field>> groupBys = new ArrayList<>();

    private Having having;

    private final List<Order> orderBys = new ArrayList<>();

    private int offset;

    private Integer rowCount;

    private boolean containsSubQueries;

    private List<SubQueryExpression> subQueries;

    private boolean selectAll = false;

    private JoinType nestedJoinType = JoinType.COMMA;

    public boolean isQuery = false;

    public boolean isAggregate = false;

    public static final int DEFAULT_LIMIT = 200;

    public Select() {
    }

    public List<Field> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOffset(int offset) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRowCount(Integer rowCount) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGroupBy(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addGroupBy(List<Field> fields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<List<Field>> getGroupBys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Having getHaving() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHaving(Having having) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Order> getOrderBys() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getOffset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getRowCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addOrderBy(String nestedPath, String name, String type, Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addField(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Hint> getHints() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JoinType getNestedJoinType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNestedJoinType(JoinType nestedJoinType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fillSubQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void fillSubQueriesFromWhereRecursive(Where where) {
        if (where == null) {
            return;
        }
        if (where instanceof Condition) {
            Condition condition = (Condition) where;
            if (condition.getValue() instanceof SubQueryExpression) {
                this.subQueries.add((SubQueryExpression) condition.getValue());
                this.containsSubQueries = true;
            }
            if (condition.getValue() instanceof Object[]) {
                for (Object o : (Object[]) condition.getValue()) {
                    if (o instanceof SubQueryExpression) {
                        this.subQueries.add((SubQueryExpression) o);
                        this.containsSubQueries = true;
                    }
                }
            }
        } else {
            for (Where innerWhere : where.getWheres()) {
                fillSubQueriesFromWhereRecursive(innerWhere);
            }
        }
    }

    public boolean containsSubQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<SubQueryExpression> getSubQueries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isOrderdSelect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelectAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
