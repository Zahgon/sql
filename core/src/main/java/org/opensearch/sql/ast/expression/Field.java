/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.expression;

import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.ast.AbstractNodeVisitor;

@Getter
@ToString
@EqualsAndHashCode(callSuper = false)
public class Field extends UnresolvedExpression {

    private final UnresolvedExpression field;

    private final List<Argument> fieldArgs;

    /**
     * Constructor of Field.
     */
    public Field(UnresolvedExpression field) {
        this(field, Collections.emptyList());
    }

    /**
     * Constructor of Field.
     */
    public Field(UnresolvedExpression field, List<Argument> fieldArgs) {
        this.field = field;
        this.fieldArgs = fieldArgs;
    }

    public boolean hasArgument() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedExpression> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R, C> R accept(AbstractNodeVisitor<R, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
