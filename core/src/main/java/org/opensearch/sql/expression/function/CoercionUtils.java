/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import static org.opensearch.sql.data.type.ExprCoreType.UNKNOWN;
import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexNode;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.exception.ExpressionEvaluationException;

public final class CoercionUtils {

    /**
     * Casts the arguments to the types specified in the typeChecker. Returns null if no combination
     * of parameter types matches the arguments or if casting fails.
     *
     * @param builder RexBuilder to create casts
     * @param typeChecker PPLTypeChecker that provides the parameter types
     * @param arguments List of RexNode arguments to be cast
     * @return List of cast RexNode arguments or null if casting fails
     */
    @Nullable
    public static List<RexNode> castArguments(RexBuilder builder, PPLTypeChecker typeChecker, List<RexNode> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Widen the arguments to the widest type found among them. If no widest type can be determined,
     * returns null.
     *
     * @param builder RexBuilder to create casts
     * @param arguments List of RexNode arguments to be widened
     * @return List of widened RexNode arguments or null if no widest type can be determined
     */
    @Nullable
    public static List<RexNode> widenArguments(RexBuilder builder, List<RexNode> arguments) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Casts the arguments to the types specified in paramTypes. Returns null if the number of
     * parameters does not match or if casting fails.
     */
    @Nullable
    private static List<RexNode> castArguments(RexBuilder builder, List<ExprType> paramTypes, List<RexNode> arguments) {
        if (paramTypes.size() != arguments.size()) {
            // Skip if the number of parameters does not match
            return null;
        }
        List<RexNode> castedArguments = new ArrayList<>();
        for (int i = 0; i < paramTypes.size(); i++) {
            ExprType toType = paramTypes.get(i);
            RexNode arg = arguments.get(i);
            RexNode castedArg = cast(builder, toType, arg);
            if (castedArg == null) {
                return null;
            }
            castedArguments.add(castedArg);
        }
        return castedArguments;
    }

    @Nullable
    private static RexNode cast(RexBuilder builder, ExprType targetType, RexNode arg) {
        ExprType argType = OpenSearchTypeFactory.convertRelDataTypeToExprType(arg.getType());
        if (!argType.shouldCast(targetType)) {
            return arg;
        }
        if (distance(argType, targetType) != IMPOSSIBLE_WIDENING) {
            return builder.makeCast(OpenSearchTypeFactory.convertExprTypeToRelDataType(targetType), arg, true, true);
        }
        return resolveCommonType(argType, targetType).map(exprType -> builder.makeCast(OpenSearchTypeFactory.convertExprTypeToRelDataType(exprType), arg, true, true)).orElse(null);
    }

    /**
     * Finds the widest type among the given arguments. The widest type is determined by applying the
     * widening type rule to each pair of types in the arguments.
     *
     * @param arguments List of RexNode arguments to find the widest type from
     * @return the widest ExprType if found, otherwise null
     */
    @Nullable
    private static ExprType findWidestType(List<RexNode> arguments) {
        if (arguments.isEmpty()) {
            // No arguments to process
            return null;
        }
        ExprType widestType = OpenSearchTypeFactory.convertRelDataTypeToExprType(arguments.getFirst().getType());
        if (arguments.size() == 1) {
            return widestType;
        }
        // Iterate pairwise through the arguments and find the widest type
        for (int i = 1; i < arguments.size(); i++) {
            var type = OpenSearchTypeFactory.convertRelDataTypeToExprType(arguments.get(i).getType());
            try {
                final ExprType tempType = widestType;
                widestType = resolveCommonType(widestType, type).orElseGet(() -> max(tempType, type));
            } catch (ExpressionEvaluationException e) {
                // the two types are not compatible, return null
                return null;
            }
        }
        return widestType;
    }

    private static boolean areDateAndTime(ExprType type1, ExprType type2) {
        return (type1 == ExprCoreType.DATE && type2 == ExprCoreType.TIME) || (type1 == ExprCoreType.TIME && type2 == ExprCoreType.DATE);
    }

    @VisibleForTesting
    public static Optional<ExprType> resolveCommonType(ExprType left, ExprType right) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean hasString(List<RexNode> rexNodeList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static final Set<ExprType> NUMBER_TYPES = ExprCoreType.numberTypes();

    private static final List<CoercionRule> COMMON_COERCION_RULES = List.of(CoercionRule.of((left, right) -> areDateAndTime(left, right), (left, right) -> ExprCoreType.TIMESTAMP), CoercionRule.of((left, right) -> hasString(left, right) && hasNumber(left, right), (left, right) -> ExprCoreType.DOUBLE), // (BINARY, STRING) → BINARY: ip/binary columns compared with string literals.
    // Triggers ExtendedRexBuilder.makeCast which wraps the literal with BINARY.
    CoercionRule.of((left, right) -> hasString(left, right) && hasBinary(left, right), (left, right) -> ExprCoreType.BINARY));

    private static boolean hasString(ExprType left, ExprType right) {
        return left == ExprCoreType.STRING || right == ExprCoreType.STRING;
    }

    private static boolean hasNumber(ExprType left, ExprType right) {
        return NUMBER_TYPES.contains(left) || NUMBER_TYPES.contains(right);
    }

    private static boolean hasBoolean(ExprType left, ExprType right) {
        return left == ExprCoreType.BOOLEAN || right == ExprCoreType.BOOLEAN;
    }

    private static boolean hasBinary(ExprType left, ExprType right) {
        return left == ExprCoreType.BINARY || right == ExprCoreType.BINARY;
    }

    private record CoercionRule(BiPredicate<ExprType, ExprType> predicate, BinaryOperator<ExprType> resolver) {

        Optional<ExprType> apply(ExprType left, ExprType right) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        static CoercionRule of(BiPredicate<ExprType, ExprType> predicate, BinaryOperator<ExprType> resolver) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static final int IMPOSSIBLE_WIDENING = Integer.MAX_VALUE;

    private static final int TYPE_EQUAL = 0;

    private static int distance(ExprType type1, ExprType type2) {
        return distance(type1, type2, TYPE_EQUAL);
    }

    private static int distance(ExprType type1, ExprType type2, int distance) {
        if (type1 == type2) {
            return distance;
        } else if (type1 == UNKNOWN) {
            return IMPOSSIBLE_WIDENING;
        } else if (type1 == ExprCoreType.STRING && type2 == ExprCoreType.DOUBLE) {
            return 1;
        } else {
            return type1.getParent().stream().map(parentOfType1 -> distance(parentOfType1, type2, distance + 1)).reduce(Math::min).get();
        }
    }

    /**
     * The max type among two types. The max is defined as follow if type1 could widen to type2, then
     * max is type2, vice versa if type1 couldn't widen to type2 and type2 could't widen to type1,
     * then throw {@link ExpressionEvaluationException}.
     *
     * @param type1 type1
     * @param type2 type2
     * @return the max type among two types.
     */
    public static ExprType max(ExprType type1, ExprType type2) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int distance(List<ExprType> sourceTypes, List<ExprType> targetTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
