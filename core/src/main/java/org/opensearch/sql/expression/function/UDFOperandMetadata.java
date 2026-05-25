/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import java.util.Collections;
import java.util.List;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.sql.SqlCallBinding;
import org.apache.calcite.sql.SqlOperandCountRange;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.FamilyOperandTypeChecker;
import org.apache.calcite.sql.type.SqlOperandMetadata;
import org.apache.calcite.sql.type.SqlOperandTypeChecker;
import org.apache.calcite.sql.validate.SqlUserDefinedFunction;
import org.opensearch.sql.data.type.ExprType;

/**
 * This class is created for the compatibility with {@link SqlUserDefinedFunction} constructors when
 * creating UDFs, so that a type checker can be passed to the constructor of {@link
 * SqlUserDefinedFunction} as a {@link SqlOperandMetadata}.
 */
public interface UDFOperandMetadata extends SqlOperandMetadata {

    SqlOperandTypeChecker getInnerTypeChecker();

    static UDFOperandMetadata wrap(FamilyOperandTypeChecker typeChecker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static UDFOperandMetadata wrap(CompositeOperandTypeChecker typeChecker) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static UDFOperandMetadata wrapUDT(List<List<ExprType>> allowSignatures) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    record UDTOperandMetadata(List<List<ExprType>> allowedParamTypes) implements UDFOperandMetadata {

        @Override
        public SqlOperandTypeChecker getInnerTypeChecker() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RelDataType> paramTypes(RelDataTypeFactory typeFactory) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<String> paramNames() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean checkOperandTypes(SqlCallBinding callBinding, boolean throwOnFailure) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public SqlOperandCountRange getOperandCountRange() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public String getAllowedSignatures(SqlOperator op, String opName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
