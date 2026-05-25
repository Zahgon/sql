/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage;

import static org.opensearch.search.aggregations.MultiBucketConsumerService.DEFAULT_MAX_BUCKETS;
import com.google.common.annotations.VisibleForTesting;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.apache.calcite.plan.RelOptCluster;
import org.apache.calcite.plan.RelOptTable;
import org.apache.calcite.rel.RelNode;
import org.apache.calcite.util.CompositeMap;
import org.opensearch.common.unit.TimeValue;
import org.opensearch.sql.calcite.plan.AbstractOpenSearchTable;
import org.opensearch.sql.common.setting.Settings;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.data.type.ExprType;
import org.opensearch.sql.opensearch.client.OpenSearchClient;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;
import org.opensearch.sql.opensearch.data.value.OpenSearchExprValueFactory;
import org.opensearch.sql.opensearch.monitor.OpenSearchMemoryHealthy;
import org.opensearch.sql.opensearch.monitor.OpenSearchResourceMonitor;
import org.opensearch.sql.opensearch.planner.physical.ADOperator;
import org.opensearch.sql.opensearch.planner.physical.MLCommonsOperator;
import org.opensearch.sql.opensearch.planner.physical.MLOperator;
import org.opensearch.sql.opensearch.planner.physical.OpenSearchEvalOperator;
import org.opensearch.sql.opensearch.request.OpenSearchRequest;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.request.system.OpenSearchDescribeIndexRequest;
import org.opensearch.sql.opensearch.storage.scan.CalciteLogicalIndexScan;
import org.opensearch.sql.opensearch.storage.scan.OpenSearchIndexScan;
import org.opensearch.sql.opensearch.storage.scan.OpenSearchIndexScanBuilder;
import org.opensearch.sql.planner.DefaultImplementor;
import org.opensearch.sql.planner.logical.LogicalAD;
import org.opensearch.sql.planner.logical.LogicalEval;
import org.opensearch.sql.planner.logical.LogicalML;
import org.opensearch.sql.planner.logical.LogicalMLCommons;
import org.opensearch.sql.planner.logical.LogicalPlan;
import org.opensearch.sql.planner.physical.PhysicalPlan;
import org.opensearch.sql.storage.read.TableScanBuilder;
import org.opensearch.transport.client.node.NodeClient;

/**
 * OpenSearch table (index) implementation.
 */
public class OpenSearchIndex extends AbstractOpenSearchTable {

    public static final String METADATA_FIELD_ID = "_id";

    public static final String METADATA_FIELD_INDEX = "_index";

    public static final String METADATA_FIELD_SCORE = "_score";

    public static final String METADATA_FIELD_MAXSCORE = "_maxscore";

    public static final String METADATA_FIELD_SORT = "_sort";

    public static final String METADATA_FIELD_ROUTING = "_routing";

    public static final java.util.Map<String, ExprType> METADATAFIELD_TYPE_MAP = new LinkedHashMap<>() {

        {
            put(METADATA_FIELD_ID, ExprCoreType.STRING);
            put(METADATA_FIELD_INDEX, ExprCoreType.STRING);
            put(METADATA_FIELD_SCORE, ExprCoreType.FLOAT);
            put(METADATA_FIELD_MAXSCORE, ExprCoreType.FLOAT);
            put(METADATA_FIELD_SORT, ExprCoreType.LONG);
            put(METADATA_FIELD_ROUTING, ExprCoreType.STRING);
        }
    };

    /**
     * OpenSearch client connection.
     */
    @Getter
    private final OpenSearchClient client;

    @Getter
    private final Settings settings;

    /**
     * {@link OpenSearchRequest.IndexName}.
     */
    @Getter
    private final OpenSearchRequest.IndexName indexName;

    /**
     * The cached mapping of field and type in index.
     */
    private Map<String, OpenSearchDataType> cachedFieldOpenSearchTypes = null;

    /**
     * The cached ExprType of fields.
     */
    private Map<String, ExprType> cachedFieldTypes = null;

    /**
     * The cached mapping of alias type field to its original path.
     */
    private Map<String, String> aliasMapping = null;

    /**
     * The cached max result window setting of index.
     */
    private Integer cachedMaxResultWindow = null;

    /**
     * Constructor.
     */
    public OpenSearchIndex(OpenSearchClient client, Settings settings, String indexName) {
        this.client = client;
        this.settings = settings;
        this.indexName = new OpenSearchRequest.IndexName(indexName);
    }

    @Override
    public RelNode toRel(RelOptTable.ToRelContext context, RelOptTable relOptTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean exists() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void create(Map<String, ExprType> schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
   * TODO: Assume indexName doesn't have wildcard.
   *  Need to either handle field name conflicts
   *   or lazy evaluate when query engine pulls field type.
   */
    /**
     * Get simplified parsed mapping info. Unlike {@link #getFieldOpenSearchTypes()} it returns a
     * flattened map.
     *
     * @return A map between field names and matching `ExprCoreType`s.
     */
    @Override
    public Map<String, ExprType> getFieldTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, ExprType> getReservedFieldTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // Return all field types including reserved fields
    public Map<String, ExprType> getAllFieldTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, String> getAliasMapping() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get parsed mapping info.
     *
     * @return A complete map between field names and their types.
     */
    public Map<String, OpenSearchDataType> getFieldOpenSearchTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Get the max result window setting of the table.
     */
    public Integer getMaxResultWindow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getQueryBucketSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Integer getMaxBuckets() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * TODO: Push down operations to index scan operator as much as possible in future.
     */
    @Override
    public PhysicalPlan implement(LogicalPlan plan) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public TableScanBuilder createScanBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private OpenSearchExprValueFactory createExprValueFactory() {
        Map<String, OpenSearchDataType> allFields = new HashMap<>();
        getReservedFieldTypes().forEach((k, v) -> allFields.put(k, OpenSearchDataType.of(v)));
        allFields.putAll(getFieldOpenSearchTypes());
        return new OpenSearchExprValueFactory(allFields, settings.getSettingValue(Settings.Key.FIELD_TYPE_TOLERANCE));
    }

    public boolean isFieldTypeTolerance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @VisibleForTesting
    @RequiredArgsConstructor
    public static class OpenSearchDefaultImplementor extends DefaultImplementor<OpenSearchIndexScan> {

        private final OpenSearchClient client;

        @Override
        public PhysicalPlan visitMLCommons(LogicalMLCommons node, OpenSearchIndexScan context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PhysicalPlan visitAD(LogicalAD node, OpenSearchIndexScan context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PhysicalPlan visitML(LogicalML node, OpenSearchIndexScan context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public PhysicalPlan visitEval(LogicalEval node, OpenSearchIndexScan context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public OpenSearchRequestBuilder createRequestBuilder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public OpenSearchResourceMonitor createOpenSearchResourceMonitor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The v3 API to build an OpenSearchRequest, calling by CalciteEnumerableIndexScan
     */
    public OpenSearchRequest buildRequest(OpenSearchRequestBuilder requestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
