/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import javax.annotation.Nullable;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.ast.expression.UnresolvedExpression;

/**
 * AST node representing range-only bin operation. This is the fourth priority bin type that uses
 * effective range expansion with magnitude-based width calculation when only start/end parameters
 * are specified.
 */
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class RangeBin extends Bin {

    @Nullable
    private final UnresolvedExpression start;

    @Nullable
    private final UnresolvedExpression end;

    @Builder
    public RangeBin(UnresolvedExpression field, @Nullable String alias, @Nullable UnresolvedExpression start, @Nullable UnresolvedExpression end) {
        super(field, alias);
        // At least one of start/end should be specified
        this.start = start;
        // At least one of start/end should be specified
        this.end = end;
        validate();
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
