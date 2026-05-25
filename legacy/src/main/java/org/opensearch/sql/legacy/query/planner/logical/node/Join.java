/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.logical.node;

import static com.alibaba.druid.sql.ast.statement.SQLJoinTableSource.JoinType;
import java.util.Map;
import org.opensearch.sql.legacy.query.planner.core.PlanNode;
import org.opensearch.sql.legacy.query.planner.logical.LogicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.node.join.BlockHashJoin;
import org.opensearch.sql.legacy.query.planner.resource.blocksize.BlockSize;

/**
 * Join expression
 */
public class Join implements LogicalOperator {

    private final LogicalOperator left;

    private final LogicalOperator right;

    /**
     * Join type, ex inner join, left join
     */
    private final JoinType type;

    /**
     * Joined columns in ON condition
     */
    private final JoinCondition condition;

    /**
     * Block size calculator
     */
    private final BlockSize blockSize;

    /**
     * Use terms filter optimization or not
     */
    private final boolean isUseTermsFilterOptimization;

    public Join(LogicalOperator left, LogicalOperator right, JoinType joinType, JoinCondition condition, BlockSize blockSize, boolean isUseTermsFilterOptimization) {
        this.left = left;
        this.right = right;
        this.type = joinType;
        this.condition = condition;
        this.blockSize = blockSize;
        this.isUseTermsFilterOptimization = isUseTermsFilterOptimization;
    }

    @Override
    public PlanNode[] children() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T> PhysicalOperator[] toPhysical(Map<LogicalOperator, PhysicalOperator<T>> optimalOps) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JoinCondition conditions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * Join condition in ON clause grouped by OR.
     * <p>
     * For example, "ON (a.name = b.id AND a.age = b.age) OR a.location = b.address"
     * => input list: [
     * [ (a.name, b.id), (a.age, b.age) ],
     * [ (a.location, b.address) ]
     * ]
     * <p>
     * => JoinCondition:
     * leftTableAlias: "a", rightTableAlias: "b"
     * leftColumnNames:  [ ["name", "age"], ["location"] ]
     * rightColumnNames: [ ["id", "age"],   ["address" ] ]
     * </pre>
     */
    public static class JoinCondition {

        private final String leftTableAlias;

        private final String rightTableAlias;

        private final String[][] leftColumnNames;

        private final String[][] rightColumnNames;

        public JoinCondition(String leftTableAlias, String rightTableAlias, int groupSize) {
            this.leftTableAlias = leftTableAlias;
            this.rightTableAlias = rightTableAlias;
            this.leftColumnNames = new String[groupSize][];
            this.rightColumnNames = new String[groupSize][];
        }

        public void addLeftColumnNames(int groupNum, String[] colNames) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public void addRightColumnNames(int groupNum, String[] colNames) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int groupSize() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String leftTableAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String rightTableAlias() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String[] leftColumnNames(int groupNum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public String[] rightColumnNames(int groupNum) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
