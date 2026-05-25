/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function.udf.datetime;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.avatica.util.TimeUnit;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.PPLOperandTypes;
import org.opensearch.sql.calcite.utils.PPLReturnTypes;
import org.opensearch.sql.data.model.ExprDateValue;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;

/**
 * Implementation of DAYNAME and MONTHNAME functions. It returns the names as strings of day (e.g.
 * Monday) or month (e.g. January) in local language.
 *
 * <p>Signature:
 *
 * <ul>
 *   <li>DATE/TIMESTAMP/STRING -> STRING
 * </ul>
 */
public class PeriodNameFunction extends ImplementorUDF {

    public PeriodNameFunction(TimeUnit periodUnit) {
        super(new PeriodNameFunctionImplementor(periodUnit), NullPolicy.ANY);
        if (!periodUnit.equals(TimeUnit.DAY) && !periodUnit.equals(TimeUnit.MONTH)) {
            throw new IllegalArgumentException("PeriodName is only implemented for DAY and MONTH, but got: " + periodUnit);
        }
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class PeriodNameFunctionImplementor implements NotNullImplementor {

        private final TimeUnit periodUnit;

        public PeriodNameFunctionImplementor(TimeUnit periodUnit) {
            super();
            this.periodUnit = periodUnit;
        }

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static String name(String date, TimeUnit periodUnit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
