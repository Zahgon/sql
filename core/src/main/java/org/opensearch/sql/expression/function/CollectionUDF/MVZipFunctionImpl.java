/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.CollectionUDF;

import static org.apache.calcite.sql.type.SqlTypeUtil.createArrayType;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.linq4j.tree.Types;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.CompositeOperandTypeChecker;
import org.apache.calcite.sql.type.OperandTypes;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeFamily;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * MVZip function that combines two multivalue fields pairwise with a delimiter.
 *
 * <p>This function zips together two arrays by combining the first value of left with the first
 * value of right, the second with the second, and so on, up to the length of the shorter array.
 *
 * <p>Behavior:
 *
 * <ul>
 *   <li>Returns null if either left or right is null
 *   <li>Returns an empty array if one or both arrays are empty
 *   <li>Stops at the length of the shorter array (like Python's zip)
 *   <li>Uses the provided delimiter to join values (default: ",")
 * </ul>
 */
public class MVZipFunctionImpl extends ImplementorUDF {

    public MVZipFunctionImpl() {
        // Use ANY: return null if any argument is null
        super(new MVZipImplementor(), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class MVZipImplementor implements NotNullImplementor {

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Combines two multivalue arrays pairwise with a delimiter.
     *
     * @param left The left multivalue array
     * @param right The right multivalue array
     * @param delimiter The delimiter to use for joining values (default: ",")
     * @return A list of combined values, empty list if either array is empty, or null if either input
     *     is null
     */
    public static List<Object> mvzip(List<?> left, List<?> right, String delimiter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
