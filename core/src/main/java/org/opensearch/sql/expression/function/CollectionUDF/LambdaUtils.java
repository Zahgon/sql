/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.CollectionUDF;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexCallBinding;
import org.apache.calcite.rex.RexLambda;
import org.apache.calcite.rex.RexLambdaRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeName;

public class LambdaUtils {

    public static Object transferLambdaOutputToTargetType(Object candidate, SqlTypeName targetType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelDataType inferReturnTypeFromLambda(RexLambda rexLambda, Map<String, RelDataType> filledTypes, RelDataTypeFactory typeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RexCall reInferReturnTypeForRexCallInsideLambda(RexCall rexCall, Map<String, RelDataType> argTypes, RelDataTypeFactory typeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
