/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Streams;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.ast.tree.RareTopN.CommandType;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * Group the all the input {@link BindingTuple} by {@link RareTopNOperator#groupByExprList},
 * Calculate the rare result by using the {@link RareTopNOperator#fieldExprList}.
 */
@ToString
@EqualsAndHashCode(callSuper = false)
public class RareTopNOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final CommandType commandType;

    @Getter
    private final Integer noOfResults;

    @Getter
    private final List<Expression> fieldExprList;

    @Getter
    private final List<Expression> groupByExprList;

    @EqualsAndHashCode.Exclude
    private final Group group;

    @EqualsAndHashCode.Exclude
    private Iterator<ExprValue> iterator;

    private static final Integer DEFAULT_NO_OF_RESULTS = 10;

    public RareTopNOperator(PhysicalPlan input, CommandType commandType, List<Expression> fieldExprList, List<Expression> groupByExprList) {
        this(input, commandType, DEFAULT_NO_OF_RESULTS, fieldExprList, groupByExprList);
    }

    /**
     * RareTopNOperator Constructor.
     *
     * @param input Input {@link PhysicalPlan}
     * @param commandType Enum for Rare/TopN command.
     * @param noOfResults Number of results
     * @param fieldExprList List of {@link Expression}
     * @param groupByExprList List of group by {@link Expression}
     */
    public RareTopNOperator(PhysicalPlan input, CommandType commandType, int noOfResults, List<Expression> fieldExprList, List<Expression> groupByExprList) {
        this.input = input;
        this.commandType = commandType;
        this.noOfResults = noOfResults;
        this.fieldExprList = fieldExprList;
        this.groupByExprList = groupByExprList;
        this.group = new Group();
    }

    @Override
    public <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PhysicalPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean hasNext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprValue next() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void open() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @RequiredArgsConstructor
    public class Group {

        private final Map<Key, Map<Key, Integer>> groupListMap = new HashMap<>();

        /**
         * Push the BindingTuple to Group.
         */
        public void push(ExprValue inputValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Get the list of {@link BindingTuple} for each group.
         */
        public List<ExprValue> result() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Get a list of result.
         */
        public List<Key> find(Map<Key, Integer> map) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Key.
     */
    @EqualsAndHashCode
    @VisibleForTesting
    public class Key {

        private final List<ExprValue> valueList;

        /**
         * Key constructor.
         */
        public Key(ExprValue value, List<Expression> exprList) {
            this.valueList = exprList.stream().map(expr -> expr.valueOf(value.bindingTuples())).collect(Collectors.toList());
        }

        /**
         * Return the Map of key and key value.
         */
        public Map<String, ExprValue> keyMap(List<Expression> exprList) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
