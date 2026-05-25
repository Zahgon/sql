/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.rules;

import org.apache.calcite.adapter.enumerable.EnumerableConvention;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptRuleCall;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.plan.volcano.RelSubset;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.convert.ConverterRule;
import org.opensearch.sql.calcite.plan.rel.LogicalGraphLookup;
import org.opensearch.sql.opensearch.storage.OpenSearchIndex;
import org.opensearch.sql.opensearch.storage.scan.AbstractCalciteIndexScan;
import org.opensearch.sql.opensearch.storage.scan.CalciteEnumerableGraphLookup;

/**
 * Rule to convert a {@link LogicalGraphLookup} to a {@link CalciteEnumerableGraphLookup}.
 */
public class EnumerableGraphLookupRule extends ConverterRule {

    /**
     * Default configuration.
     */
    public static final Config DEFAULT_CONFIG = Config.INSTANCE.as(Config.class).withConversion(LogicalGraphLookup.class, Convention.NONE, EnumerableConvention.INSTANCE, "EnumerableGraphLookupRule").withRuleFactory(EnumerableGraphLookupRule::new);

    /**
     * Creates an EnumerableGraphLookupRule.
     */
    protected EnumerableGraphLookupRule(Config config) {
        super(config);
    }

    @Override
    public boolean matches(RelOptRuleCall call) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Recursively extracts OpenSearchIndex from a RelNode by traversing down to find the index scan.
     *
     * @param node The RelNode to extract from
     * @return The OpenSearchIndex, or null if not found
     */
    private static OpenSearchIndex extractOpenSearchIndex(RelNode node) {
        if (node instanceof AbstractCalciteIndexScan scan) {
            return scan.getOsIndex();
        }
        if (node instanceof RelSubset subset) {
            return extractOpenSearchIndex(subset.getOriginal());
        }
        // Recursively check inputs
        for (RelNode input : node.getInputs()) {
            OpenSearchIndex index = extractOpenSearchIndex(input);
            if (index != null) {
                return index;
            }
        }
        return null;
    }

    @Override
    public RelNode convert(RelNode rel) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
