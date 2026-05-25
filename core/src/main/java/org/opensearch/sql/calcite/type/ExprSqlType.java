/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.type;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.nio.charset.Charset;
import org.apache.calcite.avatica.util.ByteString;
import org.apache.calcite.sql.SqlCollation;
import org.apache.calcite.sql.type.BasicSqlType;
import org.apache.calcite.sql.type.SqlTypeName;
import org.locationtech.jts.geom.Geometry;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT;

/**
 * The SqlType for ExprUDT. The UDT which uses a standard SQL type should extend this.
 */
public class ExprSqlType extends AbstractExprRelDataType<BasicSqlType> {

    public ExprSqlType(OpenSearchTypeFactory typeFactory, ExprUDT exprUDT, SqlTypeName sqlTypeName) {
        this(exprUDT, (BasicSqlType) typeFactory.createSqlType(sqlTypeName));
    }

    protected ExprSqlType(ExprUDT exprUDT, BasicSqlType type) {
        super(exprUDT, type);
    }

    @Override
    protected void generateTypeString(StringBuilder sb, boolean withDetail) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Type getJavaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprSqlType createWithNullability(OpenSearchTypeFactory typeFactory, boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ExprSqlType createWithCharsetAndCollation(OpenSearchTypeFactory typeFactory, Charset charset, SqlCollation collation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
