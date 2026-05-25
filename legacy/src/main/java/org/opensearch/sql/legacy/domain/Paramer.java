/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.domain;

import com.alibaba.druid.sql.ast.SQLExpr;
import com.alibaba.druid.sql.ast.expr.SQLBinaryOpExpr;
import com.alibaba.druid.sql.ast.expr.SQLCharExpr;
import com.alibaba.druid.sql.ast.expr.SQLMethodInvokeExpr;
import com.alibaba.druid.sql.ast.expr.SQLNumericLiteralExpr;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.opensearch.core.common.Strings;
import org.opensearch.core.xcontent.ToXContent;
import org.opensearch.index.query.MatchPhraseQueryBuilder;
import org.opensearch.index.query.MatchQueryBuilder;
import org.opensearch.index.query.MultiMatchQueryBuilder;
import org.opensearch.index.query.Operator;
import org.opensearch.index.query.QueryStringQueryBuilder;
import org.opensearch.index.query.WildcardQueryBuilder;
import org.opensearch.sql.legacy.exception.SqlParseException;
import org.opensearch.sql.legacy.utils.Util;

public class Paramer {

    public String analysis;

    public Float boost;

    public String value;

    public Integer slop;

    public final Map<String, Float> fieldsBoosts = new HashMap<>();

    public String type;

    public Float tieBreaker;

    public Operator operator;

    public String default_field;

    public static Paramer parseParamer(SQLMethodInvokeExpr method) throws SqlParseException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToXContent fullParamer(MatchPhraseQueryBuilder query, Paramer paramer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToXContent fullParamer(MatchQueryBuilder query, Paramer paramer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToXContent fullParamer(WildcardQueryBuilder query, Paramer paramer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToXContent fullParamer(QueryStringQueryBuilder query, Paramer paramer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ToXContent fullParamer(MultiMatchQueryBuilder query, Paramer paramer) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
