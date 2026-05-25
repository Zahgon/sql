/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.spark.validator;

import lombok.AllArgsConstructor;
import org.opensearch.sql.spark.antlr.parser.OpenSearchPPLParser.*;

@AllArgsConstructor
public class PPLQueryValidationVisitor extends org.opensearch.sql.spark.antlr.parser.OpenSearchPPLParserBaseVisitor<Void> {

    private final GrammarElementValidator grammarElementValidator;

    @Override
    public Void visitPatternsCommand(PatternsCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitJoinCommand(JoinCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitLookupCommand(LookupCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitSubSearch(SubSearchContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitFlattenCommand(FlattenCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitFillnullCommand(FillnullCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitExpandCommand(ExpandCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitDescribeCommand(DescribeCommandContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitCidrMatchFunctionCall(CidrMatchFunctionCallContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitJsonFunctionName(JsonFunctionNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Void visitLambdaFunctionName(LambdaFunctionNameContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void validateAllowed(PPLGrammarElement element) {
        if (!grammarElementValidator.isValid(element)) {
            throw new IllegalArgumentException(element + " is not allowed.");
        }
    }
}
