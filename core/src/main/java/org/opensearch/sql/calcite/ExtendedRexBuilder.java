/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.apache.calcite.avatica.util.TimeUnit;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.SqlIntervalQualifier;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.parser.SqlParserPos;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.opensearch.sql.ast.expression.SpanUnit;
import org.opensearch.sql.calcite.type.AbstractExprRelDataType;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.exception.ExpressionEvaluationException;
import org.opensearch.sql.exception.SemanticCheckException;
import org.opensearch.sql.expression.function.PPLBuiltinOperators;

public class ExtendedRexBuilder extends RexBuilder {

    public ExtendedRexBuilder(RexBuilder rexBuilder) {
        super(rexBuilder.getTypeFactory());
    }

    public RexNode coalesce(RexNode... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RexNode equals(RexNode n1, RexNode n2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RexNode and(RexNode left, RexNode right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public RelDataType commonType(RexNode... nodes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public SqlIntervalQualifier createIntervalUntil(SpanUnit unit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RexNode makeCast(SqlParserPos pos, RelDataType type, RexNode exp, boolean matchNullability, boolean safe, RexLiteral format) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
