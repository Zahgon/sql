/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import static org.opensearch.sql.data.type.ExprCoreType.ARRAY;
import java.util.List;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.data.type.WideningTypeRule;

/**
 * Function signature is composed by function name and arguments list.
 */
@Getter
@RequiredArgsConstructor
@EqualsAndHashCode
public class FunctionSignature {

    public static final Integer NOT_MATCH = Integer.MAX_VALUE;

    public static final Integer EXACTLY_MATCH = 0;

    private final FunctionName functionName;

    private final List<ExprType> paramTypeList;

    /**
     * calculate the function signature match degree.
     *
     * @return<br>
     *     EXACTLY_MATCH: exactly match<br>
     *     NOT_MATCH: not match<br>
     *     By widening rule, the small number means better match
     */
    public int match(FunctionSignature functionSignature) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * util function for formatted arguments list.
     */
    public String formatTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * util function - returns true if function has variable arguments.
     */
    protected static boolean isVarArgFunction(List<ExprType> argTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
