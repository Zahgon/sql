/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression;

import java.util.Arrays;
import org.opensearch.sql.ast.expression.SpanUnit;
import org.opensearch.sql.data.model.ExprShortValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.aggregation.Aggregator;
import org.opensearch.sql.expression.aggregation.NamedAggregator;
import org.opensearch.sql.expression.conditional.cases.CaseClause;
import org.opensearch.sql.expression.conditional.cases.WhenClause;
import org.opensearch.sql.expression.function.BuiltinFunctionName;
import org.opensearch.sql.expression.function.BuiltinFunctionRepository;
import org.opensearch.sql.expression.function.FunctionImplementation;
import org.opensearch.sql.expression.function.FunctionProperties;
import org.opensearch.sql.expression.parse.GrokExpression;
import org.opensearch.sql.expression.parse.ParseExpression;
import org.opensearch.sql.expression.parse.PatternsExpression;
import org.opensearch.sql.expression.parse.RegexExpression;
import org.opensearch.sql.expression.span.SpanExpression;
import org.opensearch.sql.expression.window.ranking.RankingWindowFunction;

public class DSL {

    private DSL() {
    }

    public static LiteralExpression literal(Byte value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Short value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Integer value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Long value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Float value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Double value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(Boolean value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LiteralExpression literal(ExprValue value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a number to {@link LiteralExpression}.
     */
    public static LiteralExpression literal(Number value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ReferenceExpression ref(String ref, ExprType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrap a named expression if not yet. The intent is that different languages may use Alias or not
     * when building AST. This caused either named or unnamed expression is resolved by analyzer. To
     * make unnamed expression acceptable for logical project, it is required to wrap it by named
     * expression here before passing to logical project.
     *
     * @param expression expression
     * @return expression if named already or expression wrapped by named expression.
     */
    public static NamedExpression named(Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NamedExpression named(String name, Expression expression) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Deprecated
    public static NamedExpression named(String name, Expression expression, String alias) {
        return new NamedExpression(name, expression, alias);
    }

    public static NamedAggregator named(String name, Aggregator aggregator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NamedArgumentExpression namedArgument(String argName, Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static NamedArgumentExpression namedArgument(String name, String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static GrokExpression grok(Expression sourceField, Expression pattern, Expression identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RegexExpression regex(Expression sourceField, Expression pattern, Expression identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PatternsExpression patterns(Expression sourceField, Expression pattern, Expression identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static SpanExpression span(Expression field, Expression value, String unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression abs(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression add(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression addFunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ceil(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ceiling(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression conv(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression crc32(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression divide(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression divideFunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression euler(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression exp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression expm1(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression floor(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ln(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression log(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression log10(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression log2(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression mod(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression modulus(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression modulusFunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression multiply(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression multiplyFunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression pi(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression pow(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression power(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression rand(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression rint(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression round(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sign(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression signum(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sinh(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sqrt(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression cbrt(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression position(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression truncate(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression acos(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression asin(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression atan(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression atan2(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression cos(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression cosh(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression cot(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression degrees(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression radians(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sin(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression subtract(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression subtractFunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression tan(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression convert_tz(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression date(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression datetime(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression date_add(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression day(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression dayname(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression dayofmonth(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression dayofweek(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression dayofyear(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression day_of_month(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression day_of_year(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression day_of_week(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression extract(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression extract(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression from_days(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression get_format(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression hour(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression hour_of_day(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression last_day(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression microsecond(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression minute(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression minute_of_day(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression minute_of_hour(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression month(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression month_of_year(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression monthname(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression quarter(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression second(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression second_of_minute(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression time(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression time_to_sec(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression timestamp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression timestamp(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression date_format(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression to_days(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression to_seconds(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression to_seconds(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression week(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression weekday(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression weekofyear(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression week_of_year(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression year(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression yearweek(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression str_to_date(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sec_to_time(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression substr(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression substring(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ltrim(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression rtrim(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression trim(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression upper(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression lower(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression regexp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression cidrmatch(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression concat(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression concat_ws(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression length(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression strcmp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression right(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression left(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ascii(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression locate(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression replace(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression reverse(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression and(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression or(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression xor(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression nested(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression not(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression equal(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression equal(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression notequal(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression notequal(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression less(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression less(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression lte(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression lte(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression greater(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression greater(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression gte(FunctionProperties fp, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression gte(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression like(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression notLike(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression jsonValid(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression stringToJson(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator avg(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator sum(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator count(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator distinctCount(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator varSamp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator varPop(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator stddevSamp(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator stddevPop(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator take(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RankingWindowFunction rowNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RankingWindowFunction rank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RankingWindowFunction denseRank() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator min(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator max(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * OpenSearch uses T-Digest to approximate percentile, so PERCENTILE and PERCENTILE_APPROX are the
     * same function.
     */
    public static Aggregator percentile(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Aggregator percentileApprox(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Aggregator aggregate(BuiltinFunctionName functionName, Expression... expressions) {
        return compile(FunctionProperties.None, functionName, expressions);
    }

    public static FunctionExpression isnull(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression is_null(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression isnotnull(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression ifnull(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression nullif(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression iffunction(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Expression cases(Expression defaultResult, WhenClause... whenClauses) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static WhenClause when(Expression condition, Expression result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression interval(Expression value, Expression unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castString(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castByte(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castShort(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castInt(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castLong(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castFloat(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castDouble(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castBoolean(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castDate(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castTime(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castTimestamp(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castIp(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression castJson(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression typeof(Expression value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression match(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression match_phrase(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression match_phrase_prefix(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression multi_match(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression simple_query_string(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression query(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression query_string(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression match_bool_prefix(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression wildcard_query(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression score(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression scorequery(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression score_query(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression now(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression current_timestamp(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression localtimestamp(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression localtime(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression sysdate(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression curtime(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression current_time(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression curdate(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression current_date(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression time_format(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression timestampadd(Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression timestampadd(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression timestampdiff(FunctionProperties functionProperties, Expression... expressions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression utc_date(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression utc_time(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression utc_timestamp(FunctionProperties functionProperties, Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression geoip(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FunctionExpression brain(Expression... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    private static <T extends FunctionImplementation> T compile(FunctionProperties functionProperties, BuiltinFunctionName bfn, Expression... args) {
        return (T) BuiltinFunctionRepository.getInstance().compile(functionProperties, bfn.getName(), Arrays.asList(args));
    }
}
