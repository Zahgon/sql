/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.calcite;

import static org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.TYPE_FACTORY;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Stack;
import java.util.function.BiFunction;
import lombok.Getter;
import lombok.Setter;
import org.apache.calcite.rex.RexCorrelVariable;
import org.apache.calcite.rex.RexLambdaRef;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.tools.FrameworkConfig;
import org.opensearch.sql.ast.expression.UnresolvedExpression;
import org.opensearch.sql.ast.tree.HighlightConfig;
import org.opensearch.sql.calcite.utils.CalciteToolsHelper;
import org.opensearch.sql.calcite.utils.CalciteToolsHelper.OpenSearchRelBuilder;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.executor.QueryType;
import org.opensearch.sql.expression.function.FunctionProperties;

public class CalcitePlanContext {

    public FrameworkConfig config;

    public final Connection connection;

    public final OpenSearchRelBuilder relBuilder;

    public final ExtendedRexBuilder rexBuilder;

    public final FunctionProperties functionProperties;

    public final QueryType queryType;

    public final SysLimit sysLimit;

    /**
     * This thread local variable is only used to skip script encoding in script pushdown.
     */
    public static final ThreadLocal<Boolean> skipEncoding = ThreadLocal.withInitial(() -> false);

    /**
     * Thread-local switch that tells whether the current query prefers legacy behavior.
     */
    private static final ThreadLocal<Boolean> legacyPreferredFlag = ThreadLocal.withInitial(() -> true);

    @Getter
    @Setter
    private HighlightConfig highlightConfig;

    @Getter
    @Setter
    private boolean isResolvingJoinCondition = false;

    @Getter
    @Setter
    private boolean isResolvingSubquery = false;

    @Getter
    @Setter
    private boolean inCoalesceFunction = false;

    /**
     * The flag used to determine whether we do metadata field projection for user 1. If a project is
     * never visited, we will do metadata field projection for user 2. Else not because user may
     * intend to show the metadata field themselves. // TODO: use stack here if we want to do similar
     * projection for subquery.
     */
    @Getter
    @Setter
    private boolean isProjectVisited = false;

    private final Stack<RexCorrelVariable> correlVar = new Stack<>();

    private final Stack<List<RexNode>> windowPartitions = new Stack<>();

    @Getter
    public Map<String, RexLambdaRef> rexLambdaRefMap;

    /**
     * List of captured variables from outer scope for lambda functions. When a lambda body references
     * a field that is not a lambda parameter, it gets captured and stored here. The captured
     * variables are passed as additional arguments to the transform function.
     */
    @Getter
    private List<RexNode> capturedVariables;

    /**
     * Whether we're currently inside a lambda context.
     */
    @Getter
    @Setter
    private boolean inLambdaContext = false;

    private CalcitePlanContext(FrameworkConfig config, SysLimit sysLimit, QueryType queryType) {
        this.config = config;
        this.sysLimit = sysLimit;
        this.queryType = queryType;
        this.connection = CalciteToolsHelper.connect(config, TYPE_FACTORY);
        this.relBuilder = CalciteToolsHelper.create(config, TYPE_FACTORY, connection);
        this.rexBuilder = new ExtendedRexBuilder(relBuilder.getRexBuilder());
        this.functionProperties = new FunctionProperties(QueryType.PPL);
        this.rexLambdaRefMap = new HashMap<>();
        this.capturedVariables = new ArrayList<>();
    }

    /**
     * Private constructor for creating a context that shares relBuilder with parent. Used by clone()
     * to create lambda contexts that can resolve fields from the parent context.
     */
    private CalcitePlanContext(CalcitePlanContext parent) {
        this.config = parent.config;
        this.sysLimit = parent.sysLimit;
        this.queryType = parent.queryType;
        this.connection = parent.connection;
        // Share the same relBuilder
        this.relBuilder = parent.relBuilder;
        // Share the same rexBuilder
        this.rexBuilder = parent.rexBuilder;
        this.functionProperties = parent.functionProperties;
        this.highlightConfig = parent.highlightConfig;
        // New map for lambda variables
        this.rexLambdaRefMap = new HashMap<>();
        // New list for captured variables
        this.capturedVariables = new ArrayList<>();
        // Mark that we're inside a lambda
        this.inLambdaContext = true;
    }

    public RexNode resolveJoinCondition(UnresolvedExpression expr, BiFunction<UnresolvedExpression, CalcitePlanContext, RexNode> transformFunction) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<RexCorrelVariable> popCorrelVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void pushCorrelVar(RexCorrelVariable v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<RexCorrelVariable> peekCorrelVar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a clone of this context that shares the relBuilder with the parent. This allows lambda
     * expressions to reference fields from the current row while having their own lambda variable
     * mappings.
     */
    public CalcitePlanContext clone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CalcitePlanContext create(FrameworkConfig config, SysLimit sysLimit, QueryType queryType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Executes {@code action} with the thread-local legacy flag set according to the supplied
     * settings.
     */
    public static void run(Runnable action, Settings settings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return {@code true} when the current planning prefer legacy behavior.
     */
    public static boolean isLegacyPreferred() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void putRexLambdaRefMap(Map<String, RexLambdaRef> candidateMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Captures an external variable for use inside a lambda. Returns a RexLambdaRef that references
     * the captured variable by its index in the captured variables list. The actual RexNode value is
     * stored in capturedVariables and will be passed as additional arguments to the transform
     * function.
     *
     * @param fieldRef The RexInputRef representing the external field
     * @param fieldName The name of the field being captured
     * @return A RexLambdaRef that can be used inside the lambda to reference the captured value
     */
    public RexLambdaRef captureVariable(RexNode fieldRef, String fieldName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
