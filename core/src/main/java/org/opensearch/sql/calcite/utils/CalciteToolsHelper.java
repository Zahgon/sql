/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
/*
 * This file contains code from the Apache Calcite project (original license below).
 * It contains modifications, which are licensed as above:
 */
/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to you under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.opensearch.sql.calcite.utils;

import static java.util.Objects.requireNonNull;
import static org.opensearch.sql.monitor.profile.MetricName.OPTIMIZE;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Type;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.Instant;
import java.util.List;
import java.util.Properties;
import java.util.function.Consumer;
import org.apache.calcite.adapter.enumerable.EnumerableConvention;
import org.apache.calcite.adapter.enumerable.EnumerableRel;
import org.apache.calcite.adapter.java.JavaTypeFactory;
import org.apache.calcite.avatica.AvaticaConnection;
import org.apache.calcite.avatica.AvaticaFactory;
import org.apache.calcite.avatica.Meta;
import org.apache.calcite.avatica.UnregisteredDriver;
import org.apache.calcite.config.CalciteConnectionProperty;
import org.apache.calcite.interpreter.BindableConvention;
import org.apache.calcite.interpreter.Bindables;
import org.apache.calcite.jdbc.CalciteFactory;
import org.apache.calcite.jdbc.CalciteJdbc41Factory;
import org.apache.calcite.jdbc.CalcitePrepare;
import org.apache.calcite.jdbc.CalciteSchema;
import org.apache.calcite.jdbc.Driver;
import org.apache.calcite.plan.Context;
import org.apache.calcite.plan.Contexts;
import org.apache.calcite.plan.Convention;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptPlanner;
import org.apache.calcite.plan.RelOptRule;
import org.apache.calcite.plan.RelOptSchema;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.plan.RelOptTable.ViewExpander;
import org.apache.calcite.plan.RelOptUtil;
import org.apache.calcite.plan.hep.HepPlanner;
import org.apache.calcite.plan.hep.HepProgram;
import org.apache.calcite.plan.hep.HepProgramBuilder;
import org.apache.calcite.prepare.CalciteCatalogReader;
import org.apache.calcite.prepare.CalcitePrepareImpl;
import org.apache.calcite.prepare.Prepare.CatalogReader;
import org.apache.calcite.rel.RelHomogeneousShuttle;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.rel.RelRoot;
import org.apache.calcite.rel.RelShuttle;
import org.apache.calcite.rel.core.TableScan;
import org.apache.calcite.rel.hint.HintStrategyTable;
import org.apache.calcite.rel.logical.LogicalTableScan;
import org.apache.calcite.rel.rules.FilterMergeRule;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rel.type.RelDataTypeSystem;
import org.apache.calcite.rex.RexBuilder;
import org.apache.calcite.rex.RexNode;
import org.apache.calcite.runtime.Bindable;
import org.apache.calcite.runtime.Hook;
import org.apache.calcite.schema.SchemaPlus;
import org.apache.calcite.server.CalciteServerStatement;
import org.apache.calcite.sql.SqlKind;
import org.apache.calcite.sql.parser.SqlParserPos;
import org.apache.calcite.sql.validate.SqlValidator;
import org.apache.calcite.sql2rel.RelFieldTrimmer;
import org.apache.calcite.sql2rel.SqlRexConvertletTable;
import org.apache.calcite.sql2rel.SqlToRelConverter;
import org.apache.calcite.tools.FrameworkConfig;
import org.apache.calcite.tools.Frameworks;
import org.apache.calcite.tools.RelBuilder;
import org.apache.calcite.tools.RelBuilderFactory;
import org.apache.calcite.tools.RelRunner;
import org.apache.calcite.util.Holder;
import org.apache.calcite.util.Util;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.opensearch.sql.calcite.CalcitePlanContext;
import org.opensearch.sql.calcite.plan.Scannable;
import org.opensearch.sql.calcite.plan.rule.OpenSearchRules;
import org.opensearch.sql.calcite.plan.rule.PPLSimplifyDedupRule;
import org.opensearch.sql.calcite.profile.PlanProfileBuilder;
import org.opensearch.sql.common.error.ErrorCode;
import org.opensearch.sql.common.error.ErrorReport;
import org.opensearch.sql.expression.function.PPLBuiltinOperators;
import org.opensearch.sql.monitor.profile.ProfileContext;
import org.opensearch.sql.monitor.profile.ProfileMetric;
import org.opensearch.sql.monitor.profile.QueryProfiling;

/**
 * Calcite Tools Helper. This class is used to create customized: 1. Connection 2. JavaTypeFactory
 * 3. RelBuilder 4. RelRunner 5. CalcitePreparingStmt. TODO delete it in future if possible.
 */
public class CalciteToolsHelper {

    /**
     * Create a RelBuilder with testing
     */
    public static RelBuilder create(FrameworkConfig config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Create a RelBuilder with typeFactory
     */
    public static OpenSearchRelBuilder create(FrameworkConfig config, JavaTypeFactory typeFactory, Connection connection) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Connection connect(FrameworkConfig config, JavaTypeFactory typeFactory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static RelBuilderFactory proto(final Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method copied from {@link Frameworks#withPrepare(FrameworkConfig,
     * Frameworks.BasePrepareAction)}. The purpose is the method {@link
     * CalciteFactory#newConnection(UnregisteredDriver, AvaticaFactory, String, Properties)} create
     * connection with null instance of JavaTypeFactory. So we add a parameter JavaTypeFactory.
     */
    private static <R> R withPrepare(FrameworkConfig config, JavaTypeFactory typeFactory, Connection connection, Frameworks.BasePrepareAction<R> action) {
        try {
            final Properties info = new Properties();
            if (config.getTypeSystem() != RelDataTypeSystem.DEFAULT) {
                info.setProperty(CalciteConnectionProperty.TYPE_SYSTEM.camelName(), config.getTypeSystem().getClass().getName());
            }
            final CalciteServerStatement statement = connection.createStatement().unwrap(CalciteServerStatement.class);
            return new OpenSearchPrepareImpl().perform(statement, config, typeFactory, action);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static class OpenSearchDriver extends Driver {

        public Connection connect(String url, Properties info, CalciteSchema rootSchema, JavaTypeFactory typeFactory) throws SQLException {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public CalcitePrepare createPrepare() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * do nothing, just extend for a public construct for new
     */
    public static class OpenSearchRelBuilder extends RelBuilder {

        public OpenSearchRelBuilder(Context context, RelOptCluster cluster, RelOptSchema relOptSchema) {
            super(context, cluster, relOptSchema);
        }

        @Override
        public AggCall avg(boolean distinct, String alias, RexNode operand) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public static class OpenSearchPrepareImpl extends CalcitePrepareImpl {

        /**
         * Similar to {@link CalcitePrepareImpl#perform(CalciteServerStatement, FrameworkConfig,
         * Frameworks.BasePrepareAction)}, but with a custom typeFactory.
         */
        public <R> R perform(CalciteServerStatement statement, FrameworkConfig config, JavaTypeFactory typeFactory, Frameworks.BasePrepareAction<R> action) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private void registerCustomizedRules(RelOptPlanner planner) {
            OpenSearchRules.OPEN_SEARCH_OPT_RULES.forEach(planner::addRule);
        }

        /**
         * Customize CalcitePreparingStmt. Override {@link CalcitePrepareImpl#getPreparingStmt} and
         * return {@link OpenSearchCalcitePreparingStmt}
         */
        @Override
        protected CalcitePrepareImpl.CalcitePreparingStmt getPreparingStmt(CalcitePrepare.Context context, Type elementType, CalciteCatalogReader catalogReader, RelOptPlanner planner) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Similar to {@link CalcitePrepareImpl.CalcitePreparingStmt}. Customize the logic to convert an
     * EnumerableTableScan to BindableTableScan.
     */
    public static class OpenSearchCalcitePreparingStmt extends CalcitePrepareImpl.CalcitePreparingStmt {

        protected final RelOptCluster cluster;

        public OpenSearchCalcitePreparingStmt(CalcitePrepareImpl prepare, CalcitePrepare.Context context, CatalogReader catalogReader, RelDataTypeFactory typeFactory, CalciteSchema schema, EnumerableRel.Prefer prefer, RelOptCluster cluster, Convention resultConvention, SqlRexConvertletTable convertletTable) {
            super(prepare, context, catalogReader, typeFactory, schema, prefer, cluster, resultConvention, convertletTable);
            this.cluster = cluster;
        }

        @Override
        protected PreparedResult implement(RelRoot root) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected SqlToRelConverter getSqlToRelConverter(SqlValidator validator, CatalogReader catalogReader, SqlToRelConverter.Config config) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected RelRoot trimUnusedFields(RelRoot root) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static boolean shouldTrim(RelNode rootRel) {
            // For now, don't trim if there are more than 3 joins. The projects
            // near the leaves created by trim migrate past joins and seem to
            // prevent join-reordering.
            return THREAD_TRIM.get() || RelOptUtil.countJoins(rootRel) < 2;
        }
    }

    public static class OpenSearchSqlToRelConverter extends SqlToRelConverter {

        protected final RelBuilder relBuilder;

        public OpenSearchSqlToRelConverter(ViewExpander viewExpander, @Nullable SqlValidator validator, CatalogReader catalogReader, RelOptCluster cluster, SqlRexConvertletTable convertletTable, Config config) {
            this(viewExpander, validator, catalogReader, cluster, convertletTable, preserveHintStrategies(cluster, config), true);
        }

        private OpenSearchSqlToRelConverter(ViewExpander viewExpander, @Nullable SqlValidator validator, CatalogReader catalogReader, RelOptCluster cluster, SqlRexConvertletTable convertletTable, Config effectiveConfig, boolean ignored) {
            super(viewExpander, validator, catalogReader, cluster, convertletTable, effectiveConfig);
            this.relBuilder = effectiveConfig.getRelBuilderFactory().create(cluster, validator != null ? validator.getCatalogReader().unwrap(RelOptSchema.class) : null).transform(effectiveConfig.getRelBuilderConfigTransform());
        }

        @Override
        protected RelFieldTrimmer newFieldTrimmer() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // SqlToRelConverter always installs the hint strategy table from its config onto the cluster.
        // When prepare-time trimming reuses an incoming RelNode cluster, preserve any PPL-specific
        // aggregate hint strategies that were already registered during analysis.
        private static Config preserveHintStrategies(RelOptCluster cluster, Config config) {
            if (config.getHintStrategyTable() == HintStrategyTable.EMPTY && cluster.getHintStrategies() != HintStrategyTable.EMPTY) {
                return config.withHintStrategyTable(cluster.getHintStrategies());
            }
            return config;
        }
    }

    public static class OpenSearchRelRunners {

        private static boolean isNonPushdownEnumerableAggregate(String message) {
            return message.contains("Error while preparing plan") && message.contains("CalciteEnumerableNestedAggregate");
        }

        // Detect if error is due to window functions in unsupported context (bins on time fields)
        private static boolean isWindowBinOnTimeField(SQLException e) {
            String errorMsg = e.getMessage();
            return errorMsg != null && errorMsg.contains("Error while preparing plan") && errorMsg.contains("WIDTH_BUCKET");
        }

        // Traverse Calcite SQL exceptions in search of the root cause, since Calcite's outer error
        // messages aren't really usable for users
        private static String rootCauseMessage(Throwable e) {
            String rc = null;
            if (e.getCause() != null) {
                rc = rootCauseMessage(e.getCause());
            }
            for (int i = 0; rc == null && i < e.getSuppressed().length; i++) {
                rc = rootCauseMessage(e.getSuppressed()[i]);
            }
            return rc != null ? rc : e.getMessage();
        }

        private static void enrichErrorsForSpecialCases(ErrorReport.Builder report, SQLException e) {
            if (e.getMessage().contains("Error while preparing plan [") && e.getCause() != null) {
                // Generic 'something went wrong' planning error, try to get the cause
                int planStart = e.getMessage().indexOf('[');
                int planEnd = e.getMessage().lastIndexOf(']');
                report.context("plan", e.getMessage().substring(planStart + 1, planEnd)).details(rootCauseMessage(e));
            }
            if (isWindowBinOnTimeField(e)) {
                report.details("The 'bins' parameter on timestamp fields requires: (1) pushdown to be enabled" + " (controlled by plugins.calcite.pushdown.enabled, enabled by default), and" + " (2) the timestamp field to be used as an aggregation bucket (e.g., 'stats" + " count() by @timestamp').").code(ErrorCode.UNSUPPORTED_OPERATION).context("is_window_bin_on_time_field", true).suggestion("check pushdown is enabled and review the aggregation");
            }
        }

        /**
         * Runs a relational expression by existing connection. This class copied from {@link
         * org.apache.calcite.tools.RelRunners#run(RelNode)}
         */
        public static PreparedStatement run(CalcitePlanContext context, RelNode rel) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Try to optimize the plan by using HepPlanner
     */
    private static final List<RelOptRule> hepRuleList = List.of(FilterMergeRule.Config.DEFAULT.toRule(), PPLSimplifyDedupRule.DEDUP_SIMPLIFY_RULE);

    private static final HepProgram HEP_PROGRAM = new HepProgramBuilder().addRuleCollection(hepRuleList).build();

    public static RelNode optimize(RelNode plan, CalcitePlanContext context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
