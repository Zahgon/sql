/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import lombok.experimental.UtilityClass;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelFieldCollation.Direction;
import org.apache.calcite.rel.core.Project;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rel.type.RelDataTypeField;
import org.apache.calcite.rel.type.RelDataTypeFieldImpl;
import org.apache.calcite.rex.RexBiVisitorImpl;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexInputRef;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.type.SqlTypeUtil;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.opensearch.storage.scan.AbstractCalciteIndexScan;
import org.opensearch.sql.opensearch.storage.scan.context.PushDownType;
import org.opensearch.sql.opensearch.storage.scan.context.SortExprDigest;

@UtilityClass
public class OpenSearchRelOptUtil {

    /**
     * Given an input Calcite RexNode, find the single input field with equivalent collation
     * information. The function returns the pair of input field index and a flag to indicate whether
     * the ordering is flipped.
     *
     * @param expr Calcite expression node
     * @return Optional pair of input field index and flipped flag
     */
    public static Optional<Pair<Integer, Boolean>> getOrderEquivalentInputInfo(RexNode expr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Suppose single project input is already sorted, this method evaluates whether the input field
     * sort collation satisfies the simple project expression's output collation.
     *
     * @param sourceFieldCollation project input field collation
     * @param targetFieldCollation simple project expression output collation
     * @param orderEquivInfo equivalent order information that contains optional input index and
     *     reversed flag pair
     * @return if single project input collation satisfies project expression output collation
     */
    public boolean sourceCollationSatisfiesTargetCollation(RelFieldCollation sourceFieldCollation, RelFieldCollation targetFieldCollation, Optional<Pair<Integer, Boolean>> orderEquivInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static boolean isOrderPreservingCast(RelDataType src, RelDataType dst) {
        final SqlTypeName srcType = src.getSqlTypeName();
        final SqlTypeName dstType = dst.getSqlTypeName();
        if (SqlTypeUtil.isIntType(src) && SqlTypeUtil.isApproximateNumeric(dst)) {
            int intBits = switch(srcType) {
                case TINYINT ->
                    8;
                case SMALLINT ->
                    16;
                case INTEGER ->
                    32;
                case BIGINT ->
                    64;
                default ->
                    0;
            };
            // Float and double can only handle exact number based on its significand precision
            int floatBits = switch(dstType) {
                case FLOAT ->
                    24;
                case DOUBLE ->
                    53;
                default ->
                    0;
            };
            return intBits > 0 && floatBits > 0 && intBits <= floatBits;
        }
        if (SqlTypeUtil.isExactNumeric(src) && SqlTypeUtil.isExactNumeric(dst)) {
            int srcPrec = src.getPrecision();
            int dstPrec = dst.getPrecision();
            return dstPrec >= srcPrec;
        }
        if (SqlTypeUtil.isCharacter(src) && SqlTypeUtil.isCharacter(dst)) {
            int srcLength = src.getPrecision();
            int dstLength = dst.getPrecision();
            return dstLength >= srcLength || dstLength == RelDataType.PRECISION_NOT_SPECIFIED;
        }
        if (srcType == SqlTypeName.DATE && (dstType == SqlTypeName.TIMESTAMP || dstType == SqlTypeName.TIMESTAMP_WITH_LOCAL_TIME_ZONE)) {
            return true;
        }
        if (srcType == SqlTypeName.TIME && (dstType == SqlTypeName.TIMESTAMP || dstType == SqlTypeName.TIMESTAMP_WITH_LOCAL_TIME_ZONE)) {
            return true;
        }
        if (srcType == dstType) {
            return dst.getPrecision() >= src.getPrecision() && dst.getScale() >= src.getScale();
        }
        return false;
    }

    private static class RemapIndexBiVisitor extends RexBiVisitorImpl<Void, Pair<BitSet, List<Integer>>> {

        protected RemapIndexBiVisitor(boolean deep) {
            super(deep);
        }

        @Override
        public Void visitInputRef(RexInputRef inputRef, Pair<BitSet, List<Integer>> args) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Replace dot in field name with underscore, since Calcite has bug in codegen if a field name
     * contains dot.
     *
     * <p>Fields replacement examples:
     *
     * <p>a_b, a.b -> a_b, a_b0
     *
     * <p>a_b, a_b0, a.b -> a_b, a_b0, a_b1
     *
     * <p>a_b, a_b1, a.b -> a_b, a_b1, a_b0
     *
     * <p>a_b0, a.b0, a.b1 -> a_b0, a_b00, a_b1
     *
     * @param rowType RowType
     * @return RowType with field name replaced
     */
    public RelDataType replaceDot(RelDataTypeFactory typeFactory, RelDataType rowType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> resolveColumnNameConflicts(List<String> originalNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String generateUniqueName(String baseName, Set<String> usedNames) {
        if (!usedNames.contains(baseName)) {
            return baseName;
        }
        String candidate = baseName + "0";
        if (!usedNames.contains(candidate)) {
            return candidate;
        }
        int suffix = 1;
        while (true) {
            candidate = baseName + suffix;
            if (!usedNames.contains(candidate)) {
                return candidate;
            }
            suffix++;
        }
    }

    /**
     * Check if the scan can provide the required sort collation by matching toCollation's mapped
     * project RexNodes with sort expressions from PushDownContext.
     *
     * @param scan The scan RelNode to check
     * @param project The project node to match expressions against
     * @param toCollation The required collation to match
     * @param orderEquivInfoMap Order equivalence info to determine if output expression collation can
     *     be optimized to field collation
     * @return true if scan can provide the required collation, false otherwise
     */
    public static boolean canScanProvideSortCollation(AbstractCalciteIndexScan scan, Project project, RelCollation toCollation, Map<Integer, Optional<Pair<Integer, Boolean>>> orderEquivInfoMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
