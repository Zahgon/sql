/*
 * Copyright OpenSearch Contributors
 * SPDX-License-Identifier: Apache-2.0
 */
package org.opensearch.sql.opensearch.storage.scan.context;

import static org.opensearch.search.aggregations.MultiBucketConsumerService.DEFAULT_MAX_BUCKETS;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.apache.calcite.rel.RelFieldCollation;
import org.apache.commons.lang3.tuple.Pair;
import org.opensearch.search.aggregations.AggregationBuilder;
import org.opensearch.search.aggregations.AggregationBuilders;
import org.opensearch.search.aggregations.AggregatorFactories;
import org.opensearch.search.aggregations.BucketOrder;
import org.opensearch.search.aggregations.bucket.composite.CompositeAggregationBuilder;
import org.opensearch.search.aggregations.bucket.composite.CompositeValuesSourceBuilder;
import org.opensearch.search.aggregations.bucket.composite.DateHistogramValuesSourceBuilder;
import org.opensearch.search.aggregations.bucket.composite.HistogramValuesSourceBuilder;
import org.opensearch.search.aggregations.bucket.composite.TermsValuesSourceBuilder;
import org.opensearch.search.aggregations.bucket.histogram.DateHistogramAggregationBuilder;
import org.opensearch.search.aggregations.bucket.histogram.DateHistogramInterval;
import org.opensearch.search.aggregations.bucket.histogram.HistogramAggregationBuilder;
import org.opensearch.search.aggregations.bucket.missing.MissingOrder;
import org.opensearch.search.aggregations.bucket.nested.NestedAggregationBuilder;
import org.opensearch.search.aggregations.bucket.terms.MultiTermsAggregationBuilder;
import org.opensearch.search.aggregations.bucket.terms.TermsAggregationBuilder;
import org.opensearch.search.aggregations.metrics.TopHitsAggregationBuilder;
import org.opensearch.search.aggregations.support.MultiTermsValuesSourceConfig;
import org.opensearch.search.aggregations.support.ValuesSourceAggregationBuilder;
import org.opensearch.search.sort.SortOrder;
import org.opensearch.sql.opensearch.data.type.OpenSearchDataType;
import org.opensearch.sql.opensearch.request.OpenSearchRequestBuilder;
import org.opensearch.sql.opensearch.response.agg.BucketAggregationParser;
import org.opensearch.sql.opensearch.response.agg.CompositeAggregationParser;
import org.opensearch.sql.opensearch.response.agg.MetricParserHelper;
import org.opensearch.sql.opensearch.response.agg.OpenSearchAggregationResponseParser;

/**
 * A lambda aggregation pushdown action to apply on the {@link OpenSearchRequestBuilder}
 */
@Getter
@EqualsAndHashCode
public class AggPushDownAction implements OSRequestBuilderAction {

    private Pair<List<AggregationBuilder>, OpenSearchAggregationResponseParser> builderAndParser;

    private final Map<String, OpenSearchDataType> extendedTypeMapping;

    // Record the output field names of all buckets as the sequence of buckets
    private List<String> bucketNames;

    public AggPushDownAction(Pair<List<AggregationBuilder>, OpenSearchAggregationResponseParser> builderAndParser, Map<String, OpenSearchDataType> extendedTypeMapping, List<String> bucketNames) {
        this.builderAndParser = builderAndParser;
        this.extendedTypeMapping = extendedTypeMapping;
        this.bucketNames = bucketNames;
    }

    static int getScriptCount(AggregationBuilder aggBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static AggregatorFactories.Builder copySubAggregations(AggregationBuilder source) {
        AggregatorFactories.Builder copiedFactories = new AggregatorFactories.Builder();
        source.getSubAggregations().forEach(copiedFactories::addAggregator);
        source.getPipelineAggregations().forEach(copiedFactories::addPipelineAggregator);
        return copiedFactories;
    }

    private void replaceRootBuilder(AggregationBuilder originalRoot, AggregationBuilder newInnerBuilder) {
        AggregationBuilder finalBuilder = newInnerBuilder;
        if (originalRoot instanceof NestedAggregationBuilder nested) {
            finalBuilder = AggregationBuilders.nested(nested.getName(), nested.path()).subAggregation(newInnerBuilder);
        }
        builderAndParser = Pair.of(Collections.singletonList(finalBuilder), builderAndParser.getRight());
    }

    @Override
    public void apply(OpenSearchRequestBuilder requestBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convert a {@link CompositeAggregationParser} to {@link BucketAggregationParser}
     */
    private BucketAggregationParser convertTo(OpenSearchAggregationResponseParser parser) {
        if (parser instanceof BucketAggregationParser) {
            return (BucketAggregationParser) parser;
        } else if (parser instanceof CompositeAggregationParser) {
            MetricParserHelper helper = ((CompositeAggregationParser) parser).getMetricsParser();
            return new BucketAggregationParser(helper.getMetricParserMap().values().stream().toList(), helper.getCountAggNameList());
        } else {
            throw new IllegalStateException("Unexpected parser type: " + parser.getClass());
        }
    }

    private String multiTermsBucketNameAsString(CompositeAggregationBuilder composite) {
        return composite.sources().stream().map(TermsValuesSourceBuilder.class::cast).map(TermsValuesSourceBuilder::name).collect(// PIPE cannot be used in identifier
        Collectors.joining("|"));
    }

    /**
     * Re-pushdown a sort aggregation measure to replace the pushed composite aggregation
     */
    public void rePushDownSortAggMeasure(List<RelFieldCollation> collations, List<String> fieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Re-pushdown a nested aggregation for rare/top to replace the pushed composite aggregation
     */
    public void rePushDownRareTop(RareTopDigest digest) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Build a {@link TermsAggregationBuilder} by {@link TermsValuesSourceBuilder}
     */
    private TermsAggregationBuilder buildTermsAggregationBuilder(TermsValuesSourceBuilder terms, BucketOrder bucketOrder, int newSize) {
        TermsAggregationBuilder termsBuilder = new TermsAggregationBuilder(terms.name());
        termsBuilder.size(newSize);
        if (terms.field() != null) {
            termsBuilder.field(terms.field());
        }
        if (terms.script() != null) {
            termsBuilder.script(terms.script());
        }
        if (terms.userValuetypeHint() != null) {
            termsBuilder.userValueTypeHint(terms.userValuetypeHint());
        }
        if (bucketOrder != null) {
            termsBuilder.order(bucketOrder);
        }
        return termsBuilder;
    }

    /**
     * Build a {@link DateHistogramAggregationBuilder} by {@link DateHistogramValuesSourceBuilder}
     */
    private static void copyDateHistogramInterval(DateHistogramValuesSourceBuilder source, Consumer<DateHistogramInterval> fixedIntervalSetter, Consumer<DateHistogramInterval> calendarIntervalSetter) {
        try {
            fixedIntervalSetter.accept(source.getIntervalAsFixed());
            return;
        } catch (IllegalArgumentException | IllegalStateException ignored) {
            // Fallback to calendar interval.
        }
        try {
            calendarIntervalSetter.accept(source.getIntervalAsCalendar());
            return;
        } catch (IllegalArgumentException | IllegalStateException ignored) {
            throw new OpenSearchRequestBuilder.PushDownUnSupportedException("Cannot copy interval for date histogram bucket " + source.name());
        }
    }

    private static void copyDateHistogramBucketOptions(DateHistogramValuesSourceBuilder source, DateHistogramAggregationBuilder target) {
        if (source.field() != null) {
            target.field(source.field());
        }
        if (source.script() != null) {
            target.script(source.script());
        }
        copyDateHistogramInterval(source, target::fixedInterval, target::calendarInterval);
        if (source.userValuetypeHint() != null) {
            target.userValueTypeHint(source.userValuetypeHint());
        }
        if (source.timeZone() != null) {
            target.timeZone(source.timeZone());
        }
        if (source.offset() != 0) {
            target.offset(source.offset());
        }
        if (source.format() != null) {
            target.format(source.format());
        }
        // Composite group-by only returns buckets with documents. Preserve that when rewriting.
        target.minDocCount(1);
    }

    private static void copyHistogramBucketOptions(HistogramValuesSourceBuilder source, HistogramAggregationBuilder target) {
        if (source.field() != null) {
            target.field(source.field());
        }
        if (source.script() != null) {
            target.script(source.script());
        }
        target.interval(source.interval());
        if (source.userValuetypeHint() != null) {
            target.userValueTypeHint(source.userValuetypeHint());
        }
        if (source.format() != null) {
            target.format(source.format());
        }
        // Composite group-by only returns buckets with documents. Preserve that when rewriting.
        target.minDocCount(1);
    }

    private DateHistogramAggregationBuilder buildDateHistogramAggregationBuilder(DateHistogramValuesSourceBuilder dateHisto, BucketOrder bucketOrder) {
        DateHistogramAggregationBuilder dateHistoBuilder = new DateHistogramAggregationBuilder(dateHisto.name());
        copyDateHistogramBucketOptions(dateHisto, dateHistoBuilder);
        dateHistoBuilder.order(bucketOrder);
        return dateHistoBuilder;
    }

    /**
     * Build a {@link HistogramAggregationBuilder} by {@link HistogramValuesSourceBuilder}
     */
    private HistogramAggregationBuilder buildHistogramAggregationBuilder(HistogramValuesSourceBuilder histo, BucketOrder bucketOrder) {
        HistogramAggregationBuilder histoBuilder = new HistogramAggregationBuilder(histo.name());
        copyHistogramBucketOptions(histo, histoBuilder);
        histoBuilder.order(bucketOrder);
        return histoBuilder;
    }

    /**
     * Build a {@link MultiTermsAggregationBuilder} by {@link CompositeAggregationBuilder}
     */
    private MultiTermsAggregationBuilder buildMultiTermsAggregationBuilder(CompositeAggregationBuilder composite, BucketOrder bucketOrder) {
        MultiTermsAggregationBuilder multiTermsBuilder = new MultiTermsAggregationBuilder(multiTermsBucketNameAsString(composite));
        multiTermsBuilder.size(composite.size());
        multiTermsBuilder.terms(composite.sources().stream().map(TermsValuesSourceBuilder.class::cast).map(termValue -> {
            MultiTermsValuesSourceConfig.Builder config = new MultiTermsValuesSourceConfig.Builder();
            config.setFieldName(termValue.field());
            if (termValue.script() != null) {
                config.setScript(termValue.script());
            }
            config.setUserValueTypeHint(termValue.userValuetypeHint());
            return config.build();
        }).toList());
        multiTermsBuilder.order(bucketOrder);
        return multiTermsBuilder;
    }

    private String getAggregationPath(List<RelFieldCollation> collations, List<String> fieldNames, CompositeAggregationBuilder composite) {
        AggregationBuilder metric = composite.getSubAggregations().stream().findFirst().orElse(null);
        if (metric != null && !(metric instanceof ValuesSourceAggregationBuilder.LeafOnly)) {
            // do not pushdown sort aggregate measure for nested aggregation, e.g. composite then range
            throw new OpenSearchRequestBuilder.PushDownUnSupportedException("Cannot pushdown sort aggregate measure, composite.getSubAggregations() is not a" + " LeafOnly");
        }
        return fieldNames.get(collations.get(0).getFieldIndex());
    }

    private AggregationBuilder attachSubAggregations(Collection<AggregationBuilder> subAggregations, String path, AggregationBuilder aggregationBuilder) {
        if (!subAggregations.isEmpty()) {
            AggregatorFactories.Builder metricBuilder = new AggregatorFactories.Builder();
            subAggregations.forEach(metricBuilder::addAggregator);
            // the count aggregator may be eliminated by doc_count optimization, add it back
            if (subAggregations.stream().noneMatch(sub -> sub.getName().equals(path))) {
                metricBuilder.addAggregator(AggregationBuilders.count(path).field("_index"));
            }
            aggregationBuilder.subAggregations(metricBuilder);
        }
        return aggregationBuilder;
    }

    public void pushDownSortIntoAggBucket(List<RelFieldCollation> collations, List<String> fieldNames) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Check if the limit can be pushed down into aggregation bucket when the limit size is less than
     * bucket number.
     */
    public boolean pushDownLimitIntoBucketSize(Integer size) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
