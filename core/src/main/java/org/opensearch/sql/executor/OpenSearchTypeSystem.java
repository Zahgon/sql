/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.executor;

import static org.apache.calcite.sql.type.SqlTypeName.APPROX_TYPES;
import static org.apache.calcite.sql.type.SqlTypeName.INT_TYPES;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rel.type.RelDataTypeSystem;
import org.apache.calcite.rel.type.RelDataTypeSystemImpl;
import org.apache.calcite.sql.type.BasicSqlType;
import org.apache.calcite.sql.type.SqlTypeName;

public class OpenSearchTypeSystem extends RelDataTypeSystemImpl {

    public static final RelDataTypeSystem INSTANCE = new OpenSearchTypeSystem();

    // same with Spark DecimalType.MAX_PRECISION
    public static int MAX_PRECISION = 38;

    // same with Spark DecimalType.MAX_SCALE
    public static int MAX_SCALE = 38;

    /**
     * Maximum fractional seconds precision for TIME and TIMESTAMP types (nanosecond).
     */
    public static final int MAX_DATETIME_PRECISION = 9;

    private OpenSearchTypeSystem() {
    }

    @Override
    public int getMaxNumericPrecision() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxPrecision(SqlTypeName typeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getMaxNumericScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelDataType deriveAvgAggType(RelDataTypeFactory typeFactory, RelDataType argumentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelDataType deriveSumType(RelDataTypeFactory typeFactory, RelDataType argumentType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Compute a higher precision version of a type.
     *
     * @return If type is a DECIMAL type, return a type with the precision and scale +4, to align the
     *     behaviour with Apache Spark.
     */
    public static RelDataType highPrecision(final RelDataTypeFactory typeFactory, final RelDataType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
