/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.utils;

import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT.EXPR_DATE;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT.EXPR_TIME;
import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT.EXPR_TIMESTAMP;
import static org.opensearch.sql.data.type.ExprCoreType.ARRAY;
import static org.opensearch.sql.data.type.ExprCoreType.BINARY;
import static org.opensearch.sql.data.type.ExprCoreType.BOOLEAN;
import static org.opensearch.sql.data.type.ExprCoreType.BYTE;
import static org.opensearch.sql.data.type.ExprCoreType.DATE;
import static org.opensearch.sql.data.type.ExprCoreType.DOUBLE;
import static org.opensearch.sql.data.type.ExprCoreType.FLOAT;
import static org.opensearch.sql.data.type.ExprCoreType.GEO_POINT;
import static org.opensearch.sql.data.type.ExprCoreType.INTEGER;
import static org.opensearch.sql.data.type.ExprCoreType.INTERVAL;
import static org.opensearch.sql.data.type.ExprCoreType.IP;
import static org.opensearch.sql.data.type.ExprCoreType.LONG;
import static org.opensearch.sql.data.type.ExprCoreType.SHORT;
import static org.opensearch.sql.data.type.ExprCoreType.STRING;
import static org.opensearch.sql.data.type.ExprCoreType.STRUCT;
import static org.opensearch.sql.data.type.ExprCoreType.TIME;
import static org.opensearch.sql.data.type.ExprCoreType.TIMESTAMP;
import static org.opensearch.sql.data.type.ExprCoreType.UNDEFINED;
import static org.opensearch.sql.data.type.ExprCoreType.UNKNOWN;
import static org.opensearch.sql.executor.QueryType.PPL;
import static org.opensearch.sql.lang.PPLLangSpec.PPL_SPEC;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import lombok.Getter;
import org.apache.calcite.jdbc.JavaTypeFactoryImpl;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeSystem;
import org.apache.calcite.sql.SqlCollation;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.calcite.type.AbstractExprRelDataType;
import org.opensearch.sql.calcite.type.ExprBinaryType;
import org.opensearch.sql.calcite.type.ExprDateType;
import org.opensearch.sql.calcite.type.ExprIPType;
import org.opensearch.sql.calcite.type.ExprTimeStampType;
import org.opensearch.sql.calcite.type.ExprTimeType;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.executor.OpenSearchTypeSystem;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.storage.Table;

/**
 * This class is used to create RelDataType and map RelDataType to Java data type
 */
public class OpenSearchTypeFactory extends JavaTypeFactoryImpl {

    public static final OpenSearchTypeFactory TYPE_FACTORY = new OpenSearchTypeFactory(OpenSearchTypeSystem.INSTANCE);

    private OpenSearchTypeFactory(RelDataTypeSystem typeSystem) {
        super(typeSystem);
    }

    @Getter
    public enum ExprUDT {

        EXPR_DATE(DATE), EXPR_TIME(TIME), EXPR_TIMESTAMP(TIMESTAMP), EXPR_BINARY(BINARY), EXPR_IP(IP);

        // Associated `ExprCoreType`
        private final ExprCoreType exprCoreType;

        ExprUDT(ExprCoreType exprCoreType) {
            this.exprCoreType = exprCoreType;
        }
    }

    @Override
    public RelDataType createTypeWithNullability(RelDataType type, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelDataType createTypeWithCharsetAndCollation(RelDataType type, Charset charset, SqlCollation collation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createSqlType(SqlTypeName typeName, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createStructType(List<RelDataType> typeList, List<String> fieldNameList, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createMultisetType(RelDataType type, long maxCardinality, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createMapType(RelDataType keyType, RelDataType valueType, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createUDT(ExprUDT typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType createUDT(ExprUDT typeName, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelDataType convertExprTypeToRelDataType(ExprType field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a OpenSearch ExprCoreType field to relational type.
     */
    public static RelDataType convertExprTypeToRelDataType(ExprType fieldType, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Usually, {@link this#createSqlType(SqlTypeName, boolean)} is used to create RelDataType, then
     * convert it to ExprType. This is a util to convert when you don't have typeFactory. So they are
     * all ExprCoreType.
     */
    public static ExprType convertSqlTypeNameToExprType(SqlTypeName sqlTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get legacy name for a RelDataType.
     */
    public static String getLegacyTypeName(RelDataType relDataType, QueryType queryType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Converts a Calcite data type to OpenSearch ExprCoreType.
     */
    public static ExprType convertRelDataTypeToExprType(RelDataType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ExprValue getExprValueByExprType(ExprType type, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelDataType convertSchema(Table table) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * not in use for now, but let's keep this code for future reference.
     */
    @Override
    public Type getJavaClass(RelDataType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Whether a given RelDataType is a user-defined type (UDT)
     *
     * @param type the RelDataType to check
     * @return true if the type is a user-defined type, false otherwise
     */
    public static boolean isUserDefinedType(RelDataType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the RelDataType represents a numeric type. Supports standard SQL numeric types
     * (INTEGER, BIGINT, SMALLINT, TINYINT, FLOAT, DOUBLE, DECIMAL, REAL), OpenSearch UDT numeric
     * types, and string types (VARCHAR, CHAR).
     *
     * @param fieldType the RelDataType to check
     * @return true if the type is numeric or string, false otherwise
     */
    public static boolean isNumericType(RelDataType fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Preserves OpenSearch UDT types through set operations (UNION, INTERSECT, EXCEPT). When all
     * input types share the same {@link AbstractExprRelDataType} with the same {@link
     * AbstractExprRelDataType#getUdt() UDT}, the result retains the UDT wrapper instead of being
     * downgraded to the underlying SQL type (e.g., VARCHAR). This is critical for operations like
     * multisearch that use UNION ALL, where downstream operators (bin, span) rely on the UDT type to
     * determine how to process the field. When inputs include non-UDT types or different UDTs, this
     * method falls back to {@link super#leastRestrictive}.
     *
     * @param types the list of input {@link RelDataType} instances to find the least restrictive
     *     common type for
     * @return the least restrictive {@link RelDataType} preserving the UDT wrapper when all inputs
     *     share the same UDT, or {@code null} if no common type exists (as determined by {@link
     *     super#leastRestrictive})
     */
    @Override
    @Nullable
    public RelDataType leastRestrictive(List<RelDataType> types) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    private RelDataType leastRestrictiveVarbinaryVarchar(List<RelDataType> types) {
        boolean hasVarbinary = false;
        boolean anyNullable = false;
        for (RelDataType t : types) {
            SqlTypeName name = t.getSqlTypeName();
            if (name == SqlTypeName.VARBINARY) {
                hasVarbinary = true;
            } else if (name != SqlTypeName.VARCHAR && name != SqlTypeName.CHAR) {
                return null;
            }
            anyNullable |= t.isNullable();
        }
        if (!hasVarbinary) {
            return null;
        }
        return createTypeWithNullability(createSqlType(SqlTypeName.VARBINARY), anyNullable);
    }

    /**
     * Checks if the RelDataType represents a time-based field (timestamp, date, or time). Supports
     * both standard SQL time types (including TIMESTAMP, TIMESTAMP_WITH_LOCAL_TIME_ZONE, DATE, TIME,
     * and their timezone variants) and OpenSearch UDT time types.
     *
     * @param fieldType the RelDataType to check
     * @return true if the type is time-based, false otherwise
     */
    public static boolean isTimeBasedType(RelDataType fieldType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
