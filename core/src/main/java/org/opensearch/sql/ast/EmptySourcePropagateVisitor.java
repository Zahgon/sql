/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast;

import java.util.Collections;
import java.util.List;
import org.opensearch.sql.ast.tree.Append;
import org.opensearch.sql.ast.tree.AppendCol;
import org.opensearch.sql.ast.tree.Join;
import org.opensearch.sql.ast.tree.Lookup;
import org.opensearch.sql.ast.tree.Relation;
import org.opensearch.sql.ast.tree.TableFunction;
import org.opensearch.sql.ast.tree.UnresolvedPlan;
import org.opensearch.sql.ast.tree.Values;

/**
 * AST nodes visitor simplifies subsearch ast tree with empty source input.
 */
public class EmptySourcePropagateVisitor extends AbstractNodeVisitor<UnresolvedPlan, Void> {

    public static final UnresolvedPlan EMPTY_SOURCE = new Values(Collections.emptyList());

    @Override
    public UnresolvedPlan visitValues(Values node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitRelation(Relation node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Assume future table functions like inputLookup, makeresult command will use this unresolved
    // plan
    @Override
    public UnresolvedPlan visitTableFunction(TableFunction node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitChildren(Node node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAppend(Append node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UnresolvedPlan visitAppendCol(AppendCol node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // TODO: Revisit lookup logic here but for now we don't see use case yet
    @Override
    public UnresolvedPlan visitLookup(Lookup node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Not see use case yet
    @Override
    public UnresolvedPlan visitJoin(Join node, Void context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isEmptySource(UnresolvedPlan plan) {
        return plan instanceof Values && (((Values) plan).getValues() == null || ((Values) plan).getValues().isEmpty());
    }
}
