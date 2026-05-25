/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.parser;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLIdentifierExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLPropertyExpr;
import com.alibaba.druid.sql.ast.expr.SQLTextLiteralExpr;
import java.util.List;
import org.opensearch.sql.legacy.domain.Where;
import org.opensearch.sql.legacy.domain.bucketpath.BucketPath;
import org.opensearch.sql.legacy.domain.bucketpath.Path;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.utils.Util;

/**
 * Created by Eliran on 12/11/2015.
 */
public class NestedType {

    public String field;

    public String path;

    public Where where;

    private boolean reverse;

    private boolean simple;

    private final BucketPath bucketPath = new BucketPath();

    public boolean tryFillFromExpr(SQLExpr expr) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSimple() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReverse() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the name of the Nested Aggregation.
     */
    public String getNestedAggName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Return the name of the Filter Aggregation
     */
    public String getFilterAggName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBucketPath(Path path) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBucketPath() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * <pre>
     * Return true if the filed is the nested filed.
     * For example, the mapping
     * {
     * "projects":{
     * "type": "nested"
     * "properties": {
     * "name": {
     * "type": "text"
     * }
     * }
     * }
     * }
     * <p>
     * If the filed is projects, return true.
     * If the filed is projects.name, return false.
     * </pre>
     */
    public boolean isNestedField() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
