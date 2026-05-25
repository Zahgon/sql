/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.join;

import java.util.List;
import org.opensearch.action.search.SearchRequestBuilder;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.sql.legacy.domain.Field;
import org.opensearch.sql.legacy.domain.Select;

/**
 * Created by Eliran on 28/8/2015.
 */
public class TableInJoinRequestBuilder {

    private SearchRequestBuilder requestBuilder;

    private String alias;

    private List<Field> returnedFields;

    private Select originalSelect;

    private Integer hintLimit;

    private TimeValue hintJoinTimeout;

    public TableInJoinRequestBuilder() {
    }

    public SearchRequestBuilder getRequestBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRequestBuilder(SearchRequestBuilder requestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAlias(String alias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Field> getReturnedFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReturnedFields(List<Field> returnedFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Select getOriginalSelect() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setOriginalSelect(Select originalSelect) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getHintLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHintLimit(Integer hintLimit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public TimeValue getHintJoinTimeout() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setHintJoinTimeout(TimeValue hintJoinTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
