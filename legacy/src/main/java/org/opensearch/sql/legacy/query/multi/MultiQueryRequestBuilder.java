/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.query.multi;

import com.alibaba.druid.sql.ast.statement.SQLUnionOperator;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opensearch.action.ActionRequest;
import org.opensearch.action.ActionRequestBuilder;
import org.opensearch.action.search.SearchRequestBuilder;
import org.opensearch.common.xcontent.XContentFactory;
import org.opensearch.core.action.ActionResponse;
import org.opensearch.core.common.bytes.BytesReference;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.core.xcontent.XContentBuilder;
import org.opensearch.sql.legacy.domain.Field;
import org.opensearch.sql.legacy.domain.Select;
import org.opensearch.sql.legacy.query.SqlElasticRequestBuilder;

/**
 * Created by Eliran on 19/8/2016.
 */
public class MultiQueryRequestBuilder implements SqlElasticRequestBuilder {

    private SearchRequestBuilder firstSearchRequest;

    private SearchRequestBuilder secondSearchRequest;

    private final Map<String, String> firstTableFieldToAlias;

    private final Map<String, String> secondTableFieldToAlias;

    private final MultiQuerySelect multiQuerySelect;

    private final SQLUnionOperator relation;

    public MultiQueryRequestBuilder(MultiQuerySelect multiQuerySelect) {
        this.multiQuerySelect = multiQuerySelect;
        this.relation = multiQuerySelect.getOperation();
        this.firstTableFieldToAlias = new HashMap<>();
        this.secondTableFieldToAlias = new HashMap<>();
    }

    @Override
    public ActionRequest request() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String explain() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionResponse get() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ActionRequestBuilder getBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchRequestBuilder getFirstSearchRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SearchRequestBuilder getSecondSearchRequest() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SQLUnionOperator getRelation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFirstSearchRequest(SearchRequestBuilder firstSearchRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSecondSearchRequest(SearchRequestBuilder secondSearchRequest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void fillTableAliases(List<Field> firstTableFields, List<Field> secondTableFields) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void fillTableToAlias(Map<String, String> fieldToAlias, List<Field> fields) {
        for (Field field : fields) {
            if (field.getAlias() != null && !field.getAlias().isEmpty()) {
                fieldToAlias.put(field.getName(), field.getAlias());
            }
        }
    }

    public Map<String, String> getFirstTableFieldToAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getSecondTableFieldToAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Select getOriginalSelect(boolean first) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
