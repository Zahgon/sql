/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite.type;

import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Map;
import lombok.Getter;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactoryImpl.JavaType;
import org.apache.calcite.rel.type.RelDataTypeFamily;
import org.apache.calcite.rel.type.RelDataTypeImpl;
import org.apache.calcite.sql.SqlCollation;
import org.apache.calcite.sql.type.SqlTypeName;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT;
import org.opensearch.sql.data.type.ExprType;

@Getter
public abstract class AbstractExprRelDataType<T extends RelDataType> extends RelDataTypeImpl {

    protected final ExprUDT udt;

    protected final T relType;

    protected AbstractExprRelDataType(ExprUDT udt, T relType) {
        this.udt = udt;
        this.relType = relType;
        computeDigest();
    }

    public ExprType getExprType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract Type getJavaType();

    public abstract RelDataType createWithNullability(OpenSearchTypeFactory typeFactory, boolean nullable);

    public abstract RelDataType createWithCharsetAndCollation(OpenSearchTypeFactory typeFactory, Charset charset, SqlCollation collation);

    /**
     * Show udt name and hide the details
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected abstract void generateTypeString(StringBuilder sb, boolean withDetail);

    @Override
    public RelDataTypeFamily getFamily() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public RelDataType getComponentType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For {@link JavaType} created with {@link Map} class, we cannot get the key type. Use ANY as key
     * type.
     */
    @Override
    @Nullable
    public RelDataType getKeyType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For {@link JavaType} created with {@link Map} class, we cannot get the value type. Use ANY as
     * value type.
     */
    @Override
    @Nullable
    public RelDataType getValueType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Charset getCharset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public SqlCollation getCollation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SqlTypeName getSqlTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
