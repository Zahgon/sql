/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import com.alibaba.druid.sql.ast.expr.SQLAggregateOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opensearch.sql.legacy.parser.NestedType;
import org.opensearch.sql.legacy.utils.Util;

/**
 * @author ansj
 */
public class MethodField extends Field {

    private List<KVValue> params = null;

    public MethodField(String name, List<KVValue> params, SQLAggregateOption option, String alias) {
        super(name, alias);
        this.params = params;
        this.option = option;
        if (alias == null || alias.trim().length() == 0) {
            Map<String, Object> paramsAsMap = this.getParamsAsMap();
            if (paramsAsMap.containsKey("alias")) {
                this.setAlias(paramsAsMap.get("alias").toString());
            } else {
                this.setAlias(this.toString());
            }
        }
    }

    public List<KVValue> getParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Object> getParamsAsMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isReverseNested() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getNestedPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isChildren() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getChildType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isScriptField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
