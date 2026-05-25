/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.optimizer.pattern;

import com.facebook.presto.matching.Capture;
import com.facebook.presto.matching.Pattern;
import com.facebook.presto.matching.Property;
import com.facebook.presto.matching.PropertyPattern;
import java.util.Optional;
import lombok.experimental.UtilityClass;
import org.opensearch.sql.planner.logical.LogicalAggregation;
import org.opensearch.sql.planner.logical.LogicalEval;
import org.opensearch.sql.planner.logical.LogicalFilter;
import org.opensearch.sql.planner.logical.LogicalHighlight;
import org.opensearch.sql.planner.logical.LogicalLimit;
import org.opensearch.sql.planner.logical.LogicalNested;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.logical.LogicalProject;
import org.opensearch.sql.planner.logical.LogicalRelation;
import org.opensearch.sql.planner.logical.LogicalSort;
import org.opensearch.sql.planner.logical.LogicalWrite;
import org.opensearch.sql.storage.Table;
import org.opensearch.sql.storage.read.TableScanBuilder;

/**
 * Pattern helper class.
 */
@UtilityClass
public class Patterns {

    /**
     * Logical filter with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalFilter> filter(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical aggregate operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalAggregation> aggregate(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical sort operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalSort> sort(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical limit operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalLimit> limit(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical highlight operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalHighlight> highlight(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical nested operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalNested> nested(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical project operator with a given pattern on inner field.
     */
    public static <T extends LogicalPlan> Pattern<LogicalProject> project(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Pattern<LogicalEval> evalCapture() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Pattern for {@link TableScanBuilder} and capture it meanwhile.
     */
    public static Pattern<TableScanBuilder> scanBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * LogicalPlan source {@link Property}.
     */
    public static Property<LogicalPlan, LogicalPlan> source() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Source (children field) with a given pattern.
     */
    @SuppressWarnings("unchecked")
    public static <T extends LogicalPlan> PropertyPattern<LogicalPlan, T> source(Pattern<T> pattern) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical relation with table field.
     */
    public static Property<LogicalPlan, Table> table() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Logical write with table field.
     */
    public static Property<LogicalPlan, Table> writeTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
