/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * Dedupe operator. Dedupe the input {@link ExprValue} by using the {@link
 * DedupeOperator#dedupeList} The result order follow the input order.
 */
@Getter
@EqualsAndHashCode(callSuper = false)
public class DedupeOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final List<Expression> dedupeList;

    @Getter
    private final Integer allowedDuplication;

    @Getter
    private final Boolean keepEmpty;

    @Getter
    private final Boolean consecutive;

    @EqualsAndHashCode.Exclude
    private final Deduper<List<ExprValue>> deduper;

    @EqualsAndHashCode.Exclude
    private ExprValue next;

    private static final Integer ALL_ONE_DUPLICATION = 1;

    private static final Boolean IGNORE_EMPTY = false;

    private static final Boolean NON_CONSECUTIVE = false;

    private static final Predicate<ExprValue> NULL_OR_MISSING = v -> v.isNull() || v.isMissing();

    private static final Integer SEEN_FIRST_TIME = 1;

    @NonNull
    public DedupeOperator(PhysicalPlan input, List<Expression> dedupeList) {
        this(input, dedupeList, ALL_ONE_DUPLICATION, IGNORE_EMPTY, NON_CONSECUTIVE);
    }

    /**
     * Dedup Constructor.
     *
     * @param input input {@link PhysicalPlan}
     * @param dedupeList list of dedupe {@link Expression}
     * @param allowedDuplication max allowed duplication
     * @param keepEmpty keep empty
     * @param consecutive consecutive mode
     */
    @NonNull
    public DedupeOperator(PhysicalPlan input, List<Expression> dedupeList, Integer allowedDuplication, Boolean keepEmpty, Boolean consecutive) {
        this.input = input;
        this.dedupeList = dedupeList;
        this.allowedDuplication = allowedDuplication;
        this.keepEmpty = keepEmpty;
        this.consecutive = consecutive;
        this.deduper = this.consecutive ? Deduper.consecutiveDeduper() : Deduper.historicalDeduper();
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

    /**
     * Test the {@link ExprValue} should be keep or ignore
     *
     * <p>If any value evaluted by {@link DedupeOperator#dedupeList} is NULL or MISSING, then the *
     * return value is decided by keepEmpty option, default value is ignore.
     *
     * @param value {@link ExprValue}.
     * @return true: keep, false: ignore
     */
    public boolean keep(ExprValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return how many times the dedupeKey has been seen before. The side effect is the seen times
     * will add 1 times after calling this function.
     *
     * @param <K> dedupe key
     */
    @RequiredArgsConstructor
    static class Deduper<K> {

        private final BiFunction<Map<K, Integer>, K, Integer> seenFirstTime;

        private final Map<K, Integer> seenMap = new ConcurrentHashMap<>();

        /**
         * The Historical Deduper monitor the duplicated element with all the seen value.
         */
        public static <K> Deduper<K> historicalDeduper() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The Consecutive Deduper monitor the duplicated element with consecutive seen value. It means
         * only the consecutive duplicated value will be counted.
         */
        public static <K> Deduper<K> consecutiveDeduper() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public int seenTimes(K dedupeKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
