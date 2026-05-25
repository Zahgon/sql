/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.planner.physical;

import static org.opensearch.sql.data.type.ExprCoreType.STRUCT;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.expression.ReferenceExpression;
import org.opensearch.sql.storage.bindingtuple.BindingTuple;

/**
 * Rename the binding name in {@link BindingTuple}. The mapping maintain the relation between source
 * and target. it means BindingTuple.resolve(target) = BindingTuple.resolve(source).
 */
@EqualsAndHashCode(callSuper = false)
@ToString
public class RenameOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final Map<ReferenceExpression, ReferenceExpression> mapping;

    /**
     * Todo. This is the temporary solution that add the mapping between string and ref. because when
     * rename the field from input, there we can only get the string field.
     */
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private final Map<String, ReferenceExpression> nameMapping;

    /**
     * Constructor of RenameOperator.
     */
    public RenameOperator(PhysicalPlan input, Map<ReferenceExpression, ReferenceExpression> mapping) {
        this.input = input;
        this.mapping = mapping;
        this.nameMapping = mapping.entrySet().stream().collect(Collectors.toMap(entry -> entry.getKey().getAttr(), entry -> entry.getValue()));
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
}
