/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.functions;

import java.util.*;
import java.util.stream.Collectors;
import lombok.Getter;
import org.apache.calcite.adapter.enumerable.NotNullImplementor;
import org.apache.calcite.adapter.enumerable.NullPolicy;
import org.apache.calcite.adapter.enumerable.RexToLixTranslator;
import org.apache.calcite.linq4j.tree.Expression;
import org.apache.calcite.linq4j.tree.Expressions;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.rex.RexCall;
import org.apache.calcite.sql.type.SqlReturnTypeInference;
import org.apache.calcite.sql.type.SqlTypeName;
import org.opensearch.geospatial.action.IpEnrichmentActionClient;
import org.opensearch.sql.common.utils.StringUtils;
import org.opensearch.sql.data.model.ExprIpValue;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.data.type.ExprCoreType;
import org.opensearch.sql.expression.function.ImplementorUDF;
import org.opensearch.sql.expression.function.UDFOperandMetadata;
import org.opensearch.transport.client.node.NodeClient;

/**
 * {@code GEOIP(dataSourceName, ipAddress[, options])} looks up location information from given IP
 * addresses via OpenSearch GeoSpatial plugin API. The options is a comma-separated list of fields
 * to be returned. If not specified, all fields are returned.
 *
 * <p>Signatures:
 *
 * <ul>
 *   <li>(STRING, IP) -> MAP
 *   <li>(STRING, IP, STRING) -> MAP
 * </ul>
 */
public class GeoIpFunction extends ImplementorUDF {

    public GeoIpFunction(NodeClient nodeClient) {
        super(new GeoIPImplementor(nodeClient), NullPolicy.ANY);
    }

    @Override
    public SqlReturnTypeInference getReturnTypeInference() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public UDFOperandMetadata getOperandMetadata() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class GeoIPImplementor implements NotNullImplementor {

        @Getter
        private static NodeClient nodeClient;

        public GeoIPImplementor(NodeClient nodeClient) {
            GeoIPImplementor.nodeClient = nodeClient;
        }

        @Override
        public Expression implement(RexToLixTranslator translator, RexCall call, List<Expression> translatedOperands) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Map<String, ?> fetchIpEnrichment(String dataSource, ExprIpValue ipAddress, NodeClient nodeClient) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Map<String, ?> fetchIpEnrichment(String dataSource, Object ipAddress, NodeClient nodeClient) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public static Map<String, ?> fetchIpEnrichment(String dataSource, ExprIpValue ipAddress, String commaSeparatedOptions, NodeClient nodeClient) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private static Map<String, ?> fetchIpEnrichment(String dataSource, String ipAddress, Set<String> options, NodeClient nodeClient) {
            IpEnrichmentActionClient ipClient = new IpEnrichmentActionClient(nodeClient);
            dataSource = StringUtils.unquoteText(dataSource);
            try {
                Map<String, Object> geoLocationData = ipClient.getGeoLocationData(ipAddress, dataSource);
                Map<String, ExprValue> enrichmentResult = geoLocationData.entrySet().stream().filter(entry -> options.isEmpty() || options.contains(entry.getKey())).collect(Collectors.toMap(Map.Entry::getKey, v -> new ExprStringValue(v.getValue().toString())));
                @SuppressWarnings("unchecked")
                Map<String, ?> result = (Map<String, ?>) ExprTupleValue.fromExprValueMap(enrichmentResult).valueForCalcite();
                return result;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
