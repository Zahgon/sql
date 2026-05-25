/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.ast.tree;

import static org.opensearch.sql.common.utils.StringUtils.unquoteText;
import com.google.common.collect.ImmutableList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.ast.AbstractNodeVisitor;
import org.opensearch.sql.ast.dsl.AstDSL;

@ToString
@EqualsAndHashCode(callSuper = false)
@RequiredArgsConstructor
@AllArgsConstructor
@Getter
public class SPath extends UnresolvedPlan {

    private UnresolvedPlan child;

    private final String inField;

    @Nullable
    private final String outField;

    @Nullable
    private final String path;

    @Override
    public UnresolvedPlan attach(UnresolvedPlan child) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<UnresolvedPlan> getChild() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <T, C> T accept(AbstractNodeVisitor<T, C> nodeVisitor, C context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Rewrites this spath node to an equivalent {@link Eval} node.
     *
     * <p>In path mode, rewrites to {@code eval output = json_extract(input, path)}. In auto-extract
     * mode (path is null), rewrites to {@code eval output = json_extract_all(input)}.
     */
    public Eval rewriteAsEval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Eval rewritePathMode() {
        String outField = this.outField;
        String unquotedPath = unquoteText(this.path);
        if (outField == null) {
            outField = unquotedPath;
        }
        return AstDSL.eval(this.child, AstDSL.let(AstDSL.field(outField), AstDSL.function("json_extract", AstDSL.field(inField), AstDSL.stringLiteral(unquotedPath))));
    }

    private Eval rewriteAutoExtractMode() {
        String output = (outField != null) ? outField : inField;
        return AstDSL.eval(child, AstDSL.let(AstDSL.field(output), AstDSL.function("json_extract_all", AstDSL.field(inField))));
    }
}
