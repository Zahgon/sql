/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.expression.function;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.model.ExprValueUtils;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.expression.Expression;
import org.opensearch.sql.expression.FunctionExpression;
import org.opensearch.sql.expression.env.Environment;
import org.opensearch.sql.expression.function.DefaultFunctionResolver.DefaultFunctionResolverBuilder;

/**
 * Function Define Utility.
 */
@UtilityClass
public class FunctionDSL {

    /**
     * Define overloaded function with implementation.
     *
     * @param functionName function name.
     * @param functions a list of function implementation.
     * @return FunctionResolver.
     */
    public static DefaultFunctionResolver define(FunctionName functionName, SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>>... functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Define overloaded function with implementation.
     *
     * @param functionName function name.
     * @param functions a list of function implementation.
     * @return FunctionResolver.
     */
    public static DefaultFunctionResolver define(FunctionName functionName, List<SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>>> functions) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of no args function that uses FunctionProperties.
     *
     * @param function {@link ExprValue} based no args function.
     * @param returnType function return type.
     * @return no args function implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> implWithProperties(SerializableFunction<FunctionProperties, ExprValue> function, ExprType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of a function that takes one argument, returns a value, and requires
     * FunctionProperties to complete.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @param argsType argument type.
     * @return Unary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> implWithProperties(SerializableBiFunction<FunctionProperties, ExprValue, ExprValue> function, ExprType returnType, ExprType argsType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of a function that takes two arguments, returns a value, and requires
     * FunctionProperties to complete.
     *
     * @param function {@link ExprValue} based Binary function.
     * @param returnType return type.
     * @param args1Type first argument type.
     * @param args2Type second argument type.
     * @return Binary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> implWithProperties(SerializableTriFunction<FunctionProperties, ExprValue, ExprValue, ExprValue> function, ExprType returnType, ExprType args1Type, ExprType args2Type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implementation of a function that takes three arguments, returns a value, and requires
     * FunctionProperties to complete.
     *
     * @param function {@link ExprValue} based Binary function.
     * @param returnType return type.
     * @param args1Type first argument type.
     * @param args2Type second argument type.
     * @param args3Type third argument type.
     * @return Binary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> implWithProperties(SerializableQuadFunction<FunctionProperties, ExprValue, ExprValue, ExprValue, ExprValue> function, ExprType returnType, ExprType args1Type, ExprType args2Type, ExprType args3Type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * No Arg Function Implementation.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @return Unary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> impl(SerializableNoArgFunction<ExprValue> function, ExprType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Unary Function Implementation.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @param argsType argument type.
     * @return Unary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> impl(SerializableFunction<ExprValue, ExprValue> function, ExprType returnType, ExprType argsType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Binary Function Implementation.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @param args1Type argument type.
     * @param args2Type argument type.
     * @return Binary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> impl(SerializableBiFunction<ExprValue, ExprValue, ExprValue> function, ExprType returnType, ExprType args1Type, ExprType args2Type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Triple Function Implementation.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @param args1Type argument type.
     * @param args2Type argument type.
     * @return Binary Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> impl(SerializableTriFunction<ExprValue, ExprValue, ExprValue, ExprValue> function, ExprType returnType, ExprType args1Type, ExprType args2Type, ExprType args3Type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Quadruple Function Implementation.
     *
     * @param function {@link ExprValue} based unary function.
     * @param returnType return type.
     * @param args1Type argument type.
     * @param args2Type argument type.
     * @param args3Type argument type.
     * @return Quadruple Function Implementation.
     */
    public static SerializableFunction<FunctionName, Pair<FunctionSignature, FunctionBuilder>> impl(SerializableQuadFunction<ExprValue, ExprValue, ExprValue, ExprValue, ExprValue> function, ExprType returnType, ExprType args1Type, ExprType args2Type, ExprType args3Type, ExprType args4Type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper the unary ExprValue function with default NULL and MISSING handling.
     */
    public static SerializableFunction<ExprValue, ExprValue> nullMissingHandling(SerializableFunction<ExprValue, ExprValue> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper the binary ExprValue function with default NULL and MISSING handling.
     */
    public static SerializableBiFunction<ExprValue, ExprValue, ExprValue> nullMissingHandling(SerializableBiFunction<ExprValue, ExprValue, ExprValue> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper the triple ExprValue function with default NULL and MISSING handling.
     */
    public SerializableTriFunction<ExprValue, ExprValue, ExprValue, ExprValue> nullMissingHandling(SerializableTriFunction<ExprValue, ExprValue, ExprValue, ExprValue> function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper the unary ExprValue function that is aware of FunctionProperties, with default NULL and
     * MISSING handling.
     */
    public static SerializableBiFunction<FunctionProperties, ExprValue, ExprValue> nullMissingHandlingWithProperties(SerializableBiFunction<FunctionProperties, ExprValue, ExprValue> implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper for the ExprValue function that takes 2 arguments and is aware of FunctionProperties,
     * with default NULL and MISSING handling.
     */
    public static SerializableTriFunction<FunctionProperties, ExprValue, ExprValue, ExprValue> nullMissingHandlingWithProperties(SerializableTriFunction<FunctionProperties, ExprValue, ExprValue, ExprValue> implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Wrapper for the ExprValue function that takes 3 arguments and is aware of FunctionProperties,
     * with default NULL and MISSING handling.
     */
    public static SerializableQuadFunction<FunctionProperties, ExprValue, ExprValue, ExprValue, ExprValue> nullMissingHandlingWithProperties(SerializableQuadFunction<FunctionProperties, ExprValue, ExprValue, ExprValue, ExprValue> implementation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
