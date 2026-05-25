/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.planner.physical.node.join;

import static com.alibaba.druid.sql.ast.statement.SQLJoinTableSource.JoinType;
import static org.opensearch.index.query.QueryBuilders.boolQuery;
import static org.opensearch.index.query.QueryBuilders.termsQuery;
import static org.opensearch.sql.legacy.query.planner.logical.node.Join.JoinCondition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.opensearch.common.xcontent.XContentType;
import org.opensearch.core.common.Strings;
import org.opensearch.index.query.BoolQueryBuilder;
import org.opensearch.sql.legacy.query.planner.core.ExecuteParams;
import org.opensearch.sql.legacy.query.planner.physical.PhysicalOperator;
import org.opensearch.sql.legacy.query.planner.physical.Row;
import org.opensearch.sql.legacy.query.planner.physical.estimation.Cost;
import org.opensearch.sql.legacy.query.planner.resource.blocksize.BlockSize;

/**
 * Block-based Hash Join implementation
 */
public class BlockHashJoin<T> extends JoinAlgorithm<T> {

    /**
     * Use terms filter optimization or not
     */
    private final boolean isUseTermsFilterOptimization;

    public BlockHashJoin(PhysicalOperator<T> left, PhysicalOperator<T> right, JoinType type, JoinCondition condition, BlockSize blockSize, boolean isUseTermsFilterOptimization) {
        super(left, right, type, condition, blockSize);
        this.isUseTermsFilterOptimization = isUseTermsFilterOptimization;
    }

    @Override
    public Cost estimate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected void reopenRight() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected List<CombinedRow<T>> probe() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build query for pushed down conditions in ON
     */
    private BoolQueryBuilder queryForPushedDownOnConds() {
        BoolQueryBuilder orQuery = boolQuery();
        Map<String, Collection<Object>>[] rightNameToLeftValuesGroup = hashTable.rightFieldWithLeftValues();
        for (Map<String, Collection<Object>> rightNameToLeftValues : rightNameToLeftValuesGroup) {
            if (LOG.isTraceEnabled()) {
                rightNameToLeftValues.forEach((rightName, leftValues) -> LOG.trace("Right name to left values mapping: {} => {}", rightName, leftValues));
            }
            BoolQueryBuilder andQuery = boolQuery();
            rightNameToLeftValues.forEach((rightName, leftValues) -> andQuery.must(termsQuery(rightName, leftValues)));
            if (LOG.isTraceEnabled()) {
                LOG.trace("Terms filter optimization: {}", Strings.toString(XContentType.JSON, andQuery));
            }
            orQuery.should(andQuery);
        }
        return orQuery;
    }

    /**
     * ******************************************
     *           Getters for Explain
     * *******************************************
     */
    public boolean isUseTermsFilterOptimization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
