/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprValue;

/**
 * The limit operator sets a window, to and block the rows out of the window and allow only the
 * result subset within this window to the output.
 *
 * <p>The result subset is enframed from original result with {@link LimitOperator#offset} as the
 * offset and {@link LimitOperator#limit} as the size, thus the output is the subset of the original
 * result set that has indices from {index + 1} to {index + limit}. Special cases might occur where
 * the result subset has a size smaller than expected {limit}, it occurs when the original result
 * set has a size smaller than {index + limit}, or even not greater than the offset. The latter
 * results in an empty output.
 */
@RequiredArgsConstructor
@Getter
@ToString
@EqualsAndHashCode(callSuper = false)
public class LimitOperator extends PhysicalPlan {

    private final PhysicalPlan input;

    private final Integer limit;

    private final Integer offset;

    private Integer count = 0;

    @Override
    public void open() {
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
    public <R, C> R accept(PhysicalPlanNodeVisitor<R, C> visitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<PhysicalPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
