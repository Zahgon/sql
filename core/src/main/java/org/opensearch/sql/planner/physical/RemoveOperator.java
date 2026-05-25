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
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.expression.ReferenceExpression;

/**
 * Remove the fields specified in {@link RemoveOperator#removeList} from input.
 */
@ToString
@EqualsAndHashCode(callSuper = false)
public class RemoveOperator extends PhysicalPlan {

    @Getter
    private final PhysicalPlan input;

    @Getter
    private final Set<ReferenceExpression> removeList;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private final Set<String> nameRemoveList;

    /**
     * Todo. This is the temporary solution that add the mapping between string and ref. because when
     * rename the field from input, there we can only get the string field.
     */
    public RemoveOperator(PhysicalPlan input, Set<ReferenceExpression> removeList) {
        this.input = input;
        this.removeList = removeList;
        this.nameRemoveList = removeList.stream().map(ReferenceExpression::getAttr).collect(Collectors.toSet());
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
