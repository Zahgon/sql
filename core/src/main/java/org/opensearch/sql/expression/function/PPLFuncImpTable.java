/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import static org.apache.calcite.sql.SqlJsonConstructorNullClause.NULL_ON_NULL;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.TYPE_FACTORY;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.getLegacyTypeName;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ABS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ACOS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ADD;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ADDDATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ADDFUNCTION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ADDTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.AND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ARRAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ARRAY_COMPACT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ARRAY_LENGTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ARRAY_SLICE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ASCII;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ASIN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ATAN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ATAN2;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.AUTO;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.AVG;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CBRT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CEIL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CEILING;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CIDRMATCH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.COALESCE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CONCAT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CONCAT_WS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CONV;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CONVERT_TZ;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.COS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.COSH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.COT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.COUNT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CRC32;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CURDATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CURRENT_DATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CURRENT_TIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CURRENT_TIMESTAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.CURTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATEDIFF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATETIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATE_ADD;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATE_FORMAT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DATE_SUB;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAYNAME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAYOFMONTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAYOFWEEK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAYOFYEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAY_OF_MONTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAY_OF_WEEK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DAY_OF_YEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DEGREES;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DIVIDE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DIVIDEFUNCTION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.DUR2SEC;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.E;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EARLIEST;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EQUAL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EXISTS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EXP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EXPM1;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.EXTRACT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FILTER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FIRST;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FLOOR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FORALL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FROM_DAYS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.FROM_UNIXTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.GET_FORMAT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.GREATER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.GTE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.HOUR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.HOUR_OF_DAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IFNULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ILIKE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_GROK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_ITEM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_PARSE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_PATTERN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_PATTERN_PARSER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_REGEXP_REPLACE_5;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_REGEXP_REPLACE_PG_4;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.INTERNAL_TRANSLATE3;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ISNULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_BLANK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_EMPTY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_NOT_NULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_NULL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.IS_PRESENT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_APPEND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_ARRAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_ARRAY_LENGTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_DELETE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_EXTEND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_EXTRACT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_EXTRACT_ALL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_KEYS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_OBJECT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_SET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.JSON_VALID;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LAST;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LAST_DAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LATEST;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LEFT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LENGTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LESS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LIKE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LIST;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOCALTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOCALTIMESTAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOCATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOG;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOG10;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOG2;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LOWER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LTE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.LTRIM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAKEDATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAKETIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAP_APPEND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAP_CONCAT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAP_REMOVE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCHPHRASE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCHPHRASEQUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCHQUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCH_BOOL_PREFIX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCH_PHRASE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCH_PHRASE_PREFIX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MATCH_QUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MAX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MD5;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MEDIAN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MEMK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MICROSECOND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MIN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MINSPAN_BUCKET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MINUTE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MINUTE_OF_DAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MINUTE_OF_HOUR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MKTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MOD;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MODULUS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MODULUSFUNCTION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MONTH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MONTHNAME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MONTH_OF_YEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MSTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MULTIMATCH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MULTIMATCHQUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MULTIPLY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MULTIPLYFUNCTION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MULTI_MATCH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVAPPEND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVDEDUP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVFIND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVINDEX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVJOIN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVMAP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.MVZIP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NOT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NOTEQUAL;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NOW;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NULLIF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.NUM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.OR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.PERCENTILE_APPROX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.PERIOD_ADD;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.PERIOD_DIFF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.PI;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.POSITION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.POW;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.POWER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.QUARTER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.QUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.QUERY_STRING;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RADIANS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RAND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RANGE_BUCKET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REDUCE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REGEXP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REGEXP_MATCH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REPLACE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REVERSE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REX_EXTRACT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REX_EXTRACT_MULTI;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.REX_OFFSET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RIGHT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RINT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RMCOMMA;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RMUNIT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.ROUND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.RTRIM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SCALAR_MAX;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SCALAR_MIN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SECOND;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SECOND_OF_MINUTE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SEC_TO_TIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SHA1;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SHA2;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SIGN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SIGNUM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SIMPLE_QUERY_STRING;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SIN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SINH;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SPAN;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SPAN_BUCKET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SPLIT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SQRT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.STDDEV_POP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.STDDEV_SAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.STRCMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.STRFTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.STR_TO_DATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBDATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBSTR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBSTRING;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBTIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBTRACT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUBTRACTFUNCTION;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SUM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.SYSDATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TAKE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIMEDIFF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIMESTAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIMESTAMPADD;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIMESTAMPDIFF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIME_FORMAT;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TIME_TO_SEC;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TONUMBER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TOSTRING;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TO_DAYS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TO_SECONDS;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TRANSFORM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TRIM;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TRUNCATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.TYPEOF;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.UNIX_TIMESTAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.UPPER;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.UTC_DATE;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.UTC_TIME;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.UTC_TIMESTAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.VALUES;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.VARPOP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.VARSAMP;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WEEK;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WEEKDAY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WEEKOFYEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WEEK_OF_YEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WIDTH_BUCKET;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WILDCARDQUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.WILDCARD_QUERY;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.XOR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.YEAR;
import static org.opensearch.sql.expression.function.BuiltinFunctionName.YEARWEEK;
import com.google.common.collect.ImmutableMap;
import inet.ipaddr.IPAddress;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.apache.calcite.avatica.util.ByteString;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexLambda;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.SqlAggFunction;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.fun.SqlLibraryOperators;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.fun.SqlTrimFunction.Flag;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.FamilyOperandTypeChecker;
import org.apache.calcite.sql.type.ImplicitCastOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.SameOperandTypeChecker;
import org.apache.calcite.sql.type.SqlOperandTypeChecker;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.validate.SqlUserDefinedAggFunction;
import org.apache.calcite.sql.validate.SqlUserDefinedFunction;
import org.apache.calcite.tools.RelBuilder;
import org.apache.commons.lang3.tuple.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.calcite.utils.PlanUtils;
import org.opensearch.sql.calcite.utils.UserDefinedFunctionUtils;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.expression.function.CollectionUDF.MVIndexFunctionImp;
import org.opensearch.sql.utils.IPUtils;

public class PPLFuncImpTable {

    private static final Logger logger = LogManager.getLogger(PPLFuncImpTable.class);

    /**
     * A lambda function interface which could apply parameters to get AggCall.
     */
    @FunctionalInterface
    public interface AggHandler {

        RelBuilder.AggCall apply(boolean distinct, RexNode field, List<RexNode> argList, CalcitePlanContext context);
    }

    public interface FunctionImp {

        RelDataType ANY_TYPE = TYPE_FACTORY.createSqlType(SqlTypeName.ANY);

        RexNode resolve(RexBuilder builder, RexNode... args);
    }

    public interface FunctionImp1 extends FunctionImp {

        RexNode resolve(RexBuilder builder, RexNode arg1);

        @Override
        default RexNode resolve(RexBuilder builder, RexNode... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public interface FunctionImp2 extends FunctionImp {

        RexNode resolve(RexBuilder builder, RexNode arg1, RexNode arg2);

        @Override
        default RexNode resolve(RexBuilder builder, RexNode... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public interface FunctionImp3 extends FunctionImp {

        RexNode resolve(RexBuilder builder, RexNode arg1, RexNode arg2, RexNode arg3);

        @Override
        default RexNode resolve(RexBuilder builder, RexNode... args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * The singleton instance.
     */
    public static final PPLFuncImpTable INSTANCE;

    static {
        final Builder builder = new Builder();
        builder.populate();
        final AggBuilder aggBuilder = new AggBuilder();
        aggBuilder.populate();
        INSTANCE = new PPLFuncImpTable(builder, aggBuilder);
    }

    /**
     * The registry for built-in functions. Functions defined by the PPL specification, whose
     * implementations are independent of any specific data storage, should be registered here
     * internally.
     */
    private final ImmutableMap<BuiltinFunctionName, List<Pair<CalciteFuncSignature, FunctionImp>>> functionRegistry;

    /**
     * The external function registry. Functions whose implementations depend on a specific data
     * engine should be registered here. This reduces coupling between the core module and particular
     * storage backends.
     */
    private final Map<BuiltinFunctionName, List<Pair<CalciteFuncSignature, FunctionImp>>> externalFunctionRegistry;

    /**
     * The registry for built-in agg functions. Agg Functions defined by the PPL specification, whose
     * implementations are independent of any specific data storage, should be registered here
     * internally.
     */
    private final ImmutableMap<BuiltinFunctionName, Pair<CalciteFuncSignature, AggHandler>> aggFunctionRegistry;

    /**
     * The external agg function registry. Agg Functions whose implementations depend on a specific
     * data engine should be registered here. This reduces coupling between the core module and
     * particular storage backends.
     */
    private final Map<BuiltinFunctionName, Pair<CalciteFuncSignature, AggHandler>> aggExternalFunctionRegistry;

    private PPLFuncImpTable(Builder builder, AggBuilder aggBuilder) {
        final ImmutableMap.Builder<BuiltinFunctionName, List<Pair<CalciteFuncSignature, FunctionImp>>> mapBuilder = ImmutableMap.builder();
        builder.map.forEach((k, v) -> mapBuilder.put(k, List.copyOf(v)));
        this.functionRegistry = ImmutableMap.copyOf(mapBuilder.build());
        this.externalFunctionRegistry = new ConcurrentHashMap<>();
        final ImmutableMap.Builder<BuiltinFunctionName, Pair<CalciteFuncSignature, AggHandler>> aggMapBuilder = ImmutableMap.builder();
        aggBuilder.map.forEach(aggMapBuilder::put);
        this.aggFunctionRegistry = ImmutableMap.copyOf(aggMapBuilder.build());
        this.aggExternalFunctionRegistry = new ConcurrentHashMap<>();
    }

    /**
     * Register an operator from external services dynamically.
     *
     * @param functionName the name of the function, has to be defined in BuiltinFunctionName
     * @param operator a SqlOperator representing an externally implemented function
     */
    public void registerExternalOperator(BuiltinFunctionName functionName, SqlOperator operator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Register an external aggregate operator dynamically.
     *
     * @param functionName the name of the function, has to be defined in BuiltinFunctionName
     * @param aggFunction a SqlUserDefinedAggFunction representing the aggregate function
     *     implementation
     */
    public void registerExternalAggOperator(BuiltinFunctionName functionName, SqlUserDefinedAggFunction aggFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<RexNode> validateAggFunctionSignature(BuiltinFunctionName functionName, RexNode field, List<RexNode> argList, RexBuilder rexBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelBuilder.AggCall resolveAgg(BuiltinFunctionName functionName, boolean distinct, RexNode field, List<RexNode> argList, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static List<RexNode> validateFunctionArgs(Pair<CalciteFuncSignature, AggHandler> implementation, BuiltinFunctionName functionName, RexNode field, List<RexNode> argList, RexBuilder rexBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Pair<CalciteFuncSignature, AggHandler> getImplementation(BuiltinFunctionName functionName) {
        var implementation = aggExternalFunctionRegistry.get(functionName);
        if (implementation == null) {
            implementation = aggFunctionRegistry.get(functionName);
        }
        if (implementation == null) {
            throw new IllegalStateException(String.format("Cannot resolve function: %s", functionName));
        }
        return implementation;
    }

    public RexNode resolve(final RexBuilder builder, final String functionName, RexNode... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RexNode resolve(final RexBuilder builder, final BuiltinFunctionName functionName, RexNode... args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ad-hoc coercion for some functions that require specific casting of arguments. Now it only
     * applies to the REDUCE function.
     */
    private void compulsoryCast(final RexBuilder builder, final BuiltinFunctionName functionName, RexNode... args) {
        //noinspection SwitchStatementWithTooFewBranches
        switch(functionName) {
            case BuiltinFunctionName.REDUCE:
                // Set the second argument to the return type of the lambda function, so that
                // code generated with linq4j can correctly accumulate the result.
                RexLambda call = (RexLambda) args[2];
                args[1] = builder.makeCast(call.getType(), args[1], true, true);
                break;
            default:
                break;
        }
    }

    @Nullable
    private RexNode resolveWithCoercion(final RexBuilder builder, final BuiltinFunctionName functionName, List<Pair<CalciteFuncSignature, FunctionImp>> implementList, RexNode... args) {
        if (BuiltinFunctionName.COMPARATORS.contains(functionName)) {
            for (Map.Entry<CalciteFuncSignature, FunctionImp> implement : implementList) {
                var widenedArgs = CoercionUtils.widenArguments(builder, List.of(args));
                if (widenedArgs != null) {
                    boolean matchSignature = implement.getKey().typeChecker().checkOperandTypes(widenedArgs.stream().map(RexNode::getType).toList());
                    if (matchSignature) {
                        return implement.getValue().resolve(builder, widenedArgs.toArray(new RexNode[0]));
                    }
                }
            }
        } else {
            for (Map.Entry<CalciteFuncSignature, FunctionImp> implement : implementList) {
                var signature = implement.getKey();
                var castedArgs = CoercionUtils.castArguments(builder, signature.typeChecker(), List.of(args));
                if (castedArgs != null) {
                    // If compatible function is found, replace the original RexNode with cast node
                    // TODO: check - this is a return-once-found implementation, rest possible combinations
                    //  will be skipped.
                    //  Maybe can be improved to return the best match? E.g. convert to timestamp when date,
                    //  time, and timestamp are all possible.
                    return implement.getValue().resolve(builder, castedArgs.toArray(new RexNode[0]));
                }
            }
        }
        return null;
    }

    @SuppressWarnings({ "UnusedReturnValue", "SameParameterValue" })
    private abstract static class AbstractBuilder {

        /**
         * Maps an operator to an implementation.
         */
        abstract void register(BuiltinFunctionName functionName, FunctionImp functionImp, PPLTypeChecker typeChecker);

        /**
         * Register one or multiple operators under a single function name. This allows function
         * overloading based on operand types.
         *
         * <p>When a function is called, the system will try each registered operator in sequence,
         * checking if the provided arguments match the operator's type requirements. The first operator
         * whose type checker accepts the arguments will be used to execute the function.
         *
         * @param functionName the built-in function name under which to register the operators
         * @param operators the operators to associate with this function name, tried in sequence until
         *     one matches the argument types during resolution
         */
        protected void registerOperator(BuiltinFunctionName functionName, SqlOperator... operators) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Registers an operator for a built-in function name with a specified {@link PPLTypeChecker}.
         * This allows custom type checking logic to be associated with the operator.
         *
         * @param functionName the built-in function name
         * @param operator the SQL operator to register
         * @param typeChecker the type checker to use for validating argument types
         */
        protected void registerOperator(BuiltinFunctionName functionName, SqlOperator operator, PPLTypeChecker typeChecker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected void registerDivideFunction(BuiltinFunctionName functionName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void populate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class Builder extends AbstractBuilder {

        private final Map<BuiltinFunctionName, List<Pair<CalciteFuncSignature, FunctionImp>>> map = new HashMap<>();

        @Override
        void register(BuiltinFunctionName functionName, FunctionImp implement, PPLTypeChecker typeChecker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class AggBuilder {

        private static final double MEDIAN_PERCENTILE = 50.0;

        private final Map<BuiltinFunctionName, Pair<CalciteFuncSignature, AggHandler>> map = new HashMap<>();

        void register(BuiltinFunctionName functionName, AggHandler aggHandler, PPLTypeChecker typeChecker) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void registerOperator(BuiltinFunctionName functionName, SqlAggFunction aggFunction) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void populate() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static List<RexNode> resolveTimeField(List<RexNode> argList, CalcitePlanContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wraps a {@link SqlOperandTypeChecker} into a {@link PPLTypeChecker} for use in function
     * signature validation.
     *
     * @param typeChecker the original SQL operand type checker
     * @param functionName the name of the function for error reporting
     * @param isUserDefinedFunction true if the function is user-defined, false otherwise
     * @return a {@link PPLTypeChecker} that delegates to the provided {@code typeChecker}
     */
    private static PPLTypeChecker wrapSqlOperandTypeChecker(SqlOperandTypeChecker typeChecker, String functionName, boolean isUserDefinedFunction) {
        PPLTypeChecker pplTypeChecker;
        if (typeChecker instanceof ImplicitCastOperandTypeChecker implicitCastTypeChecker) {
            pplTypeChecker = PPLTypeChecker.wrapFamily(implicitCastTypeChecker);
        } else if (typeChecker instanceof CompositeOperandTypeChecker compositeTypeChecker) {
            // UDFs implement their own composite type checkers, which always use OR logic for
            // argument
            // types. Verifying the composition type would require accessing a protected field in
            // CompositeOperandTypeChecker. If access to this field is not allowed, type checking will
            // be skipped, so we avoid checking the composition type here.
            // If compositeTypeChecker contains operand checkers other than family type checkers or
            // other than OR compositions, the function with be registered with a null type checker,
            // which means the function will not be type checked.
            try {
                pplTypeChecker = PPLTypeChecker.wrapComposite(compositeTypeChecker, !isUserDefinedFunction);
            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                logger.debug(String.format("Failed to create composite type checker for operator: %s. Will skip its type" + " checking", functionName), e);
                pplTypeChecker = null;
            }
        } else if (typeChecker instanceof SameOperandTypeChecker comparableTypeChecker) {
            // Comparison operators like EQUAL, GREATER_THAN, LESS_THAN, etc.
            // SameOperandTypeCheckers like COALESCE, IFNULL, etc.
            pplTypeChecker = PPLTypeChecker.wrapComparable(comparableTypeChecker);
        } else if (typeChecker instanceof UDFOperandMetadata.UDTOperandMetadata udtOperandMetadata) {
            pplTypeChecker = PPLTypeChecker.wrapUDT(udtOperandMetadata.allowedParamTypes());
        } else if (typeChecker != null) {
            pplTypeChecker = PPLTypeChecker.wrapDefault(typeChecker);
        } else {
            logger.info("Cannot create type checker for function: {}. Will skip its type checking", functionName);
            pplTypeChecker = null;
        }
        return pplTypeChecker;
    }

    /**
     * Extracts the underlying {@link SqlOperandTypeChecker} from a {@link SqlOperator}.
     *
     * <p>For user-defined functions (UDFs) and user-defined aggregate functions (UDAFs), the {@link
     * SqlOperandTypeChecker} is typically wrapped in a {@link UDFOperandMetadata}, which contains the
     * actual type checker used for operand validation. Most of these wrapped type checkers are
     * defined in {@link org.opensearch.sql.calcite.utils.PPLOperandTypes}. This method retrieves the
     * inner type checker from {@link UDFOperandMetadata} if present.
     *
     * <p>For Calcite's built-in operators, its type checker is returned directly.
     *
     * @param operator the {@link SqlOperator}, which may be a Calcite built-in operator, a
     *     user-defined function, or a user-defined aggregation function
     * @return the underlying {@link SqlOperandTypeChecker} instance, or {@code null} if not available
     */
    private static SqlOperandTypeChecker extractTypeCheckerFromUDF(SqlOperator operator) {
        SqlOperandTypeChecker typeChecker = operator.getOperandTypeChecker();
        if (typeChecker instanceof UDFOperandMetadata) {
            UDFOperandMetadata udfOperandMetadata = (UDFOperandMetadata) typeChecker;
            return udfOperandMetadata.getInnerTypeChecker();
        }
        return typeChecker;
    }

    /**
     * Parses a CIDR string and returns its lower and upper bounds in canonical 16-byte IPv6-mapped
     * form. Used by the (BINARY, STRING) {@code cidrmatch} overload to expand into a byte-range
     * conjunction at plan time.
     *
     * <p>Delegates to {@link IPUtils#toRange(String)} for parsing; converts both bounds to IPv6 to
     * guarantee 16-byte output regardless of whether the input cidr is IPv4 or IPv6.
     */
    private static byte[][] parseCidrToIpv6Range(String cidr) {
        if (cidr == null) {
            throw new SemanticCheckException("cidrmatch range argument is null");
        }
        IPAddress range = IPUtils.toRange(cidr);
        byte[] low = range.getLower().toIPv6().getBytes();
        byte[] high = range.getUpper().toIPv6().getBytes();
        return new byte[][] { low, high };
    }
}
