/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import org.apache.calcite.adapter.enumerable.EnumerableConvention;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.convert.ConverterRule;
import org.opensearch.sql.opensearch.storage.scan.CalciteEnumerableIndexScan;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;

/**
 * Rule to convert a {@link CalciteLogicalIndexScan} to a {@link CalciteEnumerableIndexScan}.
 */
public class EnumerableIndexScanRule extends ConverterRule {

    /**
     * Default configuration.
     */
    public static final Config DEFAULT_CONFIG = Config.INSTANCE.as(Config.class).withConversion(CalciteLogicalIndexScan.class, s -> s.getOsIndex() != null, Convention.NONE, EnumerableConvention.INSTANCE, "EnumerableIndexScanRule").withRuleFactory(EnumerableIndexScanRule::new);

    /**
     * Creates an EnumerableIndexScanRule.
     */
    protected EnumerableIndexScanRule(Config config) {
        super(config);
    }

    @Override
    public boolean matches(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelNode convert(RelNode rel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
