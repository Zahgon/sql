/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.planner.physical;

import static org.opensearch.sql.utils.MLCommonsConstants.MODELID;
import static org.opensearch.sql.utils.MLCommonsConstants.STATUS;
import static org.opensearch.sql.utils.MLCommonsConstants.TASKID;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.ml.client.MachineLearningNodeClient;
import org.opensearch.ml.common.FunctionName;
import org.opensearch.ml.common.dataframe.ColumnMeta;
import org.opensearch.ml.common.dataframe.ColumnValue;
import org.opensearch.ml.common.dataframe.DataFrame;
import org.opensearch.ml.common.dataframe.DataFrameBuilder;
import org.opensearch.ml.common.dataframe.Row;
import org.opensearch.ml.common.dataset.DataFrameInputDataset;
import org.opensearch.ml.common.input.MLInput;
import org.opensearch.ml.common.input.parameter.MLAlgoParams;
import org.opensearch.ml.common.input.parameter.sample.SampleAlgoParams;
import org.opensearch.ml.common.output.MLOutput;
import org.opensearch.ml.common.output.MLPredictionOutput;
import org.opensearch.ml.common.output.MLTrainingOutput;
import org.opensearch.sql.data.model.ExprBooleanValue;
import org.opensearch.sql.data.model.ExprDoubleValue;
import org.opensearch.sql.data.model.ExprFloatValue;
import org.opensearch.sql.data.model.ExprIntegerValue;
import org.opensearch.sql.data.model.ExprLongValue;
import org.opensearch.sql.data.model.ExprShortValue;
import org.opensearch.sql.data.model.ExprStringValue;
import org.opensearch.sql.data.model.ExprTupleValue;
import org.opensearch.sql.data.model.ExprValue;
import org.opensearch.sql.opensearch.client.MLClient;
import org.opensearch.sql.planner.physical.PhysicalPlan;
import org.opensearch.transport.client.node.NodeClient;

/**
 * Common method actions for ml-commons related operators.
 */
public abstract class MLCommonsOperatorActions extends PhysicalPlan {

    /**
     * generate ml-commons request input dataset.
     *
     * @param input physical input
     * @return ml-commons dataframe
     */
    protected DataFrame generateInputDataset(PhysicalPlan input) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generate ml-commons request input dataset per each category based on a given category field.
     * Each category value will be a {@link DataFrame} pair, where the left one contains all fields
     * for building response, and the right one contains all fields except the aggregated field for ml
     * prediction. This is a temporary solution before ml-commons supports 2 dimensional input.
     *
     * @param input physical input
     * @param categoryField String, the field should be aggregated on
     * @return list of ml-commons dataframe pairs
     */
    protected List<Pair<DataFrame, DataFrame>> generateCategorizedInputDataset(PhysicalPlan input, String categoryField) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * covert result schema into ExprValue.
     *
     * @param columnMetas column metas
     * @param row row
     * @return a map of result schema in ExprValue format
     */
    protected Map<String, ExprValue> convertRowIntoExprValue(ColumnMeta[] columnMetas, Row row) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * populate result map by ml-commons supported data type.
     *
     * @param columnValue column value
     * @param resultKeyName result kay name
     * @param resultBuilder result builder
     */
    protected void populateResultBuilder(ColumnValue columnValue, String resultKeyName, ImmutableMap.Builder<String, ExprValue> resultBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * concert result into ExprValue.
     *
     * @param columnMetas column metas
     * @param row row
     * @param schema schema
     * @return a map of result in ExprValue format
     */
    protected Map<String, ExprValue> convertResultRowIntoExprValue(ColumnMeta[] columnMetas, Row row, Map<String, ExprValue> schema) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * iterate result and built it into ExprTupleValue.
     *
     * @param inputRowIter input row iterator
     * @param inputDataFrame input data frame
     * @param predictionResult prediction result
     * @param resultRowIter result row iterator
     * @return result in ExprTupleValue format
     */
    protected ExprTupleValue buildResult(Iterator<Row> inputRowIter, DataFrame inputDataFrame, MLPredictionOutput predictionResult, Iterator<Row> resultRowIter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get ml-commons train and predict result.
     *
     * @param functionName ml-commons algorithm name
     * @param mlAlgoParams ml-commons algorithm parameters
     * @param inputDataFrame input data frame
     * @param nodeClient node client
     * @return ml-commons train and predict result
     */
    protected MLPredictionOutput getMLPredictionResult(FunctionName functionName, MLAlgoParams mlAlgoParams, DataFrame inputDataFrame, NodeClient nodeClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * get ml-commons train, predict and trainandpredict result.
     *
     * @param inputDataFrame input data frame
     * @param arguments ml parameters
     * @param nodeClient node client
     * @return ml-commons result
     */
    protected MLOutput getMLOutput(DataFrame inputDataFrame, Map<String, Object> arguments, NodeClient nodeClient) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * iterate result and built it into ExprTupleValue.
     *
     * @param inputRowIter input row iterator
     * @param inputDataFrame input data frame
     * @param mlResult train/predict result
     * @param resultRowIter predict result iterator
     * @return result in ExprTupleValue format
     */
    protected ExprTupleValue buildPPLResult(boolean isPredict, Iterator<Row> inputRowIter, DataFrame inputDataFrame, MLOutput mlResult, Iterator<Row> resultRowIter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected ExprTupleValue buildTrainResult(MLTrainingOutput trainResult) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static class MLInputRows extends LinkedList<Map<String, Object>> {

        /**
         * Add tuple value to input map, skip if any value is null.
         *
         * @param tupleValue a row in input data.
         */
        public void addTupleValue(Map<String, ExprValue> tupleValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Convert to DataFrame.
         *
         * @return DataFrame
         */
        public DataFrame toDataFrame() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Filter each row and convert to DataFrame.
         *
         * @param filter used to filter fields in each row
         * @return DataFrame
         */
        public DataFrame toFilteredDataFrame(Predicate<Map.Entry<String, Object>> filter) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
