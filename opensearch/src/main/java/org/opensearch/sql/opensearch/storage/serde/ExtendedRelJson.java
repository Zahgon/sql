/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.serde;

import static java.util.Objects.requireNonNull;
import static org.apache.calcite.util.Static.RESOURCE;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.calcite.avatica.AvaticaUtils;
import org.apache.calcite.avatica.util.TimeUnitRange;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelTraitSet;
import org.apache.calcite.rel.RelCollation;
import org.apache.calcite.rel.RelDistribution;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.calcite.rel.RelInput;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.core.AggregateCall;
import org.apache.calcite.rel.core.CorrelationId;
import org.apache.calcite.rel.core.TableModify;
import org.apache.calcite.rel.externalize.RelEnumTypes;
import org.apache.calcite.rel.externalize.RelJson;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rel.type.RelDataTypeField;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.rex.RexCorrelVariable;
import org.apache.calcite.rex.RexDynamicParam;
import org.apache.calcite.rex.RexFieldAccess;
import org.apache.calcite.rex.RexFieldCollation;
import org.apache.calcite.rex.RexLiteral;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.rex.RexOver;
import org.apache.calcite.rex.RexSlot;
import org.apache.calcite.rex.RexUnknownAs;
import org.apache.calcite.rex.RexWindow;
import org.apache.calcite.rex.RexWindowBound;
import org.apache.calcite.rex.RexWindowBounds;
import org.apache.calcite.rex.RexWindowExclusion;
import org.apache.calcite.sql.JoinConditionType;
import org.apache.calcite.sql.JoinType;
import org.apache.calcite.sql.SqlAggFunction;
import org.apache.calcite.sql.SqlExplain;
import org.apache.calcite.sql.SqlExplainFormat;
import org.apache.calcite.sql.SqlExplainLevel;
import org.apache.calcite.sql.SqlFunction;
import org.apache.calcite.sql.SqlIdentifier;
import org.apache.calcite.sql.SqlInsertKeyword;
import org.apache.calcite.sql.SqlJsonConstructorNullClause;
import org.apache.calcite.sql.SqlJsonQueryWrapperBehavior;
import org.apache.calcite.sql.SqlJsonValueEmptyOrErrorBehavior;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.SqlMatchRecognize;
import org.apache.calcite.sql.SqlOperator;
import org.apache.calcite.sql.SqlOperatorTable;
import org.apache.calcite.sql.SqlSelectKeyword;
import org.apache.calcite.sql.SqlSyntax;
import org.apache.calcite.sql.fun.SqlStdOperatorTable;
import org.apache.calcite.sql.fun.SqlTrimFunction;
import org.apache.calcite.sql.parser.SqlParserPos;
import org.apache.calcite.sql.type.SqlTypeName;
import org.apache.calcite.sql.validate.SqlNameMatchers;
import org.apache.calcite.util.ImmutableBitSet;
import org.apache.calcite.util.JsonBuilder;
import org.apache.calcite.util.Sarg;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.PolyNull;
import org.opensearch.sql.calcite.type.AbstractExprRelDataType;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory;
import org.opensearch.sql.calcite.utils.OpenSearchTypeFactory.ExprUDT;

/**
 * An extension to {@link RelJson} to allow serialization & deserialization of UDTs
 *
 * <p>It replicates a lot of methods from {@link RelJson} because we can not override some private
 * methods and because we cannot create an instance of ExtendedRelJson with the custom values for
 * private final fields not included in public constructors of RelJson. For example, there is no
 * public constructor with inputTranslator and operatorTable. As a result, every method that make
 * use of these private fields has to be copied in ExtendedRelJson.
 */
public class ExtendedRelJson extends RelJson {

    private final JsonBuilder jsonBuilder;

    private final InputTranslator inputTranslator;

    private final SqlOperatorTable operatorTable;

    /**
     * Registry of enum classes that can be serialized to JSON, replicated from {@link RelEnumTypes}
     * as toEnum(String) method is package private
     */
    private static final ImmutableMap<String, Enum<?>> ENUM_BY_NAME;

    static {
        // Build a mapping from enum constants to the enum instances, same as RelEnumTypes
        final ImmutableMap.Builder<String, Enum<?>> enumByName = ImmutableMap.builder();
        registerEnum(enumByName, JoinConditionType.class);
        registerEnum(enumByName, JoinType.class);
        registerEnum(enumByName, RexUnknownAs.class);
        registerEnum(enumByName, SqlExplain.Depth.class);
        registerEnum(enumByName, SqlExplainFormat.class);
        registerEnum(enumByName, SqlExplainLevel.class);
        registerEnum(enumByName, SqlInsertKeyword.class);
        registerEnum(enumByName, SqlJsonConstructorNullClause.class);
        registerEnum(enumByName, SqlJsonQueryWrapperBehavior.class);
        registerEnum(enumByName, SqlJsonValueEmptyOrErrorBehavior.class);
        registerEnum(enumByName, SqlMatchRecognize.AfterOption.class);
        registerEnum(enumByName, SqlSelectKeyword.class);
        registerEnum(enumByName, SqlTrimFunction.Flag.class);
        registerEnum(enumByName, TimeUnitRange.class);
        registerEnum(enumByName, TableModify.Operation.class);
        ENUM_BY_NAME = enumByName.build();
    }

    private static void registerEnum(ImmutableMap.Builder<String, Enum<?>> builder, Class<? extends Enum<?>> enumClass) {
        for (Enum<?> enumConstant : enumClass.getEnumConstants()) {
            builder.put(enumConstant.name(), enumConstant);
        }
    }

    private ExtendedRelJson(JsonBuilder jsonBuilder) {
        super(jsonBuilder);
        this.jsonBuilder = jsonBuilder;
        this.inputTranslator = null;
        this.operatorTable = SqlStdOperatorTable.instance();
    }

    private ExtendedRelJson(@Nullable JsonBuilder jsonBuilder, InputTranslator inputTranslator, SqlOperatorTable operatorTable) {
        super(jsonBuilder);
        this.jsonBuilder = jsonBuilder;
        this.inputTranslator = requireNonNull(inputTranslator, "inputTranslator");
        this.operatorTable = requireNonNull(operatorTable, "operatorTable");
    }

    /**
     * Creates a ExtendedRelJson.
     */
    public static ExtendedRelJson create(JsonBuilder jsonBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelJson withInputTranslator(InputTranslator inputTranslator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public RelJson withOperatorTable(SqlOperatorTable operatorTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @Nullable
    public Object toJson(@Nullable Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copied from RelJson since many overrides of toJson are private, thus not overridable.
    @Override
    public Object toJson(RexNode node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copied from RelJson as its private but used in toJson(RexNode)
    private Object toJson(RelDataTypeField node) {
        final Map<String, @Nullable Object> map;
        if (node.getType().isStruct()) {
            map = jsonBuilder().map();
            map.put("fields", toJson(node.getType()));
            map.put("nullable", node.getType().isNullable());
        } else {
            //noinspection unchecked
            map = (Map<String, @Nullable Object>) toJson(node.getType());
        }
        map.put("name", node.getName());
        return map;
    }

    /**
     * Modifies behavior for AbstractExprRelDataType instances, delegates to RelJson otherwise.
     */
    private Object toJson(RelDataType node) {
        final Map<String, @Nullable Object> map = jsonBuilder().map();
        if (node.isStruct()) {
            final List<@Nullable Object> list = jsonBuilder().list();
            for (RelDataTypeField field : node.getFieldList()) {
                list.add(toJson(field));
            }
            map.put("fields", list);
            map.put("nullable", node.isNullable());
        } else {
            // For UDT like EXPR_TIMESTAMP, we additionally save its UDT info as a tag.
            if (node instanceof AbstractExprRelDataType) {
                map.put("udt", ((AbstractExprRelDataType<?>) node).getUdt().name());
            }
            map.put("type", node.getSqlTypeName().name());
            map.put("nullable", node.isNullable());
            if (node.getComponentType() != null) {
                map.put("component", toJson(node.getComponentType()));
            }
            RelDataType keyType = node.getKeyType();
            if (keyType != null) {
                map.put("key", toJson(keyType));
            }
            RelDataType valueType = node.getValueType();
            if (valueType != null) {
                map.put("value", toJson(valueType));
            }
            if (node.getSqlTypeName().allowsPrec()) {
                map.put("precision", node.getPrecision());
            }
            if (node.getSqlTypeName().allowsScale()) {
                map.put("scale", node.getScale());
            }
        }
        return map;
    }

    // Copied from RelJson since its private but used in toJson(RexNode)
    private Map<String, @Nullable Object> toJson(SqlOperator operator) {
        // User-defined operators are not yet handled.
        Map<String, @Nullable Object> map = jsonBuilder().map();
        map.put("name", operator.getName());
        map.put("kind", operator.kind.toString());
        map.put("syntax", operator.getSyntax().toString());
        return map;
    }

    // Copied from RelJson since its private but used in toJson(RexNode)
    private Object toJson(RexWindow window) {
        final Map<String, @Nullable Object> map = jsonBuilder().map();
        if (!window.partitionKeys.isEmpty()) {
            map.put("partition", toJson(window.partitionKeys));
        }
        if (!window.orderKeys.isEmpty()) {
            map.put("order", toJson(window.orderKeys));
        }
        if (window.getLowerBound() == null) {
            // No ROWS or RANGE clause
        } else if (window.getUpperBound() == null) {
            if (window.isRows()) {
                map.put("rows-lower", toJson(window.getLowerBound()));
            } else {
                map.put("range-lower", toJson(window.getLowerBound()));
            }
        } else {
            if (window.isRows()) {
                map.put("rows-lower", toJson(window.getLowerBound()));
                map.put("rows-upper", toJson(window.getUpperBound()));
            } else {
                map.put("range-lower", toJson(window.getLowerBound()));
                map.put("range-upper", toJson(window.getUpperBound()));
            }
        }
        return map;
    }

    /**
     * Reconstruct a RelDataType from a json map. It overrides {@link
     * RelJson#toType(RelDataTypeFactory, Object)} to handle the reconstruction of user-defined types
     * (UDTs).
     */
    @Override
    public RelDataType toType(RelDataTypeFactory typeFactory, Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Reconstruct a RexNode from a Json object using the provided cluster context.
     *
     * <p>This method overrides {@link RelJson#toRex(RelOptCluster, Object)} to use our custom {@code
     * toRex(RelInput, Object)} implementation which supports UDT deserialization and uses our own
     * {@code inputTranslator} and {@code operatorTable} instances.
     */
    @Override
    public RexNode toRex(RelOptCluster cluster, Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copied from RelJson for the access of custom inputTranslator and operatorTable
    @SuppressWarnings({ "rawtypes", "unchecked" })
    @PolyNull
    RexNode toRex(RelInput relInput, @PolyNull Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private JsonBuilder jsonBuilder() {
        return requireNonNull(jsonBuilder, "jsonBuilder");
    }

    // Copied from RelJson because it's private but used in toRex(RelInput, Object)
    @SuppressWarnings("unchecked")
    private static <T extends Object> T get(Map<String, ? extends @Nullable Object> map, String key) {
        return (T) requireNonNull(map.get(key), () -> "entry for key " + key);
    }

    // Copied from RelJson for the usage of custom operatorTable
    @Nullable
    SqlOperator toOp(Map<String, ? extends @Nullable Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copied from RelJson for the usage of custom operatorTable
    @Nullable
    SqlAggFunction toAggregation(Map<String, ? extends @Nullable Object> map) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Copied from RelJson because it's private but used in toRex(RelInput, Object)
    private List<RexNode> toRexList(RelInput relInput, List operands) {
        final List<RexNode> list = new ArrayList<>();
        for (Object operand : operands) {
            list.add(toRex(relInput, operand));
        }
        return list;
    }

    // Copied from RelJson because it's private but used in toRex(RelInput, Object)
    private void addRexFieldCollationList(List<RexFieldCollation> list, RelInput relInput, @Nullable List<Map<String, Object>> order) {
        if (order == null) {
            return;
        }
        for (Map<String, Object> o : order) {
            RexNode expr = requireNonNull(toRex(relInput, o.get("expr")), "expr");
            Set<SqlKind> directions = new HashSet<>();
            if (RelFieldCollation.Direction.valueOf(get(o, "direction")) == RelFieldCollation.Direction.DESCENDING) {
                directions.add(SqlKind.DESCENDING);
            }
            if (RelFieldCollation.NullDirection.valueOf(get(o, "null-direction")) == RelFieldCollation.NullDirection.FIRST) {
                directions.add(SqlKind.NULLS_FIRST);
            } else {
                directions.add(SqlKind.NULLS_LAST);
            }
            list.add(new RexFieldCollation(expr, directions));
        }
    }

    /**
     * Converts a string to an enum value. Replicated from RelEnumTypes.toEnum() since it's
     * package-private.
     */
    @SuppressWarnings("unchecked")
    private static <E extends Enum<E>> E toEnum(String name) {
        return (E) requireNonNull(ENUM_BY_NAME.get(name), () -> "No enum registered for name: " + name);
    }

    // Copied from RelJson because it's private but used in toRex(RelInput, Object)
    @Nullable
    private RexWindowBound toRexWindowBound(RelInput relInput, @Nullable Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        final String type = get(map, "type");
        switch(type) {
            case "CURRENT_ROW":
                return RexWindowBounds.CURRENT_ROW;
            case "UNBOUNDED_PRECEDING":
                return RexWindowBounds.UNBOUNDED_PRECEDING;
            case "UNBOUNDED_FOLLOWING":
                return RexWindowBounds.UNBOUNDED_FOLLOWING;
            case "PRECEDING":
                return RexWindowBounds.preceding(toRex(relInput, get(map, "offset")));
            case "FOLLOWING":
                return RexWindowBounds.following(toRex(relInput, get(map, "offset")));
            default:
                throw new UnsupportedOperationException("cannot convert " + type + " to rex window bound");
        }
    }

    // Copied from RelJson because it's private but used in toRex(RelInput, Object)
    @Nullable
    private static RexWindowExclusion toRexWindowExclusion(@Nullable Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        final String type = get(map, "type");
        switch(type) {
            case "CURRENT_ROW":
                return RexWindowExclusion.EXCLUDE_CURRENT_ROW;
            case "GROUP":
                return RexWindowExclusion.EXCLUDE_GROUP;
            case "TIES":
                return RexWindowExclusion.EXCLUDE_TIES;
            case "NO OTHERS":
                return RexWindowExclusion.EXCLUDE_NO_OTHER;
            default:
                throw new UnsupportedOperationException("cannot convert " + type + " to rex window exclusion");
        }
    }

    /**
     * Special context from which a relational expression can be initialized, reading from a
     * serialized form of the relational expression.
     *
     * <p>Contains only a cluster and an empty list of inputs; most methods throw {@link
     * UnsupportedOperationException}.
     *
     * <p>Replicated from {@link RelJson}
     */
    private static class RelInputForCluster implements RelInput {

        private final RelOptCluster cluster;

        RelInputForCluster(RelOptCluster cluster) {
            this.cluster = cluster;
        }

        @Override
        public RelOptCluster getCluster() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelTraitSet getTraitSet() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelOptTable getTable(String table) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelNode getInput() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<RelNode> getInputs() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public RexNode getExpression(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ImmutableBitSet getBitSet(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public List<ImmutableBitSet> getBitSetList(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public List<AggregateCall> getAggregateCalls(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public Object get(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public String getString(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public float getFloat(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public BigDecimal getBigDecimal(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public <E extends Enum<E>> E getEnum(String tag, Class<E> enumClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public List<RexNode> getExpressionList(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public List<String> getStringList(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public List<Integer> getIntegerList(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        @Nullable
        public List<List<Integer>> getIntegerListList(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelDataType getRowType(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelDataType getRowType(String expressionsTag, String fieldsTag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelCollation getCollation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RelDistribution getDistribution() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ImmutableList<ImmutableList<RexLiteral>> getTuples(String tag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public boolean getBoolean(String tag, boolean default_) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static RexNode translateInput(RelJson relJson, int input, Map<String, @Nullable Object> map, RelInput relInput) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
