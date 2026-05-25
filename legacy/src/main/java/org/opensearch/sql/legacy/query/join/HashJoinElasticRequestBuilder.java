/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.join;

import java.util.List;
import java.util.Map;
import org.opensearch.sql.legacy.domain.Field;

/**
 * Created by Eliran on 22/8/2015.
 */
public class HashJoinElasticRequestBuilder extends JoinRequestBuilder {

    private List<List<Map.Entry<Field, Field>>> t1ToT2FieldsComparison;

    private boolean useTermFiltersOptimization;

    public HashJoinElasticRequestBuilder() {
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<List<Map.Entry<Field, Field>>> getT1ToT2FieldsComparison() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setT1ToT2FieldsComparison(List<List<Map.Entry<Field, Field>>> t1ToT2FieldsComparison) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUseTermFiltersOptimization() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUseTermFiltersOptimization(boolean useTermFiltersOptimization) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
