/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.legacy.antlr.semantic.types.function;

import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.BOOLEAN;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.DATE;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.GEO_POINT;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.INTEGER;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.NUMBER;
import static org.opensearch.sql.legacy.antlr.semantic.types.base.OpenSearchDataType.STRING;
import org.opensearch.sql.legacy.antlr.semantic.types.Type;
import org.opensearch.sql.legacy.antlr.semantic.types.TypeExpression;

/**
 * OpenSearch special scalar functions
 */
public enum OpenSearchScalarFunction implements TypeExpression {

    // this is aggregate function
    DATE_HISTOGRAM,
    DAY_OF_MONTH(func(DATE).to(INTEGER)),
    DAY_OF_YEAR(func(DATE).to(INTEGER)),
    DAY_OF_WEEK(func(DATE).to(INTEGER)),
    // can only be used in SELECT?
    EXCLUDE,
    // need confirm
    EXTENDED_STATS,
    // couldn't find test cases related
    FIELD,
    FILTER,
    GEO_BOUNDING_BOX(func(GEO_POINT, NUMBER, NUMBER, NUMBER, NUMBER).to(BOOLEAN)),
    // optional arg or overloaded spec is required.
    GEO_CELL,
    GEO_DISTANCE(func(GEO_POINT, STRING, NUMBER, NUMBER).to(BOOLEAN)),
    GEO_DISTANCE_RANGE(func(GEO_POINT, STRING, NUMBER, NUMBER).to(BOOLEAN)),
    // ?
    GEO_INTERSECTS,
    // varargs is required for 2nd arg
    GEO_POLYGON,
    // same as date_histogram
    HISTOGRAM,
    HOUR_OF_DAY(func(DATE).to(INTEGER)),
    // same as exclude
    INCLUDE,
    // varargs
    IN_TERMS,
    // slop arg is optional
    MATCHPHRASE(func(STRING, STRING).to(BOOLEAN), func(STRING).to(STRING)),
    MATCH_PHRASE(MATCHPHRASE.specifications()),
    MATCHQUERY(func(STRING, STRING).to(BOOLEAN), func(STRING).to(STRING)),
    MATCH_QUERY(MATCHQUERY.specifications()),
    // or long?
    MINUTE_OF_DAY(func(DATE).to(INTEGER)),
    MINUTE_OF_HOUR(func(DATE).to(INTEGER)),
    MONTH_OF_YEAR(func(DATE).to(INTEGER)),
    // kw arguments
    MULTIMATCH,
    MULTI_MATCH(MULTIMATCH.specifications()),
    // overloaded
    NESTED,
    // ?
    PERCENTILES,
    // ?
    REGEXP_QUERY,
    // need overloaded
    REVERSE_NESTED,
    QUERY(func(STRING).to(BOOLEAN)),
    // aggregate function
    RANGE,
    // semantic problem?
    SCORE,
    SECOND_OF_MINUTE(func(DATE).to(INTEGER)),
    STATS,
    // semantic problem
    TERM,
    // semantic problem
    TERMS,
    // only available in SELECT
    TOPHITS,
    WEEK_OF_YEAR(func(DATE).to(INTEGER)),
    WILDCARDQUERY(func(STRING, STRING).to(BOOLEAN), func(STRING).to(STRING)),
    WILDCARD_QUERY(WILDCARDQUERY.specifications());

    private final TypeExpressionSpec[] specifications;

    OpenSearchScalarFunction(TypeExpressionSpec... specifications) {
        this.specifications = specifications;
    }

    @Override
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TypeExpressionSpec[] specifications() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static TypeExpressionSpec func(Type... argTypes) {
        return new TypeExpressionSpec().map(argTypes);
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
