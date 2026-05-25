/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;

/**
 * Logical plan node for Multisearch operation. Combines results from multiple search queries.
 */
@Getter
@ToString
@EqualsAndHashCode(callSuper = false)
public class Multisearch extends UnresolvedPlan {

    private UnresolvedPlan child;

    private final List<UnresolvedPlan> subsearches;

    public Multisearch(List<UnresolvedPlan> subsearches) {
        this.subsearches = subsearches;
    }

    @Override
    public Multisearch attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
