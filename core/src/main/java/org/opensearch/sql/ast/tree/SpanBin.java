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
 * AST node representing span-based bin operation. This is the highest priority bin type that uses a
 * fixed span interval. Supports aligntime parameter for time-based fields.
 */
@Getter
@ToString(callSuper = true)
@EqualsAndHashCode(callSuper = true)
public class SpanBin extends Bin {

    private final UnresolvedExpression span;

    // Only valid for time-based fields
    @Nullable
    private final UnresolvedExpression aligntime;

    @Builder
    public SpanBin(UnresolvedExpression field, @Nullable String alias, UnresolvedExpression span, @Nullable UnresolvedExpression aligntime) {
        super(field, alias);
        this.span = span;
        this.aligntime = aligntime;
        validate();
    }

    @Override
    public void validate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
