/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ppl.calcite;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import org.apache.calcite.sql.SqlCall;
import org.apache.calcite.sql.SqlWriter;
import org.apache.calcite.sql.dialect.SparkSqlDialect;

/**
 * Custom Spark SQL dialect that extends Calcite's SparkSqlDialect to handle OpenSearch-specific
 * function translations. This dialect ensures that functions are translated to their correct Spark
 * SQL equivalents.
 */
public class OpenSearchSparkSqlDialect extends SparkSqlDialect {

    /**
     * Singleton instance of the OpenSearch Spark SQL dialect.
     */
    public static final OpenSearchSparkSqlDialect DEFAULT = new OpenSearchSparkSqlDialect();

    private static final Map<String, String> CALCITE_TO_SPARK_MAPPING = ImmutableMap.of("ARG_MIN", "MIN_BY", "ARG_MAX", "MAX_BY", "SAFE_CAST", "TRY_CAST");

    private static final Map<String, String> CALL_SEPARATOR = ImmutableMap.of("SAFE_CAST", "AS");

    private OpenSearchSparkSqlDialect() {
        super(DEFAULT_CONTEXT);
    }

    @Override
    public void unparseCall(SqlWriter writer, SqlCall call, int leftPrec, int rightPrec) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void unparseFunction(SqlWriter writer, SqlCall call, String functionName, int leftPrec, int rightPrec, String separator) {
        writer.print(functionName);
        final SqlWriter.Frame frame = writer.startList("(", ")");
        for (int i = 0; i < call.operandCount(); i++) {
            if (i > 0) {
                writer.sep(separator);
            }
            call.operand(i).unparse(writer, 0, rightPrec);
        }
        writer.endList(frame);
    }
}
